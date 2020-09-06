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
                :data="userList"
                style="width: 100%">
            <el-table-column prop="username" label="用户名" min-width="100" align="center"></el-table-column>
            <el-table-column prop="password" label="密码" min-width="100" align="center"></el-table-column>
            <el-table-column prop="sex" label="性别" min-width="100" align="center"></el-table-column>
            <el-table-column prop="address" label="地址" min-width="100" align="center"></el-table-column>
            <el-table-column prop="telephone" label="电话" min-width="100" align="center"></el-table-column>
            <el-table-column prop="birthday" label="出生日期" min-width="170" align="center"></el-table-column>
            <el-table-column fixed="right" label="操作" align="center">
                <template slot-scope="scope">
                    <el-button type="info" icon="el-icon-delete" size="small" @click="deleteUser(scope.row)"
                               v-loading.fullscreen.lock="">移除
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
        <el-dialog title="添加用户"
                   :visible.sync="dialogFormVisible"
                   :close-on-click-modal="false"
                   :append-to-body="true"
                   width="45%"
                   center>
            <div class="user-form">
                <el-form ref="userForm" :model="userform" label-position="right" :rules="formRules" label-width="80px"
                         size="small" class="pd-left-20">
                    <el-row :gutter="60">
                        <el-col :span="11">
                            <el-form-item label="用户名" prop="username">
                                <el-input v-model="userform.username" :maxlength="12" placeholder="请输入用户名"></el-input>
                            </el-form-item>
                        </el-col>
                        <el-col :span="11">
                            <el-form-item label="密码" prop="password">
                                <el-input placeholder="请输入密码" :maxlength="16" v-model="userform.password"
                                          show-password></el-input>
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <el-row :gutter="60">
                        <el-col :span="11">
                            <el-form-item label="性别" prop="sex">
                                <el-select v-model="userform.sex" placeholder="请选择性别">
                                    <el-option
                                            v-for="item in sexOptions"
                                            :key="item.value"
                                            :label="item.label"
                                            :value="item.value">
                                    </el-option>
                                </el-select>
                            </el-form-item>
                        </el-col>

                        <el-col :span="11">
                            <el-form-item label="地址" prop="address">
                                <el-cascader
                                        placeholder="请选择地址"
                                        v-model="userform.address"
                                        :options="cityOptions"
                                        :props="{ expandTrigger: 'hover' }">
                                </el-cascader>
                            </el-form-item>
                        </el-col>
                    </el-row>

                    <el-row :gutter="60">
                        <el-col :span="11">
                            <el-form-item label="电话" prop="telephone">
                                <el-input v-model="userform.telephone" :maxlength="11" placeholder="请输入您的号码"></el-input>
                            </el-form-item>
                        </el-col>

                        <el-col :span="11">
                            <el-form-item label="出生日期" prop="birthday">
                                <el-date-picker
                                        v-model="userform.birthday"
                                        value-format="yyyy-MM-dd"
                                        type="date"
                                        placeholder="选择日期">
                                </el-date-picker>
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <el-row style="text-align: center;padding: 10px">
                        <el-form-item>
                            <el-button type="primary" icon="el-icon-check" size="medium"
                                       @click="submitUserForm('userForm')">确定
                            </el-button>
                            <el-button size="medium" icon="el-icon-close"
                                       @click="dialogFormVisible=false">取消
                            </el-button>
                        </el-form-item>
                    </el-row>
                </el-form>
            </div>
        </el-dialog>
    </div>
</template>

