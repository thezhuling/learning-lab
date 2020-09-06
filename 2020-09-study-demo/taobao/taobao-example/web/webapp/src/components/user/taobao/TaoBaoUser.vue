<template>
    <div class="container">
        <div class="operating">
            <el-button type="primary" icon="el-icon-circle-plus" size="small" @click="dialogFormVisible=true">添加用户
            </el-button>
        </div>
        <hr>
        <el-table
                v-loading="loading"
                size="small"
                stripe
                :data="accountList"
                style="width: 100%">
            <el-table-column prop="taobao_account_name" label="淘宝昵称" min-width="100" align="center"></el-table-column>
            <el-table-column prop="telephone" label="账号" min-width="100" align="center"></el-table-column>
            <el-table-column prop="password" label="密码" min-width="100" align="center"></el-table-column>
            <el-table-column prop="taobao_account_desc" label="账户描述" min-width="100" align="center"></el-table-column>
            <el-table-column prop="taobao_account_login_desc" label="登录信息" min-width="100"
                             align="center"></el-table-column>
            <el-table-column prop="execute_num" label="执行次数" min-width="100"
                             align="center"></el-table-column>
            <el-table-column prop="enabledState" label="默认" min-width="100" align="center">
                <template slot-scope="scope">
                    <span>{{ parseInt(scope.row.enabledState) ? '是' : '否'}}</span>
                </template>
            </el-table-column>
            <el-table-column prop="updateDate" label="修改时间" min-width="140" align="center"></el-table-column>

            <el-table-column label="操作" align="center">
                <template slot-scope="scope">
                    <el-dropdown @command="enabledStateChange($event, scope.row)">
                  <span class="el-dropdown-link">
                    操作<i class="el-icon-arrow-down el-icon--right"></i>
                  </span>
                        <el-dropdown-menu slot="dropdown">
                            <el-dropdown-item command="1" style="font-size: 12px"
                                              v-show="parseInt(scope.row.execute_num) != 0">重置次数
                            </el-dropdown-item>
                            <el-dropdown-item command="2" style="font-size: 12px"
                                              v-show="parseInt(scope.row.enabledState) != 1">设为默认
                            </el-dropdown-item>
                            <el-dropdown-item command="3" style="font-size: 12px">移除账户</el-dropdown-item>
                        </el-dropdown-menu>
                    </el-dropdown>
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
        name: "TaoBaoUser",
        data() {
            return {
                dialogFormVisible: false,
                loading: true,
                accountList: [],
                count: 0,
                pageSizes: [10, 20, 30, 40, 50, 60, 70, 80, 90, 100],
                page_size: 10,
                current_page: 1,
            }
        },
        created() {
            this.getTaoBaoAccount();
        },
        methods: {
            handleSizeChange(val) {
                this.page_size = val;
                this.getUserList();
            },
            handleCurrentChange(val) {
                this.current_page = val;
                this.getUserList();
            },
            getTaoBaoAccount() {
                this.commons.sendAxiosRequest({
                    url: '/api/rest/account/getAccountList',
                    data: {
                        channel: 1,
                        page_size: this.page_size,
                        current_page: this.current_page
                    },
                    method: 'POST',
                    success: (response, code, msg) => {
                        if (code == 1) {
                            this.accountList = response.data.data;
                            this.count = response.data.count;
                            this.loading = false;
                        } else {
                            this.commons.getMessage({msg: msg, messageType: 'error'})
                        }
                    }
                })
            },
            enabledStateChange(command, row) {
                switch (parseInt(command)) {
                    case 1:
                        this.restLoginState(row);
                        break;
                    case 2:
                        this.setAccountDefault(row);
                        break;
                    case 3:
                        this.removeAccount(row);
                        break;
                }
            },
            restLoginState(row) { // 重置account登录状态
                if (row.execute_num == 0) {
                    this.commons.getMessage({msg: '执行次数为' + row.execute_num + '次，无需重置', messageType: 'info'});
                } else {
                    this.commons.sendAxiosRequest({
                        url: '/api/rest/account/restLoginState',
                        data: {account_id: row.taobao_account_id},
                        method: 'POST',
                        success: (response, code, msg) => {
                            if (code == 1) {
                                this.commons.getMessage({msg: msg, messageType: 'success'});
                                this.getTaoBaoAccount();
                            } else {
                                this.commons.getMessage({msg: msg, messageType: 'error'})
                            }
                        }
                    });
                }
            },
            setAccountDefault(row) { // 设置为默认账号
                if (row.enabledState == 1) {
                    this.commons.getMessage({msg: '该账号' + row.telephone + '已是默认账号', messageType: 'info'});
                    return;
                } else {
                    this.commons.sendAxiosRequest({
                        url: '/api/rest/account/setAccountDefault',
                        data: {account_id: row.taobao_account_id},
                        method: 'POST',
                        success: (response, code, msg) => {
                            if (code == 1) {
                                this.commons.getMessage({msg: msg, messageType: 'success'});
                                this.getTaoBaoAccount();
                            } else {
                                this.commons.getMessage({msg: msg, messageType: 'error'})
                            }
                        }
                    });
                }
            },
            removeAccount(row) { // 移除账户
                if (row.enabledState == 1) {
                    this.commons.getMessage({msg: '该账号是默认账号,移除默认账号前请先设置一个默认账号!', messageType: 'info'});
                } else {
                    this.commons.sendAxiosRequest({
                        url: '/api/rest/account/removeAccount',
                        data: {account_id: row.taobao_account_id},
                        method: 'POST',
                        success: (response, code, msg) => {
                            if (code == 1) {
                                this.commons.getMessage({msg: msg, messageType: 'success'});
                                this.getTaoBaoAccount();
                            } else {
                                this.commons.getMessage({msg: msg, messageType: 'error'})
                            }
                        }
                    });
                }
            }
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
        text-align: right
    }

    .operating button {
        display: inline;
    }

    .pagination {
        width: 100%;
        padding: 20px 0;
        text-align: center;
    }

    .el-date-editor.el-input {
        width: 100%;
    }

    .el-dropdown-link {
        font-size: 12px;
        cursor: pointer;
        color: #409EFF;
    }

</style>