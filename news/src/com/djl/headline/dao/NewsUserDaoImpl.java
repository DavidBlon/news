package com.djl.headline.dao;

import com.djl.headline.pojo.NewsUser;
import java.sql.*;
import com.djl.headline.utils.JDBCUtil;

public class NewsUserDaoImpl extends BaseDao implements NewsUserDao {
    @Override
    public NewsUser findByUsername(String username) {
        String sql = "select uid,username,user_pwd password,nick_name nickName from news_user where username=?";
        try {
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                NewsUser u = new NewsUser();
                u.setUid(rs.getInt("uid"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setNickName(rs.getString("nickName"));
                rs.close();
                ps.close();
                JDBCUtil.releaseConnection();
                return u;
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
    public int insertUser(NewsUser user) {
        String sql = "insert into news_user(username,user_pwd,nick_name) values(?,?,?)";
        return baseUpdate(sql, user.getUsername(), user.getPassword(), user.getNickName());
    }

    @Override
    public NewsUser findByUid(Integer uid) {
        String sql = "select uid,username,user_pwd password,nick_name nickName from news_user where uid=?";
        try {
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, uid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                NewsUser u = new NewsUser();
                u.setUid(rs.getInt("uid"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setNickName(rs.getString("nickName"));
                rs.close();
                ps.close();
                JDBCUtil.releaseConnection();
                return u;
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
    public int updateNickName(Integer uid, String nickName) {
        String sql = "update news_user set nick_name=? where uid=?";
        return baseUpdate(sql, nickName, uid);
    }

    @Override
    public int updatePassword(Integer uid, String md5Pwd) {
        String sql = "update news_user set user_pwd=? where uid=?";
        return baseUpdate(sql, md5Pwd, uid);
    }
}
