<template>
    <!--主页面 中央容器-->
    <div class="app-container">
        <!--侧边栏菜单-->
        <div class="sidebar">
            <el-row class="tac">
                <el-col :span="5">
                    <el-menu
                            default-active="2"
                            class="el-menu-vertical-demo"
                            @open="handleOpen"
                            @close="handleClose"
                            background-color="#545c64"
                            text-color="#fff"
                            active-text-color="#ffd04b">
                        <el-submenu index="1">
                            <template slot="title">
                                <i class="el-icon-user-solid"></i>
                                <span>用户管理</span>
                            </template>
                            <el-submenu index="1-1">
                                <template slot="title">
                                    <i class="el-icon-user"></i>
                                    <span>用户列表</span>
                                </template>
                                <el-menu-item-group>
                                    <router-link to="/user/systemUser" tag="div">
                                        <el-menu-item index="1-1-1">
                                            <i class="el-icon-user"></i>
                                            <span>系统用户</span>
                                        </el-menu-item>
                                    </router-link>

                                    <router-link to="/user/taobaoUser" tag="div">
                                        <el-menu-item index="1-1-2">
                                            <i class="el-icon-user"></i>
                                            <span>淘宝用户</span>
                                        </el-menu-item>
                                    </router-link>

                                    <router-link to="/user/taodaxiangUser" tag="div">
                                        <el-menu-item index="1-1-3">
                                            <i class="el-icon-user"></i>
                                            <span>淘大象</span>
                                        </el-menu-item>
                                    </router-link>
                                </el-menu-item-group>
                            </el-submenu>
                        </el-submenu>

                        <el-submenu index="2">
                            <template slot="title">
                                <i class="el-icon-truck"></i>
                                <span>订单管理</span>
                            </template>
                            <el-menu-item-group>
                                <el-menu-item index="2-1">
                                    <i class="el-icon-s-order"></i>
                                    <span>订单列表</span>
                                </el-menu-item>
                            </el-menu-item-group>
                        </el-submenu>

                        <el-submenu index="3">
                            <template slot="title">
                                <i class="el-icon-menu"></i>
                                <span>商品管理</span>
                            </template>
                            <el-menu-item-group>
                                <router-link to="/keywords" tag="div">
                                    <el-menu-item index="3-1">
                                        <i class="el-icon-star-on"></i>
                                        <span>关键字列表</span>
                                    </el-menu-item>
                                </router-link>
                            </el-menu-item-group>
                        </el-submenu>

                        <el-submenu index="4">
                            <template slot="title">
                                <i class="el-icon-folder"></i>
                                <span>文件管理</span>
                            </template>
                            <el-menu-item-group>
                                <router-link to="/file" tag="div">
                                    <el-menu-item index="4-1">
                                        <i class="el-icon-folder-opened"></i>
                                        <span>操作面板</span>
                                    </el-menu-item>
                                </router-link>
                            </el-menu-item-group>
                        </el-submenu>

                        <el-submenu index="5">
                            <template slot="title">
                                <i class="el-icon-setting"></i>
                                <span>系统设置</span>
                            </template>
                            <el-menu-item-group>
                                <el-menu-item index="5-1">
                                    <i class="el-icon-s-tools"></i>
                                    <span>权限设置</span>
                                </el-menu-item>
                            </el-menu-item-group>
                        </el-submenu>
                    </el-menu>
                </el-col>
            </el-row>
        </div>
    </div>
</template>

<script>
    export default {
        name: 'home',
    }

</script>

<style scoped>
    .app-container {
        height: 100%;
        display: flex;
    }

    .sidebar {
        flex: 2;
    }

    .sidebar, .el-row, .el-col, .el-menu-vertical-demo {
        height: 100%;
        width: 100%;
    }

    .central {
        flex: 8;
        height: 100%;
        overflow: auto;
    }
</style>
