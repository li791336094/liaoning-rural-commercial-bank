package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--获取营销线索数--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001308-获取营销线索数V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001308ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 客户经理柜员号 */
    private String custMngTellerNo = null;

    /** 手机号标识 */
    private String phoneIdent = null;

    /** 法人机构 */
    private String artifOrg = null;

    /** 网点机构 */
    private String outletsOrg = null;

    /** 客户姓名 */
    private String custSname = null;

    /** 手机号 */
    private String phone = null;

    /** 线索状态 */
    private String clueStatus = null;

    /** 线索日期 */
    private String clueDate = null;

    /** 领用日期 */
    private String collectDate = null;

    /** 已办理日期 */
    private String finishHandleDate = null;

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
	 * @return 手机号标识
	 */
	public String getPhoneIdent() {
		return this.phoneIdent;
	}

	/**
	 * @param 手机号标识
	 */
	public void setPhoneIdent(String phoneIdent) {
		this.phoneIdent = phoneIdent;
	}

	/**
	 * @return 法人机构
	 */
	public String getArtifOrg() {
		return this.artifOrg;
	}

	/**
	 * @param 法人机构
	 */
	public void setArtifOrg(String artifOrg) {
		this.artifOrg = artifOrg;
	}

	/**
	 * @return 网点机构
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
	}

	/**
	 * @return 客户姓名
	 */
	public String getCustSname() {
		return this.custSname;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCustSname(String custSname) {
		this.custSname = custSname;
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
	 * @return 线索日期
	 */
	public String getClueDate() {
		return this.clueDate;
	}

	/**
	 * @param 线索日期
	 */
	public void setClueDate(String clueDate) {
		this.clueDate = clueDate;
	}

	/**
	 * @return 领用日期
	 */
	public String getCollectDate() {
		return this.collectDate;
	}

	/**
	 * @param 领用日期
	 */
	public void setCollectDate(String collectDate) {
		this.collectDate = collectDate;
	}

	/**
	 * @return 已办理日期
	 */
	public String getFinishHandleDate() {
		return this.finishHandleDate;
	}

	/**
	 * @param 已办理日期
	 */
	public void setFinishHandleDate(String finishHandleDate) {
		this.finishHandleDate = finishHandleDate;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001308ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001308ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001308ReqEntityMap(mshopApiEsbMSHOPG012001308ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001308ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001308ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001308ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001308ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001308ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 客户经理柜员号
        mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        // 手机号标识
        if (super.isNotEmpty(this.phoneIdent)) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("phoneIdent", this.phoneIdent);
        }
        // 法人机构
        if (super.isNotEmpty(this.artifOrg)) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("artifOrg", this.artifOrg);
        }
        // 网点机构
        if (super.isNotEmpty(this.outletsOrg)) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("outletsOrg", this.outletsOrg);
        }
        // 客户姓名
        if (super.isNotEmpty(this.custSname)) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("custSname", this.custSname);
        }
        // 手机号
        if (super.isNotEmpty(this.phone)) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("phone", this.phone);
        }
        // 线索状态
        if (super.isNotEmpty(this.clueStatus)) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("clueStatus", this.clueStatus);
        }
        // 线索日期
        if (super.isNotEmpty(this.clueDate)) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("clueDate", this.clueDate);
        }
        // 领用日期
        if (super.isNotEmpty(this.collectDate)) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("collectDate", this.collectDate);
        }
        // 已办理日期
        if (super.isNotEmpty(this.finishHandleDate)) {
            mshopApiEsbMSHOPG012001308ReqEntityMapBody.put("finishHandleDate", this.finishHandleDate);
        }
        mshopApiEsbMSHOPG012001308ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001308ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001308ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001308ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001308ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001308ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001308ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001308ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001308ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001308ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001308ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001308ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001308ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001308ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001308ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001308ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001308ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001308ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001308ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001308ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("nonceStr");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("custMngTellerNo");
        // 手机号标识
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("phoneIdent"))) {
            this.phoneIdent = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("phoneIdent");
        }

        // 法人机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("artifOrg"))) {
            this.artifOrg = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("artifOrg");
        }

        // 网点机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("outletsOrg"))) {
            this.outletsOrg = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("outletsOrg");
        }

        // 客户姓名
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("custSname"))) {
            this.custSname = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("custSname");
        }

        // 手机号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("phone"))) {
            this.phone = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("phone");
        }

        // 线索状态
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("clueStatus"))) {
            this.clueStatus = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("clueStatus");
        }

        // 线索日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("clueDate"))) {
            this.clueDate = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("clueDate");
        }

        // 领用日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("collectDate"))) {
            this.collectDate = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("collectDate");
        }

        // 已办理日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("finishHandleDate"))) {
            this.finishHandleDate = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("finishHandleDate");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001308ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001308ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("nonceStr");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("custMngTellerNo");
        // 手机号标识
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("phoneIdent"))) {
            this.phoneIdent = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("phoneIdent");
        }

        // 法人机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("artifOrg"))) {
            this.artifOrg = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("artifOrg");
        }

        // 网点机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("outletsOrg"))) {
            this.outletsOrg = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("outletsOrg");
        }

        // 客户姓名
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("custSname"))) {
            this.custSname = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("custSname");
        }

        // 手机号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("phone"))) {
            this.phone = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("phone");
        }

        // 线索状态
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("clueStatus"))) {
            this.clueStatus = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("clueStatus");
        }

        // 线索日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("clueDate"))) {
            this.clueDate = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("clueDate");
        }

        // 领用日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("collectDate"))) {
            this.collectDate = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("collectDate");
        }

        // 已办理日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("finishHandleDate"))) {
            this.finishHandleDate = (String) mshopApiEsbMSHOPG012001308ReqEntityMapBody.get("finishHandleDate");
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
        if (super.isNotEmpty(this.custMngTellerNo) && this.custMngTellerNo.length() > 10) {
            super.setMessage("该请求参数custMngTellerNo:[" + this.custMngTellerNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.phoneIdent) && this.phoneIdent.length() > 1) {
            super.setMessage("该请求参数phoneIdent:[" + this.phoneIdent + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.artifOrg) && this.artifOrg.length() > 10) {
            super.setMessage("该请求参数artifOrg:[" + this.artifOrg + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.outletsOrg) && this.outletsOrg.length() > 10) {
            super.setMessage("该请求参数outletsOrg:[" + this.outletsOrg + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.custSname) && this.custSname.length() > 40) {
            super.setMessage("该请求参数custSname:[" + this.custSname + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.phone) && this.phone.length() > 11) {
            super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（11位）！");
            return false;
        }
        if (super.isNotEmpty(this.clueStatus) && this.clueStatus.length() > 1) {
            super.setMessage("该请求参数clueStatus:[" + this.clueStatus + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.clueDate) && this.clueDate.length() > 8) {
            super.setMessage("该请求参数clueDate:[" + this.clueDate + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.collectDate) && this.collectDate.length() > 8) {
            super.setMessage("该请求参数collectDate:[" + this.collectDate + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.finishHandleDate) && this.finishHandleDate.length() > 8) {
            super.setMessage("该请求参数finishHandleDate:[" + this.finishHandleDate + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
