package com.obsydian.gungensApiService.models;

import io.javalin.security.RouteRole;

public enum Role implements RouteRole { ANYONE, API_READ, API_WRITE }