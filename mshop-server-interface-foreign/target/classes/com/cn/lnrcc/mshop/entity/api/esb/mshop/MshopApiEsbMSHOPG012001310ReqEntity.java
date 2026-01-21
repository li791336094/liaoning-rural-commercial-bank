package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--页面跳转地址获取--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001310-页面跳转地址获取V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001310ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 营销类型 */
    private String marketType = null;

    /** 业务类型 */
    private String serviceType = null;

    /** 客户经理柜员号 */
    private String custMngTellerNo = null;

    /** 来源渠道 */
    private String ori = null;

    /** 动态参数1 */
    private String key1 = null;

    /** 动态参数2 */
    private String key2 = null;

    /** 动态参数3 */
    private String key3 = null;

    /** 动态参数4 */
    private String key4 = null;

    /** 动态参数5 */
    private String key5 = null;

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
	 * @return 业务类型
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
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
	 * @return 动态参数1
	 */
	public String getKey1() {
		return this.key1;
	}

	/**
	 * @param 动态参数1
	 */
	public void setKey1(String key1) {
		this.key1 = key1;
	}

	/**
	 * @return 动态参数2
	 */
	public String getKey2() {
		return this.key2;
	}

	/**
	 * @param 动态参数2
	 */
	public void setKey2(String key2) {
		this.key2 = key2;
	}

	/**
	 * @return 动态参数3
	 */
	public String getKey3() {
		return this.key3;
	}

	/**
	 * @param 动态参数3
	 */
	public void setKey3(String key3) {
		this.key3 = key3;
	}

	/**
	 * @return 动态参数4
	 */
	public String getKey4() {
		return this.key4;
	}

	/**
	 * @param 动态参数4
	 */
	public void setKey4(String key4) {
		this.key4 = key4;
	}

	/**
	 * @return 动态参数5
	 */
	public String getKey5() {
		return this.key5;
	}

	/**
	 * @param 动态参数5
	 */
	public void setKey5(String key5) {
		this.key5 = key5;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001310ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001310ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001310ReqEntityMap(mshopApiEsbMSHOPG012001310ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001310ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001310ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001310ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001310ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001310ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 营销类型
        mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("marketType", this.marketType);
        // 业务类型
        mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("serviceType", this.serviceType);
        // 客户经理柜员号
        if (super.isNotEmpty(this.custMngTellerNo)) {
            mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        }
        // 来源渠道
        if (super.isNotEmpty(this.ori)) {
            mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("ori", this.ori);
        }
        // 动态参数1
        if (super.isNotEmpty(this.key1)) {
            mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("key1", this.key1);
        }
        // 动态参数2
        if (super.isNotEmpty(this.key2)) {
            mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("key2", this.key2);
        }
        // 动态参数3
        if (super.isNotEmpty(this.key3)) {
            mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("key3", this.key3);
        }
        // 动态参数4
        if (super.isNotEmpty(this.key4)) {
            mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("key4", this.key4);
        }
        // 动态参数5
        if (super.isNotEmpty(this.key5)) {
            mshopApiEsbMSHOPG012001310ReqEntityMapBody.put("key5", this.key5);
        }
        mshopApiEsbMSHOPG012001310ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001310ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001310ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001310ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001310ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001310ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001310ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001310ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001310ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001310ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001310ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001310ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001310ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001310ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001310ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001310ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001310ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001310ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001310ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001310ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("nonceStr");
        // 营销类型
        this.marketType = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("marketType");
        // 业务类型
        this.serviceType = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("serviceType");
        // 客户经理柜员号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("custMngTellerNo"))) {
            this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("custMngTellerNo");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("ori");
        }

        // 动态参数1
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key1"))) {
            this.key1 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key1");
        }

        // 动态参数2
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key2"))) {
            this.key2 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key2");
        }

        // 动态参数3
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key3"))) {
            this.key3 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key3");
        }

        // 动态参数4
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key4"))) {
            this.key4 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key4");
        }

        // 动态参数5
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key5"))) {
            this.key5 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key5");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001310ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001310ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("nonceStr");
        // 营销类型
        this.marketType = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("marketType");
        // 业务类型
        this.serviceType = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("serviceType");
        // 客户经理柜员号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("custMngTellerNo"))) {
            this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("custMngTellerNo");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("ori");
        }

        // 动态参数1
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key1"))) {
            this.key1 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key1");
        }

        // 动态参数2
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key2"))) {
            this.key2 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key2");
        }

        // 动态参数3
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key3"))) {
            this.key3 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key3");
        }

        // 动态参数4
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key4"))) {
            this.key4 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key4");
        }

        // 动态参数5
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key5"))) {
            this.key5 = (String) mshopApiEsbMSHOPG012001310ReqEntityMapBody.get("key5");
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
        if (super.isEmpty(this.serviceType)) {
            super.setMessage("该请求参数serviceType为空！");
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
        if (super.isNotEmpty(this.serviceType) && this.serviceType.length() > 1) {
            super.setMessage("该请求参数serviceType:[" + this.serviceType + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.custMngTellerNo) && this.custMngTellerNo.length() > 10) {
            super.setMessage("该请求参数custMngTellerNo:[" + this.custMngTellerNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori) && this.ori.length() > 10) {
            super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.key1) && this.key1.length() > 500) {
            super.setMessage("该请求参数key1:[" + this.key1 + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.key2) && this.key2.length() > 500) {
            super.setMessage("该请求参数key2:[" + this.key2 + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.key3) && this.key3.length() > 500) {
            super.setMessage("该请求参数key3:[" + this.key3 + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.key4) && this.key4.length() > 500) {
            super.setMessage("该请求参数key4:[" + this.key4 + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.key5) && this.key5.length() > 500) {
            super.setMessage("该请求参数key5:[" + this.key5 + "]超过规定最大长度（500位）！");
            return false;
        }
		return true;
	}

}
