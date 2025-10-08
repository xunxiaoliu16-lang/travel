package com.mty.travel.entity;


public class SceneOrder{

    private Integer id;
    private String no;
    private String sid;
    private String uid;
    private String money;
    private String remark;
    private java.util.Date createTime;

    private String uname;
    private String sname;

    private Integer payStatus;

    public String getUname() {
        return uname;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public Integer getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(Integer payStatus) {
        this.payStatus = payStatus;
    }

    public void setId(Integer value) {
        this.id = value;
    }
    public Integer getId() {
       return this.id;
    }
    public void setNo(String value) {
        this.no = value;
    }
    public String getNo() {
       return this.no;
    }
    public void setSid(String value) {
        this.sid = value;
    }
    public String getSid() {
       return this.sid;
    }
    public void setUid(String value) {
        this.uid = value;
    }
    public String getUid() {
       return this.uid;
    }
    public void setMoney(String value) {
        this.money = value;
    }
    public String getMoney() {
       return this.money;
    }
    public void setRemark(String value) {
        this.remark = value;
    }
    public String getRemark() {
       return this.remark;
    }
    public void setCreateTime(java.util.Date value) {
        this.createTime = value;
    }
    public java.util.Date getCreateTime() {
       return this.createTime;
    }
}
