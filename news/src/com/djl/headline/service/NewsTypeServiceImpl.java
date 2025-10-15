package com.djl.headline.service;

import com.djl.headline.pojo.NewsType;
import com.djl.headline.dao.NewsTypeDao;
import com.djl.headline.dao.NewsTypeDaoImpl;

import java.util.List;

public class NewsTypeServiceImpl implements NewsTypeService {
    private final NewsTypeDao newsTypeDao = new NewsTypeDaoImpl();
    @Override
    public List<NewsType> findAll() {
        return newsTypeDao.findAll();
    }
}
