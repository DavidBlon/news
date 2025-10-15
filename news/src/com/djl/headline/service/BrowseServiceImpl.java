package com.djl.headline.service;

import com.djl.headline.dao.BrowseDao;
import com.djl.headline.dao.BrowseDaoImpl;

import java.util.HashMap;
import java.util.Map;

public class BrowseServiceImpl implements BrowseService {
    private final BrowseDao browseDao = new BrowseDaoImpl();

    @Override
    public void record(Integer uid, Integer hid) {
        browseDao.insert(uid, hid);
    }

    @Override
    public Map<String, Object> page(Integer uid, Integer pageNum, Integer pageSize) {
        Map<String,Object> pageInfo = new HashMap<>();
        pageInfo.put("pageData", browseDao.pageByUid(uid, pageNum, pageSize));
        pageInfo.put("pageNum", pageNum);
        pageInfo.put("pageSize", pageSize);
        pageInfo.put("totalSize", browseDao.countByUid(uid));
        Map<String,Object> data = new HashMap<>();
        data.put("pageInfo", pageInfo);
        return data;
    }

    @Override
    public void clear(Integer uid) {
        browseDao.clearByUid(uid);
    }

    @Override
    public void deleteByHid(Integer uid, Integer hid) {
        browseDao.deleteByHid(uid, hid);
    }
}



