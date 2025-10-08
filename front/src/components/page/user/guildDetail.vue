<template>
    <div>
        <el-container style="width: 85%;margin: 0 auto;">
            <div class="details-info">
                    <div class="details-info-title">{{obj.title}}</div>
                    <div class="details-info-info">类型:{{obj.type}}&nbsp;&nbsp;&nbsp;出发时间:{{obj.startTime}}&nbsp;&nbsp;&nbsp;人均费用:{{obj.money}}元
                        <span style="font-size: 15px;color:#666666;margin-left: 40px;">
                            收藏：<span style="cursor: pointer;" v-if="activeIndex==='0'" @click="stars"><i class="el-icon-star-off"></i></span>
                            <span style="cursor: pointer;" v-if="activeIndex==='1'"><i class="el-icon-star-on"></i></span>
                        </span>

                    </div>
                    <div class="details-info-main" v-html="obj.content">
                        {{obj.content}}
                    </div>
                    <div class="details-info-info">发布时间:{{obj.createTime}}</div>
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
                obj:{},
                id:'',
                activeIndex: '0',
                user:{}
            };
        },
        created() {
            this.id = this.$route.query.id;
            this.getData();
            this.getStar();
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
             stars(){
                if(this.user!=null){
                    var param = {
                        tid: this.id,
                        uid: this.user.id
                    };
                    this.$axios.post('/api/stars/add', param).then(res => {
                        if(res.data == '200'){
                            this.$message.success("收藏成功");
                            this.activeIndex = '1';
                        }else{
                            this.$message.warning("添加失败");
                        }
                    })
                }else{
                    this.$message.warning("请先登录");
                }
            },
             getStar(){
                this.user = this.common.getUserInfo('userInfo');
                if(this.user){
                    this.$axios.get('/api/stars/isStar?tid='+ this.id+"&uid="+this.user.id).then(res => {
                        if(res.data.length>0){
                            this.activeIndex = '1';
                        }

                    });
                }
            },
            getData() {
                this.$axios.get('/api/touristGuild/selectOne?id='+this.id).then(res => {
                    this.obj = res.data;
                });
            }
        }
    }
</script>

<style scoped>
     .details-info {
         width: 100%;
        padding: 20px 50px;
    }

    .details-info-title {
       font-size: 35px;
        font-weight: 600;
        margin: 25px 0;
    }
    .details-info-info {
      font-size: 16px;
    margin: 20px 0 50px 0;
    color: darkgrey;
    }
    .details-info-main {
        font-size: 17px;
        color: #121212;
        line-height: 160%;
    }

    .details-picture {
        margin: 20px 0;
        display: flex;
        flex-direction: column;
        align-items: center;
    }
    /* 顶栏容器CSS END */
</style>