<template>
    <div>
        <div class="crumbs">
            <el-breadcrumb separator="/">
                <el-breadcrumb-item>
                    <i class="el-icon-lx-cascades"></i> 酒店信息管理
                </el-breadcrumb-item>
            </el-breadcrumb>
        </div>
        <div class="container">
            <div class="handle-box">
                <el-input v-model="query.key" placeholder="请输入酒店名称" class="handle-input mr10"></el-input>
                <el-button type="primary" icon="el-icon-search" @click="handleSearch">查询</el-button>
                <el-button type="primary" @click="handleAdd" icon="el-icon-plus" >添加</el-button>
            </div>
            <el-table :data="tableData" border class="table" ref="multipleTable" header-cell-class-name="table-header" @selection-change="handleSelectionChange">
                <el-table-column type="selection" width="55" align="center"></el-table-column>
                <el-table-column prop="image" label="图片" align="center">
                     <template slot-scope="scope">
                        <img style="width: 60px;" :src="scope.row.image" />
                    </template>
                </el-table-column>
                <el-table-column prop="type" label="酒店类型" align="center"></el-table-column>
                <el-table-column prop="theme" label="主题" align="center"></el-table-column>
                <el-table-column prop="name" label="酒店名称" align="center"></el-table-column>
                <el-table-column prop="money" label="价格" align="center"></el-table-column>
                <el-table-column prop="intro" label="简介" align="center"></el-table-column>
                <el-table-column prop="score" label="评分" align="center"></el-table-column>
                <el-table-column prop="address" label="地址" align="center"></el-table-column>
                <el-table-column prop="createTime" label="发布时间"  width="160" align="center"></el-table-column>
                <el-table-column label="操作" align="center" width="200" >
                    <template slot-scope="scope">
                        <el-button  type="primary" icon="el-icon-edit" @click="handleEdit(scope.$index, scope.row)">编辑</el-button>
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

        <!-- 编辑弹出框 -->
        <el-dialog title="酒店信息编辑" :visible.sync="editVisible" width="60%">
            <el-form ref="ruleForm" :model="eform" :rules="rules" label-width="90px">
                <el-form-item label="图片" prop="image">
                   <el-upload
                            class="avatar-uploader"
                            action="mty"
                            :show-file-list="false"
                            :http-request="httpRequest">
                        <img v-if="imageUrl" :src="imageUrl" class="avatar">
                        <i v-else class="el-icon-plus avatar-uploader-icon"></i>
                    </el-upload>
                     <el-input type="hidden" v-model="eform.image"></el-input>
                </el-form-item>
                <el-row>
                <el-col :span="12">
                    <el-form-item label="酒店类型" prop="type">
                         <el-select v-model="eform.type" placeholder="请选择类型" @change="themeChange">
                        <el-option label="主题酒店" value="主题酒店"></el-option>
                        <el-option label="特价酒店" value="特价酒店"></el-option>
                        </el-select>
                     </el-form-item>
                </el-col>
                <el-col :span="12">
                      <el-form-item label="主题" v-show="themeflag" prop="theme">
                    <el-input v-model="eform.theme"></el-input>
                     </el-form-item>
                </el-col>
                </el-row>
                <el-row>
                <el-col :span="12">
                   <el-form-item label="酒店名称" prop="name">
                    <el-input v-model="eform.name"></el-input>
                </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="价格" prop="money">
                    <el-input v-model="eform.money"></el-input>
                </el-form-item>
                </el-col>
                </el-row>
                <el-row>
                <el-col :span="12">
                     <el-form-item label="简介" prop="intro">
                    <el-input v-model="eform.intro"></el-input>
                </el-form-item>
                </el-col>
                <el-col :span="12">
                      <el-form-item label="评分" prop="score">
                    <el-input v-model="eform.score"></el-input>
                </el-form-item>
                </el-col>
                </el-row>
                  <el-form-item label="地址" prop="address">
                    <el-input v-model="eform.address"></el-input>
                </el-form-item>
                 <el-card style="height: 610px;">
                    <quill-editor v-model="eform.detail" ref="myQuillEditor" style="height: 500px;" :options="editorOption">
                    </quill-editor>
                </el-card>

               
            </el-form>
            <span slot="footer" class="dialog-footer">
                <el-button @click="editVisible = false">取 消</el-button>
                <el-button type="primary" @click="saveEdit('ruleForm')">确 定</el-button>
            </span>
        </el-dialog>


        <!-- 添加弹出框 -->
        <el-dialog title="酒店信息添加" :visible.sync="addVisible" width="60%">
            <el-form ref="ruleForm" :model="aform" :rules="rules" label-width="90px">
               <el-form-item label="图片" prop="image">
                   <el-upload
                            class="avatar-uploader"
                            action="mty"
                            :show-file-list="false"
                            :http-request="httpRequest">
                        <img v-if="imageUrl" :src="imageUrl" class="avatar">
                        <i v-else class="el-icon-plus avatar-uploader-icon"></i>
                    </el-upload>
                     <el-input type="hidden" v-model="aform.image"></el-input>
                </el-form-item>
                
                <el-row>
                <el-col :span="12">
                       <el-form-item label="酒店类型" prop="type" >
                         <el-select v-model="aform.type" placeholder="请选择类型" @change="themeChange">
                        <el-option label="主题酒店" value="主题酒店"></el-option>
                        <el-option label="特价酒店" value="特价酒店"></el-option>
                        </el-select>
                     </el-form-item>
                </el-col>
                <el-col :span="12">
                     <el-form-item label="主题" v-show="themeflag" prop="theme">
                    <el-input v-model="aform.theme"></el-input>
                     </el-form-item>
                </el-col>
                </el-row>
               
                <el-row>
                <el-col :span="12">
                  <el-form-item label="酒店名称" prop="name">
                    <el-input v-model="aform.name"></el-input>
                </el-form-item>
                </el-col>
                <el-col :span="12">
                   <el-form-item label="价格" prop="money">
                    <el-input v-model="aform.money"></el-input>
                </el-form-item>
                </el-col>
                </el-row>
               
                <el-row>
                <el-col :span="12">
                 <el-form-item label="简介" prop="intro">
                    <el-input v-model="aform.intro"></el-input>
                </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="评分" prop="score">
                    <el-input v-model="aform.score"></el-input>
                </el-form-item>
                </el-col>
                </el-row>
                
                <el-form-item label="地址" prop="address">
                    <el-input v-model="aform.address"></el-input>
                </el-form-item>
                 <el-card style="height: 610px;">
                    <quill-editor v-model="aform.detail" ref="myQuillEditor" style="height: 500px;" :options="editorOption">
                    </quill-editor>
                </el-card>
            </el-form>
            <span slot="footer" class="dialog-footer">
                <el-button @click="addVisible = false">取 消</el-button>
                <el-button type="primary" @click="saveAdd('ruleForm')">确 定</el-button>
            </span>
        </el-dialog>

    </div>
