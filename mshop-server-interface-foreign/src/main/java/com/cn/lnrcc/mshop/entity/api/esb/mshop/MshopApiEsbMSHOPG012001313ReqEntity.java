package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--根据客户要素信息获取url地址--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001313-根据客户要素信息获取url地址V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001313ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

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

    /** 来源渠道 */
    private String channNo = null;

	/**
	 * @return 随机字符串
	 */
	public String getNonceStr() {
		return this.nonceStr;
	}

	/**
	 * @param 随机字符串
	 */
	public void setNonceStr(String nonceStr) {
		this.nonceStr = nonceStr;
	}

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
	 * @return 来源渠道
	 */
	public String getChannNo() {
		return this.channNo;
	}

	/**
	 * @param 来源渠道
	 */
	public void setChannNo(String channNo) {
		this.channNo = channNo;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001313ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001313ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001313ReqEntityMap(mshopApiEsbMSHOPG012001313ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001313ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001313ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001313ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001313ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001313ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 身份证号
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("idNo", this.idNo);
        // 客户姓名
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("custName", this.custName);
        // 证件类型
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("idType", this.idType);
        // 客户号
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("custId", this.custId);
        // 手机号
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("phone", this.phone);
        // 来源渠道
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("channNo", this.channNo);
        mshopApiEsbMSHOPG012001313ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001313ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001313ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001313ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001313ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001313ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001313ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001313ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001313ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 身份证号
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("idNo", this.idNo);
        // 客户姓名
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("custName", this.custName);
        // 证件类型
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("idType", this.idType);
        // 客户号
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("custId", this.custId);
        // 手机号
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("phone", this.phone);
        // 来源渠道
        mshopApiEsbMSHOPG012001313ReqEntityMapBody.put("channNo", this.channNo);
		return mshopApiEsbMSHOPG012001313ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001313ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001313ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001313ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001313ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001313ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001313ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001313ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001313ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001313ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001313ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001313ReqEntityMapAppHead != null) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001313ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("nonceStr");
        // 身份证号
        this.idNo = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("idNo");
        // 客户姓名
        this.custName = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("custName");
        // 证件类型
        this.idType = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("idType");
        // 客户号
        this.custId = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("custId");
        // 手机号
        this.phone = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("phone");
        // 来源渠道
        this.channNo = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("channNo");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001313ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001313ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("nonceStr");
        // 身份证号
        this.idNo = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("idNo");
        // 客户姓名
        this.custName = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("custName");
        // 证件类型
        this.idType = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("idType");
        // 客户号
        this.custId = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("custId");
        // 手机号
        this.phone = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("phone");
        // 来源渠道
        this.channNo = (String) mshopApiEsbMSHOPG012001313ReqEntityMapBody.get("channNo");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.nonceStr)) {
            super.setMessage("该请求参数nonceStr为空！");
            return false;
        }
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
        if (super.isEmpty(this.channNo)) {
            super.setMessage("该请求参数channNo为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
            super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
            return false;
        }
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
        if (super.isNotEmpty(this.channNo) && this.channNo.length() > 10) {
            super.setMessage("该请求参数channNo:[" + this.channNo + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
