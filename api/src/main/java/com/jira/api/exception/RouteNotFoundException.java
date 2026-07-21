package com.jira.api.exception;

public class RouteNotFoundException extends CustomException {
    public RouteNotFoundException(String originalUrl) {
        super("Route '" + originalUrl + "' does not exist.", "ROUTE_NOT_FOUND", 404);
    }
}
