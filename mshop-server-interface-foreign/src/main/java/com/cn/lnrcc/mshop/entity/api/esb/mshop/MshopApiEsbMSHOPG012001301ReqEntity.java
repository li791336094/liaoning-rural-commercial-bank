package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销地址获取--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001301-营销地址获取V1.1.xlsx
 */
public class MshopApiEsbMSHOPG012001301ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 营销类型 */
    private String marketType = null;

    /** 目标界面 */
    private String targetInterface = null;

    /** 业务跳转ID */
    private String serviceJumpId = null;

    /** 客户经理柜员号 */
    private String custMngTellerNo = null;

    /** 动态参数 */
    private String dynamicParam = null;

    /** 来源渠道 */
    private String ori = null;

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
	 * @return 营销类型
	 */
	public String getMarketType() {
		return this.marketType;
	}

	/**
	 * @param 营销类型
	 */
	public void setMarketType(String marketType) {
		this.marketType = marketType;
	}

	/**
	 * @return 目标界面
	 */
	public String getTargetInterface() {
		return this.targetInterface;
	}

	/**
	 * @param 目标界面
	 */
	public void setTargetInterface(String targetInterface) {
		this.targetInterface = targetInterface;
	}

	/**
	 * @return 业务跳转ID
	 */
	public String getServiceJumpId() {
		return this.serviceJumpId;
	}

	/**
	 * @param 业务跳转ID
	 */
	public void setServiceJumpId(String serviceJumpId) {
		this.serviceJumpId = serviceJumpId;
	}

	/**
	 * @return 客户经理柜员号
	 */
	public String getCustMngTellerNo() {
		return this.custMngTellerNo;
	}

	/**
	 * @param 客户经理柜员号
	 */
	public void setCustMngTellerNo(String custMngTellerNo) {
		this.custMngTellerNo = custMngTellerNo;
	}

	/**
	 * @return 动态参数
	 */
	public String getDynamicParam() {
		return this.dynamicParam;
	}

	/**
	 * @param 动态参数
	 */
	public void setDynamicParam(String dynamicParam) {
		this.dynamicParam = dynamicParam;
	}

	/**
	 * @return 来源渠道
	 */
	public String getOri() {
		return this.ori;
	}

	/**
	 * @param 来源渠道
	 */
	public void setOri(String ori) {
		this.ori = ori;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001301ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001301ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001301ReqEntityMap(mshopApiEsbMSHOPG012001301ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001301ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001301ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001301ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001301ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001301ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001301ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001301ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 营销类型
        mshopApiEsbMSHOPG012001301ReqEntityMapBody.put("marketType", this.marketType);
        // 目标界面
        mshopApiEsbMSHOPG012001301ReqEntityMapBody.put("targetInterface", this.targetInterface);
        // 业务跳转ID
        mshopApiEsbMSHOPG012001301ReqEntityMapBody.put("serviceJumpId", this.serviceJumpId);
        // 客户经理柜员号
        if (super.isNotEmpty(this.custMngTellerNo)) {
            mshopApiEsbMSHOPG012001301ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        }
        // 动态参数
        if (super.isNotEmpty(this.dynamicParam)) {
            mshopApiEsbMSHOPG012001301ReqEntityMapBody.put("dynamicParam", this.dynamicParam);
        }
        // 来源渠道
        if (super.isNotEmpty(this.ori)) {
            mshopApiEsbMSHOPG012001301ReqEntityMapBody.put("ori", this.ori);
        }
        mshopApiEsbMSHOPG012001301ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001301ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001301ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001301ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001301ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001301ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001301ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001301ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001301ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001301ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001301ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001301ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001301ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001301ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001301ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001301ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001301ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001301ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001301ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001301ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("nonceStr");
        // 营销类型
        this.marketType = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("marketType");
        // 目标界面
        this.targetInterface = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("targetInterface");
        // 业务跳转ID
        this.serviceJumpId = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("serviceJumpId");
        // 客户经理柜员号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("custMngTellerNo"))) {
            this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("custMngTellerNo");
        }

        // 动态参数
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("dynamicParam"))) {
            this.dynamicParam = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("dynamicParam");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("ori");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001301ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001301ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("nonceStr");
        // 营销类型
        this.marketType = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("marketType");
        // 目标界面
        this.targetInterface = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("targetInterface");
        // 业务跳转ID
        this.serviceJumpId = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("serviceJumpId");
        // 客户经理柜员号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("custMngTellerNo"))) {
            this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("custMngTellerNo");
        }

        // 动态参数
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("dynamicParam"))) {
            this.dynamicParam = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("dynamicParam");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001301ReqEntityMapBody.get("ori");
        }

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
        if (super.isEmpty(this.marketType)) {
            super.setMessage("该请求参数marketType为空！");
            return false;
        }
        if (super.isEmpty(this.targetInterface)) {
            super.setMessage("该请求参数targetInterface为空！");
            return false;
        }
        if (super.isEmpty(this.serviceJumpId)) {
            super.setMessage("该请求参数serviceJumpId为空！");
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
        if (super.isNotEmpty(this.marketType) && this.marketType.length() > 1) {
            super.setMessage("该请求参数marketType:[" + this.marketType + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.targetInterface) && this.targetInterface.length() > 1) {
            super.setMessage("该请求参数targetInterface:[" + this.targetInterface + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.serviceJumpId) && this.serviceJumpId.length() > 10) {
            super.setMessage("该请求参数serviceJumpId:[" + this.serviceJumpId + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.custMngTellerNo) && this.custMngTellerNo.length() > 10) {
            super.setMessage("该请求参数custMngTellerNo:[" + this.custMngTellerNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.dynamicParam) && this.dynamicParam.length() > 500) {
            super.setMessage("该请求参数dynamicParam:[" + this.dynamicParam + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori) && this.ori.length() > 10) {
            super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
