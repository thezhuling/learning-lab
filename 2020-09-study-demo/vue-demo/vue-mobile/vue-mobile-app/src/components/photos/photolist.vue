<template>
  <div>
    <div class="nav">
      <mt-button size="small" @click.native.prevent="active = 'tab-container1'">新闻</mt-button>
      <mt-button size="small" @click.native.prevent="active = 'tab-container2'">科技</mt-button>
      <mt-button size="small" @click.native.prevent="active = 'tab-container3'">军事</mt-button>
    </div>

    <div>
      <mt-tab-container v-model="active" swipeable>
        <mt-tab-container-item id="tab-container1">
          <div v-for="item in list" :key="item.id" class="photos-item">
            <div class="photos-title">{{ item.title }}</div>
            <div class="photos-content">
                <p>{{ item.content }}</p>
            </div>
          </div>
        </mt-tab-container-item>

        <mt-tab-container-item id="tab-container2">
          <div v-for="item in list2" :key="item.id" class="photos-item">
            <div class="photos-title">{{ item.title }}</div>
            <div class="photos-content">
                <p>{{ item.content }}</p>
            </div>
          </div>
        </mt-tab-container-item>

         <mt-tab-container-item id="tab-container3">
          <div v-for="item in list3" :key="item.id" class="photos-item">
            <div class="photos-title">{{ item.title }}</div>
            <div class="photos-content">
                <p>{{ item.content }}</p>
            </div>
          </div>
        </mt-tab-container-item>
        <!--
        <mt-tab-container-item id="tab-container2">
          <mt-cell v-for="n in 5" title="tab-container 2"></mt-cell>
        </mt-tab-container-item>
        <mt-tab-container-item id="tab-container3">
          <mt-cell v-for="n in 7" title="tab-container 3"></mt-cell>
        </mt-tab-container-item>
        -->
      </mt-tab-container>
    </div>
  </div>
</template>


<script>
export default {
  data() {
    return {
      active: "tab-container1",
      list: [
        {
          id: "1",
          title: "吴军夸夸奇谈？",
          content: "测试测试测试测试测试测试"
        },
        {
          id: "2",
          title: "央视点名香港动乱",
          content: "央视主持人康辉很皮的直名国泰航空不作不死"
        }
      ],
        list2: [
        {
          id: "1",
          title: "测试list2？",
          content: "勇敢的去追"
        },
        {
          id: "2",
          title: "测试list2-2？",
          content: "如果你有梦想"
        }
      ],
        list3: [
        {
          id: "1",
          title: "测试lsit-3",
          content: "总有诗和远方"
        },
        {
          id: "2",
          title: "积极点吧",
          content: "孩子，don't worry child"
        }
      ]
    };
  }
};
</script>

<style lang="css" scoped>

.photos-item {
 padding: 5px 12px;
}

.photos-title {
   font-size: 14px;
   font-weight: 700;
}
.photos-content {
    position: relative;
    width: 100%;
    height: 120px;
    background-color: darkcyan;
}
.photos-content p {
    position: absolute;
    bottom: 0;
    text-align: left;
    padding: 0px;
    margin: 0px;
    color: white;
    font-size: 12px;
}
</style>