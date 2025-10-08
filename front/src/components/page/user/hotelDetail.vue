<template>
    <div>
        <el-container style="width: 85%;margin: 0 auto;">
            <div class="details-info">
                    <div class="details-info-title">{{obj.name}}</div>
                    <div class="info-yinng">
                      <div class="details-info-info" style="margin: 20px 0;">酒店类型:{{obj.type}}</div>
                       <div class="details-info-info" style="margin: 20px 0;" v-if="obj.type=='主题酒店'">主题:{{obj.theme}}</div>
                      <div class="details-info-info" style="margin: 20px 0;">价格:{{obj.money}}元</div>
                      <div class="details-info-info" style="margin: 20px 0;">评分:{{obj.score}}</div>
                      <div class="details-info-info" style="margin: 20px 0;">介绍:{{obj.intro}}</div>
                      <div class="details-info-info" style="margin: 20px 0;">酒店地址:{{obj.address}}</div>
                      <el-button type="warning" :disabled="flag"  @click="handleAdd">{{!flag?'预订':'已预订'}}</el-button>
                    </div>
                    <div class="details-info-main" v-html="obj.detail">
                        {{obj.detail}}
                    </div>
                    <!-- <div class="details-info-main">
                        <div v-html="obj.  detail"></div>
                    </div> -->
                </div>
        </el-container>
    <br>


    <!-- 添加弹出框 -->
        <el-dialog title="酒店预订" :visible.sync="addVisible" width="30%">
            <el-form ref="ruleForm" :model="aform" :rules="rules" label-width="90px">
                <el-form-item label="入住时间" prop="startTime">
                     <el-date-picker
                        v-model="aform.startTime"
                        type="daterange"
                        value-format="yyyy-MM-dd"
                        range-separator="至"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期">
                        </el-date-picker>
                </el-form-item>
                <el-form-item label="入住人数" prop="num">
                    <el-input type="number" v-model="aform.num"></el-input>
                </el-form-item>
                <el-form-item label="备注">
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
                rules: {
                    startTime: [
                        { required: true, message: '请输入入住时间', trigger: 'blur' }
                    ],
                    endTime: [
                        { required: true, message: '请输入离店时间', trigger: 'blur' }
                    ],
                    num: [
                        { required: true, message: '请输入入住人数', trigger: 'blur' }
                    ]
                },
            };
        },
        created() {
            this.id = this.$route.query.id;
            this.getData();
            this.user = this.common.getUserInfo('userInfo');
            this.validateStatus();
        },
        methods: {
             validateStatus(){
                if(this.user){
                    this.$axios.get('/api/hotelOrder/isHotel?hid='+ this.id+"&uid="+this.user.id).then(res => {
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
                this.$refs[formName].validate((valid) => {
                    if (valid) {
                        debugger
                        this.aform.no = Date.parse(new Date().toString());
                        this.aform.hid = this.id;
                        console.log(this.user)
                        this.aform.uid = this.user.id;
                        this.DateDiff(this.aform.startTime[0],this.aform.startTime[1]);
                        this.aform.money = this.obj.money*this.aform.days;
                        this.aform.endTime = this.aform.startTime[1];
                        this.aform.startTime = this.aform.startTime[0];
                        console.log(this.aform)
                        this.$axios.post('/api/hotelOrder/add', this.aform).then(res => {
                            if(res.data == '200'){
                                this.$message.success("预订成功");
                                this.addVisible = false;
                                this.flag = true;
                            }else{
                                this.$message.warning("预订失败");
                            }
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }
                });
            },
            getData() {
                this.$axios.get('/api/hotel/selectOne?id='+this.id).then(res => {
                    this.obj = res.data;
                });
            },
            //计算日期间隔天数
            DateDiff(sDate1, sDate2){    //sDate1和sDate2是2006-12-18格式  
                    var  aDate,  oDate1,  oDate2,  iDays  
                    aDate   =  sDate1.split("-")  
                    oDate1 = new Date(aDate[0] , aDate[1] ,aDate[2])    //转换为12-18-2006格式  
                    aDate   =  sDate2.split("-")  
                    oDate2 = new Date(aDate[0] , aDate[1] , aDate[2])  
                    iDays   =  parseInt(Math.abs(oDate1  -  oDate2)  /  1000  /  60  /  60  /24)    //把相差的毫秒数转换为天数  
                    this.aform.days = iDays;
            },

        }
    }
</script>

<style scoped>
     .details-info {
         width: 100%;
        padding: 20px 50px;
    }
    .details-info-title {
       font-size: 40px;
        font-weight: 600;
        margin: 25px 0;
    }
    .details-info-main {
        font-size: 17px;
        color: #121212;
        line-height: 160%;
    }
     .details-info-info {
      font-size: 16px;
        margin: 20p 0;
        color: darkgrey;
    }
    .info-yinng{
        width: 100%;
        height: 300px;
        background-color: beige;
        padding: 19px;
        margin: 30px 0;
    }
    /* 顶栏容器CSS END */
</style>