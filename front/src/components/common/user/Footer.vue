<template>
    <div style="width: 100%;">
        <center>
            <div style="position: absolute;right: 7%;bottom: 10%;">
                <el-tooltip class="item" effect="dark" content="返回顶层" placement="left-start">
                    <a href="#top"><el-button size="medium" icon="el-icon-arrow-up" circle></el-button></a>
                </el-tooltip>
            </div>
        </center>


        <el-footer class="ceshi" style="height: 200px;">
             <div class="left_info">
            </div>
            <div class="left_info1">
                <div class="mod_help">
                    <p class="coty">重庆旅游网 &copy; 2024</p>
                </div>
                 <div  style="font-size: 12px;color: aliceblue;margin-top: 20px;">
                   精选重庆特色景点，路线、攻略等一站式旅游资讯服务平台，重庆旅行者共同打造的"旅行神器"
                </div>
            </div>
            <div class="left_info2">
                <div class="mod_help">
                     <router-link style="color: #fff;" :to="{path:'/user/guild/:type',query: {type:''}}">
                         旅游攻略
                     </router-link>
                </div>
                 <div class="mod_help">
                       <router-link style="color: #fff;" :to="{path:'/user/route/:type',query: {type:''}}">
                       旅游路线
                      </router-link>
                </div>
                 <div class="mod_help">
                    <router-link style="color: #fff;" :to="{path:'/user/hotel/:type',query: {type:''}}">
                     酒店住宿
                    </router-link>
                </div>
            </div>
             <div class="left_info3">
                <div class="mod_help">
                     <router-link style="color: #fff;" :to="{path:'/user/scence/:type',query: {type:''}}">
                     景点推荐
                     </router-link>
                </div>
                 <div class="mod_help">
                      <router-link style="color: #fff;" to="/user/message">
                     建议留言
                     </router-link>
                </div>
                 <div class="mod_help">
                      <router-link style="color: #fff;" to="/adminlogin" >
                     后台登录
                     </router-link>
                </div>
            </div>
              <div class="left_info4">
                <div class="mod_help">
                   <img src="@/assets/img/sdjt.jpg" style="width: 90px;" />
                </div>
            </div>
             <div class="left_info">
            </div>
        </el-footer>
    </div>
</template>
<script>
    export default {
        data() {
            return {
            }
        },
        methods: {
            //前往页面头部
            goTop() {
                location.reload();
            },
        }
    }
</script>
<style scoped>
    /* 底栏容器CSS */
    .ceshi{
        background-color: #3a3838;
        height: 160px;
        display: flex;
        flex-direction: row;
        align-content: center;
    }
    .coty{
        text-align: center;
        color: aliceblue;
    }
    .mod_help{
        color: #f6f6f6;
        line-height: 30px;
        text-align: center;
    }
     .left_info{
        padding: 40px 0;
        flex-direction: column;
        display: flex;
        justify-content: space-between;
        flex: 0 0 15%;
    }
    .left_info1{
        padding: 40px 0;
        flex-direction: column;
        display: flex;
        flex: 0 0 15%;
    }
    .left_info2{
        padding: 40px 0;
        flex-direction: column;
        display: flex;
        justify-content: space-between;
        flex: 0 0 15%;
         font-size: 14px;
    }
    .left_info3{
        padding: 40px 0;
        flex-direction: column;
        display: flex;
        justify-content: space-between;
        flex: 0 0 15%;
        font-size: 14px;
    }
    .left_info4{
        padding: 40px 0;
        flex-direction: column;
        display: flex;
        justify-content: space-between;
        flex: 0 0 15%;
    }
    /* 底栏容器CSS END */
</style>
