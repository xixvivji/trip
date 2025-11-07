package com.ssafy.model.service;

import com.ssafy.model.dto.Attraction;
import java.util.List;

public interface AttractionService {
    List<Attraction> getAttractionsByRegionAndType(String region, String type);
}