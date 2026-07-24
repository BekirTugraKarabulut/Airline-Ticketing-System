package com.airline_ticketing_system.config;

import lombok.Getter;

@Getter
public class RestApis {

    public final static String SYSTEM = "/v1/system";

    public final static String AIRLINE_CREATE = "/airline-create";
    public final static String AIRLINE_ALL = "/airline-all";

    public final static String AIRPORT_CREATE = "/airport-create";
    public final static String AIRPORT_ALL = "/airport-all";

    public final static String ROUTE_CREATE = "/route-create";
    public final static String ROUTE_ALL = "/route-all";

    public final static String FLIGHT_CREATE = "/flight-create";
    public final static String FLIGHT_ALL = "/flight-all";

    public final static String TICKET_CREATE = "/ticket-create";
    public final static String TICKET_BY_TICKET_NUMBER = "/ticket-by/{ticketNumber}";

    public final static String DELETE_TICKET = "/ticket-cancel/{ticketNumber}";

}
