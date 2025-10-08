package com.mty.travel.entity;


public class Stars{

    private Integer id;
    private String tid;
    private String uid;
    private java.util.Date createTime;

    private String uname;
    private String tgtitle;

    public String getUname() {
        return uname;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public String getTgtitle() {
        return tgtitle;
    }

    public void setTgtitle(String tgtitle) {
        this.tgtitle = tgtitle;
    }

    public void setId(Integer value) {
        this.id = value;
    }
    public Integer getId() {
       return this.id;
    }
    public void setTid(String value) {
        this.tid = value;
    }
    public String getTid() {
       return this.tid;
    }
    public void setUid(String value) {
        this.uid = value;
    }
    public String getUid() {
       return this.uid;
    }
    public void setCreateTime(java.util.Date value) {
        this.createTime = value;
    }
    public java.util.Date getCreateTime() {
       return this.createTime;
    }
}
