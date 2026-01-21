package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--通用客户信息查询--客户自定义标签查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000440-客户自定义标签查询V1.0.xlsx
 */
public class MshopApiEsbMSHOPC013000440ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 客户经理柜员号 */
    private String custMngTellerNo = null;

    /** 页号 */
    private String pageNo = null;

    /** 页件数 */
    private String pageSize = null;

    /** 客户id */
    private String custId = null;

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
	 * @return 页号
	 */
	public String getPageNo() {
		return this.pageNo;
	}

	/**
	 * @param 页号
	 */
	public void setPageNo(String pageNo) {
		this.pageNo = pageNo;
	}

	/**
	 * @return 页件数
	 */
	public String getPageSize() {
		return this.pageSize;
	}

	/**
	 * @param 页件数
	 */
	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}

	/**
	 * @return 客户id
	 */
	public String getCustId() {
		return this.custId;
	}

	/**
	 * @param 客户id
	 */
	public void setCustId(String custId) {
		this.custId = custId;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPC013000440ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPC013000440ReqEntity(Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPC013000440ReqEntityMap(mshopApiEsbMSHOPC013000440ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC013000440ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPC013000440ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC013000440ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC013000440ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPC013000440ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPC013000440ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPC013000440ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 客户经理柜员号
        mshopApiEsbMSHOPC013000440ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        // 页号
        mshopApiEsbMSHOPC013000440ReqEntityMapBody.put("pageNo", this.pageNo);
        // 页件数
        mshopApiEsbMSHOPC013000440ReqEntityMapBody.put("pageSize", this.pageSize);
        // 客户id
        mshopApiEsbMSHOPC013000440ReqEntityMapBody.put("custId", this.custId);
        mshopApiEsbMSHOPC013000440ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPC013000440ReqEntityMap.put("Body", mshopApiEsbMSHOPC013000440ReqEntityMapBody);
		return mshopApiEsbMSHOPC013000440ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC013000440ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPC013000440ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC013000440ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPC013000440ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPC013000440ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPC013000440ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPC013000440ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPC013000440ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPC013000440ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPC013000440ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPC013000440ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPC013000440ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPC013000440ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC013000440ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC013000440ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPC013000440ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("nonceStr");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("custMngTellerNo");
        // 页号
        this.pageNo = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("pageNo");
        // 页件数
        this.pageSize = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("pageSize");
        // 客户id
        this.custId = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("custId");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC013000440ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPC013000440ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("nonceStr");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("custMngTellerNo");
        // 页号
        this.pageNo = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("pageNo");
        // 页件数
        this.pageSize = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("pageSize");
        // 客户id
        this.custId = (String) mshopApiEsbMSHOPC013000440ReqEntityMapBody.get("custId");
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
        if (super.isEmpty(this.custMngTellerNo)) {
            super.setMessage("该请求参数custMngTellerNo为空！");
            return false;
        }
        if (super.isEmpty(this.pageNo)) {
            super.setMessage("该请求参数pageNo为空！");
            return false;
        }
        if (super.isEmpty(this.pageSize)) {
            super.setMessage("该请求参数pageSize为空！");
            return false;
        }
        if (super.isEmpty(this.custId)) {
            super.setMessage("该请求参数custId为空！");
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
        if (super.isNotEmpty(this.custMngTellerNo) && this.custMngTellerNo.length() > 10) {
            super.setMessage("该请求参数custMngTellerNo:[" + this.custMngTellerNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.pageNo) && this.pageNo.length() > 5) {
            super.setMessage("该请求参数pageNo:[" + this.pageNo + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.pageSize) && this.pageSize.length() > 5) {
            super.setMessage("该请求参数pageSize:[" + this.pageSize + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.custId) && this.custId.length() > 32) {
            super.setMessage("该请求参数custId:[" + this.custId + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
