package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000116-通过联系方式查询客户V1.2.xlsx
 */
public class MshopDockEsbECIFC013000116ReqEntity extends MshopDockEsbECIFCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 联系方式内容 */
    private String ContmethInfo = null;

	/**
	 * @return 联系方式内容
	 */
	public String getContmethInfo() {
		return this.ContmethInfo;
	}

	/**
	 * @param 联系方式内容
	 */
	public void setContmethInfo(String ContmethInfo) {
		this.ContmethInfo = ContmethInfo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC013000116ReqEntityMap() {

		Map<String, Object> mshopDockEsbECIFC013000116ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000116ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000116ReqEntityMapAppHead = super.getMshopDockEsbECIFCommonReqEntityMap();
        if (mshopDockEsbECIFC013000116ReqEntityMapAppHead != null) {
            mshopDockEsbECIFC013000116ReqEntityMapBody.put("AppHead", mshopDockEsbECIFC013000116ReqEntityMapAppHead);
        }
        // 联系方式内容
        mshopDockEsbECIFC013000116ReqEntityMapBody.put("ContmethInfo", this.ContmethInfo);
        mshopDockEsbECIFC013000116ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbECIFC013000116ReqEntityMap.put("Body", mshopDockEsbECIFC013000116ReqEntityMapBody);
		return mshopDockEsbECIFC013000116ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000116ReqEntityMap(Map<String, Object> mshopDockEsbECIFC013000116ReqEntityMap) {

        Map<String, Object> mshopDockEsbECIFC013000116ReqEntityMapHead = (Map<String, Object>) mshopDockEsbECIFC013000116ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbECIFC013000116ReqEntityMapBody = (Map<String, Object>) mshopDockEsbECIFC013000116ReqEntityMap.get("Body");
        if (mshopDockEsbECIFC013000116ReqEntityMapHead != null
        		&& !mshopDockEsbECIFC013000116ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbECIFC013000116ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbECIFC013000116ReqEntityMapHead);
        }
        if (mshopDockEsbECIFC013000116ReqEntityMapBody == null
        		|| mshopDockEsbECIFC013000116ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbECIFC013000116ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbECIFC013000116ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbECIFC013000116ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbECIFC013000116ReqEntityMapAppHead != null) {
            super.setMshopDockEsbECIFCommonReqEntityMap(mshopDockEsbECIFC013000116ReqEntityMapAppHead);
        }
        // 联系方式内容
        this.ContmethInfo = (String) mshopDockEsbECIFC013000116ReqEntityMapBody.get("ContmethInfo");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.ContmethInfo)) {
            super.setMessage("该请求参数ContmethInfo为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.ContmethInfo) && this.ContmethInfo.length() > 60) {
            super.setMessage("该请求参数ContmethInfo:[" + this.ContmethInfo + "]超过规定最大长度（60位）！");
            return false;
        }
		return true;
	}

}
