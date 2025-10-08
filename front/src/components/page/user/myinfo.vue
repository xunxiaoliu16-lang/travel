<template>
    <div>
        <el-container style="width: 85%;margin:70px 0px 0px auto;height: 600px;">


            <el-tabs v-model="activeName" @tab-click="handleClick" style="width: 80%;">
                <el-tab-pane label="个人信息" name="first">
                    
                    <div style="width: 50%;margin: 40px 0 0 0;">
                        <el-form ref="form" :model="form" label-width="80px">
                            <el-form-item label="用户名">
                                <el-input v-model="form.username"></el-input>
                            </el-form-item>
                            <el-form-item label="性别">
                                <el-select v-model="form.sex" placeholder="请选择性别">
                                <el-option label="男" value="男"></el-option>
                                <el-option label="女" value="女"></el-option>
                                </el-select>
                            </el-form-item>
                            <el-form-item label="姓名">
                                <el-input v-model="form.realname"></el-input>
                            </el-form-item>
                            <el-form-item label="密码">
                                <el-input v-model="form.password" type="password"></el-input>
                            </el-form-item>
                            <el-form-item label="确认密码">
                                <el-input v-model="form.passwords"  type="password"></el-input>
                            </el-form-item>
                            <el-form-item>
                                <el-button type="primary" @click="onSubmit">立即修改</el-button>
                                <el-button>取消</el-button>
                            </el-form-item>
                        </el-form>
                    </div>


                </el-tab-pane>
                <el-tab-pane label="我的收藏" name="second">


                    <el-table
                    :data="tableData1"
                    style="width: 100%;height: 410px;">
                    <el-table-column
                        prop="tgtitle"
                        label="旅游攻略"
                        >
                    </el-table-column>
                    <el-table-column
                        prop="uname"
                        label="收藏用户"
                        >
                    </el-table-column>
                    <el-table-column
                        prop="createTime"
                        label="收藏时间">
                    </el-table-column>
                    <el-table-column
                        prop="createTime"
                        label="操作">
                        <template slot-scope="scope">
                        <el-button type="warning" @click="quxiao(scope.$index, scope.row)">取消收藏</el-button>
                        </template>
                    </el-table-column>
                    </el-table>
                    <div align="center" style="margin-top: 25px;">
                        <el-pagination
                                @current-change="handleCurrentChange1"
                                :current-page="currentPage1"
                                :page-sizes="[10]"
                                :page-size="pagesize1"
                                layout="total, sizes, prev, pager, next, jumper"
                                :total="totalCount1">
                        </el-pagination>
                    </div>

                </el-tab-pane>
                <el-tab-pane label="我的酒店预订" name="third">

                    <el-table
                    :data="tableData2"
                    style="width: 100%;height: 410px;">
                    <el-table-column
                        prop="no"
                        label="订单编号"
                       >
                    </el-table-column>
                    <el-table-column
                        prop="hname"
                        label="酒店"
                        >
                    </el-table-column>
                    <el-table-column
                        prop="startTime"
                        label="入住时间">
                    </el-table-column>
                     <el-table-column
                        prop="endTime"
                        label="离店时间">
                    </el-table-column>
                     <el-table-column
                        prop="num"
                        label="入住人数">
                    </el-table-column>
                    <el-table-column
                        prop="money"
                        label="金额">
                    </el-table-column>
                    <el-table-column prop="payStatus" label="支付状态" width="100" align="center">
                        <template slot-scope="scope">
                            <span v-if="scope.row.payStatus" style="color: #009688;">已支付</span>
                            <span v-else style="color: #ff6633;">未支付</span>
                        </template>
                    </el-table-column>
                    <el-table-column
                        prop="remark"
                        label="备注">
                    </el-table-column>
                    <el-table-column fixed="right"
                        prop="createTime"
                        label="操作" width="220" align="center">
                        <template slot-scope="scope">
                        <el-button type="warning" @click="quxiaoHotel(scope.$index, scope.row)">删除订单</el-button>
                        <el-button v-if="!scope.row.payStatus" type="primary" @click="payHotel(scope.row.id, 'hotel_order', scope.row.hname, scope.row.money)">支付订单</el-button>
                        </template>
                    </el-table-column>
                    </el-table>
                    <div align="center" style="margin-top: 25px;">
                        <el-pagination
                                @current-change="handleCurrentChange2"
                                :current-page="currentPage2"
                                :page-sizes="[10]"
                                :page-size="pagesize2"
                                layout="total, sizes, prev, pager, next, jumper"
                                :total="totalCount2">
                        </el-pagination>
                    </div>

                </el-tab-pane>
                <el-tab-pane label="我的路线预订" name="fourth">


                    <el-table
                    :data="tableData3"
                    style="width: 100%;height: 410px;">
                    <el-table-column
                        prop="no"
                        label="订单编号"
                       >
                    </el-table-column>
                    <el-table-column
                        prop="rid"
                        label="旅游路线"
                        >
                        <template slot-scope="scope">
                            {{scope.row.origin}}->{{scope.row.pathway}}->{{scope.row.destination}}
                        </template>
                    </el-table-column>
                    <el-table-column
                        prop="money"
                        label="价格">
                    </el-table-column>
                    <el-table-column prop="payStatus" label="支付状态" width="100" align="center">
                        <template slot-scope="scope">
                            <span v-if="scope.row.payStatus" style="color: #009688;">已支付</span>
                            <span v-else style="color: #ff6633;">未支付</span>
                        </template>
                    </el-table-column>
                    <el-table-column
                        prop="remark"
                        label="备注">
                    </el-table-column>
                    <el-table-column fixed="right"
                        prop="createTime"
                        label="操作" width="200">
                        <template slot-scope="scope">
                        <el-button type="warning" @click="quxiaoRoute(scope.$index, scope.row)">删除订单</el-button>
                        <el-button v-if="!scope.row.payStatus" type="primary" @click="payHotel(scope.row.id, 'route_order', scope.row.destination, scope.row.money)">支付订单</el-button>
                        </template>
                    </el-table-column>
                    </el-table>
                    <div align="center" style="margin-top: 25px;">
                        <el-pagination
                                @current-change="handleCurrentChange3"
                                :current-page="currentPage3"
                                :page-sizes="[10]"
                                :page-size="pagesize3"
                                layout="total, sizes, prev, pager, next, jumper"
                                :total="totalCount3">
                        </el-pagination>
                    </div>

                </el-tab-pane>

                <el-tab-pane label="我的景点预订" name="five">


                    <el-table
                    :data="tableData4"
                    style="width: 100%;height: 410px;">
                    <el-table-column
                        prop="no"
                        label="订单编号"
                       >
                    </el-table-column>
                    <el-table-column
                        prop="sname"
                        label="景点"
                        >
                    </el-table-column>
                    <el-table-column
                        prop="money"
                        label="价格">
                    </el-table-column>
                    <el-table-column prop="payStatus" label="支付状态" width="100" align="center">
                        <template slot-scope="scope">
                            <span v-if="scope.row.payStatus" style="color: #009688;">已支付</span>
                            <span v-else-if="scope.row.money == '免费'">-</span>
                            <span v-else style="color: #ff6633;">未支付</span>
                        </template>
                    </el-table-column>
                    <el-table-column
                        prop="remark"
                        label="备注">
                    </el-table-column>
                    <el-table-column width="200" fixed="right"
                        prop="createTime"
                        label="操作">
                        <template slot-scope="scope">
                        <el-button type="warning" @click="quxiaoScence(scope.$index, scope.row)">删除订单</el-button>
                        <el-button v-if="!scope.row.payStatus && scope.row.money != '免费'" type="primary" @click="payHotel(scope.row.id, 'scene_order', scope.row.sname, scope.row.money)">支付订单</el-button>
                        </template>
                    </el-table-column>
                    </el-table>
                    <div align="center" style="margin-top: 25px;">
                        <el-pagination
                                @current-change="handleCurrentChange4"
                                :current-page="currentPage4"
                                :page-sizes="[10]"
                                :page-size="pagesize4"
                                layout="total, sizes, prev, pager, next, jumper"
                                :total="totalCount4">
                        </el-pagination>
                    </div>

                </el-tab-pane>


                <el-tab-pane label="我的留言" name="six">


                    <el-table
                    :data="tableData5"
                    style="width: 100%;height: 410px;">
                    <el-table-column
                        prop="content"
                        label="留言内容"
                       >
                    </el-table-column>
                    <el-table-column
                        prop="createTime"
                        label="留言时间">
                    </el-table-column>
                    <el-table-column
                        prop="createTime"
                        label="操作">
                        <template slot-scope="scope">
                        <el-button type="warning" @click="quxiaoMessage(scope.$index, scope.row)">删除留言</el-button>
                        </template>
                    </el-table-column>
                    </el-table>
                    <div align="center" style="margin-top: 25px;">
                        <el-pagination
                                @current-change="handleCurrentChange5"
                                :current-page="currentPage5"
                                :page-sizes="[10]"
                                :page-size="pagesize5"
                                layout="total, sizes, prev, pager, next, jumper"
                                :total="totalCount5">
                        </el-pagination>
                    </div>

                </el-tab-pane>


            </el-tabs>



        </el-container>
        
    <br>

    <!-- 支付弹出框 -->
    <el-dialog title="订单支付" :visible.sync="dialogVisible" width="340px" :before-close="handleClose" :close-on-click-modal="false" :destroy-on-close="true">
        <div v-loading="payLoading">
            <img :src="payUrl" alt="无效" style="width: 300px;"/>
        </div>
        <div style="text-align: center; margin-top: 10px;">使用支付宝扫一扫</div>
        <span slot="footer" class="dialog-footer">
            <el-button @click="dialogVisible = false">取 消</el-button>
            <el-button type="primary" @click="confirmPay">已支付</el-button>
        </span>
    </el-dialog>
