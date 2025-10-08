package com.mty.travel.entity;


public class TouristRoute{

    private Integer id;
    private String image;
    private String origin;
    private String pathway;
    private String destination;
    private String type;
    private String money;
    private String content;
    private java.util.Date createTime;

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
    public void setOrigin(String value) {
        this.origin = value;
    }
    public String getOrigin() {
       return this.origin;
    }
    public void setPathway(String value) {
        this.pathway = value;
    }
    public String getPathway() {
       return this.pathway;
    }
    public void setDestination(String value) {
        this.destination = value;
    }
    public String getDestination() {
       return this.destination;
    }
    public void setType(String value) {
        this.type = value;
    }
    public String getType() {
       return this.type;
    }
    public void setMoney(String value) {
        this.money = value;
    }
    public String getMoney() {
       return this.money;
    }
    public void setContent(String value) {
        this.content = value;
    }
    public String getContent() {
       return this.content;
    }
    public void setCreateTime(java.util.Date value) {
        this.createTime = value;
    }
    public java.util.Date getCreateTime() {
       return this.createTime;
    }
}
