package com.djl.headline.controller;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.djl.headline.common.Result;
import com.djl.headline.pojo.NewsType;
import com.djl.headline.pojo.vo.HeadlineQueryVo;
import com.djl.headline.pojo.vo.HeadlineDetailVo;
import com.djl.headline.service.NewsHeadLineService;
import com.djl.headline.service.NewsHeadLineServiceImpl;
import com.djl.headline.service.NewsTypeService;
import com.djl.headline.service.NewsTypeServiceImpl;
import com.djl.headline.utils.WebUtil;
import com.djl.headline.service.BrowseService;
import com.djl.headline.service.BrowseServiceImpl;
import com.djl.headline.utils.JwtHelper;

public class PortalController extends BaseController{
    private final NewsTypeService newsTypeService = new NewsTypeServiceImpl();
    private final NewsHeadLineService newsHeadLineService = new NewsHeadLineServiceImpl();
    private final BrowseService browseService = new BrowseServiceImpl();

    protected void findAllTypes(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<NewsType> list = newsTypeService.findAll();
        WebUtil.writeJson(resp, Result.ok(list));
    }

    protected void findNewsPage(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Map form = WebUtil.readJson(req, Map.class);
        HeadlineQueryVo q = new HeadlineQueryVo();
        // 兼容前端字段 keyWords / keywords
        String keyWords = (String) (form.get("keyWords") != null ? form.get("keyWords") : form.get("keywords"));
        q.setKeyWords(keyWords);
        Object type = form.get("type");
        q.setType(type==null?0:Integer.parseInt(type.toString()));
        Object pageNum = form.get("pageNum");
        Object pageSize = form.get("pageSize");
        q.setPageNum(pageNum==null?1:Integer.parseInt(pageNum.toString()));
        q.setPageSize(pageSize==null?5:Integer.parseInt(pageSize.toString()));
        Map<String,Object> data = newsHeadLineService.page(q);
        WebUtil.writeJson(resp, Result.ok(data));
    }

    protected void showHeadlineDetail(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String hid = req.getParameter("hid");
        HeadlineDetailVo vo = newsHeadLineService.detail(Integer.parseInt(hid));
        // 记录浏览
        String token = req.getHeader("token");
        if (token != null && !JwtHelper.isExpired(token)){
            Long uid = JwtHelper.getUserId(token);
            browseService.record(uid.intValue(), Integer.parseInt(hid));
        }
        Map<String,Object> data = new HashMap<>();
        data.put("headline", vo);
        WebUtil.writeJson(resp, Result.ok(data));
    }
}