</div>
</template>
<script>
    import QRCode from 'qrcode';
    export default {
        data() {
            return {
                payLoading: false,
                dialogVisible:false,
                payData: {},
                payUrl: null,
                form: { },
                activeName: 'first',
                password:'',
                tableData1: [],
                pagesize1: 10,
                currentPage1: 1,
                totalCount1: 0,
                tableData2: [],
                pagesize2: 10,
                currentPage2: 1,
                totalCount2: 0,
                tableData3: [],
                pagesize3: 10,
                currentPage3: 1,
                totalCount3: 0,
                tableData4: [],
                pagesize4: 10,
                currentPage4: 1,
                totalCount4: 0,
                tableData5: [],
                pagesize5: 10,
                currentPage5: 1,
                totalCount5: 0,
            };
        },
         created() {
            this.activeName = this.$route.query.type;
            this.form = this.common.getUserInfo('userInfo');
            this.password = this.form.password;
            this.form.password = '';
            this.getDataStar();
            this.getDataHotel();
            this.getDataRoute();
            this.getDataScence();
            this.getDataMessage();
        },
        methods: {
            onSubmit() {
                if(this.form.password!=this.password){
                     this.$message.error('原密码错误');
                     return false;
                }
                this.$axios.post('/api/user/editInfo', this.form).then(res => {
                    if (res.data.code == 200) {
                        this.$message.success(res.data.msg);
                        this.common.set('userInfo',JSON.stringify(res.data.data));
                        this.common.set('type',"02");
                        this.form = res.data.data;
                        this.password = this.form.password;
                        this.form.password = '';

                    } else{
                        this.$message.error(res.data.msg);
                    }
                })
            },
            handleClick(tab, event) {
                console.log(tab, event);
            },
             // 取消收藏
            quxiao(index, row) {
                this.$confirm('确定要取消吗？', '提示', {
                    type: 'warning'
                }).then(() => {
                        this.$axios.get('/api/stars/deleteById?id=' + row.id).then(res => {
                            this.$message.success('取消成功');
                            this.getDataStar();
                        });
                    }).catch(() => {
                });
            },
            quxiaoHotel(index, row) {
                this.$confirm('确定要删除吗？', '提示', {
                    type: 'warning'
                }).then(() => {
                        this.$axios.get('/api/hotelOrder/deleteById?id=' + row.id).then(res => {
                            this.$message.success('删除成功');
                            this.getDataHotel();
                        });
                    }).catch(() => {
                });
            },
            handleClose(){
                //关闭窗口，查询支付结果
                this.queryPay();
                setTimeout(() => {
                    this.getDataStar();
                    this.getDataHotel();
                    this.getDataRoute();
                    this.getDataScence();
                    this.getDataMessage();
                }, 1800);
                this.dialogVisible = false;
            },
            confirmPay(){
                //确认支付
                this.queryPay().then(res => {
                    if(res.data){
                        this.getDataStar();
                        this.getDataHotel();
                        this.getDataRoute();
                        this.getDataScence();
                        this.getDataMessage();
                        this.$message({
                            message: '支付成功',
                            type: 'success'
                        });
                        this.dialogVisible = false;
                    }else{
                        this.$message.error('未查询到当前支付成功订单');    
                    }
                }).catch(e => {
                    this.$message.error('支付订单异常');
                });
            },
            queryPay(){
                return new Promise((resolve, reject) => {
                    this.$axios.get('/api/hotelOrder/getOrderPayStatus/'+this.payData.outTradeNo+'/'+this.payData.id + '/'+this.payData.name).then(res => {
                        resolve(res);
                    }).catch(e => {
                        reject(e);
                    })
                });
            },
            payHotel(id, dataName, name, money){
                //调用支付后台
                this.payLoading = true;
                this.dialogVisible = true;
                let param = {name:name, money: money};
                this.$axios.post('/api/hotelOrder/payOrder', param).then(res => {
                    this.payData = res.data.data;
                    this.payData['id'] = id;
                    this.payData['name'] = dataName;
                    QRCode.toDataURL(this.payData.qrCode,{
                        color: {
                            dark:"#000000",
                            light:"#F2F2F2"
                        }
                    }).then((url) => {
                        // 获取到url后即可在页面使用--二维码图片
                        this.payUrl = url;
                        this.payLoading = false;
                    }).catch((e) => {
                        this.$message.error('生成支付二维码时异常');
                        this.dialogVisible = false;
                    });
                }).catch(e => {
                    this.$message.error('支付时出现异常');
                    this.dialogVisible = false;
                })
            },
            quxiaoRoute(index, row) {
                this.$confirm('确定要删除吗？', '提示', {
                    type: 'warning'
                }).then(() => {
                        this.$axios.get('/api/routeOrder/deleteById?id=' + row.id).then(res => {
                            this.$message.success('删除成功');
                            this.getDataRoute();
                        });
                    }).catch(() => {
                });
            },
            quxiaoScence(index, row) {
                this.$confirm('确定要删除吗？', '提示', {
                    type: 'warning'
                }).then(() => {
                        this.$axios.get('/api/sceneOrder/deleteById?id=' + row.id).then(res => {
                            this.$message.success('删除成功');
                            this.getDataScence();
                        });
                    }).catch(() => {
                });
            },
            quxiaoMessage(index, row) {
                this.$confirm('确定要删除吗？', '提示', {
                    type: 'warning'
                }).then(() => {
                        this.$axios.get('/api/message/deleteById?id=' + row.id).then(res => {
                            this.$message.success('删除成功');
                            this.getDataMessage();
                        });
                    }).catch(() => {
                });
            },
            //页码变更
            handleCurrentChange1: function(val) {
                this.currentPage1 = val;
                this.getDataStar();
            },
            handleCurrentChange2: function(val) {
                this.currentPage2 = val;
                this.getDataHotel();
            },
            handleCurrentChange3: function(val) {
                this.currentPage3 = val;
                this.getDataRoute();
            },
            handleCurrentChange4: function(val) {
                this.currentPage4 = val;
                this.getDataScence();
            },
            handleCurrentChange5: function(val) {
                this.currentPage5 = val;
                this.getDataMessage();
            },
            //数据来源
            getDataStar() {
                var param = {
                    currentPage: this.currentPage1, //页码
                    pagesize: this.pagesize1,  //每页显示的记录数
                    uid: this.form.id  //查询条件
                };
                this.$axios.post('/api/stars/selectAll',param).then(res => {
                    this.tableData1 = res.data.list;
                    this.totalCount1 = res.data.total;
                });
            },
            getDataHotel() {
                var param = {
                    currentPage: this.currentPage2, //页码
                    pagesize: this.pagesize2,  //每页显示的记录数
                    uid: this.form.id  //查询条件
                };
                this.$axios.post('/api/hotelOrder/selectAll',param).then(res => {
                    this.tableData2 = res.data.list;
                    this.totalCount2 = res.data.total;
                });
            },
            getDataRoute() {
                var param = {
                    currentPage: this.currentPage3, //页码
                    pagesize: this.pagesize3,  //每页显示的记录数
                    uid: this.form.id  //查询条件
                };
                this.$axios.post('/api/routeOrder/selectAll',param).then(res => {
                    this.tableData3 = res.data.list;
                    this.totalCount3 = res.data.total;
                });
            },
            getDataScence() {
                var param = {
                    currentPage: this.currentPage4, //页码
                    pagesize: this.pagesize4,  //每页显示的记录数
                    uid: this.form.id  //查询条件
                };
                this.$axios.post('/api/sceneOrder/selectAll',param).then(res => {
                    this.tableData4 = res.data.list;
                    this.totalCount4 = res.data.total;
                });
            },
            getDataMessage(){
                var param = {
                    currentPage: this.currentPage5, //页码
                    pagesize: this.pagesize5,  //每页显示的记录数
                    uid: this.form.id  //查询条件
                };
                this.$axios.post('/api/message/selectAll',param).then(res => {
                    this.tableData5 = res.data.list;
                    this.totalCount5 = res.data.total;
                });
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