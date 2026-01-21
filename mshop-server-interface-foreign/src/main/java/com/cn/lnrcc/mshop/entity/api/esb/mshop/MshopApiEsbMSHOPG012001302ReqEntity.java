package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码获取--请求--实体
 * @author 
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001302-营销二维码获取V1.2.xlsx
 */
public class MshopApiEsbMSHOPG012001302ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 目标界面 */
    private String targetInterface = null;

    /** 业务跳转ID */
    private String serviceJumpId = null;

    /** 客户经理柜员号 */
    private String custMngTellerNo = null;

    /** 动态参数 */
    private String dynamicParam = null;

    /** 渠道来源 */
    private String ori = null;

    /** 场景参数 */
    private String sceneParam = null;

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
	 * @return 渠道来源
	 */
	public String getOri() {
		return this.ori;
	}

	/**
	 * @param 渠道来源
	 */
	public void setOri(String ori) {
		this.ori = ori;
	}

	/**
	 * @return 场景参数
	 */
	public String getSceneParam() {
		return this.sceneParam;
	}

	/**
	 * @param 场景参数
	 */
	public void setSceneParam(String sceneParam) {
		this.sceneParam = sceneParam;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001302ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001302ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001302ReqEntityMap(mshopApiEsbMSHOPG012001302ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001302ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001302ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001302ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001302ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001302ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 目标界面
        mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("targetInterface", this.targetInterface);
        // 业务跳转ID
        mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("serviceJumpId", this.serviceJumpId);
        // 客户经理柜员号
        if (super.isNotEmpty(this.custMngTellerNo)) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        }
        // 动态参数
        if (super.isNotEmpty(this.dynamicParam)) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("dynamicParam", this.dynamicParam);
        }
        // 渠道来源
        if (super.isNotEmpty(this.ori)) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("ori", this.ori);
        }
        // 场景参数
        if (super.isNotEmpty(this.sceneParam)) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("sceneParam", this.sceneParam);
        }
        mshopApiEsbMSHOPG012001302ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001302ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001302ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001302ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001302ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001302ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001302ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001302ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001302ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 目标界面
        mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("targetInterface", this.targetInterface);
        // 业务跳转ID
        mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("serviceJumpId", this.serviceJumpId);
        // 客户经理柜员号
        if (super.isNotEmpty(this.custMngTellerNo)) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        }
        // 动态参数
        if (super.isNotEmpty(this.dynamicParam)) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("dynamicParam", this.dynamicParam);
        }
        // 渠道来源
        if (super.isNotEmpty(this.ori)) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("ori", this.ori);
        }
        // 场景参数
        if (super.isNotEmpty(this.sceneParam)) {
            mshopApiEsbMSHOPG012001302ReqEntityMapBody.put("sceneParam", this.sceneParam);
        }
		return mshopApiEsbMSHOPG012001302ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001302ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001302ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001302ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001302ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001302ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001302ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001302ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001302ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001302ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001302ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001302ReqEntityMapAppHead != null) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001302ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("nonceStr");
        // 目标界面
        this.targetInterface = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("targetInterface");
        // 业务跳转ID
        this.serviceJumpId = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("serviceJumpId");
        // 客户经理柜员号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("custMngTellerNo"))) {
            this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("custMngTellerNo");
        }

        // 动态参数
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("dynamicParam"))) {
            this.dynamicParam = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("dynamicParam");
        }

        // 渠道来源
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("ori");
        }

        // 场景参数
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("sceneParam"))) {
            this.sceneParam = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("sceneParam");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001302ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001302ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("nonceStr");
        // 目标界面
        this.targetInterface = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("targetInterface");
        // 业务跳转ID
        this.serviceJumpId = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("serviceJumpId");
        // 客户经理柜员号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("custMngTellerNo"))) {
            this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("custMngTellerNo");
        }

        // 动态参数
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("dynamicParam"))) {
            this.dynamicParam = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("dynamicParam");
        }

        // 渠道来源
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("ori");
        }

        // 场景参数
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("sceneParam"))) {
            this.sceneParam = (String) mshopApiEsbMSHOPG012001302ReqEntityMapBody.get("sceneParam");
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
        if (super.isNotEmpty(this.sceneParam) && this.sceneParam.length() > 500) {
            super.setMessage("该请求参数sceneParam:[" + this.sceneParam + "]超过规定最大长度（500位）！");
            return false;
        }
		return true;
	}

}
