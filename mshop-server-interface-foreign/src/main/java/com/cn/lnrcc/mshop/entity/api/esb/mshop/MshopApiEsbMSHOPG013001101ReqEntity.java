package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013001101-营销线索列表查询V1.1.xlsx
 */
public class MshopApiEsbMSHOPG013001101ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 页号 */
    private String pageNo = null;

    /** 页件数 */
    private String pageSize = null;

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
	 * @param mshopApiEsbMSHOPG013001101ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG013001101ReqEntity(Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG013001101ReqEntityMap(mshopApiEsbMSHOPG013001101ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG013001101ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG013001101ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG013001101ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001101ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG013001101ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 页号
        mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("pageNo", this.pageNo);
        // 页件数
        mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("pageSize", this.pageSize);
        // 客户经理柜员号
        mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        // 手机号标识
        if (super.isNotEmpty(this.phoneIdent)) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("phoneIdent", this.phoneIdent);
        }
        // 法人机构
        if (super.isNotEmpty(this.artifOrg)) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("artifOrg", this.artifOrg);
        }
        // 网点机构
        if (super.isNotEmpty(this.outletsOrg)) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("outletsOrg", this.outletsOrg);
        }
        // 客户姓名
        if (super.isNotEmpty(this.custSname)) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("custSname", this.custSname);
        }
        // 手机号
        if (super.isNotEmpty(this.phone)) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("phone", this.phone);
        }
        // 线索状态
        if (super.isNotEmpty(this.clueStatus)) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("clueStatus", this.clueStatus);
        }
        // 线索日期
        if (super.isNotEmpty(this.clueDate)) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("clueDate", this.clueDate);
        }
        // 领用日期
        if (super.isNotEmpty(this.collectDate)) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("collectDate", this.collectDate);
        }
        // 已办理日期
        if (super.isNotEmpty(this.finishHandleDate)) {
            mshopApiEsbMSHOPG013001101ReqEntityMapBody.put("finishHandleDate", this.finishHandleDate);
        }
        mshopApiEsbMSHOPG013001101ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG013001101ReqEntityMap.put("Body", mshopApiEsbMSHOPG013001101ReqEntityMapBody);
		return mshopApiEsbMSHOPG013001101ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG013001101ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG013001101ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001101ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG013001101ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG013001101ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG013001101ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG013001101ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001101ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG013001101ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG013001101ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG013001101ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG013001101ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG013001101ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG013001101ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001101ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG013001101ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("nonceStr");
        // 页号
        this.pageNo = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("pageNo");
        // 页件数
        this.pageSize = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("pageSize");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("custMngTellerNo");
        // 手机号标识
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("phoneIdent"))) {
            this.phoneIdent = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("phoneIdent");
        }

        // 法人机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("artifOrg"))) {
            this.artifOrg = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("artifOrg");
        }

        // 网点机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("outletsOrg"))) {
            this.outletsOrg = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("outletsOrg");
        }

        // 客户姓名
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("custSname"))) {
            this.custSname = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("custSname");
        }

        // 手机号
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("phone"))) {
            this.phone = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("phone");
        }

        // 线索状态
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("clueStatus"))) {
            this.clueStatus = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("clueStatus");
        }

        // 线索日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("clueDate"))) {
            this.clueDate = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("clueDate");
        }

        // 领用日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("collectDate"))) {
            this.collectDate = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("collectDate");
        }

        // 已办理日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("finishHandleDate"))) {
            this.finishHandleDate = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("finishHandleDate");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001101ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG013001101ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("nonceStr");
        // 页号
        this.pageNo = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("pageNo");
        // 页件数
        this.pageSize = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("pageSize");
        // 客户经理柜员号
        this.custMngTellerNo = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("custMngTellerNo");
        // 手机号标识
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("phoneIdent"))) {
            this.phoneIdent = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("phoneIdent");
        }

        // 法人机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("artifOrg"))) {
            this.artifOrg = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("artifOrg");
        }

        // 网点机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("outletsOrg"))) {
            this.outletsOrg = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("outletsOrg");
        }

        // 客户姓名
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("custSname"))) {
            this.custSname = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("custSname");
        }

        // 手机号
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("phone"))) {
            this.phone = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("phone");
        }

        // 线索状态
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("clueStatus"))) {
            this.clueStatus = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("clueStatus");
        }

        // 线索日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("clueDate"))) {
            this.clueDate = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("clueDate");
        }

        // 领用日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("collectDate"))) {
            this.collectDate = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("collectDate");
        }

        // 已办理日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("finishHandleDate"))) {
            this.finishHandleDate = (String) mshopApiEsbMSHOPG013001101ReqEntityMapBody.get("finishHandleDate");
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
        if (super.isEmpty(this.pageNo)) {
            super.setMessage("该请求参数pageNo为空！");
            return false;
        }
        if (super.isEmpty(this.pageSize)) {
            super.setMessage("该请求参数pageSize为空！");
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
        if (super.isNotEmpty(this.pageNo) && this.pageNo.length() > 5) {
            super.setMessage("该请求参数pageNo:[" + this.pageNo + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.pageSize) && this.pageSize.length() > 5) {
            super.setMessage("该请求参数pageSize:[" + this.pageSize + "]超过规定最大长度（5位）！");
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
