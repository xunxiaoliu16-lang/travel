import Vue from 'vue';
import App from './App.vue';
import router from './router';
import ElementUI from 'element-ui';
import VueI18n from 'vue-i18n';
import {messages} from './components/common/admin/i18n';
import 'element-ui/lib/theme-chalk/index.css'; // 默认主题
// import './assets/css/theme-green/index.css'; // 浅绿色主题
import './assets/css/icon.css';
import './components/common/admin/directives';
import 'babel-polyfill';
import axios from 'axios';
import JsonExcel from 'vue-json-excel'
import 'default-passive-events'
import common from './utils/common.js';
Vue.component('downloadExcel', JsonExcel)
// 修改 el-dialog 默认点击遮照为不关闭
ElementUI.Dialog.props.closeOnClickModal.default = false
Vue.config.productionTip = false;
Vue.prototype.$axios = axios
Vue.prototype.common=common;
Vue.use(VueI18n);
Vue.use(ElementUI, {
    size: 'small'
});
const i18n = new VueI18n({
    locale: 'zh',
    messages
});

//守卫路由代码
//使用钩子函数对路由进行权限跳转
router.beforeEach((to, from, next) => {
    if((from.fullPath.indexOf('/user/helloHome')>= 0 || from.fullPath.indexOf('/user/articleDesc')>= 0) && to.fullPath.indexOf('/adminlogin')>= 0){
        const userInfo = common.getUserInfo('userInfo');
        if (userInfo!=null) {
            next('/admin/MyInfo');
        } else{
            next()
        }
    }
    if (from.fullPath.indexOf('/admin/') >= 0 || from.fullPath.indexOf('/adminlogin') >= 0) {
        document.title = `${to.meta.title} | 重庆旅游系统`;
        const userInfo = common.getUserInfo('adminInfo');
        if (userInfo==null && to.path !== '/adminlogin') {
            next('/adminlogin');
        } else if (to.meta.permission) {
            // 如果是管理员权限则可进入，这里只是简单的模拟管理员权限而已
            userInfo === 'admin' ? next() : next('/403');
        }
    }else {
        //适用前台
        document.title = `${to.meta.title} | 重庆旅游系统`;
    }
    // 简单的判断IE10及以下不进入富文本编辑器，该组件不兼容
    if (navigator.userAgent.indexOf('MSIE') > -1 && to.path === '/editor') {
        Vue.prototype.$alert('vue-quill-editor组件不兼容IE10及以下浏览器，请使用更高版本的浏览器查看', '浏览器不兼容通知', {
            confirmButtonText: '确定'
        });
    } else {
        next();
    }
});


new Vue({
    router,
    i18n,
    render: h => h(App)
}).$mount('#app');
