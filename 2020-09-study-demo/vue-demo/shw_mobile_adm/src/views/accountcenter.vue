<template>
	<div>
		<div class="back-color">
			账户余额
			<span>300</span>
			元
			<button @click="dialogShow = true">充值</button>
		</div>
		<van-dialog
			class="my-vant-dialog"
			style="border-radius: 8px;"
			title="请联系商务充值"
			v-model="dialogShow"
			width="250px"
			:closeOnClickOverlay="true"
			:showConfirmButton="false"
			:showCancelButton="false"
			:closeOnPopstate="true"
			show-cancel-button
		>
			<div class="dialog-img-div">
				<img class="dialog-img" src="https://img.yzcdn.cn/vant/apple-3.jpg" />
				<p style="margin-top:20px">微信号:shihuowang888</p>
				<p style="margin-top:10px">长按识别或保存二维码</p>
			</div>
		</van-dialog>
	</div>
</template>

<script>
export default {
	name: 'accountcenter',
	data() {
		return {
			dialogShow: false
		};
	},
	methods: {}
};
</script>

<style lang="scss" scoped>
.my-vant-dialog >>> .van-dialog__content {
	text-align: center !important;
	padding: 20px !important;
}
.dialog-img-div {
	text-align: center;
	padding: 20px 0;
}
.dialog-img {
	width: auto;
	height: 100px;
	margin: auto;
}
.back-color > button {
	width: 90px;
	height: 30px;
	background: #d9001b;
	border: 1px solid #d9001b;
	border-radius: 20px;
	color: #fff;
	margin-left: 30px;
}
.back-color > span {
	color: #d9001b;
	font-size: 30px;
	margin: 0 10px;
}
.back-color {
	background: #eeeeee;
	height: 120px;
	margin-left: 15px;
	margin-right: 10px;
	margin-top: 20px;
	padding-left: 20px;
	display: flex;
	align-items: center;
	border-radius: 6px;
}
</style>
