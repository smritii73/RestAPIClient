package com.example.ipgeo;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GeoService geoService = new GeoService();
        Scanner sc = new Scanner(System.in);
        System.out.println("IP Geolocation Lookup (ipapi.co)");
        System.out.println("--------------------------------");
        System.out.println("Options:\n1) Lookup current IP\n2) Lookup a specific IP\n3) Exit");

        while (true) {
            System.out.print("Choose (1/2/3): ");
            String choice = sc.nextLine().trim();
            try {
                if (choice.equals("1")) {
                    GeoResponse geo = geoService.fetchGeo(null);
                    printGeo(geo);
                } else if (choice.equals("2")) {
                    System.out.print("Enter IP (e.g. 8.8.8.8): ");
                    String ip = sc.nextLine().trim();
                    if (ip.isEmpty()) {
                        System.out.println("IP cannot be empty.");
                        continue;
                    }
                    GeoResponse geo = geoService.fetchGeo(ip);
                    printGeo(geo);
                } else if (choice.equals("3")) {
                    System.out.println("Bye!");
                    break;
                } else System.out.println("Invalid option. Try again.");
            } catch (IOException e) {
                System.err.println("Network or IO error: " + e.getMessage());
            } catch (InterruptedException e) {
                System.err.println("Request interrupted: " + e.getMessage());
                Thread.currentThread().interrupt();
            } catch (Exception e) {
                System.err.println("Error parsing or fetching data: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static void printGeo(GeoResponse geo) {
        if (geo == null) {
            System.out.println("No data received.");
            return;
        }

        System.out.println("--- Geolocation ---");
        System.out.printf("IP : %s\n", safe(geo.getIp()));
        System.out.printf("City : %s\n", safe(geo.getCity()));
        System.out.printf("Region : %s\n", safe(geo.getRegion()));
        System.out.printf("Country : %s\n", safe(geo.getCountryName()));
        System.out.printf("Latitude : %s\n", safe(geo.getLatitude()));
        System.out.printf("Longitude: %s\n", safe(geo.getLongitude()));
        System.out.printf("ISP/Org : %s\n", safe(geo.getOrg()));
    }

    private static String safe(Object o) {
        return o == null ? "(unknown)" : o.toString();
    }
}