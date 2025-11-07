package com.ssafy.model.service;

import com.ssafy.model.dao.AttractionDao;
import com.ssafy.model.dto.Attraction;

import java.util.*;
import java.util.stream.Collectors;

public class TourApiService {
    private static TourApiService instance = new TourApiService();
    private AttractionDao attractionDao = new AttractionDao();

    private TourApiService() {}

    public static TourApiService getInstance() {
        return instance;
    }

    // KMP 알고리즘용 LPS 배열 계산
    private int[] computeLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int length = 0;
        int i = 1;
        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(length)) {
                length++;
                lps[i] = length;
                i++;
            } else {
                if (length != 0) {
                    length = lps[length - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    // KMP 패턴 매칭
    private boolean kmpSearch(String text, String pattern, int[] lps) {
        if (text == null || pattern == null || text.isEmpty() || pattern.isEmpty()) return false;
        int N = text.length(), M = pattern.length();
        int i = 0, j = 0;
        while (i < N) {
            if (pattern.charAt(j) == text.charAt(i)) {
                j++;
                i++;
            }
            if (j == M) return true;
            else if (i < N && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) j = lps[j - 1];
                else i++;
            }
        }
        return false;
    }

    // KMP 기반 관광지 검색 (DB 연동)
    public List<Attraction> searchAttractionsWithKMP(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return new ArrayList<>();
        String pattern = keyword.toLowerCase().trim();
        int[] lps = computeLPS(pattern);

        List<Attraction> attractions = attractionDao.findAll();
        return attractions.stream()
                .filter(attraction -> {
                    String title = attraction.getTitle() != null ? attraction.getTitle().toLowerCase() : "";
                    String addr = attraction.getAddr1() != null ? attraction.getAddr1().toLowerCase() : "";
                    return kmpSearch(title, pattern, lps) || kmpSearch(addr, pattern, lps);
                })
                .collect(Collectors.toList());
    }

    // 두 좌표 간 거리 계산 (단순 유클리드 거리, 실제 적용시 Haversine 등 수정 가능)
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        // 위도, 경도 차이를 통해 대략적으로 km 거리 환산 (111은 위도 1도당 약 111km)
        return Math.sqrt(Math.pow(lat2 - lat1, 2) + Math.pow(lon2 - lon1, 2)) * 111;
    }

    // 관광지 간 최적 경로 계산 (Greedy 방식)
    public Map<String, Object> findOptimalTourRoute(String startId, List<String> targetIds) {
        List<Attraction> attractions = attractionDao.findAll();
        Map<String, Attraction> attractionMap = new HashMap<>();
        for (Attraction attr : attractions) {
            attractionMap.put(String.valueOf(attr.getContentId()), attr);
        }

        if (!attractionMap.containsKey(startId)) {
            Map<String, Object> errorMap = new HashMap<>();
            errorMap.put("error", "시작 관광지를 찾을 수 없습니다.");
            return errorMap;
        }

        List<String> nodesToVisit = new ArrayList<>(targetIds);
        nodesToVisit.add(0, startId);

        // 중복 제거 및 유효 관광지만 남기기
        List<String> filteredNodes = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (String node : nodesToVisit) {
            if (!seen.contains(node) && attractionMap.containsKey(node)) {
                filteredNodes.add(node);
                seen.add(node);
            }
        }
        nodesToVisit = filteredNodes;

        if (nodesToVisit.size() < 2) {
            Map<String, Object> errorMap = new HashMap<>();
            errorMap.put("error", "경로를 구성하기에 유효한 관광지가 부족합니다.");
            return errorMap;
        }

        List<String> optimalRoute = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        String currentId = startId;
        optimalRoute.add(currentId);
        visited.add(currentId);

        while (optimalRoute.size() < nodesToVisit.size()) {
            String nearestId = null;
            double minDistance = Double.MAX_VALUE;
            Attraction currentAttraction = attractionMap.get(currentId);

            for (String nextId : nodesToVisit) {
                if (!visited.contains(nextId)) {
                    double distance = calculateDistanceBetweenAttractions(currentAttraction, attractionMap.get(nextId));
                    if (distance < minDistance) {
                        minDistance = distance;
                        nearestId = nextId;
                    }
                }
            }
            if (nearestId != null) {
                optimalRoute.add(nearestId);
                visited.add(nearestId);
                currentId = nearestId;
            } else break;
        }

        List<Map<String, Object>> routeList = new ArrayList<>();
        double totalDistance = 0.0;
        for (int i = 0; i < optimalRoute.size(); i++) {
            Attraction current = attractionMap.get(optimalRoute.get(i));
            double distFromPrev = 0.0;
            if (i > 0) {
                distFromPrev = calculateDistanceBetweenAttractions(attractionMap.get(optimalRoute.get(i - 1)), attractionMap.get(optimalRoute.get(i)));
                totalDistance += distFromPrev;
            }
            Map<String, Object> map = new HashMap<>();
            map.put("contentId", current.getContentId());
            map.put("title", current.getTitle());
            map.put("addr1", current.getAddr1());
            map.put("latitude", current.getLatitude());
            map.put("longitude", current.getLongitude());
            map.put("distanceFromPrevious", String.format("%.2f", distFromPrev));
            routeList.add(map);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("route", routeList);
        result.put("totalDistance", String.format("%.2f", totalDistance));
        result.put("totalAttractions", optimalRoute.size());
        result.put("startPoint", attractionMap.get(startId).getTitle());
        return result;
    }

    private double calculateDistanceBetweenAttractions(Attraction attr1, Attraction attr2) {
        try {
            double lat1 = attr1.getLatitude();
            double lon1 = attr1.getLongitude();
            double lat2 = attr2.getLatitude();
            double lon2 = attr2.getLongitude();
            return calculateDistance(lat1, lon1, lat2, lon2);
        } catch (Exception e) {
            return Double.MAX_VALUE;
        }
    }
}