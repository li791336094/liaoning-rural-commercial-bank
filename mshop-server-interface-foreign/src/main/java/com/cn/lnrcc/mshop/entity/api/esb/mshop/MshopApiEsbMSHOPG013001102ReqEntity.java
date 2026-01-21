package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索详情查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013001102-营销线索详情查询V1.1.xlsx
 */
public class MshopApiEsbMSHOPG013001102ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 线索ID */
    private String clueId = null;

    /** 客户经理柜员号 */
    private String custMngTellerNo = null;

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
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG013001102ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG013001102ReqEntity(Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG013001102ReqEntityMap(mshopApiEsbMSHOPG013001102ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG013001102ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG013001102ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG013001102ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001102ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG013001102ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG013001102ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG013001102ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 线索ID
        mshopApiEsbMSHOPG013001102ReqEntityMapBody.put("clueId", this.clueId);
        // 客户经理柜员号
        mshopApiEsbMSHOPG013001102ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        mshopApiEsbMSHOPG013001102ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG013001102ReqEntityMap.put("Body", mshopApiEsbMSHOPG013001102ReqEntityMapBody);
		return mshopApiEsbMSHOPG013001102ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG013001102ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG013001102ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001102ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG013001102ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG013001102ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG013001102ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG013001102ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001102ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG013001102ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG013001102ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG013001102ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG013001102ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG013001102ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG013001102ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG013001102ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001102ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG013001102ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG013001102ReqEntityMapBody.get("nonceStr");
        // 线索ID
        this.clueId = (String) mshopApiEsbMSHOPG013001102ReqEntityMapBody.get("clueId");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPG013001102ReqEntityMapBody.get("custMngTellerNo");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001102ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG013001102ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG013001102ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG013001102ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG013001102ReqEntityMapBody.get("nonceStr");
        // 线索ID
        this.clueId = (String) mshopApiEsbMSHOPG013001102ReqEntityMapBody.get("clueId");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPG013001102ReqEntityMapBody.get("custMngTellerNo");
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
		return true;
	}

}
