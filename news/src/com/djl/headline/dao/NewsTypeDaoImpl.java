package com.djl.headline.dao;

import com.djl.headline.pojo.NewsType;
import java.util.List;

public class NewsTypeDaoImpl extends BaseDao implements NewsTypeDao {
    @Override
    public List<NewsType> findAll() {
        String sql = "select tid,tname from news_type order by tid";
        return baseQuery(NewsType.class, sql);
    }
}
