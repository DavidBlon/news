package com.djl.headline.service;

import com.djl.headline.dao.NewsHeadLineDao;
import com.djl.headline.dao.NewsHeadLineDaoImpl;
import com.djl.headline.pojo.NewsHeadline;
import com.djl.headline.pojo.vo.HeadlineDetailVo;
import com.djl.headline.pojo.vo.HeadlinePageVo;
import com.djl.headline.pojo.vo.HeadlineQueryVo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NewsHeadLineServiceImpl implements NewsHeadLineService {
    private final NewsHeadLineDao newsHeadLineDao = new NewsHeadLineDaoImpl();

    @Override
    public Map<String, Object> page(HeadlineQueryVo queryVo) {
        List<HeadlinePageVo> pageData = newsHeadLineDao.pageQuery(queryVo.getKeyWords(), queryVo.getType(), queryVo.getPageNum(), queryVo.getPageSize());
        int total = newsHeadLineDao.countQuery(queryVo.getKeyWords(), queryVo.getType());
        Map<String,Object> pageInfo = new HashMap<>();
        pageInfo.put("pageData", pageData);
        pageInfo.put("pageNum", queryVo.getPageNum());
        pageInfo.put("pageSize", queryVo.getPageSize());
        pageInfo.put("totalSize", total);
        Map<String,Object> data = new HashMap<>();
        data.put("pageInfo", pageInfo);
        return data;
    }

    @Override
    public HeadlineDetailVo detail(Integer hid) {
        return newsHeadLineDao.detailByHid(hid);
    }

    @Override
    public NewsHeadline findByHid(Integer hid) {
        return newsHeadLineDao.findByHid(hid);
    }

    @Override
    public void remove(Integer hid) {
        newsHeadLineDao.softDelete(hid);
    }

    @Override
    public void update(NewsHeadline headline) {
        newsHeadLineDao.update(headline);
    }

    @Override
    public void publish(NewsHeadline headline) {
        newsHeadLineDao.insert(headline);
    }
}
