<template>
  <div>
    <!-- 轮播图区域 -->
    <mt-swipe :auto="3000" :show-indicators="false">
      <mt-swipe-item
        v-for="item in carousel_map_list"
        :key="item.map_id"
        @click.native="jumpURL(item.map_url)"
      >
        <img :src="item.map_img" />
      </mt-swipe-item>
    </mt-swipe>

    <!-- 九宫格 到 6宫格 的改造工程 -->
    <ul class="mui-table-view mui-grid-view mui-grid-9">
      <li class="mui-table-view-cell mui-media mui-col-xs-4 mui-col-sm-3">
        <router-link to="/home/newslist">
          <img src="../../images/menu1.png" alt />
          <div class="mui-media-body">新闻资讯</div>
        </router-link>
      </li>
      <li class="mui-table-view-cell mui-media mui-col-xs-4 mui-col-sm-3">
        <router-link to="/home/photolist">
          <img src="../../images/menu2.png" alt />
          <div class="mui-media-body">图片分享</div>
        </router-link>
      </li>
      <li class="mui-table-view-cell mui-media mui-col-xs-4 mui-col-sm-3">
        <router-link to="/home/goodslist">
          <img src="../../images/menu3.png" alt />
          <div class="mui-media-body">商品购买</div>
        </router-link>
      </li>
      <li class="mui-table-view-cell mui-media mui-col-xs-4 mui-col-sm-3">
        <a href="#">
          <img src="../../images/menu4.png" alt />
          <div class="mui-media-body">留言反馈</div>
        </a>
      </li>
      <li class="mui-table-view-cell mui-media mui-col-xs-4 mui-col-sm-3">
        <a href="#">
          <img src="../../images/menu5.png" alt />
          <div class="mui-media-body">视频专区</div>
        </a>
      </li>
      <li class="mui-table-view-cell mui-media mui-col-xs-4 mui-col-sm-3">
        <a href="#">
          <img src="../../images/menu6.png" alt />
          <div class="mui-media-body">联系我们</div>
        </a>
      </li>
    </ul>
  </div>
</template>
<script>
import { Toast } from "mint-ui";
export default {
  data() {
    return {
      carousel_map_list: null
    };
  },
  methods: {
    getCarouselMap: function() {
      this.$http
        .jsonp("getCarouselMapList", {
          jsonp: "callback"
        })
        .then(
          function(response) {
            if (response.data.code === 1) {
              this.carousel_map_list = response.data.data;
            } else {
              Toast("轮播图加载失败");
            }
          },
          function() {
            console.log("发送失败执行回调函数");
          }
        );
    },
    jumpURL: function(url) {
      window.location.href = url;
    }
  },
  created() {
    this.getCarouselMap();
  }
};
</script>

<style lang="css" scoped>
.mint-swipe {
  height: 200px;
}
.mint-swipe img {
  width: 100%;
  height: 100%;
}
.mint-swipe-item:nth-child(1) {
  background-color: darkcyan;
}
.mint-swipe-item:nth-child(2) {
  background-color: darkgray;
}
.mint-swipe-item:nth-child(3) {
  background-color: darkkhaki;
}

.mui-grid-view,
.mui-grid-9 {
  background-color: #fff;
  border: none;
}

.mui-grid-view img,
.mui-grid-9 img {
  width: 60px;
  height: 60px;
}

.mui-grid-view.mui-grid-9 .mui-table-view-cell {
  border: 0;
}

.mui-media-body {
  font-size: 13px;
}
</style>