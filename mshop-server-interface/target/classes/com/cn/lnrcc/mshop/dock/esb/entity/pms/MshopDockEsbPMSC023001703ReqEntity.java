package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001703-客户持有权益查询V1.3.xlsx
 */
public class MshopDockEsbPMSC023001703ReqEntity extends MshopDockEsbPMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户类型 */
    private String head_cust_type = null;

    /** 交易机构 */
    private String head_sub_branch_code = null;

    /** 交易柜员 */
    private String head_inputuser = null;

    /** 证件类型 */
    private String id_type = null;

    /** 证件号码 */
    private String id_code = null;

    /** 权益类型 */
    private String material_type = null;

    /** 客户姓名 */
    private String cust_name = null;

    /** 产品代码 */
    private String prod_code = null;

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
	 * @return 权益类型
	 */
	public String getMaterial_type() {
		return this.material_type;
	}

	/**
	 * @param 权益类型
	 */
	public void setMaterial_type(String material_type) {
		this.material_type = material_type;
	}

	/**
	 * @return 客户姓名
	 */
	public String getCust_name() {
		return this.cust_name;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCust_name(String cust_name) {
		this.cust_name = cust_name;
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
	public Map<String, Object> getMshopDockEsbPMSC023001703ReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001703ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001703ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001703ReqEntityMapAppHead = super.getMshopDockEsbPMSCommonReqEntityMap();
        if (mshopDockEsbPMSC023001703ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001703ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001703ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSC023001703ReqEntityMapBody.put("AppHead", mshopDockEsbPMSC023001703ReqEntityMapAppHead);
        }
        // 客户类型
        mshopDockEsbPMSC023001703ReqEntityMapBody.put("head_cust_type", this.head_cust_type);
        // 交易机构
        mshopDockEsbPMSC023001703ReqEntityMapBody.put("head_sub_branch_code", this.head_sub_branch_code);
        // 交易柜员
        mshopDockEsbPMSC023001703ReqEntityMapBody.put("head_inputuser", this.head_inputuser);
        // 证件类型
        if (super.isNotEmpty(this.id_type)) {
            mshopDockEsbPMSC023001703ReqEntityMapBody.put("id_type", this.id_type);
        }
        // 证件号码
        if (super.isNotEmpty(this.id_code)) {
            mshopDockEsbPMSC023001703ReqEntityMapBody.put("id_code", this.id_code);
        }
        // 权益类型
        if (super.isNotEmpty(this.material_type)) {
            mshopDockEsbPMSC023001703ReqEntityMapBody.put("material_type", this.material_type);
        }
        // 客户姓名
        if (super.isNotEmpty(this.cust_name)) {
            mshopDockEsbPMSC023001703ReqEntityMapBody.put("cust_name", this.cust_name);
        }
        // 产品代码
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSC023001703ReqEntityMapBody.put("prod_code", this.prod_code);
        }
        // 查询起始行数
        if (super.isNotEmpty(this.query_begin_line)) {
            mshopDockEsbPMSC023001703ReqEntityMapBody.put("query_begin_line", this.query_begin_line);
        }
        // 查询条数
        if (super.isNotEmpty(this.query_num)) {
            mshopDockEsbPMSC023001703ReqEntityMapBody.put("query_num", this.query_num);
        }
        mshopDockEsbPMSC023001703ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSC023001703ReqEntityMap.put("Body", mshopDockEsbPMSC023001703ReqEntityMapBody);
		return mshopDockEsbPMSC023001703ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001703ReqEntityMap(Map<String, Object> mshopDockEsbPMSC023001703ReqEntityMap) {

        Map<String, Object> mshopDockEsbPMSC023001703ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPMSC023001703ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSC023001703ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPMSC023001703ReqEntityMap.get("Body");
        if (mshopDockEsbPMSC023001703ReqEntityMapHead != null
        		&& !mshopDockEsbPMSC023001703ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSC023001703ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSC023001703ReqEntityMapHead);
        }
        if (mshopDockEsbPMSC023001703ReqEntityMapBody == null
        		|| mshopDockEsbPMSC023001703ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSC023001703ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSC023001703ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSC023001703ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSC023001703ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001703ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001703ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonReqEntityMap(mshopDockEsbPMSC023001703ReqEntityMapAppHead);
        }
        // 客户类型
        this.head_cust_type = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("head_cust_type");
        // 交易机构
        this.head_sub_branch_code = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("head_sub_branch_code");
        // 交易柜员
        this.head_inputuser = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("head_inputuser");
        // 证件类型
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ReqEntityMapBody.get("id_type"))) {
            this.id_type = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("id_type");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ReqEntityMapBody.get("id_code"))) {
            this.id_code = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("id_code");
        }

        // 权益类型
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ReqEntityMapBody.get("material_type"))) {
            this.material_type = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("material_type");
        }

        // 客户姓名
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ReqEntityMapBody.get("cust_name"))) {
            this.cust_name = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("cust_name");
        }

        // 产品代码
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ReqEntityMapBody.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("prod_code");
        }

        // 查询起始行数
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ReqEntityMapBody.get("query_begin_line"))) {
            this.query_begin_line = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("query_begin_line");
        }

        // 查询条数
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ReqEntityMapBody.get("query_num"))) {
            this.query_num = (String) mshopDockEsbPMSC023001703ReqEntityMapBody.get("query_num");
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
        if (super.isNotEmpty(this.id_type) && this.id_type.length() > 12) {
            super.setMessage("该请求参数id_type:[" + this.id_type + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.id_code) && this.id_code.length() > 32) {
            super.setMessage("该请求参数id_code:[" + this.id_code + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_type) && this.material_type.length() > 8) {
            super.setMessage("该请求参数material_type:[" + this.material_type + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.cust_name) && this.cust_name.length() > 64) {
            super.setMessage("该请求参数cust_name:[" + this.cust_name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_code) && this.prod_code.length() > 16) {
            super.setMessage("该请求参数prod_code:[" + this.prod_code + "]超过规定最大长度（16位）！");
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
