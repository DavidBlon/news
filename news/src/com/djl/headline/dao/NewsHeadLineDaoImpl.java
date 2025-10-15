package com.djl.headline.dao;

import com.djl.headline.pojo.NewsHeadline;
import com.djl.headline.pojo.vo.HeadlineDetailVo;
import com.djl.headline.pojo.vo.HeadlinePageVo;
import com.djl.headline.utils.JDBCUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NewsHeadLineDaoImpl extends BaseDao implements NewsHeadLineDao {
    @Override
    public List<HeadlinePageVo> pageQuery(String keyWords, Integer type, Integer pageNum, Integer pageSize) {
        StringBuilder sql = new StringBuilder();
        sql.append("select hid,title,type,page_views pageViews, ");
        sql.append("timestampdiff(hour,create_time,now()) pastHours,publisher ");
        sql.append("from news_headline where is_deleted=0 ");
        List<Object> params = new ArrayList<>();
        if (keyWords != null && keyWords.trim().length()>0){
            sql.append("and title like ? ");
            params.add("%"+keyWords+"%");
        }
        if (type != null && type != 0){
            sql.append("and type=? ");
            params.add(type);
        }
        sql.append("order by create_time desc limit ?,?");
        int offset = (pageNum-1)*pageSize;
        params.add(offset);
        params.add(pageSize);
        return baseQuery(HeadlinePageVo.class, sql.toString(), params.toArray());
    }

    @Override
    public int countQuery(String keyWords, Integer type) {
        StringBuilder sql = new StringBuilder();
        sql.append("select count(*) from news_headline where is_deleted=0 ");
        List<Object> params = new ArrayList<>();
        if (keyWords != null && keyWords.trim().length()>0){
            sql.append("and title like ? ");
            params.add("%"+keyWords+"%");
        }
        if (type != null && type != 0){
            sql.append("and type=? ");
            params.add(type);
        }
        try {
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i+1, params.get(i));
            }
            ResultSet rs = ps.executeQuery();
            int total = 0;
            if (rs.next()) {
                total = rs.getInt(1);
            }
            rs.close();
            ps.close();
            JDBCUtil.releaseConnection();
            return total;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public HeadlineDetailVo detailByHid(Integer hid) {
        String sql = "update news_headline set page_views=page_views+1 where hid=?";
        baseUpdate(sql, hid);
        sql = "select h.hid,h.title,h.article,h.type,t.tname typeName,h.page_views pageViews, " +
                "timestampdiff(hour,h.create_time,now()) pastHours,h.publisher,u.nick_name author " +
                "from news_headline h left join news_type t on h.type=t.tid left join news_user u on h.publisher=u.uid " +
                "where h.hid=? and h.is_deleted=0";
        try {
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, hid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                HeadlineDetailVo vo = new HeadlineDetailVo();
                vo.setHid(rs.getInt("hid"));
                vo.setTitle(rs.getString("title"));
                vo.setArticle(rs.getString("article"));
                vo.setType(rs.getInt("type"));
                vo.setTypeName(rs.getString("typeName"));
                vo.setPageViews(rs.getInt("pageViews"));
                vo.setPastHours(rs.getLong("pastHours"));
                vo.setPublisher(rs.getInt("publisher"));
                vo.setAuthor(rs.getString("author"));
                rs.close();
                ps.close();
                JDBCUtil.releaseConnection();
                return vo;
            }
            rs.close();
            ps.close();
            JDBCUtil.releaseConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }


    @Override
    public NewsHeadline findByHid(Integer hid) {
        String sql = "select hid,title,article,type,publisher,page_views pageViews,create_time createTime,update_time updateTime,is_deleted isDeleted from news_headline where hid=?";
        List<NewsHeadline> list = baseQuery(NewsHeadline.class, sql, hid);
        return list.isEmpty()?null:list.get(0);
    }

    @Override
    public int softDelete(Integer hid) {
        String sql = "update news_headline set is_deleted=1 where hid=?";
        return baseUpdate(sql, hid);
    }

    @Override
    public int update(NewsHeadline headline) {
        String sql = "update news_headline set title=?,article=?,type=?,update_time=now() where hid=?";
        return baseUpdate(sql, headline.getTitle(), headline.getArticle(), headline.getType(), headline.getHid());
    }

    @Override
    public int insert(NewsHeadline headline) {
        String sql = "insert into news_headline(title,article,type,publisher,page_views,create_time,update_time,is_deleted) values(?,?,?,?,0,now(),now(),0)";
        return baseUpdate(sql, headline.getTitle(), headline.getArticle(), headline.getType(), headline.getPublisher());
    }
}
