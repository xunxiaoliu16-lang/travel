<template>
    <div style="margin-top: 12%;">
        <div class="login">
            <!--            <h2>Acced Form</h2>-->
            <el-form :model="param" :rules="rules" ref="login">
                <div class="login-top">
                    <h1>欢迎登陆重庆旅游系统</h1>

                    <input type="text" value="" v-model="param.username" name="username" placeholder="用户名">
                    <input type="password" value="" v-model="param.password" name="password" placeholder="密码">
                    <div style="width: 100%;">
                        <SIdentify :value.sync="validCode" style="width: 45%;height: 45px;background-color: white;border-radius: 10px;float: left;"></SIdentify>
                        <input type="text" value="" v-model="param.code" style="width: 40%;margin-left: 10px;" name="code"
                            placeholder="验证码">
                    </div>

                    <div class="forgot" style="margin-left: -100px;">
                        <el-button type="primary" @click="submitForm()" size="large"
                                   style="background-color: rgb(83 142 208);width: 132px;height: 43px;margin-top: 10px;margin-right: 88px;">
                            登录
                        </el-button>
                    </div>
                </div>
            </el-form>
            <div class="login-bottom">
                <h4><a style="color: rgb(255 255 255);" href="/">返回首页</a><span style="color: rgb(255 255 255);"> | </span>
                    <a style="color: rgb(255 255 255);" href="/#/userregister">立即注册</a></h4>
            </div>
        </div>
    </div>
</template>

<script>
    import SIdentify from '../../common/admin/SIdentify.vue'
    import common from "../../../utils/common";

    export default {
        data() {
            return {
                validCode: '',
                param: {
                    username: '',
                    password: '',
                },
                rules: {
                    username: [{required: true, message: '请输入用户名', trigger: 'blur'}],
                    password: [{required: true, message: '请输入密码', trigger: 'blur'}],
                },
            }
        },
        components: {SIdentify},
        methods: {
            submitForm() {
                if (this.validCode != this.param.code) {
                    this.$message.error('验证码错误');
                    return;
                }
                this.$refs.login.validate(valid => {
                    if (valid) {
                        this.$axios.post('/api/login', this.param).then(res => {
                            if (res.data.code == 200) {
                                this.$message.success('登录成功');
                                this.common.set('userInfo',JSON.stringify(res.data.data));
                                this.common.set('type',"02");
                                this.$router.push('/user/helloHome');
                            } else
                                this.$message.error('用户名或密码错误');
                        })
                    } else {
                        this.$message.error('请输入用户名和密码');
                        console.log('error submit!!');
                        return false;
                    }
                });
            },
        }
    };
</script>

