package com.frameworkium.integration.site;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/** An in-memory stand-in for the parts of restful-booker that the API tests use. */
final class BookerStub implements HttpHandler {

    private static final String TOKEN = "abc123def456ghi";

    private final ObjectMapper mapper = new ObjectMapper();
    private final Map<Integer, JsonNode> bookings = new ConcurrentSkipListMap<>();
    private final AtomicInteger lastId = new AtomicInteger();

    BookerStub() {
        for (int i = 1; i <= 5; i++) {
            ObjectNode booking = mapper.createObjectNode()
                    .put("firstname", "First" + i)
                    .put("lastname", "Last" + i)
                    .put("totalprice", 100 * i)
                    .put("depositpaid", true)
                    .putNull("additionalneeds");
            booking.putObject("bookingdates")
                    .put("checkin", "2020-01-0" + i)
                    .put("checkout", "2020-02-0" + i);
            bookings.put(lastId.incrementAndGet(), booking);
        }
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        var method = exchange.getRequestMethod();
        var path = exchange.getRequestURI().getPath();

        if (path.equals("/ping")) {
            LocalSite.respond(exchange, 201, "text/plain", "Created".getBytes());
        } else if (path.equals("/auth")) {
            json(exchange, 200, Map.of("token", TOKEN));
        } else if (path.equals("/booking") && method.equals("POST")) {
            var booking = mapper.readTree(exchange.getRequestBody());
            int id = lastId.incrementAndGet();
            bookings.put(id, booking);
            json(exchange, 200, Map.of("bookingid", id, "booking", booking));
        } else if (path.equals("/booking")) {
            json(exchange, 200, search(exchange.getRequestURI().getRawQuery()));
        } else {
            handleSingleBooking(exchange, Integer.parseInt(path.substring("/booking/".length())));
        }
    }

    private void handleSingleBooking(HttpExchange exchange, int id) throws IOException {
        if (!bookings.containsKey(id)) {
            json(exchange, 404, Map.of());
        } else if (!exchange.getRequestMethod().equals("DELETE")) {
            json(exchange, 200, bookings.get(id));
        } else if (("token=" + TOKEN).equals(exchange.getRequestHeaders().getFirst("Cookie"))) {
            bookings.remove(id);
            json(exchange, 201, Map.of());
        } else {
            json(exchange, 403, Map.of());
        }
    }

    private Object search(String query) {
        Map<String, String> params = query == null
                ? Map.of()
                : Arrays.stream(query.split("&"))
                        .map(pair -> pair.split("=", 2))
                        .collect(Collectors.toMap(
                                pair -> pair[0],
                                pair -> URLDecoder.decode(pair[1], StandardCharsets.UTF_8)));

        return bookings.entrySet().stream()
                .filter(entry -> params.entrySet().stream()
                        .allMatch(param ->
                                param.getValue().equals(field(entry.getValue(), param.getKey()))))
                .map(entry -> Map.of("bookingid", entry.getKey()))
                .toList();
    }

    private String field(JsonNode booking, String name) {
        var parent = name.startsWith("check") ? booking.path("bookingdates") : booking;
        return parent.path(name).asText();
    }

    private void json(HttpExchange exchange, int status, Object body) throws IOException {
        LocalSite.respond(exchange, status, "application/json", mapper.writeValueAsBytes(body));
    }
}
