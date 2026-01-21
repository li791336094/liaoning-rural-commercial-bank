package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--根据token信息获取客户要素信息--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001311-根据token信息获取客户要素信息V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001311RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 身份证号 */
    private String idNo = null;

    /** 客户姓名 */
    private String custName = null;

    /** 证件类型 */
    private String idType = null;

    /** 客户号 */
    private String custId = null;

    /** 手机号 */
    private String phone = null;

    /** 被扫客户经理号 */
    private String custMgrId = null;

	/**
	 * @return 身份证号
	 */
	public String getIdNo() {
		return this.idNo;
	}

	/**
	 * @param 身份证号
	 */
	public void setIdNo(String idNo) {
		this.idNo = idNo;
	}

	/**
	 * @return 客户姓名
	 */
	public String getCustName() {
		return this.custName;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCustName(String custName) {
		this.custName = custName;
	}

	/**
	 * @return 证件类型
	 */
	public String getIdType() {
		return this.idType;
	}

	/**
	 * @param 证件类型
	 */
	public void setIdType(String idType) {
		this.idType = idType;
	}

	/**
	 * @return 客户号
	 */
	public String getCustId() {
		return this.custId;
	}

	/**
	 * @param 客户号
	 */
	public void setCustId(String custId) {
		this.custId = custId;
	}

	/**
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

	/**
	 * @return 被扫客户经理号
	 */
	public String getCustMgrId() {
		return this.custMgrId;
	}

	/**
	 * @param 被扫客户经理号
	 */
	public void setCustMgrId(String custMgrId) {
		this.custMgrId = custMgrId;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001311RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001311RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001311RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001311RespEntityMap(mshopApiEsbMSHOPG012001311RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001311RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001311RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001311RespEntityMapBody = new HashMap<String, Object>();
        // 身份证号
        mshopApiEsbMSHOPG012001311RespEntityMapBody.put("idNo", this.idNo);
        // 客户姓名
        mshopApiEsbMSHOPG012001311RespEntityMapBody.put("custName", this.custName);
        // 证件类型
        mshopApiEsbMSHOPG012001311RespEntityMapBody.put("idType", this.idType);
        // 客户号
        mshopApiEsbMSHOPG012001311RespEntityMapBody.put("custId", this.custId);
        // 手机号
        mshopApiEsbMSHOPG012001311RespEntityMapBody.put("phone", this.phone);
        // 被扫客户经理号
        mshopApiEsbMSHOPG012001311RespEntityMapBody.put("custMgrId", this.custMgrId);
        mshopApiEsbMSHOPG012001311RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001311RespEntityMap.put("Body", mshopApiEsbMSHOPG012001311RespEntityMapBody);
		return mshopApiEsbMSHOPG012001311RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001311RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001311RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001311RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001311RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001311RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001311RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001311RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001311RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001311RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001311RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001311RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001311RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001311RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001311RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001311RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001311RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001311RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001311RespEntityMapAppHead != null) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001311RespEntityMapAppHead);
        }
        // 身份证号
        this.idNo = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("idNo");
        // 客户姓名
        this.custName = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("custName");
        // 证件类型
        this.idType = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("idType");
        // 客户号
        this.custId = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("custId");
        // 手机号
        this.phone = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("phone");
        // 被扫客户经理号
        this.custMgrId = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("custMgrId");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001311RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001311RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get(super.getRespMsg()));
        // 身份证号
        this.idNo = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("idNo");
        // 客户姓名
        this.custName = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("custName");
        // 证件类型
        this.idType = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("idType");
        // 客户号
        this.custId = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("custId");
        // 手机号
        this.phone = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("phone");
        // 被扫客户经理号
        this.custMgrId = (String) mshopApiEsbMSHOPG012001311RespEntityMapBody.get("custMgrId");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.idNo)) {
            super.setMessage("该请求参数idNo为空！");
            return false;
        }
        if (super.isEmpty(this.custName)) {
            super.setMessage("该请求参数custName为空！");
            return false;
        }
        if (super.isEmpty(this.idType)) {
            super.setMessage("该请求参数idType为空！");
            return false;
        }
        if (super.isEmpty(this.custId)) {
            super.setMessage("该请求参数custId为空！");
            return false;
        }
        if (super.isEmpty(this.phone)) {
            super.setMessage("该请求参数phone为空！");
            return false;
        }
        if (super.isEmpty(this.custMgrId)) {
            super.setMessage("该请求参数custMgrId为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.idNo) && this.idNo.length() > 18) {
            super.setMessage("该请求参数idNo:[" + this.idNo + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.custName) && this.custName.length() > 128) {
            super.setMessage("该请求参数custName:[" + this.custName + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.idType) && this.idType.length() > 6) {
            super.setMessage("该请求参数idType:[" + this.idType + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.custId) && this.custId.length() > 32) {
            super.setMessage("该请求参数custId:[" + this.custId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.phone) && this.phone.length() > 11) {
            super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（11位）！");
            return false;
        }
        if (super.isNotEmpty(this.custMgrId) && this.custMgrId.length() > 40) {
            super.setMessage("该请求参数custMgrId:[" + this.custMgrId + "]超过规定最大长度（40位）！");
            return false;
        }
		return true;
	}

}
