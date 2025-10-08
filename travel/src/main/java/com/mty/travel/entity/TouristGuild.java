package com.mty.travel.entity;


public class TouristGuild{

    private Integer id;
    private String image;
    private String title;
    private String content;
    private String startTime;
    private String days;
    private String money;
    private String type;
    private java.util.Date createTime;

    private Integer num;


    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public void setId(Integer value) {
        this.id = value;
    }
    public Integer getId() {
       return this.id;
    }
    public void setImage(String value) {
        this.image = value;
    }
    public String getImage() {
       return this.image;
    }
    public void setTitle(String value) {
        this.title = value;
    }
    public String getTitle() {
       return this.title;
    }
    public void setContent(String value) {
        this.content = value;
    }
    public String getContent() {
       return this.content;
    }
    public void setStartTime(String value) {
        this.startTime = value;
    }
    public String getStartTime() {
       return this.startTime;
    }
    public void setDays(String value) {
        this.days = value;
    }
    public String getDays() {
       return this.days;
    }
    public void setMoney(String value) {
        this.money = value;
    }
    public String getMoney() {
       return this.money;
    }
    public void setType(String value) {
        this.type = value;
    }
    public String getType() {
       return this.type;
    }
    public void setCreateTime(java.util.Date value) {
        this.createTime = value;
    }
    public java.util.Date getCreateTime() {
       return this.createTime;
    }
}
