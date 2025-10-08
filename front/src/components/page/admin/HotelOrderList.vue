<template>
    <div>
        <div class="crumbs">
            <el-breadcrumb separator="/">
                <el-breadcrumb-item>
                    <i class="el-icon-lx-cascades"></i> 酒店预订管理
                </el-breadcrumb-item>
            </el-breadcrumb>
        </div>
        <div class="container">
            <div class="handle-box">
                <el-input v-model="query.key" placeholder="请输入订单编号" class="handle-input mr10"></el-input>
                <el-button type="primary" icon="el-icon-search" @click="handleSearch">查询</el-button>
            </div>
            <el-table :data="tableData" border class="table" ref="multipleTable" header-cell-class-name="table-header" @selection-change="handleSelectionChange">
                <el-table-column type="selection" width="55" align="center"></el-table-column>
                <el-table-column prop="no" label="订单编号" align="center"></el-table-column>
                <el-table-column prop="hname" label="酒店" align="center"></el-table-column>
                <el-table-column prop="startTime" label="入住时间" align="center"></el-table-column>
                <el-table-column prop="endTime" label="离店时间" align="center"></el-table-column>
                <el-table-column prop="num" label="入住人数" align="center"></el-table-column>
                <el-table-column prop="uname" label="预订人" align="center"></el-table-column>
                <el-table-column prop="money" label="总价" align="center"></el-table-column>
                <el-table-column prop="payStatus" label="支付状态" align="center">
                    <template slot-scope="scope">
                        <span v-if="scope.row.payStatus" style="color: aqua;">已支付</span>
                        <span v-else style="color: #ff6633;">未支付</span>
                    </template>
                </el-table-column>
                <el-table-column prop="remark" label="备注" align="center"></el-table-column>
                <el-table-column prop="createTime" label="下单时间"  width="160" align="center"></el-table-column>
                <el-table-column label="操作" align="center" width="200" >
                    <template slot-scope="scope">
                        <el-button type="danger" icon="el-icon-delete" @click="handleDelete(scope.$index, scope.row)">删除</el-button>
                    </template>
                </el-table-column>
            </el-table>

            <div align="center">
                <el-pagination
                        @size-change="handleSizeChange"
                        @current-change="handleCurrentChange"
                        :current-page="currentPage"
                        :page-sizes="[10, 20, 30, 40]"
                        :page-size="pagesize"
                        layout="total, sizes, prev, pager, next, jumper"
                        :total="totalCount">
                </el-pagination>
            </div>
        </div>


    </div>
</template>

<script>
    export default {
        data() {
            return {
                query: {
                    key: ''
                },
                tableData: [],
                multipleSelection: [],
                delList: [],
                editVisible: false,
                addVisible: false,
                eform: {},
                aform: {},
                pagesize: 10,
                currentPage: 1,
                totalCount: 0,
                rules: {
                    no: [
                        { required: true, message: '请输入订单编号', trigger: 'blur' }
                    ],
                    hid: [
                        { required: true, message: '请输入酒店', trigger: 'blur' }
                    ],
                    startTime: [
                        { required: true, message: '请输入入住时间', trigger: 'blur' }
                    ],
                    endTime: [
                        { required: true, message: '请输入离店时间', trigger: 'blur' }
                    ],
                    num: [
                        { required: true, message: '请输入入住人数', trigger: 'blur' }
                    ],
                    uid: [
                        { required: true, message: '请输入预订人', trigger: 'blur' }
                    ],
                    money: [
                        { required: true, message: '请输入总价', trigger: 'blur' }
                    ],
                    remark: [
                        { required: true, message: '请输入备注', trigger: 'blur' }
                    ],
                },
            };
        },
        created() {
            this.getData();
        },
        methods: {
            //每页显示数据量变更
            handleSizeChange: function(val) {
                this.pagesize = val;
                this.getData();
            },
            //页码变更
            handleCurrentChange: function(val) {
                this.currentPage = val;
                this.getData();
            },
            //数据来源
            getData() {
                var param = {
                    currentPage: this.currentPage, //页码
                    pagesize: this.pagesize,  //每页显示的记录数
                    no: this.query.key  //查询条件
                };
                this.$axios.post('/api/hotelOrder/selectAll',param).then(res => {
                    this.tableData = res.data.list;
                    this.totalCount = res.data.total;
                });
                this.exportInfo();
            },
            // 触发搜索按钮
            handleSearch() {
                this.getData();
            },
            exportInfo(){
                this.$axios.post('/api/hotelOrder/downExcel').then(res => {
                    this.json_data = res.data;
                })
            },
            // 删除操作
            handleDelete(index, row) {
                this.$confirm('确定要删除吗？', '提示', {
                    type: 'warning'
                }).then(() => {
                        this.$axios.get('/api/hotelOrder/deleteById?id=' + row.id).then(res => {
                            this.$message.success('删除成功');
                            this.tableData.splice(index, 1);
                            this.getData();
                        });
                    }).catch(() => {
                });
            },
            // 多选操作
            handleSelectionChange(val) {
                this.multipleSelection = val;
            },
            // 多选删除
            delAllSelection() {
                const length = this.multipleSelection.length;
                if(length == 0){
                    this.$message.warning('请至少一条选择数据');
                }else{
                    this.delList = this.delList.concat(this.multipleSelection);
                    for (let i = 0; i < length; i++) {
                        this.$axios.get('/api/hotelOrder/deleteById?id=' + this.multipleSelection[i].id).then(res => {
                      });
                    }
                    this.$message.success('删除成功');
                    this.multipleSelection = [];
                    this.getData();
                }
            },
            // 编辑操作
            handleEdit(index, row) {
                this.eform = JSON.parse(JSON.stringify(row));
                this.editVisible = true;
            },
            // 保存编辑
            saveEdit(formName) {
                this.$refs[formName].validate((valid) => {
                    if (valid) {
                        this.editVisible = false;
                        this.$axios.post('/api/hotelOrder/edit', this.eform).then(res => {
                            if(res.data == '200'){
                                this.$message.success("修改成功");
                                this.getData();
                            }else{
                                this.$message.warning("修改失败");
                            }
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }
                });
            },
            // 添加
            handleAdd() {
                this.addVisible = true;
                this.aform = {};
            },
            // 保存添加
            saveAdd(formName) {
                this.$refs[formName].validate((valid) => {
                    if (valid) {
                        this.$axios.post('/api/hotelOrder/add', this.aform).then(res => {
                            if(res.data == '200'){
                                this.$message.success("添加成功");
                                this.addVisible = false;
                                this.getData();
                            }else{
                                this.$message.warning("添加失败");
                            }
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }
                });
            }
        }
    };
</script>

<style scoped>
    .handle-box {
        margin-bottom: 20px;
    }
    .handle-input {
        width: 300px;
        display: inline-block;
    }
    .table {
        width: 100%;
        font-size: 14px;
    }
    .mr10 {
        margin-right: 10px;
    }
    .table-td-thumb {
        display: block;
        margin: auto;
        width: 40px;
        height: 40px;
    }
</style>
