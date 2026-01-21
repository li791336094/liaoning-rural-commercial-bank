package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--客户UNIONID信息新增及维护--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C012000429-客户UNIONID信息新增及维护V1.0.xlsx
 */
public class MshopDockEsbECIFC012000429ReqEntity extends MshopDockEsbECIFCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户编号 */
    private String CustId = null;

    /** 标签类型 */
    private String LableType = null;

    /** 客户UnionId */
    private String UnionId = null;

	/**
	 * @return 客户编号
	 */
	public String getCustId() {
		return this.CustId;
	}

	/**
	 * @param 客户编号
	 */
	public void setCustId(String CustId) {
		this.CustId = CustId;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC012000429ReqEntityMap() {

		Map<String, Object> mshopDockEsbECIFC012000429ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC012000429ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC012000429ReqEntityMapAppHead = super.getMshopDockEsbECIFCommonReqEntityMap();
        if (mshopDockEsbECIFC012000429ReqEntityMapAppHead != null) {
            mshopDockEsbECIFC012000429ReqEntityMapBody.put("AppHead", mshopDockEsbECIFC012000429ReqEntityMapAppHead);
        }
        // 客户编号
        mshopDockEsbECIFC012000429ReqEntityMapBody.put("CustId", this.CustId);
        // 标签类型
        mshopDockEsbECIFC012000429ReqEntityMapBody.put("LableType", this.LableType);
        // 客户UnionId
        mshopDockEsbECIFC012000429ReqEntityMapBody.put("UnionId", this.UnionId);
        mshopDockEsbECIFC012000429ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbECIFC012000429ReqEntityMap.put("Body", mshopDockEsbECIFC012000429ReqEntityMapBody);
		return mshopDockEsbECIFC012000429ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC012000429ReqEntityMap(Map<String, Object> mshopDockEsbECIFC012000429ReqEntityMap) {

        Map<String, Object> mshopDockEsbECIFC012000429ReqEntityMapHead = (Map<String, Object>) mshopDockEsbECIFC012000429ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbECIFC012000429ReqEntityMapBody = (Map<String, Object>) mshopDockEsbECIFC012000429ReqEntityMap.get("Body");
        if (mshopDockEsbECIFC012000429ReqEntityMapHead != null
        		&& !mshopDockEsbECIFC012000429ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbECIFC012000429ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbECIFC012000429ReqEntityMapHead);
        }
        if (mshopDockEsbECIFC012000429ReqEntityMapBody == null
        		|| mshopDockEsbECIFC012000429ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbECIFC012000429ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbECIFC012000429ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbECIFC012000429ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbECIFC012000429ReqEntityMapAppHead != null) {
            super.setMshopDockEsbECIFCommonReqEntityMap(mshopDockEsbECIFC012000429ReqEntityMapAppHead);
        }
        // 客户编号
        this.CustId = (String) mshopDockEsbECIFC012000429ReqEntityMapBody.get("CustId");
        // 标签类型
        this.LableType = (String) mshopDockEsbECIFC012000429ReqEntityMapBody.get("LableType");
        // 客户UnionId
        this.UnionId = (String) mshopDockEsbECIFC012000429ReqEntityMapBody.get("UnionId");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.CustId)) {
            super.setMessage("该请求参数CustId为空！");
            return false;
        }
        if (super.isEmpty(this.LableType)) {
            super.setMessage("该请求参数LableType为空！");
            return false;
        }
        if (super.isEmpty(this.UnionId)) {
            super.setMessage("该请求参数UnionId为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.CustId) && this.CustId.length() > 60) {
            super.setMessage("该请求参数CustId:[" + this.CustId + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.LableType) && this.LableType.length() > 3) {
            super.setMessage("该请求参数LableType:[" + this.LableType + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.UnionId) && this.UnionId.length() > 80) {
            super.setMessage("该请求参数UnionId:[" + this.UnionId + "]超过规定最大长度（80位）！");
            return false;
        }
		return true;
	}

}
