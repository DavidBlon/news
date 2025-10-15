package com.djl.headline.dao;

import com.djl.headline.pojo.vo.BrowseItemVo;
import com.djl.headline.utils.JDBCUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BrowseDaoImpl extends BaseDao implements BrowseDao {
    @Override
    public int insert(Integer uid, Integer hid) {
        String sql = "insert into news_browse(uid,hid) values(?,?)";
        return baseUpdate(sql, uid, hid);
    }

    @Override
    public List<BrowseItemVo> pageByUid(Integer uid, Integer pageNum, Integer pageSize) {
        String sql = "select b.hid,h.title,h.type,date_format(b.view_time,'%Y-%m-%d %H:%i:%s') viewTime " +
                "from news_browse b left join news_headline h on b.hid=h.hid " +
                "where b.uid=? and b.is_deleted=0 and h.is_deleted=0 order by b.view_time desc limit ?,?";
        int offset = (pageNum-1)*pageSize;
        List<BrowseItemVo> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JDBCUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, uid);
            ps.setInt(2, offset);
            ps.setInt(3, pageSize);
            rs = ps.executeQuery();
            while (rs.next()){
                BrowseItemVo vo = new BrowseItemVo();
                vo.setHid(rs.getInt("hid"));
                vo.setTitle(rs.getString("title"));
                vo.setType(rs.getInt("type"));
                vo.setViewTime(rs.getString("viewTime"));
                list.add(vo);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException ignored) {}
            }
            if (ps != null) {
                try { ps.close(); } catch (SQLException ignored) {}
            }
            JDBCUtil.releaseConnection();
        }
        return list;
    }

    @Override
    public int countByUid(Integer uid) {
        String sql = "select count(*) from news_browse b left join news_headline h on b.hid=h.hid where b.uid=? and b.is_deleted=0 and h.is_deleted=0";
        Long cnt = baseQueryObject(Long.class, sql, uid);
        return cnt==null?0:cnt.intValue();
    }

    @Override
    public int clearByUid(Integer uid) {
        String sql = "update news_browse set is_deleted=1 where uid=? and is_deleted=0";
        return baseUpdate(sql, uid);
    }

    @Override
    public int deleteByHid(Integer uid, Integer hid) {
        String sql = "update news_browse set is_deleted=1 where uid=? and hid=? and is_deleted=0";
        return baseUpdate(sql, uid, hid);
    }
}



