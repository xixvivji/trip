package com.ssafy.model.service;

import com.ssafy.model.dao.HotplaceDao;
import com.ssafy.model.dto.Hotplace;
import java.text.SimpleDateFormat;
import java.util.*;

public class HotplaceService {
    private HotplaceDao repo = new HotplaceDao();

    public List<Hotplace> getAllHotplaces() {
        return repo.findAll();
    }

    // userId 추가 (로그인 유저 정보로 받아야 함)
    public boolean addHotplace(long userId, String name, String date, String type, String description) {
        if (name == null || date == null || type == null || description == null ||
            name.isEmpty() || date.isEmpty() || type.isEmpty() || description.isEmpty()) {
            return false;
        }
        String regdate = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
        Hotplace hotplace = new Hotplace();
        hotplace.setUserId(userId); // userId 꼭 세팅!
        hotplace.setName(name);
        hotplace.setDate(date); // "yyyy-MM-dd" 형식
        hotplace.setType(type);
        hotplace.setDescription(description);
        hotplace.setRegdate(regdate);
        repo.save(hotplace); // DB에 저장
        return true;
    }

}