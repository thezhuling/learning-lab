<template>
  <div class="newsinfo-container">
    <!-- 大标题 -->
    <h3 class="title">{{ newsinfo.news_title }}</h3>
    <!-- 子标题 -->
    <p class="subtitle">
      <span>发表时间：{{ newsinfo.news_add_time | dateFormat }}</span>
      <span>点击：{{ newsinfo.news_click_num }}次</span>
    </p>

    <hr />

    <!-- 内容区域 -->
    <div class="content" v-html="newsinfo.news_content"></div>

    <!-- 评论子组件区域 -->
    <comment-box :id="this.id"></comment-box>
  </div>
</template>


<script>
import { Toast } from "mint-ui";
import comment from "../common/comment.vue";
export default {
  data() {
    return {
      id: this.$route.params.id, //将url地址中传递的id值挂载到data上，方便以后调用
      newsinfo: {}
    };
  },
  created() {
    this.getNewsInfo();
  },
  methods: {
    getNewsInfo() {
      var that = this;
      this.$http
        .jsonp("getNewsInfo", {
          jsonp: "callback",
          params: { news_id: that.id }
        })
        .then(
          function(response) {
            if (response.body.code === 1) {
              this.newsinfo = response.body.data;
            } else {
              Toast("获取新闻详情加载失败");
            }
          },
          function(error) {
            Toast("获取新闻详情请求失败");
          }
        );
    }
  },
  components: {
    "comment-box": comment // 添加评论子组件
  }
};
</script>


<style lang="scss">
.newsinfo-container {
  padding: 0 4px;
  .title {
    font-size: 16px;
    text-align: center;
    margin: 15px 0;
    color: red;
  }
  .subtitle {
    font-size: 13px;
    color: #226aff;
    display: flex;
    justify-content: space-between;
  }
  .content {
    img {
      width: 100%;
    }
  }
}
</style>