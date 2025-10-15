package com.djl.headline.controller;
import com.djl.headline.common.Result;
import com.djl.headline.common.ResultCodeEnum;
import com.djl.headline.pojo.NewsUser;
import com.djl.headline.service.NewsUserService;
import com.djl.headline.service.NewsUserServiceImpl;
import com.djl.headline.utils.WebUtil;
import com.djl.headline.service.BrowseService;
import com.djl.headline.service.BrowseServiceImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class NewsUserController extends BaseController{
    private final NewsUserService newsUserService = new NewsUserServiceImpl();
    private final BrowseService browseService = new BrowseServiceImpl();

    protected void login(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Map form = WebUtil.readJson(req, Map.class);
        String username = (String) form.get("username");
        String userPwd = (String) form.get("userPwd");
        // 先判断用户名是否存在
        boolean available = newsUserService.checkUsernameAvailable(username);
        if (available){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.USERNAME_ERROR));
            return;
        }
        String token = newsUserService.login(username, userPwd);
        if (token == null){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.PASSWORD_ERROR));
            return;
        }
        Map<String,Object> data = new HashMap<>();
        data.put("token", token);
        WebUtil.writeJson(resp, Result.ok(data));
    }

    protected void getUserInfo(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String token = req.getHeader("token");
        NewsUser u = newsUserService.getLoginUser(token);
        if (u == null){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.NOTLOGIN));
            return;
        }
        Map<String,Object> data = new HashMap<>();
        Map<String,Object> loginUser = new HashMap<>();
        loginUser.put("uid", u.getUid());
        loginUser.put("username", u.getUsername());
        loginUser.put("nickName", u.getNickName());
        data.put("loginUser", loginUser);
        WebUtil.writeJson(resp, Result.ok(data));
    }

    protected void checkLogin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String token = req.getHeader("token");
        if (token == null || !newsUserService.isLoginValid(token)){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.NOTLOGIN));
            return;
        }
        WebUtil.writeJson(resp, Result.ok(null));
    }

    protected void checkUserName(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String username = req.getParameter("username");
        boolean ok = newsUserService.checkUsernameAvailable(username);
        if (!ok){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.USERNAME_USED));
            return;
        }
        WebUtil.writeJson(resp, Result.ok(null));
    }

    protected void regist(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Map body = WebUtil.readJson(req, Map.class);
        NewsUser user = new NewsUser();
        user.setUsername((String) body.get("username"));
        // 前端字段为 userPwd，需要手动映射
        user.setPassword((String) body.get("userPwd"));
        user.setNickName((String) body.get("nickName"));
        newsUserService.register(user);
        WebUtil.writeJson(resp, Result.ok(null));
    }

    protected void updateProfile(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String token = req.getHeader("token");
        NewsUser u = newsUserService.getLoginUser(token);
        if (u == null){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.NOTLOGIN));
            return;
        }
        Map body = WebUtil.readJson(req, Map.class);
        String nickName = (String) body.get("nickName");
        newsUserService.updateNickName(u.getUid(), nickName);
        WebUtil.writeJson(resp, Result.ok(null));
    }

    protected void changePassword(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String token = req.getHeader("token");
        NewsUser u = newsUserService.getLoginUser(token);
        if (u == null){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.NOTLOGIN));
            return;
        }
        Map body = WebUtil.readJson(req, Map.class);
        String oldPwd = (String) body.get("oldPwd");
        String newPwd = (String) body.get("newPwd");
        boolean ok = newsUserService.changePassword(u.getUid(), oldPwd, newPwd);
        if (!ok){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.PASSWORD_ERROR));
            return;
        }
        WebUtil.writeJson(resp, Result.ok(null));
    }

    protected void browseList(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String token = req.getHeader("token");
        NewsUser u = newsUserService.getLoginUser(token);
        if (u == null){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.NOTLOGIN));
            return;
        }
        Integer pageNum = req.getParameter("pageNum")==null?1:Integer.parseInt(req.getParameter("pageNum"));
        Integer pageSize = req.getParameter("pageSize")==null?10:Integer.parseInt(req.getParameter("pageSize"));
        WebUtil.writeJson(resp, Result.ok(browseService.page(u.getUid(), pageNum, pageSize)));
    }

    protected void browseClear(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String token = req.getHeader("token");
        NewsUser u = newsUserService.getLoginUser(token);
        if (u == null){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.NOTLOGIN));
            return;
        }
        browseService.clear(u.getUid());
        WebUtil.writeJson(resp, Result.ok(null));
    }

    protected void browseDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String token = req.getHeader("token");
        NewsUser u = newsUserService.getLoginUser(token);
        if (u == null){
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.NOTLOGIN));
            return;
        }
        Integer hid = Integer.parseInt(req.getParameter("hid"));
        browseService.deleteByHid(u.getUid(), hid);
        WebUtil.writeJson(resp, Result.ok(null));
    }
}
