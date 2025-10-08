<template>
    <div>
        <el-container style="width: 85%;margin: 0 auto;">
            <div class="details-info">
                    <div class="details-info-title">{{obj.origin}}->{{obj.pathway}}->{{obj.destination}}-</div>
                    <div class="details-info-info">
                        类型:{{obj.type}}&nbsp;&nbsp;&nbsp;人均费用:{{obj.money}}元&nbsp;&nbsp;&nbsp;
                        <el-button type="warning" :disabled="flag"  @click="handleAdd">{{!flag?'预订':'已预订'}}</el-button>
                    </div>
                    <div class="details-info-main" v-html="obj.content">
                        {{obj.content}}
                    </div>
                     <div class="details-info-info">发布时间:{{obj.createTime}}</div>
                </div>

                
        </el-container>
    <br>


     <el-dialog title="旅游路线预订" :visible.sync="addVisible" width="30%">
            <el-form ref="ruleForm" :model="aform" :rules="rules" label-width="70px">
                <el-form-item label="备注" prop="remark">
                    <el-input type="textarea" v-model="aform.remark"></el-input>
                </el-form-item>
            </el-form>
            <span slot="footer" class="dialog-footer">
                <el-button @click="addVisible = false">取 消</el-button>
                <el-button type="primary" @click="saveAdd('ruleForm')">确 定</el-button>
            </span>
        </el-dialog>


</div>
</template>
<script>
    export default {
        name: "index",
        data() {
            return {
                obj:{},
                id:'',
                flag:false,
                aform:{},
                addVisible:false,
                user:{},
            };
        },
        created() {
            this.id = this.$route.query.id;
            this.getData();
            this.user = this.common.getUserInfo('userInfo');
            this.validateStatus();
        },
        filters: {
            ellipsis(value) {
                if (!value) return "";
                if (value.length > 80) {
                    return value.slice(0, 80) + "...";
                }
                return value;
            }
        },
        methods: {
             validateStatus(){
                if(this.user){
                    this.$axios.get('/api/routeOrder/isRoute?rid='+ this.id+"&uid="+this.user.id).then(res => {
                        if(res.data.length>0){
                            this.flag = true;
                        }

                    });
                }else{
                    this.$message.warning("请登录！");
                }
            },
            // 添加预订
            handleAdd() {
                if(!this.user){
                    this.$message.warning("用户登录失效，请重新登录！");
                }else{
                    this.addVisible = true;
                    this.aform = {};
                }
            },
             // 保存添加
            saveAdd(formName) {
                this.aform.no = Date.parse(new Date().toString());
                this.aform.rid = this.id;
                this.aform.uid = this.user.id;
                this.aform.money = this.obj.money;
                console.log(this.aform)
                this.$axios.post('/api/routeOrder/add', this.aform).then(res => {
                    if(res.data == '200'){
                        this.$message.success("预订成功");
                        this.addVisible = false;
                        this.flag = true;
                    }else{
                        this.$message.warning("预订失败");
                    }
                })
            },
            getData() {
                this.$axios.get('/api/touristRoute/selectOne?id='+this.id).then(res => {
                    this.obj = res.data;
                });
            }
        }
    }
</script>

<style scoped>
     .details-info {
         width: 100%;
        padding: 20px 50px;
    }

    .details-info-title {
       font-size: 24px;
        font-weight: 600;
        margin: 25px 0;
    }

    .details-info-main {
        font-size: 17px;
        color: #121212;
        line-height: 160%;
    }

    .details-picture {
        margin: 20px 0;
        display: flex;
        flex-direction: column;
        align-items: center;
    }
     .details-info-info {
      font-size: 16px;
    margin: 20px 0 50px 0;
    color: darkgrey;
    }
    /* 顶栏容器CSS END */
</style>