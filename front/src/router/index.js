import Vue from 'vue';
import Router from 'vue-router';

Vue.use(Router);

export default new Router({
    routes: [
        {
            path: '/',
            redirect: '/user/helloHome'
        },
        {
            path: '/admin/',
            component: () => import('../components/common/admin/Home.vue'),
            meta: {title: '管理员首页'},
            children: [
                {
                    path: '/admin/userList',
                    component: () => import('../components/page/admin/UserList.vue'),
                    meta: {title: '用户管理'}
                },
                {
                    path: '/admin/sceneList',
                    component: () => import('../components/page/admin/SceneList.vue'),
                    meta: {title: '景点推荐管理'}
                },
                {
                    path: '/admin/sceneOrderList',
                    component: () => import('../components/page/admin/SceneOrderList.vue'),
                    meta: {title: '景点预订信息'}
                },
                {
                    path: '/admin/touristRouteList',
                    component: () => import('../components/page/admin/TouristRouteList.vue'),
                    meta: {title: '旅游路线管理'}
                },
                {
                    path: '/admin/routeOrderList',
                    component: () => import('../components/page/admin/RouteOrderList.vue'),
                    meta: {title: '旅游路线预订信息'}
                },
                {
                    path: '/admin/hotelList',
                    component: () => import('../components/page/admin/HotelList.vue'),
                    meta: {title: '酒店管理'}
                },
                {
                    path: '/admin/hotelOrderList',
                    component: () => import('../components/page/admin/HotelOrderList.vue'),
                    meta: {title: '酒店预订信息'}
                },
                {
                    path: '/admin/touristGuildList',
                    component: () => import('../components/page/admin/TouristGuildList.vue'),
                    meta: {title: '旅游攻略管理'}
                },
                {
                    path: '/admin/messageList',
                    component: () => import('../components/page/admin/MessageList.vue'),
                    meta: {title: '留言管理'}
                },
                {
                    path: '/admin/adminList',
                    component: () => import('../components/page/admin/AdminList.vue'),
                    meta: {title: '管理员管理'}
                },
                {
                    path: '/admin/starsList',
                    component: () => import('../components/page/admin/StarsList.vue'),
                    meta: {title: '用户收藏'}
                },
                {
                    path: '/admin/login',
                    component: () => import('../components/page/admin/Login.vue'),
                    meta: {title: '登录'}
                },
                {
                    path: '/admin/MyInfo',
                    component: () => import('../components/page/admin/MyInfo.vue'),
                    meta: {title: '我的信息'}
                },
                {
                    path: '/admin/*',
                    redirect: '/404'
                }
            ]
        }, {
            path: '/user/',
            component: () => import('../components/common/user/Home.vue'),
            meta: {title: '首页'},
            children: [
                {
                    path: '/user/helloHome',
                    component: () => import('../components/page/user/index.vue'),
                    meta: {title: '首页'}
                },
                {
                    path: '/user/scence/:type',
                    component: () => import('../components/page/user/scence.vue'),
                    meta: {title: '旅游景点'}
                },
                {
                    path: '/user/sceneDesc',
                    component: () => import('../components/page/user/scenceDetail.vue'),
                    meta: {title: '旅游景点详情'}
                },
                {
                    path: '/user/guild/:type',
                    component: () => import('../components/page/user/guild.vue'),
                    meta: {title: '旅游攻略'}
                },
                {
                    path: '/user/recommend',
                    component: () => import('../components/page/user/recommend.vue'),
                    meta: {title: '推荐攻略'}
                },
                {
                    path: '/user/guildDesc',
                    component: () => import('../components/page/user/guildDetail.vue'),
                    meta: {title: '旅游攻略详情'}
                },
                {
                    path: '/user/route/:type',
                    component: () => import('../components/page/user/route.vue'),
                    meta: {title: '旅游路线'}
                },
                {
                    path: '/user/routeDesc',
                    component: () => import('../components/page/user/routeDetail.vue'),
                    meta: {title: '旅游路线详情'}
                },
                {
                    path: '/user/hotel/:type',
                    component: () => import('../components/page/user/hotel.vue'),
                    meta: {title: '酒店住宿'}
                },
                {
                    path: '/user/hotelDesc',
                    component: () => import('../components/page/user/hotelDetail.vue'),
                    meta: {title: '酒店详情'}
                },
                {
                    path: '/user/myinfo/:type',
                    component: () => import('../components/page/user/myinfo.vue'),
                    meta: {title: '个人详情'}
                },
                {
                    path: '/user/message',
                    component: () => import('../components/page/user/message.vue'),
                    meta: {title: '建议留言'}
                },
                {
                    path: '/user/404',
                    component: () => import('../components/page/user/404.vue'),
                    meta: {title: '404'}
                },
                {
                    path: '/user/403',
                    component: () => import('../components/page/user/403.vue'),
                    meta: {title: '403'}
                },
                {
                    path: '/user/*',
                    component: () => import('../components/page/user/403.vue'),
                    meta: {title: '404'}
                }
            ]
        },
        {
            path: '/adminlogin',
            component: () => import('../components/page/admin/Login.vue'),
            meta: {title: '登录'}
        },
        {
            path: '/userlogin',
            component: () => import('../components/page/user/login.vue'),
            meta: {title: '登陆'}
        },{
            path: '/userregister',
            component: () => import('../components/page/user/register.vue'),
            meta: {title: '注册'}
        },
        {
            path: '*',
            redirect: '/user/404'
        }
    ]
});
