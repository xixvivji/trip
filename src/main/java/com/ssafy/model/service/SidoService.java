package com.ssafy.model.service;

import com.ssafy.model.dao.SidoDao;
import com.ssafy.model.dto.Sido;
import java.util.List;

public class SidoService {
    private SidoDao sidoDao = new SidoDao();

    public List<Sido> getAllSidos() {
        return sidoDao.findAll();
    }
}