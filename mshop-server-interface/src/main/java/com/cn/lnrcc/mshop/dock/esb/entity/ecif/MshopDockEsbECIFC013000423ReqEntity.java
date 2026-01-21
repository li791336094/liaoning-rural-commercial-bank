package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000423-预留手机号使用个数查询V1.0.xlsx
 */
public class MshopDockEsbECIFC013000423ReqEntity extends MshopDockEsbECIFCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 核查手机号 */
    private String Phone = null;

	/**
	 * @return 核查手机号
	 */
	public String getPhone() {
		return this.Phone;
	}

	/**
	 * @param 核查手机号
	 */
	public void setPhone(String Phone) {
		this.Phone = Phone;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC013000423ReqEntityMap() {

		Map<String, Object> mshopDockEsbECIFC013000423ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000423ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000423ReqEntityMapAppHead = super.getMshopDockEsbECIFCommonReqEntityMap();
        if (mshopDockEsbECIFC013000423ReqEntityMapAppHead != null) {
            mshopDockEsbECIFC013000423ReqEntityMapBody.put("AppHead", mshopDockEsbECIFC013000423ReqEntityMapAppHead);
        }
        // 核查手机号
        mshopDockEsbECIFC013000423ReqEntityMapBody.put("Phone", this.Phone);
        mshopDockEsbECIFC013000423ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbECIFC013000423ReqEntityMap.put("Body", mshopDockEsbECIFC013000423ReqEntityMapBody);
		return mshopDockEsbECIFC013000423ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000423ReqEntityMap(Map<String, Object> mshopDockEsbECIFC013000423ReqEntityMap) {

        Map<String, Object> mshopDockEsbECIFC013000423ReqEntityMapHead = (Map<String, Object>) mshopDockEsbECIFC013000423ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbECIFC013000423ReqEntityMapBody = (Map<String, Object>) mshopDockEsbECIFC013000423ReqEntityMap.get("Body");
        if (mshopDockEsbECIFC013000423ReqEntityMapHead != null
        		&& !mshopDockEsbECIFC013000423ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbECIFC013000423ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbECIFC013000423ReqEntityMapHead);
        }
        if (mshopDockEsbECIFC013000423ReqEntityMapBody == null
        		|| mshopDockEsbECIFC013000423ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbECIFC013000423ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbECIFC013000423ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbECIFC013000423ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbECIFC013000423ReqEntityMapAppHead != null) {
            super.setMshopDockEsbECIFCommonReqEntityMap(mshopDockEsbECIFC013000423ReqEntityMapAppHead);
        }
        // 核查手机号
        this.Phone = (String) mshopDockEsbECIFC013000423ReqEntityMapBody.get("Phone");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Phone)) {
            super.setMessage("该请求参数Phone为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Phone) && this.Phone.length() > 40) {
            super.setMessage("该请求参数Phone:[" + this.Phone + "]超过规定最大长度（40位）！");
            return false;
        }
		return true;
	}

}
