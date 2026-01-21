package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--特殊名单信息查询是否存在--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C012000803-特殊名单信息查询是否存在V1.0.xlsx
 */
public class MshopDockEsbECIFC012000803ReqEntity extends MshopDockEsbECIFCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 特殊名单类别 */
    private String SpecialListKind = null;

    /** 证件类型 */
    private String IdentType = null;

    /** 证件号码 */
    private String IdentNo = null;

    /** 客户名称 */
    private String CustName = null;

    /** 账号 */
    private String AcctNo = null;

    /** 客户编号 */
    private String CustId = null;

	/**
	 * @return 特殊名单类别
	 */
	public String getSpecialListKind() {
		return this.SpecialListKind;
	}

	/**
	 * @param 特殊名单类别
	 */
	public void setSpecialListKind(String SpecialListKind) {
		this.SpecialListKind = SpecialListKind;
	}

	/**
	 * @return 证件类型
	 */
	public String getIdentType() {
		return this.IdentType;
	}

	/**
	 * @param 证件类型
	 */
	public void setIdentType(String IdentType) {
		this.IdentType = IdentType;
	}

	/**
	 * @return 证件号码
	 */
	public String getIdentNo() {
		return this.IdentNo;
	}

	/**
	 * @param 证件号码
	 */
	public void setIdentNo(String IdentNo) {
		this.IdentNo = IdentNo;
	}

	/**
	 * @return 客户名称
	 */
	public String getCustName() {
		return this.CustName;
	}

	/**
	 * @param 客户名称
	 */
	public void setCustName(String CustName) {
		this.CustName = CustName;
	}

	/**
	 * @return 账号
	 */
	public String getAcctNo() {
		return this.AcctNo;
	}

	/**
	 * @param 账号
	 */
	public void setAcctNo(String AcctNo) {
		this.AcctNo = AcctNo;
	}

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC012000803ReqEntityMap() {

		Map<String, Object> mshopDockEsbECIFC012000803ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC012000803ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC012000803ReqEntityMapAppHead = super.getMshopDockEsbECIFCommonReqEntityMap();
        if (mshopDockEsbECIFC012000803ReqEntityMapAppHead != null) {
            mshopDockEsbECIFC012000803ReqEntityMapBody.put("AppHead", mshopDockEsbECIFC012000803ReqEntityMapAppHead);
        }
        // 特殊名单类别
        if (super.isNotEmpty(this.SpecialListKind)) {
            mshopDockEsbECIFC012000803ReqEntityMapBody.put("SpecialListKind", this.SpecialListKind);
        }
        // 证件类型
        if (super.isNotEmpty(this.IdentType)) {
            mshopDockEsbECIFC012000803ReqEntityMapBody.put("IdentType", this.IdentType);
        }
        // 证件号码
        if (super.isNotEmpty(this.IdentNo)) {
            mshopDockEsbECIFC012000803ReqEntityMapBody.put("IdentNo", this.IdentNo);
        }
        // 客户名称
        if (super.isNotEmpty(this.CustName)) {
            mshopDockEsbECIFC012000803ReqEntityMapBody.put("CustName", this.CustName);
        }
        // 账号
        if (super.isNotEmpty(this.AcctNo)) {
            mshopDockEsbECIFC012000803ReqEntityMapBody.put("AcctNo", this.AcctNo);
        }
        // 客户编号
        if (super.isNotEmpty(this.CustId)) {
            mshopDockEsbECIFC012000803ReqEntityMapBody.put("CustId", this.CustId);
        }
        mshopDockEsbECIFC012000803ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbECIFC012000803ReqEntityMap.put("Body", mshopDockEsbECIFC012000803ReqEntityMapBody);
		return mshopDockEsbECIFC012000803ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC012000803ReqEntityMap(Map<String, Object> mshopDockEsbECIFC012000803ReqEntityMap) {

        Map<String, Object> mshopDockEsbECIFC012000803ReqEntityMapHead = (Map<String, Object>) mshopDockEsbECIFC012000803ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbECIFC012000803ReqEntityMapBody = (Map<String, Object>) mshopDockEsbECIFC012000803ReqEntityMap.get("Body");
        if (mshopDockEsbECIFC012000803ReqEntityMapHead != null
        		&& !mshopDockEsbECIFC012000803ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbECIFC012000803ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbECIFC012000803ReqEntityMapHead);
        }
        if (mshopDockEsbECIFC012000803ReqEntityMapBody == null
        		|| mshopDockEsbECIFC012000803ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbECIFC012000803ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbECIFC012000803ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbECIFC012000803ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbECIFC012000803ReqEntityMapAppHead != null) {
            super.setMshopDockEsbECIFCommonReqEntityMap(mshopDockEsbECIFC012000803ReqEntityMapAppHead);
        }
        // 特殊名单类别
        if (super.isNotEmpty(mshopDockEsbECIFC012000803ReqEntityMapBody.get("SpecialListKind"))) {
            this.SpecialListKind = (String) mshopDockEsbECIFC012000803ReqEntityMapBody.get("SpecialListKind");
        }

        // 证件类型
        if (super.isNotEmpty(mshopDockEsbECIFC012000803ReqEntityMapBody.get("IdentType"))) {
            this.IdentType = (String) mshopDockEsbECIFC012000803ReqEntityMapBody.get("IdentType");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbECIFC012000803ReqEntityMapBody.get("IdentNo"))) {
            this.IdentNo = (String) mshopDockEsbECIFC012000803ReqEntityMapBody.get("IdentNo");
        }

        // 客户名称
        if (super.isNotEmpty(mshopDockEsbECIFC012000803ReqEntityMapBody.get("CustName"))) {
            this.CustName = (String) mshopDockEsbECIFC012000803ReqEntityMapBody.get("CustName");
        }

        // 账号
        if (super.isNotEmpty(mshopDockEsbECIFC012000803ReqEntityMapBody.get("AcctNo"))) {
            this.AcctNo = (String) mshopDockEsbECIFC012000803ReqEntityMapBody.get("AcctNo");
        }

        // 客户编号
        if (super.isNotEmpty(mshopDockEsbECIFC012000803ReqEntityMapBody.get("CustId"))) {
            this.CustId = (String) mshopDockEsbECIFC012000803ReqEntityMapBody.get("CustId");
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
        if (super.isNotEmpty(this.SpecialListKind) && this.SpecialListKind.length() > 500) {
            super.setMessage("该请求参数SpecialListKind:[" + this.SpecialListKind + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentType) && this.IdentType.length() > 100) {
            super.setMessage("该请求参数IdentType:[" + this.IdentType + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentNo) && this.IdentNo.length() > 80) {
            super.setMessage("该请求参数IdentNo:[" + this.IdentNo + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.CustName) && this.CustName.length() > 500) {
            super.setMessage("该请求参数CustName:[" + this.CustName + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.AcctNo) && this.AcctNo.length() > 80) {
            super.setMessage("该请求参数AcctNo:[" + this.AcctNo + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.CustId) && this.CustId.length() > 60) {
            super.setMessage("该请求参数CustId:[" + this.CustId + "]超过规定最大长度（60位）！");
            return false;
        }
		return true;
	}

}
