package com.example.ipgeo;


import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;


import java.io.IOException;


public class GeoService {
    private static final String DEFAULT_URL = "https://ipapi.co/json/";
    private final HttpClientHelper httpClientHelper;
    private final Gson gson;


    public GeoService() {
        this.httpClientHelper = new HttpClientHelper();
        this.gson = new Gson();
    }


    /**
     * Fetch geolocation for the current IP (ipapi.co/json/) or for a specific IP if provided.
     * @param ip optional ip string (if null or empty, fetches current IP)
     * @return GeoResponse parsed object
     * @throws IOException on network problems
     * @throws InterruptedException if request interrupted
     * @throws JsonSyntaxException if response cannot be parsed
     */
    public GeoResponse fetchGeo(String ip) throws IOException, InterruptedException {
        String url = (ip == null || ip.isBlank()) ? DEFAULT_URL : "https://ipapi.co/" + ip + "/json/";
        String json = httpClientHelper.get(url);
        return gson.fromJson(json, GeoResponse.class);
    }
}