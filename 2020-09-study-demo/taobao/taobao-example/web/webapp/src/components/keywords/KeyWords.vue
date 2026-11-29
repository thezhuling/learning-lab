<template>
    <div class="container">
        <div class="operating">
            <el-upload
                    v-loading.fullscreen.lock="upload_loading"
                    element-loading-text="等待文件上传中..."
                    element-loading-spinner="el-icon-loading"
                    element-loading-background="rgba(0, 0, 0, 0.8)"
                    action="/api/rest/keyWords/uploadFile"
                    :multiple="false"
                    :limit="1"
                    :show-file-list="false"
                    :before-upload="beforeUpload"
                    :on-progress="uploadProgress"
                    :on-success="uploadSuccess"
                    :on-error="uploadError">
                <el-button size="small" type="primary" icon="el-icon-upload">文件上传</el-button>
            </el-upload>
        </div>
        <hr>

        <el-table
                :highlight-current-row="true"
                v-loading="loading"
                size="small"
                stripe
                :data="list"
                style="width: 100%">
            <el-table-column prop="key_words_text" label="关键词" min-width="150" align="center"></el-table-column>
            <el-table-column prop="search_state" label="搜索状态" min-width="100" align="center"></el-table-column>
            <el-table-column prop="items_name" label="商品名称" min-width="200" align="center"></el-table-column>
            <el-table-column prop="items_sales" label="商品销量" min-width="120" align="center"></el-table-column>
            <el-table-column prop="items_price" label="商品价格" min-width="100" align="center"></el-table-column>
            <el-table-column prop="items_shop_name" label="店铺名称" min-width="140" align="center"></el-table-column>
            <el-table-column prop="items_shop_address" label="店铺地址" min-width="100" align="center"></el-table-column>
            <el-table-column prop="inputDate" label="创建日期" min-width="170" align="center"></el-table-column>
            <el-table-column fixed="right" label="操作" align="center">
                <template slot-scope="scope">
                    <el-button type="info" icon="el-icon-delete" size="small" @click="removeKeyWords(scope.row)">移除
                    </el-button>
                </template>
            </el-table-column>
        </el-table>

        <div class="pagination">
            <el-pagination
                    background
                    :hide-on-single-page="true"
                    @size-change="handleSizeChange"
                    @current-change="handleCurrentChange"
                    :current-page.sync="current_page"
                    :page-sizes="pageSizes"
                    layout="total, sizes, prev, pager, next, jumper"
                    :total="count">
            </el-pagination>
        </div>
    </div>
</template>

<script>
    export default {
        data() {
            return {
                list: [],
                count: 0,                                                   // *总条数
                pageSizes: [10, 20, 30, 40, 50, 60, 70, 80, 90, 100],           // *每页显示数量
                page_size: 10,                                              // *显示数量
                current_page: 1,                                            // *页码
                loading: false,                                              // 表格loading
                upload_loading: false,                                       // 文件上传loading
            }
        },

        created() {
            this.getKeyWordsItemsList();
        },
        methods: {
            // 选择每页显示的条数
            handleSizeChange: function (val) {
                this.page_size = val;
                this.getKeyWordsItemsList()
            },
            // 页码切换
            handleCurrentChange: function (val) {
                this.current_page = val;
                this.getKeyWordsItemsList();
            },
            getKeyWordsItemsList() { // 获取关键词列表
                this.loading = true;
                this.commons.sendAxiosRequest({
                    url: '/api/rest/keyWords/getKeyWordsItemsList',
                    data: {
                        current_page: this.current_page,
                        page_size: this.page_size
                    },
                    method: 'POST',
                    headers: {'Content-Type': 'application/json'},
                    loading: this.loading,
                    success: (response, code, msg) => {
                        if (code == 1) {
                            // 加载数据
                            this.list = response.data.data;
                            this.count = response.data.count;
                            this.loading = false;
                        } else {
                            this.commons.getMessage({msg: msg, messageType: 'error'})
                        }
                    }
                });
            },
            removeKeyWords(row) { // 移除关键词信息
                this.removeKeyWordsLoading = true;
                let items_id = 0;
                let key_words_id = row.key_words_id;
                if (row.items_id) {
                    items_id = row.items_id;
                }
                this.commons.sendAxiosRequest({
                    url: '/api/rest/keyWords/removeKeyWords',
                    method: 'POST',
                    data: {
                        key_words_id: key_words_id,
                        items_id: items_id
                    },
                    headers: {'Content-Type': 'application/json'},
                    success: (response, code, msg) => {
                        if (code == 1) {
                            this.commons.getMessage({msg: msg, messageType: 'success'})
                            this.getKeyWordsItemsList();
                        } else {
                            this.commons.getMessage({msg: msg, messageType: 'error'})
                        }
                    }
                })
            },
            beforeUpload(file) { // 文件格式校验
                let isExcel = file.type === "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                let isLt30M = file.size / 1024 / 1024 < 30;
                if (!isExcel) {
                    this.commons.getMessage({msg: '只支持上传Excel文件!', messageType: 'error'})
                }
                if (!isLt30M) {
                    this.commons.getMessage({msg: '上传Excel文件超过30MB!', messageType: 'error'})
                }
                return isExcel && isLt30M;
            },
            uploadProgress(event, file, fileList) {
                this.upload_loading = true;
            },
            uploadSuccess() {
                this.commons.getMessage({msg: 'success', messageType: 'success'})
                this.getKeyWordsItemsList();
                this.upload_loading = false;
            },
            uploadError() {
                this.commons.getMessage({msg: 'failure', messageType: 'error'})
                this.getKeyWordsItemsList();
                this.upload_loading = false;
            },
        }
    }
</script>

<style scoped>
    .container {
        box-sizing: border-box;
        width: 100%;
        height: 100%;
        padding: 20px 40px;
    }

    .operating {
        padding-bottom: 1px;
        text-align: right;
    }

    .operating button {
        display: inline;
    }

    .pagination {
        width: 100%;
        padding: 20px 0;
        text-align: center;
    }

    .text-center {
        padding-top: 10px;
        text-align: center;
    }

    .el-date-editor.el-input {
        width: 100%;
    }
</style>