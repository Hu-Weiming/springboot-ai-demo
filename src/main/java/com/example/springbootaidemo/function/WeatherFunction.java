package com.example.springbootaidemo.function;

import java.util.function.Function;

public class WeatherFunction implements Function<WeatherFunction.Request, WeatherFunction.Response> {

    public record Request(String location, String unit) {}
    public record Response(String location, double temperature, String unit, String description) {}

    @Override
    public Response apply(Request request) {
        // Mock weather data for demonstration
        double temp = switch (request.location().toLowerCase()) {
            case "london" -> request.unit().equals("celsius") ? 15.0 : 59.0;
            case "tokyo" -> request.unit().equals("celsius") ? 22.0 : 71.6;
            case "new york" -> request.unit().equals("celsius") ? 18.0 : 64.4;
            default -> request.unit().equals("celsius") ? 20.0 : 68.0;
        };
        return new Response(request.location(), temp, request.unit(), "Partly cloudy");
    }
}
