<template>
    <div class="header" id="top">
        <!-- 前往主页按钮 -->
        <router-link to="/user/helloHome" style="color: #F2F8FE">

            <div class="logo" style="position: absolute;">
                <div class="collapse-btn">
                    <i class="el-icon-s-home"></i>
                    <span style="font-size: 17px;margin: 5px;">重庆旅游网</span>
                </div>
            </div>

        </router-link>

        
            <div class="logo" style="position: absolute;margin-left:150px;">
                <el-dropdown>
                <div class="collapse-btn el-dropdown-link"> 
                     <router-link style="color: #fff;" :to="{path:'/user/guild/:type',query: {type:''}}">
                         旅游攻略<i class="el-icon-arrow-down el-icon--right"></i>
                     </router-link>
                </div>
                <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item>
                        <router-link style="color: #333;" :to="{path:'/user/guild/:type',query: {type:'热门推荐'}}">热门推荐</router-link>
                    </el-dropdown-item>
                    <el-dropdown-item>
                        <router-link style="color: #333;" :to="{path:'/user/guild/:type',query: {type:'最新发布'}}">最新发布</router-link>
                    </el-dropdown-item>
                    <el-dropdown-item>
                      <router-link style="color: #333;" :to="{path:'/user/recommend'}">推荐攻略</router-link>
                    </el-dropdown-item>
                </el-dropdown-menu>
                </el-dropdown>
            </div>


             <div class="logo" style="position: absolute;margin-left:250px;">
                <el-dropdown>
                <div class="collapse-btn el-dropdown-link"> 
                      <router-link style="color: #fff;" :to="{path:'/user/route/:type',query: {type:''}}">
                       旅游路线<i class="el-icon-arrow-down el-icon--right"></i>
                      </router-link>
                </div>
                <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item>
                        <router-link style="color: #333;" :to="{path:'/user/route/:type',query: {type:'自由行'}}">自由行</router-link>
                    </el-dropdown-item>
                    <el-dropdown-item>
                        <router-link style="color: #333;" :to="{path:'/user/route/:type',query: {type:'跟团游'}}">跟团游</router-link>
                    </el-dropdown-item>
                </el-dropdown-menu>
                </el-dropdown>
            </div>

            <div class="logo" style="position: absolute;margin-left:350px;">
                <el-dropdown>
                <div class="collapse-btn el-dropdown-link"> 
                    <router-link style="color: #fff;" :to="{path:'/user/hotel/:type',query: {type:''}}">
                     酒店住宿<i class="el-icon-arrow-down el-icon--right"></i>
                    </router-link>
                </div>
                <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item>
                        <router-link style="color: #333;" :to="{path:'/user/hotel/:type',query: {type:'主题酒店'}}">主题酒店</router-link>
                    </el-dropdown-item>
                    <el-dropdown-item>
                         <router-link style="color: #333;" :to="{path:'/user/hotel/:type',query: {type:'特价酒店'}}">特价酒店</router-link>
                    </el-dropdown-item>
                </el-dropdown-menu>
                </el-dropdown>
            </div>

            <div class="logo" style="position: absolute;margin-left:450px;">
                <el-dropdown>
                <div class="collapse-btn el-dropdown-link"> 
                     <router-link style="color: #fff;" :to="{path:'/user/scence/:type',query: {type:''}}">
                     景点推荐<i class="el-icon-arrow-down el-icon--right"></i>
                     </router-link>
                </div>
                <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item>
                        <router-link style="color: #333;" :to="{path:'/user/scence/:type',query: {type:'热门景点'}}">热门景点</router-link>
                    </el-dropdown-item>
                    <el-dropdown-item>
                         <router-link style="color: #333;" :to="{path:'/user/scence/:type',query: {type:'当季推荐'}}">当季推荐</router-link>
                    </el-dropdown-item>
                    <el-dropdown-item>
                         <router-link style="color: #333;" :to="{path:'/user/scence/:type',query: {type:'主题精选'}}">主题精选</router-link>
                    </el-dropdown-item>
                </el-dropdown-menu>
                </el-dropdown>
            </div>
            <div class="logo" style="position: absolute;margin-left:550px;">
                <el-dropdown>
                <div class="collapse-btn el-dropdown-link"> 
                  反馈<i class="el-icon-arrow-down el-icon--right"></i>
                </div>
                <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item>
                         <router-link style="color: #333;" to="/user/message">建议留言</router-link>
                    </el-dropdown-item>
                </el-dropdown-menu>
                </el-dropdown>
            </div>
             <div class="logo" style="position: absolute;margin-left:625px;" v-show="userInfo">
                <el-dropdown>
                <div class="collapse-btn el-dropdown-link"> 
                  个人中心<i class="el-icon-arrow-down el-icon--right"></i>
                </div>
                <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item>
                         <router-link style="color: #333;"  :to="{path:'/user/myinfo/:type',query: {type:'first'}}">编辑信息</router-link>
                    </el-dropdown-item>
                    <el-dropdown-item>
                        <router-link style="color: #333;"  :to="{path:'/user/myinfo/:type',query: {type:'second'}}">收藏管理</router-link>
                    </el-dropdown-item>
                </el-dropdown-menu>
                </el-dropdown>
            </div>

            

        <div class="header-right" style="float: right;">
            <div class="header-user-con">
                <div class="topbar">
                    <div class="nav">
                         
                        <ul>
                            <li>
                                <a href="/#/userlogin">
                                    <el-button type="text"> {{this.userInfo==null?'登陆':''}}</el-button>
                                </a>
                                <span class="sep">{{this.userInfo==null?'':''+this.userInfo.realname}}</span>
                                <a href="/#/userregister">
                                    <el-button type="text">{{this.userInfo==null?'注册':'|'}}</el-button>
                                </a>
                                <el-button type="text" @click="loginout()">{{this.userInfo==null?'':'退出登录'}}
                                </el-button>
                                <span class="sep">|</span>
                                <a href="#/adminlogin">
                                    <el-button type="text">后台管理</el-button>
                                </a>

                            </li>
                        </ul>


                    </div>
                </div>

            </div>
        </div>
    </div>
