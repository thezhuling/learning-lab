<template>
	<div>
		<div class="login">
			<div class="flex-box">
				<div class="logo-div"><img src="../img/logo.png" /></div>
				<div class="login-text">赚钱高手任务投放平台</div>
				<div class="user" style="margin-top: 80px;">
					<div class="user-img"><img src="../img/1icon.png" /></div>
					<input type="text" v-model="userId" placeholder="请输入账号" />
				</div>
				<div class="user" style="margin-top: 20px;">
					<div class="user-img"><img src="../img/2icon.png" /></div>
					<input type="password" v-model="password" placeholder="请输入密码" />
				</div>
				<div class="btn-div"><button @click="login">登录</button></div>
			</div>
		</div>
	</div>
</template>

<script>
export default {
	name: 'login',
	data() {
		return {
			userId: 'admin2',
			password: '123456'
		};
	},
	methods: {
		login() {
			this.$router.push({
				path: '/accountcenter'
			});
		}
	},
	mounted() {},
	destroy() {}
};
</script>

<style lang="scss" scoped>
.login {
	position: fixed;
	top: 0;
	left: 0;
	right: 0;
	bottom: 0;
	background-image: url(../img/login-bj.png);
	background-size: 100% 100%;
	.flex-box {
		.btn-div {
			width: 250px;
			margin: auto;
		}
		.btn-div > button {
			width: 100%;
			height: 38px;
			border-radius: 20px;
			background: #ff4143;
			border: none;
			color: #fff;
			margin-top: 50px;
		}
		.user {
			display: flex;
			width: 220px;
			margin: auto;
			height: 30px;
			align-items: center;
			border-bottom: 1px solid white;
			.user-img > img {
				width: 15px;
				height: 100%;
			}
		}
		// input输入框placeholder文字颜色
		.user > input::-webkit-input-placeholder {
			color: white;
		}
		.user > input {
			border: none;
			background: none;
			color: white;
			margin-left: 10px;
		}
		.login-text {
			text-align: center;
			color: #fff;
			margin-top: 8px;
		}
		.logo-div {
			text-align: center;
			margin-top: 40%;
		}
		.logo-div > img {
			width: 50px;
			height: 100%;
			border: 1px solid #eeeeee;
			border-radius: 4px;
		}
	}
}
</style>
