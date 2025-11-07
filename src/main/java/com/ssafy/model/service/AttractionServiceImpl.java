package com.ssafy.model.service;

import com.ssafy.model.dao.AttractionDao;
import com.ssafy.model.dto.Attraction;
import java.util.List;

public class AttractionServiceImpl implements AttractionService {
    private final AttractionDao attractionDao = new AttractionDao();

    @Override
    public List<Attraction> getAttractionsByRegionAndType(String region, String type) {
        return attractionDao.findByRegionAndType(region, type);
    }
}