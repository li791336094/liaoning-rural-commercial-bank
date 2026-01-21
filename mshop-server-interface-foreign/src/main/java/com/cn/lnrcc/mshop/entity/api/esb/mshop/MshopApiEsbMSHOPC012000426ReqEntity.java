package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--通用客户信息管理--客户自定义标签修改--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C012000426-客户自定义标签修改V1.0.xlsx
 */
public class MshopApiEsbMSHOPC012000426ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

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

    /** 标签ID组 */
    private String tagIdGroup = null;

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
	 * @return 标签ID组
	 */
	public String getTagIdGroup() {
		return this.tagIdGroup;
	}

	/**
	 * @param 标签ID组
	 */
	public void setTagIdGroup(String tagIdGroup) {
		this.tagIdGroup = tagIdGroup;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPC012000426ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPC012000426ReqEntity(Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPC012000426ReqEntityMap(mshopApiEsbMSHOPC012000426ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC012000426ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPC012000426ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC012000426ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC012000426ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPC012000426ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPC012000426ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPC012000426ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 客户经理柜员号
        mshopApiEsbMSHOPC012000426ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        // 页号
        mshopApiEsbMSHOPC012000426ReqEntityMapBody.put("pageNo", this.pageNo);
        // 页件数
        mshopApiEsbMSHOPC012000426ReqEntityMapBody.put("pageSize", this.pageSize);
        // 客户id
        mshopApiEsbMSHOPC012000426ReqEntityMapBody.put("custId", this.custId);
        // 标签ID组
        mshopApiEsbMSHOPC012000426ReqEntityMapBody.put("tagIdGroup", this.tagIdGroup);
        mshopApiEsbMSHOPC012000426ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPC012000426ReqEntityMap.put("Body", mshopApiEsbMSHOPC012000426ReqEntityMapBody);
		return mshopApiEsbMSHOPC012000426ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC012000426ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPC012000426ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC012000426ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPC012000426ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPC012000426ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPC012000426ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPC012000426ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPC012000426ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPC012000426ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPC012000426ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPC012000426ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPC012000426ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPC012000426ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC012000426ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC012000426ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPC012000426ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("nonceStr");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("custMngTellerNo");
        // 页号
        this.pageNo = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("pageNo");
        // 页件数
        this.pageSize = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("pageSize");
        // 客户id
        this.custId = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("custId");
        // 标签ID组
        this.tagIdGroup = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("tagIdGroup");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC012000426ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPC012000426ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("nonceStr");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("custMngTellerNo");
        // 页号
        this.pageNo = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("pageNo");
        // 页件数
        this.pageSize = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("pageSize");
        // 客户id
        this.custId = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("custId");
        // 标签ID组
        this.tagIdGroup = (String) mshopApiEsbMSHOPC012000426ReqEntityMapBody.get("tagIdGroup");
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
        if (super.isEmpty(this.tagIdGroup)) {
            super.setMessage("该请求参数tagIdGroup为空！");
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
        if (super.isNotEmpty(this.tagIdGroup) && this.tagIdGroup.length() > 7000) {
            super.setMessage("该请求参数tagIdGroup:[" + this.tagIdGroup + "]超过规定最大长度（7000位）！");
            return false;
        }
		return true;
	}

}
