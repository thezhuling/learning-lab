<template>
    <div class="login-page">
        <img src="../../../image/logo.png" alt="logo" style="width:180px; margin:20px" class="xs-hidden">
        <div class="login-box">
            <div class="login-title text-center">
                <h3>登 录</h3>
                <p>Welcome to Clouds System</p>
            </div>

             <el-form ref="login_form" :model="user" :rules="loginFormRules" label-width="0">
                <el-form-item prop="username" class="element">
                    <el-input v-model="user.username" class="username " prefix-icon="el-icon-user-solid"></el-input>
                </el-form-item>
                <el-form-item prop="password">
                    <el-input type="password" v-model="user.password" class="password"
                              prefix-icon="el-icon-lock"></el-input>
                </el-form-item>
            </el-form>


            <div class="user-password-operation clearfix">
                <el-checkbox v-model="checked">记住密码</el-checkbox>
                <el-button type="text" class="fr" style="padding:0" @click="forgetPassword">忘记密码?</el-button>
            </div>
            <div class="text-center">
                <el-button :disabled="isDisable" @click="login" type="primary" style="width:100%">登录</el-button>
            </div>
        </div>
    </div>
</template>

<script>
    export default {
        name: "Login",
        data() {
            return {
                user: {
                    username: '',
                    password: '',
                },
                loginFormRules: {
                    username:
                        [
                            {validator: this.commons.isTel, target: 'blur'}
                        ],
                    password: [
                        {validator: this.commons.isLoginPassWord, target: 'blur'}
                    ]
                },
                checked: true,
                isDisable: false
            }
        },
        methods: {
            login() {
                // 校验表单
                let check_state;
                this.$refs['login_form'].validate(function (valid) {
                    check_state = valid;
                });
                if (check_state) {
                    this.commons.sendAxiosRequest({
                        url: '/api/rest/user/login',
                        data: {
                            telephone: this.user.username,
                            password: this.user.password
                        },
                        method: 'POST',
                        headers: {'Content-Type': 'application/json'},
                        success: (response, code, message) => {
                            // 禁用登录按钮 防止用户多次提交
                            // this.isDisable = true;
                            if (code == 1) {
                                this.$router.push({
                                    path: "/home"
                                });
                            } else {
                                this.commons.getMessage({messageType: 'error', msg: message});
                            }
                        }
                    });
                } else {
                    this.commons.getMessage({messageType: 'error', msg: '请检查您的用户名或密码输入是否正确！'});
                }
                // localStorage.setItem("TOKEN", "ASHDKAHSDKHAKSHDKAHSDKHASHD@999313")
                // if (localStorage.getItem("TOKEN")) {
                //     this.$router.push({
                //         path: "/home"
                //     })
                // }
            },
            forgetPassword() {
                this.commons.getMessage({messageType: 'warning', msg: '请联系管理员为您修改密码'})
            }
        }
    }
</script>

<style scoped>
    .login-page {
        background-image: url('../../../image/login-bg.png');
        background-position: center center;
        background-repeat: no-repeat;
        background-size: 80%;
        position: relative;
        left: 0;
        top: 0;
        min-height: 100%;
        box-sizing: border-box;
    }

    .login-box {
        width: 456px;
        box-sizing: border-box;
        padding: 39px 72px 25px;
        background-color: #ffffff;
        -moz-box-shadow: 3px 0px 10px #DDDDDD, -3px 5px 12px #DDDDDD;
        -webkit-box-shadow: 3px 0px 10px #DDDDDD, -3px 5px 12px #DDDDDD;
        box-shadow: 3px 0px 10px #DDDDDD, -3px 5px 12px #DDDDDD;
        border-radius: 3px;
        position: absolute;
        left: 50%;
        margin-left: -260px;
        top: 50%;
        margin-top: -249px;
    }

    .logo-box img {
        width: 200px
    }

    .username, .password {
        padding-left: 2px;
    }

    .user-password-operation {
        margin-bottom: 50px;
    }

    .login-title h3 {
        font-size: 32px;
        font-weight: bold;
        color: #333333
    }

    .login-title p {
        font-size: 20px;
        color: #666666;
        margin: 33px 0 58px;
    }

    .text-center {
        text-align: center;
    }

    @media screen and (max-width: 768px) {
        .login-box {
            width: 90% !important;
            margin-left: -45%;
            padding: 39px 25px 25px;
        }

        .xs-hidden {
            display: none
        }
    }
    .element >>> .el-form-item__content > .username {
        font-size: 20px;

    }
</style>