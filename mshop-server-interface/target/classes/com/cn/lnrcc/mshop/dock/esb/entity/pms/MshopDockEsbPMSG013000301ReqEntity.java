package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013000301-营销平台活动信息查询V1.4.xlsx
 */
public class MshopDockEsbPMSG013000301ReqEntity extends MshopDockEsbPMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户类型 */
    private String head_cust_type = null;

    /** 交易机构 */
    private String head_sub_branch_code = null;

    /** 交易柜员 */
    private String head_inputuser = null;

    /** 产品代码 */
    private String prod_code = null;

    /** 法人机构号 */
    private String branch_no = null;

    /** 查询条数 */
    private String query_num = null;

    /** 查询起始行数 */
    private String query_begin_line = null;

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
	 * @return 产品代码
	 */
	public String getProd_code() {
		return this.prod_code;
	}

	/**
	 * @param 产品代码
	 */
	public void setProd_code(String prod_code) {
		this.prod_code = prod_code;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSG013000301ReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSG013000301ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000301ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000301ReqEntityMapAppHead = super.getMshopDockEsbPMSCommonReqEntityMap();
        if (mshopDockEsbPMSG013000301ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000301ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000301ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSG013000301ReqEntityMapBody.put("AppHead", mshopDockEsbPMSG013000301ReqEntityMapAppHead);
        }
        // 客户类型
        mshopDockEsbPMSG013000301ReqEntityMapBody.put("head_cust_type", this.head_cust_type);
        // 交易机构
        mshopDockEsbPMSG013000301ReqEntityMapBody.put("head_sub_branch_code", this.head_sub_branch_code);
        // 交易柜员
        mshopDockEsbPMSG013000301ReqEntityMapBody.put("head_inputuser", this.head_inputuser);
        // 产品代码
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSG013000301ReqEntityMapBody.put("prod_code", this.prod_code);
        }
        // 法人机构号
        if (super.isNotEmpty(this.branch_no)) {
            mshopDockEsbPMSG013000301ReqEntityMapBody.put("branch_no", this.branch_no);
        }
        // 查询条数
        mshopDockEsbPMSG013000301ReqEntityMapBody.put("query_num", this.query_num);
        // 查询起始行数
        mshopDockEsbPMSG013000301ReqEntityMapBody.put("query_begin_line", this.query_begin_line);
        mshopDockEsbPMSG013000301ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSG013000301ReqEntityMap.put("Body", mshopDockEsbPMSG013000301ReqEntityMapBody);
		return mshopDockEsbPMSG013000301ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG013000301ReqEntityMap(Map<String, Object> mshopDockEsbPMSG013000301ReqEntityMap) {

        Map<String, Object> mshopDockEsbPMSG013000301ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPMSG013000301ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSG013000301ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPMSG013000301ReqEntityMap.get("Body");
        if (mshopDockEsbPMSG013000301ReqEntityMapHead != null
        		&& !mshopDockEsbPMSG013000301ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSG013000301ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSG013000301ReqEntityMapHead);
        }
        if (mshopDockEsbPMSG013000301ReqEntityMapBody == null
        		|| mshopDockEsbPMSG013000301ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSG013000301ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSG013000301ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSG013000301ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSG013000301ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000301ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000301ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonReqEntityMap(mshopDockEsbPMSG013000301ReqEntityMapAppHead);
        }
        // 客户类型
        this.head_cust_type = (String) mshopDockEsbPMSG013000301ReqEntityMapBody.get("head_cust_type");
        // 交易机构
        this.head_sub_branch_code = (String) mshopDockEsbPMSG013000301ReqEntityMapBody.get("head_sub_branch_code");
        // 交易柜员
        this.head_inputuser = (String) mshopDockEsbPMSG013000301ReqEntityMapBody.get("head_inputuser");
        // 产品代码
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ReqEntityMapBody.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSG013000301ReqEntityMapBody.get("prod_code");
        }

        // 法人机构号
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ReqEntityMapBody.get("branch_no"))) {
            this.branch_no = (String) mshopDockEsbPMSG013000301ReqEntityMapBody.get("branch_no");
        }

        // 查询条数
        this.query_num = (String) mshopDockEsbPMSG013000301ReqEntityMapBody.get("query_num");
        // 查询起始行数
        this.query_begin_line = (String) mshopDockEsbPMSG013000301ReqEntityMapBody.get("query_begin_line");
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
        if (super.isEmpty(this.query_num)) {
            super.setMessage("该请求参数query_num为空！");
            return false;
        }
        if (super.isEmpty(this.query_begin_line)) {
            super.setMessage("该请求参数query_begin_line为空！");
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
        if (super.isNotEmpty(this.prod_code) && this.prod_code.length() > 16) {
            super.setMessage("该请求参数prod_code:[" + this.prod_code + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.branch_no) && this.branch_no.length() > 32) {
            super.setMessage("该请求参数branch_no:[" + this.branch_no + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.query_num) && this.query_num.length() > 4) {
            super.setMessage("该请求参数query_num:[" + this.query_num + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.query_begin_line) && this.query_begin_line.length() > 4) {
            super.setMessage("该请求参数query_begin_line:[" + this.query_begin_line + "]超过规定最大长度（4位）！");
            return false;
        }
		return true;
	}

}
