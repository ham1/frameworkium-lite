package com.frameworkium.integration.booking.api.constant;

import com.frameworkium.lite.api.Endpoint;

/** The endpoints of the booking API. */
public enum BookingEndpoint implements Endpoint {
    PING("/ping"),
    BOOKING("/booking"),
    BOOKING_ID("/booking/%d"),
    AUTH("/auth");

    private final String urlFormat;

    BookingEndpoint(String urlFormat) {
        this.urlFormat = urlFormat;
    }

    /**
     * @param params Arguments referenced by the format specifiers in the url.
     * @return A formatted String representing the URL of the given constant.
     */
    @Override
    public String getUrl(Object... params) {
        return String.format(urlFormat, params);
    }
}
