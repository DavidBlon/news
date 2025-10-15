package com.djl.headline.service;

import com.djl.headline.pojo.NewsHeadline;
import com.djl.headline.pojo.vo.HeadlineDetailVo;
import com.djl.headline.pojo.vo.HeadlinePageVo;
import com.djl.headline.pojo.vo.HeadlineQueryVo;
import java.util.List;
import java.util.Map;

public interface NewsHeadLineService {
    Map<String,Object> page(HeadlineQueryVo queryVo);
    HeadlineDetailVo detail(Integer hid);
    NewsHeadline findByHid(Integer hid);
    void remove(Integer hid);
    void update(NewsHeadline headline);
    void publish(NewsHeadline headline);
}
