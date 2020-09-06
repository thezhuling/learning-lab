import Vue from 'vue'
import Router from 'vue-router'
import login from "../src/views/login.vue" //登录页面
import accountcenter from "./views/accountcenter.vue" //账户中心
import newtask from "./views/newtask.vue" //新建任务
Vue.use(Router)

const router = new Router({
	//headesHide为false则不显示头部组件 为true则需要显示头部组件并且需要做路由验证
	routes: [
		{
				path: "/newtask",
				name: "newtask",
				component: newtask,
				meta: {
					headesHide: true
				}
			},
		{
			path: "/accountcenter",
			name: "accountcenter",
			component: accountcenter,
			meta: {
				headesHide: true
			}
		},
		{
			path: "/login",
			name: "login",
			component: login,
			meta: {
				headesHide: false
			}
		}, {
			path: "/",
			redirect: "/login"
		},
	]
})
//路由钩子 进去页面之前判断是否有token
// router.beforeEach((to, from, next) => {
// 	if (to.matched.some(record => record.meta.headesHide)) { // 注册了meta对象headesHide属性为true则需要验证
// 		if (!localStorage.getItem("token")) { // token存在条件   
// 			next({
// 				path: '/', // 验证失败要跳转的页面
// 				query: {
// 					redirect: to.fullPath
// 				}
// 			})
// 		} else {
// 			next()
// 		}
// 	} else {
// 		next() // 确保一定要调用 next()
// 	}
// })
export default router
