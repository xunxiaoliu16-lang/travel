package com.mty.travel.entity;


public class HotelOrder{

    private Integer id;
    private String no;
    private String hid;
    private String startTime;
    private String endTime;
    private String num;
    private String uid;
    private String money;

    private Integer payStatus;
    private String remark;
    private java.util.Date createTime;

    private String uname;
    private String hname;

    public Integer getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(Integer payStatus) {
        this.payStatus = payStatus;
    }

    public String getUname() {
        return uname;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public String getHname() {
        return hname;
    }

    public void setHname(String hname) {
        this.hname = hname;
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
    public void setHid(String value) {
        this.hid = value;
    }
    public String getHid() {
       return this.hid;
    }
    public void setStartTime(String value) {
        this.startTime = value;
    }
    public String getStartTime() {
       return this.startTime;
    }
    public void setEndTime(String value) {
        this.endTime = value;
    }
    public String getEndTime() {
       return this.endTime;
    }
    public void setNum(String value) {
        this.num = value;
    }
    public String getNum() {
       return this.num;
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
