import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '../components/user/login/Login.vue'
import SystemUser from '../components/user/system/SystemUser.vue'
import TaoBaoUser from '../components/user/taobao/TaoBaoUser.vue'
import TaoDaXiangUser from '../components/user/taodaxiang/TaoDaXiangUser.vue'
import KeyWords from '../components/keywords/KeyWords.vue'
import Home from '../views/Home.vue'

Vue.use(VueRouter)

const routes = [
    {
        path: "/",
        redirect: "/login"
    },
    {
        path: '/login',
        component: Login,
    },
    {
        path: '/home',
        name: "Home",
        component: Home,
        meta: {
            title: "Home"
            // requiresAuth: true
        }
    },
    {path: '/user/systemUser', component: SystemUser},
    {path: '/user/taobaoUser', component: TaoBaoUser},
    {path: '/user/taodaxiangUser', component: TaoDaXiangUser},
    {path: '/keywords', component: KeyWords},
]

const router = new VueRouter({
    routes
})
//路由钩子 进去页面之前判断是否有token
router.beforeEach((to, from, next) => {
    if (to.matched.some(record => record.meta.requiresAuth)) {// 哪些需要验证
        if (!localStorage.getItem("TOKEN")) {// token存在条件
            next({
                path: '/', // 验证失败要跳转的页面
                query: {
                    redirect: to.fullPath
                }
            })
        } else {
            next()
        }
    } else {
        next()// 确保一定要调用 next()
    }
})

export default router
