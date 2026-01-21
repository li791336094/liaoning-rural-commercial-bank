package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索领用--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001305-营销线索领用V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001305ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 线索ID */
    private String clueId = null;

    /** 客户经理柜员号 */
    private String custMngTellerNo = null;

    /** 线索状态 */
    private String clueStatus = null;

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
	 * @return 线索ID
	 */
	public String getClueId() {
		return this.clueId;
	}

	/**
	 * @param 线索ID
	 */
	public void setClueId(String clueId) {
		this.clueId = clueId;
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
	 * @return 线索状态
	 */
	public String getClueStatus() {
		return this.clueStatus;
	}

	/**
	 * @param 线索状态
	 */
	public void setClueStatus(String clueStatus) {
		this.clueStatus = clueStatus;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001305ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001305ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001305ReqEntityMap(mshopApiEsbMSHOPG012001305ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001305ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001305ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001305ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001305ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001305ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001305ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001305ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 线索ID
        mshopApiEsbMSHOPG012001305ReqEntityMapBody.put("clueId", this.clueId);
        // 客户经理柜员号
        mshopApiEsbMSHOPG012001305ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        // 线索状态
        mshopApiEsbMSHOPG012001305ReqEntityMapBody.put("clueStatus", this.clueStatus);
        mshopApiEsbMSHOPG012001305ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001305ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001305ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001305ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001305ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001305ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001305ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001305ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001305ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001305ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001305ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001305ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001305ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001305ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001305ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001305ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001305ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001305ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001305ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001305ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get("nonceStr");
        // 线索ID
        this.clueId = (String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get("clueId");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get("custMngTellerNo");
        // 线索状态
        this.clueStatus = (String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get("clueStatus");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001305ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001305ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get("nonceStr");
        // 线索ID
        this.clueId = (String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get("clueId");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get("custMngTellerNo");
        // 线索状态
        this.clueStatus = (String) mshopApiEsbMSHOPG012001305ReqEntityMapBody.get("clueStatus");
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
        if (super.isEmpty(this.clueId)) {
            super.setMessage("该请求参数clueId为空！");
            return false;
        }
        if (super.isEmpty(this.custMngTellerNo)) {
            super.setMessage("该请求参数custMngTellerNo为空！");
            return false;
        }
        if (super.isEmpty(this.clueStatus)) {
            super.setMessage("该请求参数clueStatus为空！");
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
        if (super.isNotEmpty(this.clueId) && this.clueId.length() > 40) {
            super.setMessage("该请求参数clueId:[" + this.clueId + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.custMngTellerNo) && this.custMngTellerNo.length() > 10) {
            super.setMessage("该请求参数custMngTellerNo:[" + this.custMngTellerNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.clueStatus) && this.clueStatus.length() > 1) {
            super.setMessage("该请求参数clueStatus:[" + this.clueStatus + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
