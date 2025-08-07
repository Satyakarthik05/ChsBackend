package com.chs.rxhms.Gps.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class DistanceService {

    public double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Earth radius in KM
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                 + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                 * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        return R * (2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a)));
    }

    public boolean isPointInsidePolygon(double lat, double lng, List<Map<String, Double>> polygon) {
        int n = polygon.size();
        boolean inside = false;
        for (int i = 0, j = n - 1; i < n; j = i++) {
            double xi = polygon.get(i).get("lat"), yi = polygon.get(i).get("lng");
            double xj = polygon.get(j).get("lat"), yj = polygon.get(j).get("lng");

            boolean intersect = ((yi > lng) != (yj > lng)) &&
                    (lat < (xj - xi) * (lng - yi) / (yj - yi + 0.00000001) + xi);
            if (intersect) inside = !inside;
        }
        return inside;
    }
}