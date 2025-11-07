package com.ssafy.model.service;

import com.ssafy.model.dao.ContentTypeDao;
import com.ssafy.model.dto.ContentType;
import java.util.List;

public class ContentTypeService {
    private ContentTypeDao contentTypeDao = new ContentTypeDao();

    public List<ContentType> getAllContentTypes() {
        return contentTypeDao.findAll();
    }
}