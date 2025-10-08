package com.mty.travel.controller;

import com.alibaba.fastjson.JSONObject;
import com.alipay.easysdk.factory.Factory;
import com.alipay.easysdk.kernel.Config;
import com.alipay.easysdk.kernel.util.ResponseChecker;
import com.alipay.easysdk.payment.common.Client;
import com.alipay.easysdk.payment.common.models.AlipayTradeQueryResponse;
import com.alipay.easysdk.payment.facetoface.models.AlipayTradePrecreateResponse;
import com.mty.travel.entity.PayModel;
import com.mty.travel.entity.Stars;
import org.springframework.beans.factory.annotation.Autowired;
import com.mty.travel.entity.HotelOrder;
import com.mty.travel.entity.ParamQuery;
import com.mty.travel.service.HotelOrderService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;
import java.util.UUID;

import static org.apache.tomcat.jni.SSL.getOptions;

/**
 * @description: 酒店预订控制层
 * @author: mty
 */
@RestController
@RequestMapping("hotelOrder")
public class HotelOrderController {

    // 依赖注入
    @Autowired
    private HotelOrderService hotelOrderService;

    /**
     * 分页查询
     */
    @PostMapping("selectAll")
    public PageInfo<HotelOrder> selectAll(@RequestBody Map<String,String> mp) {
        PageHelper.startPage(Integer.parseInt(mp.get("currentPage").toString()), Integer.parseInt(mp.get("pagesize").toString()));
        List<HotelOrder> list = hotelOrderService.queryAllByLimit(mp);
        PageInfo<HotelOrder> pageInfo = new PageInfo<HotelOrder>(list);
        return pageInfo;
    }

    /**
     * 修改
     */
    @RequestMapping("edit")
    public String edit(@RequestBody HotelOrder hotelOrder) {
        try {
            hotelOrderService.update(hotelOrder);
            return "200";
        }catch (Exception e){
            e.printStackTrace();
            return "201";
        }
    }

    /**
     * 新增
     */
    @RequestMapping("add")
    public String add(@RequestBody HotelOrder hotelOrder) {
        try {
            Date date = new Date();
            hotelOrder.setCreateTime(date);
            hotelOrderService.insert(hotelOrder);
            return "200";
        }catch (Exception e){
            e.printStackTrace();
            return "201";
        }
    }


    /**
     * 判端是否已经预订
     */
    @GetMapping("isHotel")
    public List<HotelOrder> isHotel(String hid, String uid) {
        List<HotelOrder> hotelOrders = new ArrayList<>();
        try {
            HotelOrder hotelOrder = new HotelOrder();
            hotelOrder.setHid(hid);
            hotelOrder.setUid(uid);
            hotelOrders = hotelOrderService.queryCondition(hotelOrder);
            return hotelOrders;
        }catch (Exception e){
            e.printStackTrace();
            return hotelOrders;
        }
    }



    /**
     * 通过主键查询单条数据
     */
    @GetMapping("selectOne")
    public HotelOrder selectOne(Integer id) {
        return hotelOrderService.queryById(id);
    }


    /**
     * 通过主键删除数据
     */
    @GetMapping("deleteById")
    public String deleteById(Integer id) {
        try {
            hotelOrderService.deleteById(id);
            return "200";
        }catch (Exception e){
            e.printStackTrace();
            return "201";
        }
    }


    /**
     * 导出excel
     */
    @RequestMapping("/downExcel")
    public List<HotelOrder> downExcel(){
        HotelOrder hotelOrder = new HotelOrder();
        return hotelOrderService.queryCondition(hotelOrder);
    }

    /**
     * 查询账单
     * 返回 True已支付， 否则未支付
     * */
    @GetMapping("/getOrderPayStatus/{outTradeNo}/{id}/{name}")
    public Boolean getOrderPayStatus(@PathVariable("outTradeNo") String outTradeNo, @PathVariable("id") Integer id, @PathVariable("name")String name) {
        //查询交易
        try {
            AlipayTradeQueryResponse response = new Client(Factory.Payment.FaceToFace()._kernel).query(outTradeNo);
            if ("TRADE_SUCCESS".equals(response.getTradeStatus())){
                //支付成功, 修改支付状态
                hotelOrderService.updatePayStatus(id, 1, name);
                return true;
            }
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
        return false;
    }

    /**
     * 酒店支付订单
     * */
    @PostMapping("/payOrder")
    public JSONObject payOrder(@RequestBody PayModel payModel) {
        JSONObject jsonObject = new JSONObject();
        try {
            // 2. 发起API调用（以创建当面付收款二维码为例）
            String uuid = UUID.randomUUID().toString().replace("-", "");
            AlipayTradePrecreateResponse response = Factory.Payment.FaceToFace()
                    .preCreate(payModel.getName(), uuid, payModel.getMoney());
            // 3. 处理响应或异常
            if (ResponseChecker.success(response)) {
                System.out.println("调用成功");
                jsonObject.put("data", response);
            } else {
                System.err.println("调用失败，原因：" + response.msg + "，" + response.subMsg);
            }
        } catch (Exception e) {
            System.err.println("调用遭遇异常，原因：" + e.getMessage());
            throw new RuntimeException(e.getMessage(), e);
        }
        return jsonObject;
    }

}
