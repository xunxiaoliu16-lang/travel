<template>
    <div>
            <el-container style="width: 85%;margin: 0 auto;">
                <div style="width: 100%;">
                    <div class="zixun">
                       <span @click="getTypeData('')" style="cursor: pointer;">旅行攻略</span>
                       <span @click="getTypeData('热门推荐')" style="font-size: 15px;margin-left: 30px; cursor: pointer;">热门推荐</span>
                        <span @click="getTypeData('最新发布')" style="font-size: 15px;margin-left: 20px; cursor: pointer;">最新发布</span>

                       <span style="float: right;">
                            <el-input placeholder="请输入标题"  v-model="keyword">
                            <i slot="suffix" style="cursor: pointer;" @click="getData" class="el-input__icon el-icon-search"></i>
                            </el-input>
                       </span>
                    </div>
                    
                    <!-- <hr style="width: 80%;margin-left: 10%;"/>   -->


                    <div v-if="this.projectList.length>0">
                    <div style="margin: 25px 0;" v-loading="loading">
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

                <div class="fenye">
                <el-pagination
                        background
                        @current-change="handleCurrentChange"
                        :current-page.sync="currentPage"
                        :page-size="8"
                        layout="prev, pager, next, jumper"
                        :total="total">
                </el-pagination>
                 </div>

            </div>
        </el-container>
    <br>
</div>
</template>
<script>
    export default {
        name: "index",
        data() {
            return {
                loading: false,
                keyword:'',
                type:'',
                projectList: [],
                content:'',
                currentPage: 1,
                total:1
            };
        },
        created() {
            this.type = this.$route.query.type;
            this.getData();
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
            handleCurrentChange(val) {
                this.currentPage = val;
                this.getData();
            },
            getTypeData(val){
                this.type = val;
                this.getData();
            },
            getData() {
                this.loading = true;
                var param = {
                    title: this.keyword,
                    type: this.type,
                    currentPage:this.currentPage,
                    pagesize:8
                };
                this.$axios.post('/api/touristGuild/selectAll',param).then(res => {
                    this.projectList = res.data.list;
                    this.total = res.data.total;
                     this.loading = false;
                });
            },
             toDetails(id) {
                this.$router.push({
                    path: '/user/guildDesc',
                    query: {
                        id: id
                    }
                });
            },
        }
    }
</script>

<style scoped>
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
        font-size: 22px;color:#333;font-weight: 200;line-height: 58px;margin: 10px 0;
    }
    .contentcc{
        margin: 30px 0px 25px 20px;
        cursor: pointer;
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