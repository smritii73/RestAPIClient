package com.example.ipgeo;

import com.google.gson.annotations.SerializedName;

public class GeoResponse {
    // fields we care about from ipapi.co JSON
    private String ip;
    private String city;
    private String region;

    @SerializedName("country_name")
    private String countryName;

    // ipapi returns latitude and longitude as numbers or strings; Gson will parse to Double if present
    private Double latitude;
    private Double longitude;

    // org field contains ISP / org info
    private String org;

    // getters
    public String getIp() { return ip; }
    public String getCity() { return city; }
    public String getRegion() { return region; }
    public String getCountryName() { return countryName; }
    public Double getLatitude() { return latitude; }
    public Double getLongitude() { return longitude; }
    public String getOrg() { return org; }

    @Override
    public String toString() {
        return "GeoResponse{" +
                "ip='" + ip + '\'' +
                ", city='" + city + '\'' +
                ", region='" + region + '\'' +
                ", countryName='" + countryName + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", org='" + org + '\'' +
                '}';
    }
}