import Vue from 'vue'

import VueRouter from 'vue-router'
Vue.use(VueRouter);


import vueResource from 'vue-resource'
Vue.use(vueResource);

// 设置请求接口的根路径
Vue.http.options.root = 'http://192.168.1.100:8080/custom_interface';

// 设置全局时间格式过滤器
Vue.filter('dateFormat', function (data_str, format_str) {
    var date = new Date(data_str);
    var year = date.getFullYear();
    //ES6语法填充：var month = (date.getMonth()+1).toString().padStart(2, '0');
    var month =
        date.getMonth() + 1 < 10
            ? "0" + (date.getMonth() + 1)
            : date.getMonth() + 1;
    var day = date.getDate() < 10 ? "0" + date.getDate() : date.getDate();
    var hh = date.getHours() < 10 ? "0" + date.getHours() : date.getHours();
    var mm =
        date.getMinutes() < 10 ? "0" + date.getMinutes() : date.getMinutes();
    var ss =
        date.getSeconds() < 10 ? "0" + date.getSeconds() : date.getSeconds();

    //return `${year}-${month}-${day}`;

    if (format_str && format_str.toLowerCase() === "yyyy-mm-dd") {
        // 用模板字符串拼接
        return `${year}-${month}-${day}`;
    } else if (format_str && format_str.toLowerCase() === "hh:mm:ss") {
        return `${hh}:${mm}:${ss}`;
    } else {
        return `${year}-${month}-${day} ${hh}:${mm}:${ss}`;
    }
})

import { Header, Swipe, SwipeItem, Button ,TabContainer,TabContainerItem,Cell } from 'mint-ui';

Vue.component(Header.name, Header);
Vue.component(Swipe.name, Swipe);
Vue.component(SwipeItem.name, SwipeItem);
Vue.component(Button.name, Button);
Vue.component(TabContainer.name, TabContainer);
Vue.component(TabContainerItem.name, TabContainerItem);
Vue.component(Cell.name, Cell);

import app from './app.vue'

import './lib/mui/css/mui.min.css'

import './lib/mui/css/icons-extra.css'

import router from './router.js'


var vue = new Vue({
    el: "#app",
    render: c => c(app),
    router: router
})