package com.frameworkium.integration.booking.api.service.ping;

import com.frameworkium.integration.booking.api.constant.BookingEndpoint;
import com.frameworkium.integration.booking.api.service.AbstractBookingService;

import io.restassured.RestAssured;
import io.restassured.specification.ResponseSpecification;

import org.apache.http.HttpStatus;

public class PingService extends AbstractBookingService {

    public String ping() {
        return get(BookingEndpoint.PING.getUrl()).body().asString();
    }

    /**
     * Used in template method {@link AbstractBookingService#get(String)}
     */
    @Override
    protected ResponseSpecification getResponseSpec() {
        return RestAssured.expect().response().statusCode(HttpStatus.SC_CREATED);
    }
}
