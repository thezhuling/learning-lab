<template>
    <div class="container">
        <!--        <div class="operating">-->
        <!--            <el-button type="primary" icon="el-icon-circle-plus" size="small" @click="adduser">添加用户</el-button>-->
        <!--        </div>-->
        <hr>
        <el-table size="small" header-row-class-name="tableHeadSpan" stripe :data="keyWordsItemsList">
            <el-table-column prop="username" label="用户名" min-width="100" align="center"></el-table-column>
            <el-table-column prop="password" label="密码" min-width="100" align="center"></el-table-column>
            <el-table-column prop="sex" label="性别" min-width="100" align="center"></el-table-column>
            <el-table-column prop="address" label="地址" min-width="100" align="center"></el-table-column>
            <el-table-column prop="telephone" label="电话" min-width="100" align="center"></el-table-column>
            <el-table-column prop="register_date" label="注册日期" min-width="170" align="center"></el-table-column>
            <el-table-column fixed="right" label="操作" align="center">
                <template slot-scope="scope">
                    <el-button size="small" @click="deleteUser(scope.row)"
                               v-loading.fullscreen.lock="">删除
                    </el-button>
                </template>
            </el-table-column>
        </el-table>
        <div class="pagination">
            <el-pagination
                    background
                    layout="prev, pager, next"
                    :total="1000">
            </el-pagination>
        </div>
        <el-dialog title="添加用户"
                   :visible.sync="dialogFormVisible"
                   :close-on-click-modal="false"
                   :append-to-body="true"
                   width="50%"
                   center>
            <div class="user-form">
                <el-form ref="userForm" :model="userform" label-position="right" :rules="formRules" label-width="80px"
                         size="small" class="pd-left-20">
                    <el-row :gutter="60">
                        <el-col :span="11">
                            <el-form-item label="用户名" prop="username">
                                <el-input v-model="userform.username" placeholder="请输入用户名"></el-input>
                            </el-form-item>
                        </el-col>
                        <el-col :span="11">
                            <el-form-item label="密码" prop="password">
                                <el-input placeholder="请输入密码" v-model="userform.password" show-password></el-input>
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
                                <el-input v-model="userform.telephone" placeholder="请输入您的号码"></el-input>
                            </el-form-item>
                        </el-col>

                        <el-col :span="11">
                            <el-form-item label="注册日期" prop="register_date">
                                <el-date-picker
                                        v-model="userform.register_date"
                                        value-format="yyyy-MM-dd"
                                        type="date"
                                        placeholder="选择日期">
                                </el-date-picker>
                            </el-form-item>
                        </el-col>
                    </el-row>
                </el-form>

                <div slot="footer" class="text-center">
                    <el-button type="primary" @click="submitUserFormData">确定</el-button>
                    <el-button @click="setUserFormVisible">取消</el-button>
                </div>
            </div>
        </el-dialog>
    </div>
</template>

<script>
    export default {
        name: "Items.vue",
        data() {
            return {
                keyWordsItemsList: [{items: {}, keyWords: {}}],
            }
        }
    }
</script>

<style scoped>

</style>