</template>
<script>
    export default {
        data() {
            return {
                collapse: false,
                fullscreen: false,
                name: '',
                message: 2,
                drawer: false,
                userInfo:{},
                type:''
            };
        },
        created() {
            this.userInfo = this.common.getUserInfo('userInfo');
        },
        methods: {
            loginout() {
                this.$axios.post('/api/logout',{}).then(res => {
                  console.log(res)
                  localStorage.clear();
                  this.$router.push('/userlogin');
                });
            },
            // 侧边栏折叠
            collapseChage() {
                this.collapse = !this.collapse;
                bus.$emit('collapse', this.collapse);
            },
            // 全屏事件
            handleFullScreen() {
                let element = document.documentElement;
                if (this.fullscreen) {
                    if (document.exitFullscreen) {
                        document.exitFullscreen();
                    } else if (document.webkitCancelFullScreen) {
                        document.webkitCancelFullScreen();
                    } else if (document.mozCancelFullScreen) {
                        document.mozCancelFullScreen();
                    } else if (document.msExitFullscreen) {
                        document.msExitFullscreen();
                    }
                } else {
                    if (element.requestFullscreen) {
                        element.requestFullscreen();
                    } else if (element.webkitRequestFullScreen) {
                        element.webkitRequestFullScreen();
                    } else if (element.mozRequestFullScreen) {
                        element.mozRequestFullScreen();
                    } else if (element.msRequestFullscreen) {
                        // IE11
                        element.msRequestFullscreen();
                    }
                }
                this.fullscreen = !this.fullscreen;
            }
        },
        mounted() {
            if (document.body.clientWidth < 1500) {
                this.collapseChage();
            }
        }
    };
</script>
<style scoped>
    .header {
        position: relative;
        box-sizing: border-box;
        width: 100%;
        height: 55px;
        font-size: 22px;
        background-color: #3a4825;
    }

    .collapse-btn {
        float: left;
        padding: 0 21px;
        cursor: pointer;
        line-height: 53px;
    }

    .header .logo {
        float: left;
        width: 250px;
        line-height: 55px;
    }

    .header-right {
        float: right;
        padding-right: 50px;
    }

    .header-user-con {
        display: flex;
        height: 55px;
        align-items: center;
    }
    .btn-bell,
    .btn-fullscreen {
        position: relative;
        width: 30px;
        height: 30px;
        text-align: center;
        border-radius: 15px;
        cursor: pointer;
    }

    .btn-bell-badge {
        position: absolute;
        right: 0;
        top: -2px;
        width: 8px;
        height: 8px;
        border-radius: 4px;
        background: #f56c6c;
        color: #fff;
    }
    .topbar .nav li .el-button[data-v-6814dedd]{
        color: #ffffff;
    }
    .btn-bell .el-icon-bell {
        color: #fff;
    }

    .user-name {
        margin-left: 10px;
    }

    .user-avator {
        margin-left: 20px;
    }

    .user-avator img {
        display: block;
        width: 30px;
        height: 30px;
        border-radius: 50%;
    }
    .el-dropdown{
        font-size: 14px;
    }
    .el-dropdown-link {
        color: #fff;
        cursor: pointer;
    }
    .collapse-btn:hover{
        background: #3a4825;
    }
    /* 顶部导航栏CSS */
    .topbar {
        height: 55px;
        background-color: #3a4825;
    }

    .topbar .nav {
        width: 1225px;
        margin: 0 auto;
    }

    .topbar .nav ul {
        float: right;
        list-style-type: none;
    }

    .topbar .nav li {
        float: left;
        height: 55px;
        color: #b0b0b0;
        font-size: 19px;
        text-align: center;
        line-height: 55px;
        margin-left: 20px;
    }

    .topbar .nav .sep {
        color: #b0b0b0;
        font-size: 16px;
        margin: 0 5px;
    }

    .topbar .nav li .el-button {
        color: #b0b0b0;
        font-size: 16px;
    }

    .topbar .nav .el-button:hover {
        color: #fff;
    }

    .topbar .nav li a {
        color: #b0b0b0;
    }

    .topbar .nav a:hover {
        color: #fff;
    }

    .topbar .nav .shopCart {
        width: 120px;
        background: #424242;
    }

    .topbar .nav .shopCart:hover {
        background: #fff;
    }

    .topbar .nav .shopCart:hover a {
        color: #ff6700;
    }

    .topbar .nav .shopCart-full {
        width: 120px;
        background: #ff6700;
    }

    .topbar .nav .shopCart-full a {
        color: white;
    }
    .router-link-exact-active.route-link-active{
        color: #424242;
    }
    .a {
        color: rgb(82, 79, 79);
    }

</style>
