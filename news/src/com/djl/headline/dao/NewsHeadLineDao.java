package com.djl.headline.dao;

import com.djl.headline.pojo.NewsHeadline;
import com.djl.headline.pojo.vo.HeadlineDetailVo;
import com.djl.headline.pojo.vo.HeadlinePageVo;
import java.util.List;

public interface NewsHeadLineDao {
    List<HeadlinePageVo> pageQuery(String keyWords, Integer type, Integer pageNum, Integer pageSize);
    int countQuery(String keyWords, Integer type);
    HeadlineDetailVo detailByHid(Integer hid);
    NewsHeadline findByHid(Integer hid);
    int softDelete(Integer hid);
    int update(NewsHeadline headline);
    int insert(NewsHeadline headline);
}
