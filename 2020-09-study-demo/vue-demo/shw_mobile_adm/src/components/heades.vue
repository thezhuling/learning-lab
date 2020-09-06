<template>
	<div>
		<div class="heades">
			<div class="heades-zksq" @click="show = !show"><img src="../img/tb-01.png" alt="" /></div>
			<div class="heades-logo"><img src="../img/logo.png" alt="" /></div>
		</div>
		<div class="pop-box">
			<div class="aaa">
<van-popup class="van-pop-custom" v-model="show" position="left" :style="{ height: '100%', width: '46%' }" @click="show = false">
				<div class="user-div">
					用户123*****123
					<a class="out" href="javascript:;" @click="out">退出</a>
				</div>
				<div class="left-page-tab" :class="{ colorRed: $route.path == '/accountcenter' }" @click="toAccountCenter">账户中心</div>
				<div class="left-page-tab" :class="{ colorRed: $route.path == '/newtask' }" @click="toNewTask">新建任务</div>
				<div class="left-page-tab" :class="{ colorRed: $route.path == '/tasklist' }">任务列表</div>
				<div class="left-page-tab" :class="{ colorRed: $route.path == '/audittask' }">审核任务</div>
			</van-popup>
			</div>
			
		</div>
	</div>
</template>

<script>
export default {
	name: 'heades',
	data() {
		return {
			show: false
		};
	},
	methods: {
		out() {
			this.$router.push({
				path: '/login'
			});
		},
		toAccountCenter() {
			this.$router.push({
				path: '/accountcenter'
			});
		},
		toNewTask() {
			this.$router.push({
				path: '/newtask'
			});
		}
	},
	mounted() {},
	destroy() {}
};
</script>

<style lang="scss">
// .aaa>>>
.van-pop-custom {
	top: 50% !important ;
	padding: 0 15px;
	font-size: 14px;
	color: #000000;
	margin-top: 51px;
	.user-div {
		height: 60px;
		line-height: 60px;
		border-bottom: 1px solid #eeeeee;
		.out {
			color: #02a7f0;
			border-bottom: 1px solid #02a7f0;
			margin-left: 10px;
		}
	}
	.left-page-tab {
		margin-top: 20px;
		font-size: 16px;
	}
	.colorRed {
		color: red;
	}
}
.pop-box > .van-overlay {
	top: 51px !important;
	height: 100% !important;
}
.heades {
	display: flex;
	padding: 0 15px;
	height: 50px;
	align-items: center;
	border-bottom: 1px solid #eeeeee;
	.heades-logo {
		width: 92%;
		text-align: center;
	}
	.heades-logo img {
		height: 40px;
		width: 40px;
	}
	.heades-zksq {
		width: 8%;
	}
	.heades-zksq img {
		width: 30px;
		height: 30px;
	}
}
</style>
