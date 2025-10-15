package com.djl.headline.service;

import java.util.Map;

public interface BrowseService {
    void record(Integer uid, Integer hid);
    Map<String,Object> page(Integer uid, Integer pageNum, Integer pageSize);
    void clear(Integer uid);
    void deleteByHid(Integer uid, Integer hid);
}



