<template>
    <div>
        <div style="float: left;width: 100%;">
            <el-carousel indicator-position="outside" class="carousel" :autoplay="false">
                <el-carousel-item v-for="item in imgList" :key="item.url">
                    <img :src="item.url" style="width: 100%;height: 100%;" />
                </el-carousel-item>
            </el-carousel>
        </div>
        <hr style="width: 80%;margin-left: 10%;"/>
        <div>
            <el-container>
                <div style="float: left;width: 10%;">
                    <!--左边栏空白占位  -->
                </div>
                <div style="float: left;width: 80%;">


                <div v-if="this.projectList.length>0">
                <div class="zixun">
                    热门景点
                </div>
                <div style="margin: 25px 0;">
                <el-row :gutter="30">
                    <el-col :span="6" v-for="(idle,index) in this.projectList" :key="index">
                        <div class="idle-card" @click="toDetails(idle.id)">
                            <el-image
                                    style="width: 100%; height: 160px"
                                    :src="idle.image" >
                                <div slot="error" class="image-slot">
                                    <i class="el-icon-picture-outline">无图</i>
                                </div>
                            </el-image>
                            <div class="idle-title">
                                {{idle.name}}
                            </div>
                            <el-row style="margin: 5px 10px;">
                                <el-col :span="12">
                                    <div class="idle-prive">{{idle.type}}</div>
                                </el-col>
                            </el-row>
                            <div class="idle-time">{{idle.address}}</div>
                            <div class="user-info">
                                <div class="user-nickname">开放时间:{{idle.startTime}}</div>
                            </div>
                        </div>
                    </el-col>
                    </el-row>
                </div>
                </div>

            
                <div v-if="this.guildList.length>0">
                <div class="zixun">
                    人气攻略
                </div>
                <div style="margin: 25px 0;">
                <el-row :gutter="30">
                    <el-col :span="6" v-for="(idle,index) in this.guildList" :key="index">
                        <div class="idle-card" @click="toDetails1(idle.id)">
                            <el-image
                                    style="width: 100%; height: 160px"
                                    :src="idle.image" >
                                <div slot="error" class="image-slot">
                                    <i class="el-icon-picture-outline">无图</i>
                                </div>
                            </el-image>
                            <div class="idle-title">
                                {{idle.title}}
                            </div>
                            <el-row style="margin: 5px 10px;">
                                <el-col :span="12">
                                    <div class="idle-prive">人均价格:￥{{idle.money}}</div>
                                </el-col>
                                <el-col :span="12">
                                    <div class="idle-place">{{idle.type}}</div>
                                </el-col>
                            </el-row>
                            <div class="idle-time">出发时间:{{idle.startTime}}</div>
                        </div>
                    </el-col>
                    </el-row>
                </div>
                </div>

                </div>
                <div style="float: left;width: 10%;">
                    <!--右边栏空白占位  -->
                </div>
            </el-container>
            <br>
        </div>

    </div>
</template>
<script>
    export default {
        name: "index",
        data() {
            return {
                ishow:false,
                projectList: [],
                guildList: [],
                RouteList: [],
                imgList:[
                    { url: require("@/assets/img/img2.jpg")},
                    { url: require("@/assets/img/img3.jpg")},
                    { url: require("@/assets/img/img4.jpg")}
                ],
                content:''
            };
        },
        created() {
            this.getScenceData();
            this.getGuildData();
        },
        filters: {
            ellipsis(value) {
                if (!value) return "";
                if (value.length > 80) {
                    return value.slice(0, 80) + "...";
                }
                return value;
            }
        },
        methods: {
             toDetails(id) {
                this.$router.push({
                    path: '/user/sceneDesc',
                    query: {
                        id: id
                    }
                });
            },
             toDetails1(id) {
                this.$router.push({
                    path: '/user/guildDesc',
                    query: {
                        id: id
                    }
                });
            },
             getScenceData() {
                var param = {
                    currentPage:1,
                    pagesize:4
                };
                this.$axios.post('/api/scene/selectAll',param).then(res => {
                    this.projectList = res.data.list;
                });
            },
            getGuildData() {
                var param = {
                    currentPage:1,
                    pagesize:4
                };
                this.$axios.post('/api/touristGuild/selectAll',param).then(res => {
                    this.guildList = res.data.list;
                });
            },
        }
    }
</script>

<style scoped>
    .carousel{
        width: 80%;
        margin: 0 auto;
        padding: 20px;
    }
    .el-carousel__item h3 {
        color: #475669;
        font-size: 18px;
        opacity: 0.75;
        line-height: 300px;
        margin: 0;
    }
    .el-carousel__item:nth-child(2n) {
        background-color: #99a9bf;
    }
    .el-carousel__item:nth-child(2n+1) {
        background-color: #d3dce6;
    }
    .publish_time{
        width: 100%;
        margin-left: 20px;
        height: 50%;
        color: #a2a9a6;
        font-size: smaller;
    }
    .img{
        margin: 30px 0px 25px 0px;width: 100%;
    }
    .zixun{
        font-size: 22px;color:#333;font-weight: 200;margin: 20px 0;
    }
    .contentcc{
        margin: 30px 0px 25px 20px;
        cursor: pointer;
    }

    /* 顶栏容器CSS */
    .el-header .el-menu {
        max-width: 1225px;
        margin: 0 auto;
    }

    .el-header .logo {
        height: 60px;
        width: 189px;
        float: left;
        margin-right: 100px;
    }

    .el-header .so {
        margin-top: 10px;
        width: 300px;
        float: right;
    }






 .idle-card {
        height: 300px;
        border: #eeeeee solid 1px;
        margin-bottom: 15px;
        cursor: pointer;
    }

    .fenye {
        display: flex;
        justify-content: center;
        height: 60px;
        align-items: center;
    }

    .idle-title {
        font-size: 18px;
        font-weight: 600;
        overflow: hidden;
        white-space: nowrap;
        text-overflow: ellipsis;
        margin: 10px;
    }

    .idle-prive {
        font-size: 16px;
        color: red;
    }

    .idle-place {
        font-size: 13px;
        color: #666666;
        float: right;
        padding-right: 20px;

    }

    .idle-time {
        color: #666666;
        font-size: 12px;
        margin: 10px 10px;
    }

    .user-nickname {
        color: #999999;
        font-size: 12px;
        display: flex;
        align-items: center;
        height: 30px;
        padding-left: 10px;
    }

    .user-info {
        height: 30px;
        display: flex;
    }
    /* 顶栏容器CSS END */
</style>