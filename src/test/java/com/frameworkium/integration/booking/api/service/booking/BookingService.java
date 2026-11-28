package com.frameworkium.integration.booking.api.service.booking;

import com.frameworkium.integration.booking.api.constant.BookingEndpoint;
import com.frameworkium.integration.booking.api.dto.booking.*;
import com.frameworkium.integration.booking.api.service.AbstractBookingService;
import com.google.common.collect.ImmutableMap;

import java.util.List;
import java.util.Map;

public class BookingService extends AbstractBookingService {

    public List<BookingID> listBookings() {
        return get(BookingEndpoint.BOOKING.getUrl()).jsonPath().getList(".", BookingID.class);
    }

    public Booking getBooking(int id) {
        return get(BookingEndpoint.BOOKING_ID.getUrl(id)).as(Booking.class);
    }

    public CreateBookingResponse createBooking(Booking booking) {
        return post(booking, BookingEndpoint.BOOKING.getUrl()).as(CreateBookingResponse.class);
    }

    public List<BookingID> search(Map<String, String> searchParams) {
        return get(BookingEndpoint.BOOKING.getUrl(), searchParams)
                .jsonPath()
                .getList(".", BookingID.class);
    }

    public String createAuthToken(String username, String password) {
        return post(
                        ImmutableMap.of("username", username, "password", password),
                        BookingEndpoint.AUTH.getUrl())
                .jsonPath()
                .get("token");
    }

    public void delete(int bookingID, String token) {
        getRequestSpec().cookie("token", token).delete(BookingEndpoint.BOOKING_ID.getUrl(bookingID))
        // API does not match documentation
        // .then()
        // .statusCode(HttpStatus.SC_NO_CONTENT)
        ;
    }

    public boolean doesBookingExist(int bookingID) {
        final int statusCode = getRequestSpec()
                .get(BookingEndpoint.BOOKING_ID.getUrl(bookingID))
                .then()
                .extract()
                .statusCode();
        if (statusCode == 200) {
            return true;
        } else if (statusCode == 404) {
            return false;
        } else {
            throw new IllegalStateException("Unexpected return code");
        }
    }
}
