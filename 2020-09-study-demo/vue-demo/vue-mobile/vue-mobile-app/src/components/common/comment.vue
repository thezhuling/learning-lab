<template>
  <div class="cmt-container">
    <h3>发表评论</h3>
    <hr />
    <textarea placeholder="请输入要BB的内容（做多吐槽120字）" v-model="comments_content" maxlength="120"></textarea>

    <mt-button type="primary" size="large" @click="submitComments">发表评论</mt-button>

    <div class="cmt-list">
      <div class="cmt-item" v-for="(item, i) in comments" :key="item.comments_id">
        <div
          class="cmt-title"
        >第{{ i+1 }}楼&nbsp;&nbsp;用户：{{ item.comments_username }}&nbsp;&nbsp;发表时间：{{ item.comments_add_time | dateFormat('hh:mm:ss') }}</div>
        <div class="cmt-body">{{ item.comments_content }}</div>
      </div>
    </div>

    <mt-button type="danger" size="large" plain @click="getMore">加载更多</mt-button>
  </div>
</template>


<script>
import { Toast } from "mint-ui";
export default {
  props: ["id"],
  data() {
    return {
      comments_content: "",
      comments_username: "刘德华",
      comments: []
    };
  },
  methods: {
    getComments() {
      this.$http
        .jsonp("getComments", {
          jsonp: "callback",
          params: { news_id: this.id }
        })
        .then(
          function(response) {
            if (response.body.code === 1) {
              this.comments = response.body.data;
            } else {
              Toast("评论加载失败");
            }
          },
          function(error) {
            Toast("评论加载异常");
          }
        );
    },
    submitComments() {
      // 发表评论
      if(this.comments_content.trim().length  == 0) {
        return Toast("评论内容不能为空")
      }
      this.$http
        .jsonp("addComments", {
          jsonp: "callback",
          params: {
            news_id: this.id,
            comments_content: this.comments_content,
            comments_username: this.comments_username
          }
        })
        .then(
          function(response) {
            if (response.body.code === 1) {
              this.comments_content = "";
              Toast("评论发表成功");
              this.getComments();
            } else {
              Toast("评论发表失败");
            }
          },
          function(error) {
            Toast("评论发表异常");
          }
        );
    },
    getMore: function() {}
  },
  created() {
    this.getComments();
  },
};
</script>


<style lang="scss" scoped>
.cmt-container {
  h3 {
    font-size: 18px;
  }
  textarea {
    font-size: 14px;
    height: 85px;
    margin: 0;
  }

  .cmt-list {
    margin: 5px 0;
    .cmt-item {
      font-size: 13px;
      .cmt-title {
        line-height: 30px;
        background-color: #ccc;
      }
      .cmt-body {
        line-height: 35px;
        text-indent: 2em;
      }
    }
  }
}
</style>