<script>
    export default {
        // name: "UserList",
        data() {
            return {
                userList: [],
                dialogFormVisible: false,
                userform: {
                    username: '',
                    password: '',
                    sex: '',
                    address: '',
                    telephone: '',
                    birthday: ''
                },
                sexOptions: [
                    {value: '男', label: '男'},
                    {value: '女', label: '女'}
                ],

                // 校验form表单
                formRules: {
                    username: [  // 用户名
                        {required: true, message: '请输入用户名', target: 'blur'}
                    ],
                    password: [ // 密码
                        {required: true, message: '请输入密码', target: 'blur'}
                    ],
                    sex: [ // 性别
                        {required: true, message: '请选择性别', target: 'blur'}
                    ],
                    address: [ // 地址
                        {required: true, message: '请选择地址', target: 'blur', type: 'array'}
                    ],
                    telephone: [
                        {required: true, message: '请输入电话', target: 'blur'}
                    ],
                    birthday: [
                        {required: true, message: '请输入出生日期', target: 'blur'}
                    ]
                },
                cityOptions: [
                    {
                        value: '北京',
                        label: '北京',
                        children: [
                            {
                                value: '朝阳',
                                label: '朝阳',
                                children: [
                                    {
                                        value: '朝阳门',
                                        label: '朝阳门'
                                    }
                                ]
                            },
                            {
                                value: '东城',
                                label: '东城',
                                children: [
                                    {
                                        value: '长安街',
                                        label: '长安街'
                                    }
                                ]
                            },
                            {
                                value: '西城',
                                label: '西城',
                                children: [
                                    {
                                        value: '什刹海',
                                        label: '什刹海'
                                    }
                                ]
                            }
                        ]
                    },
                    {
                        value: '上海',
                        label: '上海',
                        children: [
                            {
                                value: '浦东',
                                label: '浦东',
                                children: [
                                    {
                                        value: '浦东新区',
                                        label: '浦东新区'
                                    }
                                ]
                            },
                            {
                                value: '黄浦区',
                                label: '黄浦区',
                                children: [
                                    {
                                        value: '黄浦江',
                                        label: '黄浦江'
                                    }
                                ]
                            },
                            {
                                value: '徐汇区',
                                label: '徐汇区',
                                children: [
                                    {
                                        value: '徐汇区中心医院',
                                        label: '徐汇区中心医院'
                                    }
                                ]
                            }
                        ]
                    },
                ],
                loading: true,
                page_size: 10,
                current_page: 1,
                count: 0,
                pageSizes : [10,20,30,40,50,60,70,80,90,100],
            }
        },
        created() {
            this.getUserList();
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
            getUserList() { // 获取用户列表
                this.commons.sendAxiosRequest({
                    url: '/api/rest/user/userList',
                    method: "POST",
                    data: {
                        page_size: this.page_size,
                        current_page: this.current_page
                    },
                    success: (response, code, msg) => {
                        if (code == 1) {
                            this.userList = response.data.data;
                            this.count = response.data.count;
                            this.loading = false;
                        } else {
                            this.commons.getMessage({msg: msg, messageType: 'error'})
                        }
                    }
                });
            },
            deleteUser(row) { // 移除用户
                this.commons.sendAxiosRequest({
                    method: 'POST',
                    url: '/api/rest/user/removeUser',
                    data: row.user_id,
                    headers: {'Content-Type': 'application/json'},
                    success: (response, code, msg) => {
                        if (code == 1) {
                            this.commons.getMessage({msg: msg, messageType: 'success'})
                            // 加载数据
                            this.getUserList();
                        } else {
                            this.commons.getMessage({msg: msg, messageType: 'error'})
                        }
                    }
                });
            },
            submitUserForm(formName) { // 验证表单参数 提交请求
                this.$refs[formName].validate((valid) => {
                    if (!valid) return false;
                    this.addUser();
                });
            },
            addUser() { //发送请求 添加用户
                let user = Object.assign({}, this.userform);
                user.address = user.address.join("/");
                this.commons.sendAxiosRequest({
                    url: '/api/rest/user/addUser',
                    data: JSON.stringify(user),
                    method: 'POST',
                    headers: {'Content-Type': 'application/json'},
                    success: (response, code, msg) => {
                        if (code == 1) {
                            this.commons.getMessage({msg: msg, messageType: 'success'})
                            // 隐藏并清空表单数据
                            this.dialogFormVisible = false;
                            this.$refs.userForm.resetFields();
                            // 加载数据
                            this.getUserList();
                        } else {
                            this.commons.getMessage({msg: msg, messageType: 'error'})
                        }
                    }
                });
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
</style>