<template>
  <div>
    <ul class="mui-table-view">
      <li class="mui-table-view-cell mui-media" v-for="item in newslist" :key="item.getNewsList">
        <router-link :to="'/home/newsinfo/' + item.news_id">
          <img class="mui-media-object mui-pull-left" :src="item.news_img_url" />
          <div class="mui-media-body">
            <h1>{{ item.news_title }}</h1>
            <p class="mui-ellipsis">
              <span>发表时间：{{ item.news_add_time | dateFormat('hh:mm:ss') }}</span>
              <span>点击：{{item.news_click_num}}次</span>
            </p>
          </div>
        </router-link>
      </li>
    </ul>
  </div>
</template>

<script>
import { Toast } from "mint-ui";
export default {
  data() {
    return {
      newslist: []
    };
  },
  methods: {
    getNewsList: function() {
      this.$http
        .jsonp("getNewsList", {
          jsonp: "callback"
        })
        .then(
          function(response) {
            if (response.body.code === 1) {
              this.newslist = response.body.data;
            } else {
              Toast("新闻列表加载失败");
            }
          },
          function(error) {
            Toast("发送新闻加载请求失败");
          }
        );
    }
  },
  created() {
    this.getNewsList();
  },
};
</script>

<style lang="scss" scoped>
.mui-table-view {
  li {
    h1 {
      font-size: 12px;
    }
    .mui-ellipsis {
      font-size: 10px;
      color: #226aff;
      display: flex;
      justify-content: space-between;
    }
  }
}
</style>