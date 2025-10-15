package com.djl.headline.service;

import com.djl.headline.pojo.NewsUser;

public interface NewsUserService {
    String login(String username, String userPwd);
    boolean isLoginValid(String token);
    NewsUser getLoginUser(String token);
    boolean checkUsernameAvailable(String username);
    void register(NewsUser user);
    void updateNickName(Integer uid, String nickName);
    boolean changePassword(Integer uid, String oldPwd, String newPwd);
}
