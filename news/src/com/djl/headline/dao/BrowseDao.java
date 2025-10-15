package com.djl.headline.dao;

import com.djl.headline.pojo.BrowseRecord;
import com.djl.headline.pojo.vo.BrowseItemVo;

import java.util.List;

public interface BrowseDao {
    int insert(Integer uid, Integer hid);
    List<BrowseItemVo> pageByUid(Integer uid, Integer pageNum, Integer pageSize);
    int countByUid(Integer uid);
    int clearByUid(Integer uid);
    int deleteByHid(Integer uid, Integer hid);
}



