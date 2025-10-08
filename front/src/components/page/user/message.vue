<template>
    <div>
        <el-container style="width: 85%;margin: 0 auto;">

            <div style="margin: 60px;width: 50%;">
                <div style="margin: 22px 0px;font-size: 34px;font-weight: 700;">反馈信息</div>
                <div style="margin: 22px 0px;font-size: 17px;color: #888b8d;">感谢您的反馈，对于您在本网站提交的反馈信息我们将很快处理，如您急需联系我们，请拨打下面的客服电话，或者发送邮件给我们。
                    s dolore te feugait nulla facilisi.Nam liber tempor cum soluta nobis eleifend option congue nihil imperdiet doming id quod mazim placerat facer possim assum
                </div>
                 <div style="margin: 55px 0 25px 0px;font-size: large;color: #3a4825;font-weight: 700;">
                     地址
                </div>
                 <div style="margin: 22px 0px;font-size: 17px;color: #888b8d;">
                     <p>795 Fake Ave.Door6 </p>
                     <p>Wonderland. CA 94107.USA </p>
                     <p>info@yourdomain.com </p>
                </div>
                 <div style="margin: 55px 0 25px 0px;font-size: large;color: #3a4825;font-weight: 700;">
                     电话
                </div>
                 <div style="margin: 22px 0px;font-size: 17px;color: #888b8d;">
                     <p>+440 87526326</p>
                     <p>+440 36563263 </p>
                </div>
            </div>
            <div style="margin: 60px;width: 50%;">
                <div style="margin: 22px 0px;font-size: 34px;font-weight: 700;">建议留言：</div>
                <el-input rows="15" type="textarea" placeholder="请输入留言内容" v-model="content"></el-input>
                <el-button style="margin-top: 23px;background-color: #3a4825;" @click="saveAdd" type="warning">提交留言信息</el-button>
            </div>


        </el-container>
    <br>
</div>
</template>
<script>
    export default {
        name: "index",
        data() {
            return {
                content: '',
                user:{},
                aform:{}
            };
        },
        created() {
            this.user = this.common.getUserInfo('userInfo');
        },
        methods: {
            // 保存
            saveAdd() {
                if(!this.user){
                     this.$message.warning("请登录！");
                     return false;
                }
                this.aform.uid = this.user.id;
                this.aform.content = this.content;
                this.aform.status = '01';
                this.$axios.post('/api/message/add', this.aform).then(res => {
                    if(res.data == '200'){
                        this.$message.success("留言成功");
                    }else{
                        this.$message.warning("留言失败");
                    }
                })
            }
        }
    }
</script>

<style scoped>
    .publish_time{
        width: 100%;
        margin-left: 20px;
        height: 50%;
        color: #a2a9a6;
        font-size: smaller;
    }
    .img{
        margin: 30px 0px 25px 0px;width: 100%;
    }
    .zixun{
        font-size: 22px;color:#333;font-weight: 200;line-height: 58px;margin: 10px 0;
    }
    .contentcc{
        margin: 30px 0px 25px 20px;
        cursor: pointer;
    }

    .idle-card {
        height: 300px;
        border: #eeeeee solid 1px;
        margin-bottom: 15px;
        cursor: pointer;
    }

    .fenye {
        display: flex;
        justify-content: center;
        height: 60px;
        align-items: center;
    }

    .idle-title {
        font-size: 18px;
        font-weight: 600;
        overflow: hidden;
        white-space: nowrap;
        text-overflow: ellipsis;
        margin: 10px;
    }

    .idle-prive {
        font-size: 16px;
        color: red;
    }

    .idle-place {
        font-size: 13px;
        color: #666666;
        float: right;
        padding-right: 20px;

    }

    .idle-time {
        color: #666666;
        font-size: 12px;
        margin: 10px 10px;
    }

    .user-nickname {
        color: #999999;
        font-size: 12px;
        display: flex;
        align-items: center;
        height: 30px;
        padding-left: 10px;
    }

    .user-info {
        height: 30px;
        display: flex;
    }
    /* 顶栏容器CSS END */
</style>