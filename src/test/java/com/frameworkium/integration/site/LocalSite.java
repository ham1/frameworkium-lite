package com.frameworkium.integration.site;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/**
 * Serves the pages and API used by the integration tests, so that they do not depend on third party
 * sites.
 *
 * <p>When the browser runs on another machine, such as a grid, set the {@code site.host} system
 * property to an address at which that machine can reach this one.
 */
public final class LocalSite {

    private static final String JQUERY = "/META-INF/resources/webjars/jquery/3.7.1/jquery.min.js";
    private static final Pattern PAGE = Pattern.compile("/[a-z_]+\\.html");

    private static final String REMOTE_HOST = System.getProperty("site.host");
    private static final int PORT = start();

    private LocalSite() {}

    public static String url(String path) {
        var host = REMOTE_HOST == null ? "127.0.0.1" : REMOTE_HOST;
        return "http://" + host + ":" + PORT + path;
    }

    private static int start() {
        try {
            // only listen beyond this machine when asked to
            var address = REMOTE_HOST == null
                    ? new InetSocketAddress(InetAddress.getLoopbackAddress(), 0)
                    : new InetSocketAddress(0);
            var server = HttpServer.create(address, 0);
            server.createContext("/", LocalSite::serveFile);
            var bookings = new BookingStub();
            List.of("/ping", "/auth", "/booking")
                    .forEach(path -> server.createContext(path, bookings));
            server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
            server.start();
            return server.getAddress().getPort();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static void serveFile(HttpExchange exchange) throws IOException {
        var path = exchange.getRequestURI().getPath();
        if (path.equals("/jquery.js")) {
            serve(exchange, JQUERY, "text/javascript");
        } else if (path.equals("/")) {
            serve(exchange, "/site/index.html", "text/html; charset=utf-8");
        } else if (PAGE.matcher(path).matches()) {
            serve(exchange, "/site" + path, "text/html; charset=utf-8");
        } else {
            respond(exchange, 404, "text/plain", new byte[0]);
        }
    }

    private static void serve(HttpExchange exchange, String resource, String contentType)
            throws IOException {
        try (var file = LocalSite.class.getResourceAsStream(resource)) {
            if (file == null) {
                respond(exchange, 404, "text/plain", new byte[0]);
            } else {
                respond(exchange, 200, contentType, file.readAllBytes());
            }
        }
    }

    static void respond(HttpExchange exchange, int status, String contentType, byte[] body)
            throws IOException {
        try (exchange) {
            exchange.getResponseHeaders().set("Content-Type", contentType);
            exchange.sendResponseHeaders(status, body.length == 0 ? -1 : body.length);
            exchange.getResponseBody().write(body);
        }
    }
}
