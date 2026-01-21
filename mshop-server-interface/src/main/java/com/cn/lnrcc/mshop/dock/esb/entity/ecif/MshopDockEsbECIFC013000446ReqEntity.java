package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000446-客户UNIONID查询客户信息V1.0.xlsx
 */
public class MshopDockEsbECIFC013000446ReqEntity extends MshopDockEsbECIFCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户UnionId */
    private String UnionId = null;

    /** 标签类型 */
    private String LableType = null;

	/**
	 * @return 客户UnionId
	 */
	public String getUnionId() {
		return this.UnionId;
	}

	/**
	 * @param 客户UnionId
	 */
	public void setUnionId(String UnionId) {
		this.UnionId = UnionId;
	}

	/**
	 * @return 标签类型
	 */
	public String getLableType() {
		return this.LableType;
	}

	/**
	 * @param 标签类型
	 */
	public void setLableType(String LableType) {
		this.LableType = LableType;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC013000446ReqEntityMap() {

		Map<String, Object> mshopDockEsbECIFC013000446ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000446ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000446ReqEntityMapAppHead = super.getMshopDockEsbECIFCommonReqEntityMap();
        if (mshopDockEsbECIFC013000446ReqEntityMapAppHead != null) {
            mshopDockEsbECIFC013000446ReqEntityMapBody.put("AppHead", mshopDockEsbECIFC013000446ReqEntityMapAppHead);
        }
        // 客户UnionId
        mshopDockEsbECIFC013000446ReqEntityMapBody.put("UnionId", this.UnionId);
        // 标签类型
        mshopDockEsbECIFC013000446ReqEntityMapBody.put("LableType", this.LableType);
        mshopDockEsbECIFC013000446ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbECIFC013000446ReqEntityMap.put("Body", mshopDockEsbECIFC013000446ReqEntityMapBody);
		return mshopDockEsbECIFC013000446ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000446ReqEntityMap(Map<String, Object> mshopDockEsbECIFC013000446ReqEntityMap) {

        Map<String, Object> mshopDockEsbECIFC013000446ReqEntityMapHead = (Map<String, Object>) mshopDockEsbECIFC013000446ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbECIFC013000446ReqEntityMapBody = (Map<String, Object>) mshopDockEsbECIFC013000446ReqEntityMap.get("Body");
        if (mshopDockEsbECIFC013000446ReqEntityMapHead != null
        		&& !mshopDockEsbECIFC013000446ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbECIFC013000446ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbECIFC013000446ReqEntityMapHead);
        }
        if (mshopDockEsbECIFC013000446ReqEntityMapBody == null
        		|| mshopDockEsbECIFC013000446ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbECIFC013000446ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbECIFC013000446ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbECIFC013000446ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbECIFC013000446ReqEntityMapAppHead != null) {
            super.setMshopDockEsbECIFCommonReqEntityMap(mshopDockEsbECIFC013000446ReqEntityMapAppHead);
        }
        // 客户UnionId
        this.UnionId = (String) mshopDockEsbECIFC013000446ReqEntityMapBody.get("UnionId");
        // 标签类型
        this.LableType = (String) mshopDockEsbECIFC013000446ReqEntityMapBody.get("LableType");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.UnionId)) {
            super.setMessage("该请求参数UnionId为空！");
            return false;
        }
        if (super.isEmpty(this.LableType)) {
            super.setMessage("该请求参数LableType为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.UnionId) && this.UnionId.length() > 80) {
            super.setMessage("该请求参数UnionId:[" + this.UnionId + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.LableType) && this.LableType.length() > 3) {
            super.setMessage("该请求参数LableType:[" + this.LableType + "]超过规定最大长度（3位）！");
            return false;
        }
		return true;
	}

}