<style>

    /*--login start here--*/
    body {
        background: url(../../../assets/img/1.jpg) no-repeat;
        /*background-size: 100% 100%;*/
        /*background: #50a3a2;*/
        /*background: -webkit-linear-gradient(top left, #50a3a2 0%, #53e3a6 100%);*/
        /*background: linear-gradient(to bottom right, #50a3a2 0%, #53e3a6 100%);*/
        /*opacity: 0.8;*/
        /*padding: 100px 0px 30px 0px;*/
        /*font-family: 'Roboto', sans-serif;*/
        /*font-size: 100%;*/
    }

    .login {
        width: 25%;
        margin: 0 auto;
    }

    .login h2 {
        font-size: 30px;
        font-weight: 700;
        color: #fff;
        text-align: center;
        margin: 0px 0px 50px 0px;
        font-family: 'Droid Serif', serif;
    }

    .login-top {
        background: #E1E1E1;
        border-radius: 25px 25px 0px 0px;
        -webkit-border-radius: 25px 25px 0px 0px;
        -moz-border-radius: 25px 25px 0px 0px;
        -o-border-radius: 25px 25px 0px 0px;
        padding: 15px 60px;
    }

    .login-top h1 {
        text-align: center;
        font-size: 27px;
        font-weight: 500;
        color: #3D3D3D;
        margin: 0px 0px 20px 0px;
    }

    .login-top input[type="text"] {
        outline: none;
        font-size: 12px;
        font-weight: 900;
        color: black;
        padding: 15px 10px;
        background: #ededed;
        border: 1px solid #ccc;
        -webkit-border-radius: 12px;
        margin: 0px 0px 12px 0px;
        width: 90%;
        -webkit-appearance: none;
    }

    .login-top input[type="password"] {
        outline: none;
        font-size: 12px;
        font-weight: 900;
        color: black;
        padding: 15px 10px;
        background: #ededed;
        border: 1px solid #ccc;
        -webkit-border-radius: 12px;
        margin: 0px 0px 12px 0px;
        width: 90%;
        -webkit-appearance: none;
    }

    .forgot a {
        font-size: 13px;
        font-weight: 500;
        color: #3D3D3D;
        display: inline-block;
        border-right: 2px solid #3D3D3D;
        padding: 0px 7px 0px 0px;
    }

    .forgot a:hover {
        color: #818181;
    }

    .forgot input[type="submit"] {
        background: #3D3D3D;
        color: #FFF;
        font-size: 17px;
        font-weight: 400;
        padding: 8px 7px;
        width: 20%;
        display: inline-block;
        cursor: pointer;
        border-radius: 6px;
        -webkit-border-radius: 19px;
        -moz-border-radius: 6px;
        -o-border-radius: 6px;
        margin: 0px 7px 0px 3px;
        outline: none;
        border: none;
    }

    .forgot input[type="submit"]:hover {
        background: #818181;
        transition: 0.5s all;
        -webkit-transition: 0.5s all;
        -moz-transition: 0.5s all;
        -o-transition: 0.5s all;
    }

    .forgot {
        text-align: right;
    }

    .login-bottom {
        background: #6aa8e7;
        padding: 15px 0;
        border-radius: 0px 0px 25px 25px;
        -webkit-border-radius: 0px 0px 25px 25px;
        -moz-border-radius: 0px 0px 25px 25px;
        -o-border-radius: 0px 0px 25px 25px;
        text-align: center;
        border-top: 0px solid #679be3;
    }

    .login-bottom h3 {
        font-size: 14px;
        font-weight: 500;
        color: #fff;
    }

    .login-bottom h3 a {
        font-size: 25px;
        font-weight: 500;
        color: #fff;
    }

    .login-bottom h3 a:hover {
        color: #696969;
        transition: 0.5s all;
        -webkit-transition: 0.5s all;
        -moz-transition: 0.5s all;
        -o-transition: 0.5s all;
    }

    .copyright {
        padding: 150px 0px 0px 0px;
        text-align: center;
    }

    .copyright p {
        font-size: 15px;
        font-weight: 400;
        color: #fff;
    }

    .copyright p a {
        font-size: 15px;
        font-weight: 400;
        color: #E15748;
    }

    .copyright p a:hover {
        color: #fff;
        transition: 0.5s all;
        -webkit-transition: 0.5s all;
        -moz-transition: 0.5s all;
        -o-transition: 0.5s all;
    }

    /*--login end here--*/
    /*--meadia quiries start here--*/
    @media (max-width: 1440px) {
        .login {
            width: 35%;
        }
    }

    @media (max-width: 1366px) {
        .login {
            width: 37%;
        }
    }

    @media (max-width: 1280px) {
        .login {
            width: 40%;
        }
    }

    @media (max-width: 1024px) {
        .login {
            width: 48%;
        }

        .copyright {
            padding: 100px 0px 0px 0px;
        }
    }

    @media (max-width: 768px) {
        .login {
            width: 65%;
        }

        .login-top h1 {
            font-size: 25px;
        }

        .login-bottom h3 a {
            font-size: 22px;
        }

        .copyright {
            padding: 250px 0px 0px 0px;
        }

        body {
            padding: 100px 0px 0px 0px;
        }

        .login h2 {
            font-size: 28px;
        }
    }

    @media (max-width: 640px) {
        .login-top h1 {
            font-size: 23px;
        }

        .forgot input[type="submit"] {
            font-size: 15px;
            width: 22%;
        }

        .login-top input[type="text"] {
            padding: 12px 20px;
        }

        .login-top input[type="password"] {
            padding: 12px 20px;
        }

        .login-bottom h3 a {
            font-size: 19px;
        }

        .login-bottom h3 {
            font-size: 13px;
        }

        .copyright {
            padding: 110px 0px 0px 0px;
        }

        body {
            padding: 110px 0px 0px 0px;
        }
    }

    @media (max-width: 480px) {
        .login {
            width: 80%;
        }

        .login-top h1 {
            font-size: 21px;
        }

        .login-top input[type="text"] {
            width: 85%;
        }

        .login-top {
            padding: 30px 40px;
        }

        .login-top input[type="password"] {
            width: 85%;
        }

        .login h2 {
            font-size: 25px;
        }
    }

    @media (max-width: 320px) {
        .login {
            width: 90%;
        }

        .login-top {
            padding: 20px 25px;
        }

        .login-top input[type="text"] {
            width: 81%;
            padding: 10px 20px;
            font-size: 13px;
            margin: 0px 0px 7px 0px;
        }

        .login-top input[type="password"] {
            width: 81%;
            padding: 10px 20px;
            font-size: 13px;
            margin: 0px 0px 7px 0px;
        }

        .forgot input[type="submit"] {
            font-size: 11px;
            width: 25%;
            padding: 6px 7px;
        }

        .forgot a {
            font-size: 11px;
        }

        .login-bottom {
            padding: 20px 25px;
        }

        .login-bottom h3 {
            font-size: 11px;
        }

        .login-bottom h3 a {
            font-size: 17px;
        }

        body {
            padding: 50px 0px 0px 0px;
        }

        .copyright p {
            font-size: 13px;
        }

        .copyright p a {
            font-size: 13px;
        }

        .login h2 {
            font-size: 23px;
            margin: 0px 0px 35px 0px;
        }

        .copyright {
            padding: 75px 0px 0px 0px;
        }
    }

    /*--meadia quiries end here--*/
</style>