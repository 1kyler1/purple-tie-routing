package com.purpletie;

import okhttp3.*;
import com.fasterxml.jackson.databind.*;

public class App {
    private static final OkHttpClient http = new OkHttpClient();
    private static final ObjectMapper om = new ObjectMapper();
    private static final String GH = System.getenv().getOrDefault("GH_URL", "http://localhost:8989");

    public static void main(String[] args) throws Exception {
        // Minimal route: San Francisco → Oakland
        String url = GH + "/route?profile=car&points=37.7749,-122.4194&points=37.8044,-122.2712&points_encoded=false&instructions=true";
        Request req = new Request.Builder().url(url).get().build();

        try (Response resp = http.newCall(req).execute()) {
            if (!resp.isSuccessful()) throw new RuntimeException("Routing failed: " + resp.code());
            var node = om.readTree(resp.body().string());
            var path = node.withArray("paths").get(0);
            double km = path.get("distance").asDouble() / 1000.0;
            double mins = path.get("time").asDouble() / 60000.0;
            System.out.printf("Distance: %.1f km, Duration: %.1f min%n", km, mins);
        }
    }
}