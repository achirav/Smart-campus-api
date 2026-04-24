package com.achira.smartcampus.resource;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
public class DiscoveryResource {

    @GET
    public Map<String, Object> getApiInfo() {
        Map<String, Object> response = new LinkedHashMap<>();
        Map<String, String> resources = new LinkedHashMap<>();

        resources.put("self", "/api/v1");
        resources.put("rooms", "/api/v1/rooms");
        resources.put("sensors", "/api/v1/sensors");

        response.put("name", "Achira's Smart Campus Sensor & Room Management API");
        response.put("version", "v1");
        response.put("contact", "w2120629@westminster.ac.uk");
        response.put("resources", resources);
        response.put("description", "REST API for managing rooms, sensors and sensor readings in the Smart Campus system.");

        return response;
    }
}