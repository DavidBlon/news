package com.djl.headline.dao;

import com.djl.headline.pojo.NewsType;
import java.util.List;

public interface NewsTypeDao {
    List<NewsType> findAll();
}
