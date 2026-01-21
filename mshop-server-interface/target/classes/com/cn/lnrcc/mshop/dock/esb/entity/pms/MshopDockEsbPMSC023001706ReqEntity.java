package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001706-客户持仓查询(列表)V1.2.xlsx
 */
public class MshopDockEsbPMSC023001706ReqEntity extends MshopDockEsbPMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户类型 */
    private String head_cust_type = null;

    /** 交易机构 */
    private String head_sub_branch_code = null;

    /** 交易柜员 */
    private String head_inputuser = null;

    /** 查询方式 */
    private String query_type = null;

    /** 证件类型 */
    private String id_type = null;

    /** 证件号码 */
    private String id_code = null;

    /** 客户名称 */
    private String cust_name = null;

    /** 客户账号 */
    private String settle_no = null;

    /** 查询起始行数 */
    private String query_begin_line = null;

    /** 查询条数 */
    private String query_num = null;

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
	 * @return 查询方式
	 */
	public String getQuery_type() {
		return this.query_type;
	}

	/**
	 * @param 查询方式
	 */
	public void setQuery_type(String query_type) {
		this.query_type = query_type;
	}

	/**
	 * @return 证件类型
	 */
	public String getId_type() {
		return this.id_type;
	}

	/**
	 * @param 证件类型
	 */
	public void setId_type(String id_type) {
		this.id_type = id_type;
	}

	/**
	 * @return 证件号码
	 */
	public String getId_code() {
		return this.id_code;
	}

	/**
	 * @param 证件号码
	 */
	public void setId_code(String id_code) {
		this.id_code = id_code;
	}

	/**
	 * @return 客户名称
	 */
	public String getCust_name() {
		return this.cust_name;
	}

	/**
	 * @param 客户名称
	 */
	public void setCust_name(String cust_name) {
		this.cust_name = cust_name;
	}

	/**
	 * @return 客户账号
	 */
	public String getSettle_no() {
		return this.settle_no;
	}

	/**
	 * @param 客户账号
	 */
	public void setSettle_no(String settle_no) {
		this.settle_no = settle_no;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001706ReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001706ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001706ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001706ReqEntityMapAppHead = super.getMshopDockEsbPMSCommonReqEntityMap();
        if (mshopDockEsbPMSC023001706ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001706ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001706ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSC023001706ReqEntityMapBody.put("AppHead", mshopDockEsbPMSC023001706ReqEntityMapAppHead);
        }
        // 客户类型
        mshopDockEsbPMSC023001706ReqEntityMapBody.put("head_cust_type", this.head_cust_type);
        // 交易机构
        mshopDockEsbPMSC023001706ReqEntityMapBody.put("head_sub_branch_code", this.head_sub_branch_code);
        // 交易柜员
        mshopDockEsbPMSC023001706ReqEntityMapBody.put("head_inputuser", this.head_inputuser);
        // 查询方式
        mshopDockEsbPMSC023001706ReqEntityMapBody.put("query_type", this.query_type);
        // 证件类型
        if (super.isNotEmpty(this.id_type)) {
            mshopDockEsbPMSC023001706ReqEntityMapBody.put("id_type", this.id_type);
        }
        // 证件号码
        if (super.isNotEmpty(this.id_code)) {
            mshopDockEsbPMSC023001706ReqEntityMapBody.put("id_code", this.id_code);
        }
        // 客户名称
        if (super.isNotEmpty(this.cust_name)) {
            mshopDockEsbPMSC023001706ReqEntityMapBody.put("cust_name", this.cust_name);
        }
        // 客户账号
        if (super.isNotEmpty(this.settle_no)) {
            mshopDockEsbPMSC023001706ReqEntityMapBody.put("settle_no", this.settle_no);
        }
        // 查询起始行数
        mshopDockEsbPMSC023001706ReqEntityMapBody.put("query_begin_line", this.query_begin_line);
        // 查询条数
        mshopDockEsbPMSC023001706ReqEntityMapBody.put("query_num", this.query_num);
        mshopDockEsbPMSC023001706ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSC023001706ReqEntityMap.put("Body", mshopDockEsbPMSC023001706ReqEntityMapBody);
		return mshopDockEsbPMSC023001706ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001706ReqEntityMap(Map<String, Object> mshopDockEsbPMSC023001706ReqEntityMap) {

        Map<String, Object> mshopDockEsbPMSC023001706ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPMSC023001706ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSC023001706ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPMSC023001706ReqEntityMap.get("Body");
        if (mshopDockEsbPMSC023001706ReqEntityMapHead != null
        		&& !mshopDockEsbPMSC023001706ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSC023001706ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSC023001706ReqEntityMapHead);
        }
        if (mshopDockEsbPMSC023001706ReqEntityMapBody == null
        		|| mshopDockEsbPMSC023001706ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSC023001706ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSC023001706ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSC023001706ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSC023001706ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001706ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001706ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonReqEntityMap(mshopDockEsbPMSC023001706ReqEntityMapAppHead);
        }
        // 客户类型
        this.head_cust_type = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("head_cust_type");
        // 交易机构
        this.head_sub_branch_code = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("head_sub_branch_code");
        // 交易柜员
        this.head_inputuser = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("head_inputuser");
        // 查询方式
        this.query_type = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("query_type");
        // 证件类型
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ReqEntityMapBody.get("id_type"))) {
            this.id_type = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("id_type");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ReqEntityMapBody.get("id_code"))) {
            this.id_code = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("id_code");
        }

        // 客户名称
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ReqEntityMapBody.get("cust_name"))) {
            this.cust_name = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("cust_name");
        }

        // 客户账号
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ReqEntityMapBody.get("settle_no"))) {
            this.settle_no = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("settle_no");
        }

        // 查询起始行数
        this.query_begin_line = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("query_begin_line");
        // 查询条数
        this.query_num = (String) mshopDockEsbPMSC023001706ReqEntityMapBody.get("query_num");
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
        if (super.isEmpty(this.query_type)) {
            super.setMessage("该请求参数query_type为空！");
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
        if (super.isNotEmpty(this.query_type) && this.query_type.length() > 1) {
            super.setMessage("该请求参数query_type:[" + this.query_type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.id_type) && this.id_type.length() > 12) {
            super.setMessage("该请求参数id_type:[" + this.id_type + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.id_code) && this.id_code.length() > 32) {
            super.setMessage("该请求参数id_code:[" + this.id_code + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.cust_name) && this.cust_name.length() > 64) {
            super.setMessage("该请求参数cust_name:[" + this.cust_name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.settle_no) && this.settle_no.length() > 32) {
            super.setMessage("该请求参数settle_no:[" + this.settle_no + "]超过规定最大长度（32位）！");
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
		return true;
	}

}
