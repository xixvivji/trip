package com.ssafy.model.service;

import com.ssafy.model.dao.GugunDao;
import com.ssafy.model.dto.Gugun;
import java.util.List;

public class GugunService {
    private GugunDao gugunDao = new GugunDao();

    public List<Gugun> getAllGuguns() {
        return gugunDao.findAll();
    }

    // 필요하다면 시도코드별 조회도 추가 가능
    public List<Gugun> getGugunsBySidoCode(int sidoCode) {
        return gugunDao.findBySidoCode(sidoCode);
    }
}