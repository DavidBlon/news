package com.djl.headline.service;

import com.djl.headline.dao.NewsUserDao;
import com.djl.headline.dao.NewsUserDaoImpl;
import com.djl.headline.pojo.NewsUser;
import com.djl.headline.utils.JwtHelper;
import com.djl.headline.utils.MD5Util;

public class NewsUserServiceImpl implements NewsUserService {
    private final NewsUserDao newsUserDao = new NewsUserDaoImpl();

    @Override
    public String login(String username, String userPwd) {
        NewsUser db = newsUserDao.findByUsername(username);
        if (db == null) return null;
        String md5 = MD5Util.encrypt(userPwd);
        if (!md5.equalsIgnoreCase(db.getPassword())) return null;
        return JwtHelper.createToken(db.getUid().longValue());
    }

    @Override
    public boolean isLoginValid(String token) {
        return !JwtHelper.isExpired(token);
    }

    @Override
    public NewsUser getLoginUser(String token) {
        if (token == null || token.length() == 0) return null;
        if (JwtHelper.isExpired(token)) return null;
        Long uid = JwtHelper.getUserId(token);
        return newsUserDao.findByUid(uid.intValue());
    }

    @Override
    public boolean checkUsernameAvailable(String username) {
        return newsUserDao.findByUsername(username) == null;
    }

    @Override
    public void register(NewsUser user) {
        user.setPassword(MD5Util.encrypt(user.getPassword()));
        newsUserDao.insertUser(user);
    }

    @Override
    public void updateNickName(Integer uid, String nickName) {
        newsUserDao.updateNickName(uid, nickName);
    }

    @Override
    public boolean changePassword(Integer uid, String oldPwd, String newPwd) {
        NewsUser db = newsUserDao.findByUid(uid);
        if (db == null) return false;
        if (!MD5Util.encrypt(oldPwd).equalsIgnoreCase(db.getPassword())) return false;
        newsUserDao.updatePassword(uid, MD5Util.encrypt(newPwd));
        return true;
    }
}
