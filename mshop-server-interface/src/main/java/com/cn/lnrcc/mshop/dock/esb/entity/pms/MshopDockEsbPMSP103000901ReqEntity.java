package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P103000901-营销平台产品列表查询V1.9.xlsx
 */
public class MshopDockEsbPMSP103000901ReqEntity extends MshopDockEsbPMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户类型 */
    private String head_cust_type = null;

    /** 交易机构 */
    private String head_sub_branch_code = null;

    /** 交易柜员 */
    private String head_inputuser = null;

    /** 法人机构号 */
    private String branch_no = null;

    /** 活动类型 */
    private String activity_type = null;

    /** 活动编号 */
    private String activity_id = null;

    /** 起始存期 */
    private String periodbeg = null;

    /** 终止存期 */
    private String periodend = null;

    /** 查询起始行数 */
    private String query_begin_line = null;

    /** 查询条数 */
    private String query_num = null;

    /** 是否白名单产品 */
    private String is_white_prod = null;

	/**
	 * @return 客户类型
	 */
	public String getHead_cust_type() {
		return this.head_cust_type;
	}

	/**
	 * @param 客户类型
	 */
	public void setHead_cust_type(String head_cust_type) {
		this.head_cust_type = head_cust_type;
	}

	/**
	 * @return 交易机构
	 */
	public String getHead_sub_branch_code() {
		return this.head_sub_branch_code;
	}

	/**
	 * @param 交易机构
	 */
	public void setHead_sub_branch_code(String head_sub_branch_code) {
		this.head_sub_branch_code = head_sub_branch_code;
	}

	/**
	 * @return 交易柜员
	 */
	public String getHead_inputuser() {
		return this.head_inputuser;
	}

	/**
	 * @param 交易柜员
	 */
	public void setHead_inputuser(String head_inputuser) {
		this.head_inputuser = head_inputuser;
	}

	/**
	 * @return 法人机构号
	 */
	public String getBranch_no() {
		return this.branch_no;
	}

	/**
	 * @param 法人机构号
	 */
	public void setBranch_no(String branch_no) {
		this.branch_no = branch_no;
	}

	/**
	 * @return 活动类型
	 */
	public String getActivity_type() {
		return this.activity_type;
	}

	/**
	 * @param 活动类型
	 */
	public void setActivity_type(String activity_type) {
		this.activity_type = activity_type;
	}

	/**
	 * @return 活动编号
	 */
	public String getActivity_id() {
		return this.activity_id;
	}

	/**
	 * @param 活动编号
	 */
	public void setActivity_id(String activity_id) {
		this.activity_id = activity_id;
	}

	/**
	 * @return 起始存期
	 */
	public String getPeriodbeg() {
		return this.periodbeg;
	}

	/**
	 * @param 起始存期
	 */
	public void setPeriodbeg(String periodbeg) {
		this.periodbeg = periodbeg;
	}

	/**
	 * @return 终止存期
	 */
	public String getPeriodend() {
		return this.periodend;
	}

	/**
	 * @param 终止存期
	 */
	public void setPeriodend(String periodend) {
		this.periodend = periodend;
	}

	/**
	 * @return 查询起始行数
	 */
	public String getQuery_begin_line() {
		return this.query_begin_line;
	}

	/**
	 * @param 查询起始行数
	 */
	public void setQuery_begin_line(String query_begin_line) {
		this.query_begin_line = query_begin_line;
	}

	/**
	 * @return 查询条数
	 */
	public String getQuery_num() {
		return this.query_num;
	}

	/**
	 * @param 查询条数
	 */
	public void setQuery_num(String query_num) {
		this.query_num = query_num;
	}

	/**
	 * @return 是否白名单产品
	 */
	public String getIs_white_prod() {
		return this.is_white_prod;
	}

	/**
	 * @param 是否白名单产品
	 */
	public void setIs_white_prod(String is_white_prod) {
		this.is_white_prod = is_white_prod;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSP103000901ReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSP103000901ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSP103000901ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSP103000901ReqEntityMapAppHead = super.getMshopDockEsbPMSCommonReqEntityMap();
        if (mshopDockEsbPMSP103000901ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSP103000901ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSP103000901ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSP103000901ReqEntityMapBody.put("AppHead", mshopDockEsbPMSP103000901ReqEntityMapAppHead);
        }
        // 客户类型
        mshopDockEsbPMSP103000901ReqEntityMapBody.put("head_cust_type", this.head_cust_type);
        // 交易机构
        mshopDockEsbPMSP103000901ReqEntityMapBody.put("head_sub_branch_code", this.head_sub_branch_code);
        // 交易柜员
        mshopDockEsbPMSP103000901ReqEntityMapBody.put("head_inputuser", this.head_inputuser);
        // 法人机构号
        if (super.isNotEmpty(this.branch_no)) {
            mshopDockEsbPMSP103000901ReqEntityMapBody.put("branch_no", this.branch_no);
        }
        // 活动类型
        if (super.isNotEmpty(this.activity_type)) {
            mshopDockEsbPMSP103000901ReqEntityMapBody.put("activity_type", this.activity_type);
        }
        // 活动编号
        if (super.isNotEmpty(this.activity_id)) {
            mshopDockEsbPMSP103000901ReqEntityMapBody.put("activity_id", this.activity_id);
        }
        // 起始存期
        if (super.isNotEmpty(this.periodbeg)) {
            mshopDockEsbPMSP103000901ReqEntityMapBody.put("periodbeg", this.periodbeg);
        }
        // 终止存期
        if (super.isNotEmpty(this.periodend)) {
            mshopDockEsbPMSP103000901ReqEntityMapBody.put("periodend", this.periodend);
        }
        // 查询起始行数
        mshopDockEsbPMSP103000901ReqEntityMapBody.put("query_begin_line", this.query_begin_line);
        // 查询条数
        mshopDockEsbPMSP103000901ReqEntityMapBody.put("query_num", this.query_num);
        // 是否白名单产品
        if (super.isNotEmpty(this.is_white_prod)) {
            mshopDockEsbPMSP103000901ReqEntityMapBody.put("is_white_prod", this.is_white_prod);
        }
        mshopDockEsbPMSP103000901ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSP103000901ReqEntityMap.put("Body", mshopDockEsbPMSP103000901ReqEntityMapBody);
		return mshopDockEsbPMSP103000901ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSP103000901ReqEntityMap(Map<String, Object> mshopDockEsbPMSP103000901ReqEntityMap) {

        Map<String, Object> mshopDockEsbPMSP103000901ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPMSP103000901ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSP103000901ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPMSP103000901ReqEntityMap.get("Body");
        if (mshopDockEsbPMSP103000901ReqEntityMapHead != null
        		&& !mshopDockEsbPMSP103000901ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSP103000901ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSP103000901ReqEntityMapHead);
        }
        if (mshopDockEsbPMSP103000901ReqEntityMapBody == null
        		|| mshopDockEsbPMSP103000901ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSP103000901ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSP103000901ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSP103000901ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSP103000901ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSP103000901ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSP103000901ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonReqEntityMap(mshopDockEsbPMSP103000901ReqEntityMapAppHead);
        }
        // 客户类型
        this.head_cust_type = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("head_cust_type");
        // 交易机构
        this.head_sub_branch_code = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("head_sub_branch_code");
        // 交易柜员
        this.head_inputuser = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("head_inputuser");
        // 法人机构号
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ReqEntityMapBody.get("branch_no"))) {
            this.branch_no = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("branch_no");
        }

        // 活动类型
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ReqEntityMapBody.get("activity_type"))) {
            this.activity_type = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("activity_type");
        }

        // 活动编号
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ReqEntityMapBody.get("activity_id"))) {
            this.activity_id = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("activity_id");
        }

        // 起始存期
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ReqEntityMapBody.get("periodbeg"))) {
            this.periodbeg = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("periodbeg");
        }

        // 终止存期
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ReqEntityMapBody.get("periodend"))) {
            this.periodend = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("periodend");
        }

        // 查询起始行数
        this.query_begin_line = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("query_begin_line");
        // 查询条数
        this.query_num = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("query_num");
        // 是否白名单产品
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ReqEntityMapBody.get("is_white_prod"))) {
            this.is_white_prod = (String) mshopDockEsbPMSP103000901ReqEntityMapBody.get("is_white_prod");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.head_cust_type)) {
            super.setMessage("该请求参数head_cust_type为空！");
            return false;
        }
        if (super.isEmpty(this.head_sub_branch_code)) {
            super.setMessage("该请求参数head_sub_branch_code为空！");
            return false;
        }
        if (super.isEmpty(this.head_inputuser)) {
            super.setMessage("该请求参数head_inputuser为空！");
            return false;
        }
        if (super.isEmpty(this.query_begin_line)) {
            super.setMessage("该请求参数query_begin_line为空！");
            return false;
        }
        if (super.isEmpty(this.query_num)) {
            super.setMessage("该请求参数query_num为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.head_cust_type) && this.head_cust_type.length() > 1) {
            super.setMessage("该请求参数head_cust_type:[" + this.head_cust_type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.head_sub_branch_code) && this.head_sub_branch_code.length() > 12) {
            super.setMessage("该请求参数head_sub_branch_code:[" + this.head_sub_branch_code + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.head_inputuser) && this.head_inputuser.length() > 12) {
            super.setMessage("该请求参数head_inputuser:[" + this.head_inputuser + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.branch_no) && this.branch_no.length() > 32) {
            super.setMessage("该请求参数branch_no:[" + this.branch_no + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.activity_type) && this.activity_type.length() > 4) {
            super.setMessage("该请求参数activity_type:[" + this.activity_type + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.activity_id) && this.activity_id.length() > 12) {
            super.setMessage("该请求参数activity_id:[" + this.activity_id + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.periodbeg) && this.periodbeg.length() > 4) {
            super.setMessage("该请求参数periodbeg:[" + this.periodbeg + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.periodend) && this.periodend.length() > 4) {
            super.setMessage("该请求参数periodend:[" + this.periodend + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.query_begin_line) && this.query_begin_line.length() > 4) {
            super.setMessage("该请求参数query_begin_line:[" + this.query_begin_line + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.query_num) && this.query_num.length() > 4) {
            super.setMessage("该请求参数query_num:[" + this.query_num + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.is_white_prod) && this.is_white_prod.length() > 1) {
            super.setMessage("该请求参数is_white_prod:[" + this.is_white_prod + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
