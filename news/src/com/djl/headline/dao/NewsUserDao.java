package com.djl.headline.dao;

import com.djl.headline.pojo.NewsUser;

public interface NewsUserDao {
    NewsUser findByUsername(String username);
    NewsUser findByUid(Integer uid);
    int insertUser(NewsUser user);
    int updateNickName(Integer uid, String nickName);
    int updatePassword(Integer uid, String md5Pwd);
}
