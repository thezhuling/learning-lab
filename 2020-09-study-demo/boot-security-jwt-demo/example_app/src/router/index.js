import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '../components/user/login/Login.vue'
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
    name: 'Home',
    component: Home,
    meta: {
      title: "Home"
      // requiresAuth: true
  }
  }
]

const router = new VueRouter({
  routes
})

export default router
