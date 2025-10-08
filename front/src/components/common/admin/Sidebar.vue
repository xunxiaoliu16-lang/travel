<template>
    <div class="sidebar">
        <el-menu
            class="sidebar-el-menu"
            :default-active="onRoutes"
            :collapse="collapse"
            background-color="#324157"
            text-color="#bfcbd9"
            active-text-color="#20a0ff"
            unique-opened
            router
        >
            <template v-for="item in items">
                <template v-if="item.role==type">
                    <template v-if="item.subs">
                        <el-submenu :index="item.index" :key="item.index">
                            <template slot="title">
                                <i :class="item.icon"></i>
                                <span slot="title">{{ item.title }}</span>
                            </template>
                            <template v-for="subItem in item.subs">
                                <el-submenu
                                        v-if="subItem.subs"
                                        :index="subItem.index"
                                        :key="subItem.index"
                                >
                                    <template slot="title">{{ subItem.title }}</template>
                                    <el-menu-item
                                            v-for="(threeItem,i) in subItem.subs"
                                            :key="i"
                                            :index="threeItem.index"
                                    >{{ threeItem.title }}</el-menu-item>
                                </el-submenu>
                                <el-menu-item
                                        v-else
                                        :index="subItem.index"
                                        :key="subItem.index"
                                >{{ subItem.title }}</el-menu-item>
                            </template>
                        </el-submenu>
                    </template>
                    <template v-else>
                        <el-menu-item :index="item.index" :key="item.index">
                            <i :class="item.icon"></i>
                            <span slot="title">{{ item.title }}</span>
                        </el-menu-item>
                    </template>
                </template>
            </template>
        </el-menu>
    </div>
</template>

<script>
import bus from './bus';
import common from "../../../utils/common";
export default {
    data() {
        return {
            collapse: false,
            type:'',
            items: [
                {
                    icon: 'el-icon-user',
                    index: 'UserList',
                    title: '用户管理',
                    role:'01'
                },
                {
                    icon: 'el-icon-s-finance',
                    index: 'SceneList',
                    title: '景点推荐管理',
                    role:'01'
                },
                {
                    icon: 'el-icon-shopping-cart-full',
                    index: 'SceneOrderList',
                    title: '景点预订信息',
                    role:'01'
                },
                {
                    icon: 'el-icon-s-order',
                    index: 'TouristRouteList',
                    title: '旅游路线管理',
                    role:'01'
                },
                {
                    icon: 'el-icon-shopping-cart-full',
                    index: 'RouteOrderList',
                    title: '旅游路线预订信息',
                    role:'01'
                },
                {
                    icon: 'el-icon-notebook-2',
                    index: 'HotelList',
                    title: '酒店管理',
                    role:'01'
                },
                {
                    icon: 'el-icon-shopping-cart-full',
                    index: 'HotelOrderList',
                    title: '酒店预订信息',
                    role:'01'
                },
                {
                    icon: 'el-icon-position',
                    index: 'TouristGuildList',
                    title: '旅游攻略管理',
                    role:'01'
                },
                 {
                    icon: 'el-icon-magic-stick',
                    index: 'StarsList',
                    title: '我的收藏管理',
                    role:'01'
                },
                {
                    icon: 'el-icon-chat-line-square',
                    index: 'MessageList',
                    title: '留言管理',
                    role:'01'
                },
                {
                    icon: 'el-icon-s-custom',
                    index: 'AdminList',
                    title: '管理员管理',
                    role:'01'
                },
                // {
                //     icon: 'el-icon-s-order',
                //     index: 'MyInfo',
                //     title: '我的信息',
                //     role:'02'
                // }

            ]
        };
    },
    computed: {
        onRoutes() {
            return this.$route.path.replace('/', '');
        }
    },
    created() {
        // 通过 Event Bus 进行组件间通信，来折叠侧边栏
        bus.$on('collapse', msg => {
            this.collapse = msg;
            bus.$emit('collapse-content', msg);
        });
        this.getInfo();
    },
    methods: {
        getInfo(){
            this.type = this.common.get("type");
        }
    }
};
</script>

<style scoped>
.sidebar {
    display: block;
    position: absolute;
    left: 0;
    top: 70px;
    bottom: 0;
    overflow-y: scroll;
}
.sidebar::-webkit-scrollbar {
    width: 0;
}
.sidebar-el-menu:not(.el-menu--collapse) {
    width: 250px;
}
.sidebar > ul {
    height: 100%;
}
</style>
