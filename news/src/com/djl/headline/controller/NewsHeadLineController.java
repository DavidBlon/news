package com.djl.headline.controller;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import com.djl.headline.common.Result;
import com.djl.headline.utils.WebUtil;
import com.djl.headline.pojo.NewsHeadline;
import com.djl.headline.service.NewsHeadLineService;
import com.djl.headline.service.NewsHeadLineServiceImpl;
import com.djl.headline.utils.JwtHelper;
import com.djl.headline.common.ResultCodeEnum;

public class NewsHeadLineController extends BaseController{
    private final NewsHeadLineService newsHeadLineService = new NewsHeadLineServiceImpl();
    // TODO: 实现 removeByHid/findHeadlineByHid/update/publish 具体逻辑
    protected void removeByHid(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String hid = req.getParameter("hid");
        try {
            newsHeadLineService.remove(Integer.parseInt(hid));
        } catch (Exception e) {
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.PASSWORD_ERROR));
            return;
        }
        WebUtil.writeJson(resp, Result.ok(null));
    }

    protected void findHeadlineByHid(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String hid = req.getParameter("hid");
        Map<String,Object> data = new HashMap<>();
        data.put("headline", newsHeadLineService.findByHid(Integer.parseInt(hid)));
        WebUtil.writeJson(resp, Result.ok(data));
    }

    protected void update(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        NewsHeadline headline = WebUtil.readJson(req, NewsHeadline.class);
        try {
            newsHeadLineService.update(headline);
        } catch (Exception e) {
            WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.PASSWORD_ERROR));
            return;
        }
        WebUtil.writeJson(resp, Result.ok(null));
    }

    protected void publish(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        NewsHeadline headline = WebUtil.readJson(req, NewsHeadline.class);
        if (headline.getPublisher() == null) {
            String token = req.getHeader("token");
            if (token == null || JwtHelper.isExpired(token)) {
                WebUtil.writeJson(resp, Result.build(null, ResultCodeEnum.NOTLOGIN));
                return;
            }
            Long uid = JwtHelper.getUserId(token);
            headline.setPublisher(uid.intValue());
        }
        newsHeadLineService.publish(headline);
        WebUtil.writeJson(resp, Result.ok(null));
    }
}