</template>

<script>
     import { quillEditor,Quill} from 'vue-quill-editor'
    import { container, ImageExtend, QuillWatch } from "quill-image-super-solution-module";
    Quill.register("modules/ImageExtend", ImageExtend);
    import 'quill/dist/quill.core.css'
    import 'quill/dist/quill.snow.css'
    import 'quill/dist/quill.bubble.css'
    export default {
        components: {
               quillEditor
            },
        data() {
            return {
                imageUrl: '',//图片路径
                query: {
                    key: ''
                },
                themeflag:false,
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
                    type: [
                        { required: true, message: '请输入酒店类型', trigger: 'blur' }
                    ],
                    name: [
                        { required: true, message: '请输入酒店名称', trigger: 'blur' }
                    ],
                    money: [
                        { required: true, message: '请输入价格', trigger: 'blur' }
                    ],
                    intro: [
                        { required: true, message: '请输入简介', trigger: 'blur' }
                    ],
                    score: [
                        { required: true, message: '请输入评分', trigger: 'blur' }
                    ],
                    detail: [
                        { required: true, message: '请输入详情', trigger: 'blur' }
                    ],
                    address: [
                        { required: true, message: '请输入地址', trigger: 'blur' }
                    ],
                },
                 // 富文本框参数设置开始
                editorOption: {
                    modules: {
                        ImageExtend: {
                            // 图片参数名
                            name: "file",
                            // 服务器地址, 如果action为空，则采用base64插入图片 
                            action: "/api/file/imgUpload", 
                            // 可选 可上传的图片格式 
                            accept: "image/jpg, image/png, image/gif, image/jpeg, image/bmp, image/x-icon", 
                            // response 为一个函数用来获取服务器返回的具体图片地址
                            response: (res) => {
                                return res.url;
                            }
                        },
                        toolbar: {
                            // container为工具栏，此次引入了全部工具栏，也可自行配置
                            container: container, 
                            handlers: {
                                image: function() {
                                    // 劫持原来的图片点击按钮事件
                                    QuillWatch.emit(this.quill.id);
                                },
                            },
                        },
                    },
                },
                // 富文本框参数设置结束
            };
        },
        created() {
            this.getData();
        },
        methods: {
            themeChange(event, item){
                if(event=='主题酒店'){
                    this.themeflag = true;
                }else{
                     this.themeflag = false;
                }
            },
             //实现图片上传功能
            httpRequest(item) {
                //验证图片格式大小信息
                const isJPG = item.file.type == 'image/jpeg' || item.file.type == 'image/png' || item.file.type == 'image/jpg';
                const isLt2M = item.file.size / 1024 / 1024 < 2;
                if (!isJPG) {
                    this.$message.error('上传图片只能是 JPG 或 PNG 格式!');
                }
                if (!isLt2M) {
                    this.$message.error('上传图片大小不能超过 2MB!');
                }
                //图片格式大小信息没问题 执行上传图片的方法
                if (isJPG && isLt2M == true) {
                    // post上传图片
                    let App = this;
                    //定义FormData对象 存储文件
                    let mf = new FormData();
                    //将图片文件放入mf
                    mf.append('file', item.file);
                    this.$axios.post('/api/file/imgUpload',mf).then(res => {
                        if (res.data.result == "true") {
                            this.$message.success({
                                title: '温馨提示：',
                                message: res.data.message,
                            });
                            //将临时文件路径赋值给显示图片路径（前端显示的图片）
                            App.imageUrl =res.data.imgUrl;
                            //将后台传来的数据库图片路径赋值给对象的图片路径
                            App.aform.image = res.data.imgUrl;
                            App.eform.image = res.data.imgUrl;
                        } else {
                            this.$message.error({
                                title: '温馨提示：',
                                message: res.data.message,
                            });
                        }
                    });
                }
            },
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
                    name: this.query.key  //查询条件
                };
                this.$axios.post('/api/hotel/selectAll',param).then(res => {
                    this.tableData = res.data.list;
                    this.totalCount = res.data.total;
                });
            },
            // 触发搜索按钮
            handleSearch() {
                this.getData();
            },
            // 删除操作
            handleDelete(index, row) {
                this.$confirm('确定要删除吗？', '提示', {
                    type: 'warning'
                }).then(() => {
                        this.$axios.get('/api/hotel/deleteById?id=' + row.id).then(res => {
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
                        this.$axios.get('/api/hotel/deleteById?id=' + this.multipleSelection[i].id).then(res => {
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
                if(this.eform.type=='主题酒店'){
                    this.themeflag = true;
                }
                 this.imageUrl = this.eform.image;
                this.editVisible = true;
            },
            // 保存编辑
            saveEdit(formName) {
                debugger
                this.$refs[formName].validate((valid) => {
                    if (valid) {
                        this.editVisible = false;
                        if(this.eform.type=='特价酒店'){
                            this.eform.theme = '';
                        }
                        this.$axios.post('/api/hotel/edit', this.eform).then(res => {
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
                  this.imageUrl = '';
                this.aform = {};
            },
            // 保存添加
            saveAdd(formName) {
                this.$refs[formName].validate((valid) => {
                    if (valid) {
                        this.$axios.post('/api/hotel/add', this.aform).then(res => {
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
     .avatar-uploader {
        margin-top: 10px;
        border: 1px dashed #d9d9d9;
        border-radius: 6px;
        cursor: pointer;
        position: relative;
        overflow: hidden;
        width: 100px;
        height: 100px;
    }

    .avatar-uploader:hover {
        border-color: #409EFF;
    }

    .avatar {
        width: 100px;
        height: 100px;
        display: flex;
    }
</style>
