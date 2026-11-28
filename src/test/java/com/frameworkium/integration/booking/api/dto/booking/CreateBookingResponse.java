package com.frameworkium.integration.booking.api.dto.booking;

import com.frameworkium.lite.api.dto.AbstractDTO;

public class CreateBookingResponse extends AbstractDTO<CreateBookingResponse> {
    public Booking booking;
    public int bookingid;
}
