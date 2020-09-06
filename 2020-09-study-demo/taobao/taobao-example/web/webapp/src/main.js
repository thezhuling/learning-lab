import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import axios from 'axios'
import VueAxios from 'vue-axios'
import ElementUI from 'element-ui'; //导入element-ui
import 'element-ui/lib/theme-chalk/index.css'
import locale from 'element-ui/lib/locale/lang/en'
import './css/rest.css'
import './css/commons.css'
import commons from './js/common.js'

Vue.prototype.commons = commons

// axios.defaults.baseURL = 'http://192.168.1.100:8080/SSM'
axios.defaults.withCredentials = true // 若跨域请求需要带 cookie 身份识别
Vue.use(VueAxios, axios)
Vue.use(ElementUI, {locale})
Vue.config.productionTip = false
console.log(router)

new Vue({
    router,
    store,
    render: h => h(App)
}).$mount('#app')
