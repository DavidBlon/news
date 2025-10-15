package com.djl.headline.pojo;

import java.io.Serializable;
import java.sql.Timestamp;

public class BrowseRecord implements Serializable {
    private Integer id;
    private Integer uid;
    private Integer hid;
    private Timestamp viewTime;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUid() { return uid; }
    public void setUid(Integer uid) { this.uid = uid; }
    public Integer getHid() { return hid; }
    public void setHid(Integer hid) { this.hid = hid; }
    public Timestamp getViewTime() { return viewTime; }
    public void setViewTime(Timestamp viewTime) { this.viewTime = viewTime; }
}



