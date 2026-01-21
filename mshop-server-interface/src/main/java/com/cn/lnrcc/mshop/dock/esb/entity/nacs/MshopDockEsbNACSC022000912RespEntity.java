package com.cn.lnrcc.mshop.dock.esb.entity.nacs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--开户方签约--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022000912-开户方签约V1.1.xlsx
 */
public class MshopDockEsbNACSC022000912RespEntity extends MshopDockEsbNACSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 查询状态 */
    private String orderState = null;

    /** 签约跳转url */
    private String bindUrl = null;

    /** 返回码 */
    private String retCd = null;

    /** 返回信息 */
    private String retMsg = null;

	/**
	 * @return 查询状态
	 */
	public String getOrderState() {
		return this.orderState;
	}

	/**
	 * @param 查询状态
	 */
	public void setOrderState(String orderState) {
		this.orderState = orderState;
	}

	/**
	 * @return 签约跳转url
	 */
	public String getBindUrl() {
		return this.bindUrl;
	}

	/**
	 * @param 签约跳转url
	 */
	public void setBindUrl(String bindUrl) {
		this.bindUrl = bindUrl;
	}

	/**
	 * @return 返回码
	 */
	public String getRetCd() {
		return this.retCd;
	}

	/**
	 * @param 返回码
	 */
	public void setRetCd(String retCd) {
		this.retCd = retCd;
	}

	/**
	 * @return 返回信息
	 */
	public String getRetMsg() {
		return this.retMsg;
	}

	/**
	 * @param 返回信息
	 */
	public void setRetMsg(String retMsg) {
		this.retMsg = retMsg;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbNACSC022000912RespEntityMap() {

		Map<String, Object> mshopDockEsbNACSC022000912RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbNACSC022000912RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbNACSC022000912RespEntityMapAppHead = super.getMshopDockEsbNACSCommonRespEntityMap();
        if (mshopDockEsbNACSC022000912RespEntityMapAppHead != null
        		&& !mshopDockEsbNACSC022000912RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbNACSC022000912RespEntityMapAppHead.size() > 0) {
            mshopDockEsbNACSC022000912RespEntityMapBody.put("AppHead", mshopDockEsbNACSC022000912RespEntityMapAppHead);
        }
        // 查询状态
        if (super.isNotEmpty(this.orderState)) {
            mshopDockEsbNACSC022000912RespEntityMapBody.put("orderState", this.orderState);
        }
        // 签约跳转url
        if (super.isNotEmpty(this.bindUrl)) {
            mshopDockEsbNACSC022000912RespEntityMapBody.put("bindUrl", this.bindUrl);
        }
        // 返回码
        if (super.isNotEmpty(this.retCd)) {
            mshopDockEsbNACSC022000912RespEntityMapBody.put("retCd", this.retCd);
        }
        // 返回信息
        if (super.isNotEmpty(this.retMsg)) {
            mshopDockEsbNACSC022000912RespEntityMapBody.put("retMsg", this.retMsg);
        }
        mshopDockEsbNACSC022000912RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbNACSC022000912RespEntityMap.put("Body", mshopDockEsbNACSC022000912RespEntityMapBody);
		return mshopDockEsbNACSC022000912RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbNACSC022000912RespEntityMap(Map<String, Object> mshopDockEsbNACSC022000912RespEntityMap) {

        Map<String, Object> mshopDockEsbNACSC022000912RespEntityMapHead = (Map<String, Object>) mshopDockEsbNACSC022000912RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbNACSC022000912RespEntityMapBody = (Map<String, Object>) mshopDockEsbNACSC022000912RespEntityMap.get("Body");
        if (mshopDockEsbNACSC022000912RespEntityMapHead != null
        		&& !mshopDockEsbNACSC022000912RespEntityMapHead.isEmpty()
        		&& mshopDockEsbNACSC022000912RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbNACSC022000912RespEntityMapHead);
        }
        if (mshopDockEsbNACSC022000912RespEntityMapBody == null
        		|| mshopDockEsbNACSC022000912RespEntityMapBody.isEmpty()
        		|| mshopDockEsbNACSC022000912RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbNACSC022000912RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbNACSC022000912RespEntityMapBody.get("AppHead");
        if (mshopDockEsbNACSC022000912RespEntityMapAppHead != null
        		&& !mshopDockEsbNACSC022000912RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbNACSC022000912RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbNACSCommonRespEntityMap(mshopDockEsbNACSC022000912RespEntityMapAppHead);
        }
        // 查询状态
        if (super.isNotEmpty(mshopDockEsbNACSC022000912RespEntityMapBody.get("orderState"))) {
            this.orderState = (String) mshopDockEsbNACSC022000912RespEntityMapBody.get("orderState");
        }

        // 签约跳转url
        if (super.isNotEmpty(mshopDockEsbNACSC022000912RespEntityMapBody.get("bindUrl"))) {
            this.bindUrl = (String) mshopDockEsbNACSC022000912RespEntityMapBody.get("bindUrl");
        }

        // 返回码
        if (super.isNotEmpty(mshopDockEsbNACSC022000912RespEntityMapBody.get("retCd"))) {
            this.retCd = (String) mshopDockEsbNACSC022000912RespEntityMapBody.get("retCd");
        }

        // 返回信息
        if (super.isNotEmpty(mshopDockEsbNACSC022000912RespEntityMapBody.get("retMsg"))) {
            this.retMsg = (String) mshopDockEsbNACSC022000912RespEntityMapBody.get("retMsg");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.orderState) && this.orderState.length() > 2) {
            super.setMessage("该请求参数orderState:[" + this.orderState + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.bindUrl) && this.bindUrl.length() > 512) {
            super.setMessage("该请求参数bindUrl:[" + this.bindUrl + "]超过规定最大长度（512位）！");
            return false;
        }
        if (super.isNotEmpty(this.retCd) && this.retCd.length() > 15) {
            super.setMessage("该请求参数retCd:[" + this.retCd + "]超过规定最大长度（15位）！");
            return false;
        }
        if (super.isNotEmpty(this.retMsg) && this.retMsg.length() > 128) {
            super.setMessage("该请求参数retMsg:[" + this.retMsg + "]超过规定最大长度（128位）！");
            return false;
        }
		return true;
	}

}
