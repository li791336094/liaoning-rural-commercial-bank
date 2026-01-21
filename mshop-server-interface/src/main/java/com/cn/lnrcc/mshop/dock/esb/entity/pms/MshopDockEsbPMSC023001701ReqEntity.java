package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001701-客户活动收益历史查询V1.2.xlsx
 */
public class MshopDockEsbPMSC023001701ReqEntity extends MshopDockEsbPMSCommonReqEntity implements Serializable {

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
	public Map<String, Object> getMshopDockEsbPMSC023001701ReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001701ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001701ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001701ReqEntityMapAppHead = super.getMshopDockEsbPMSCommonReqEntityMap();
        if (mshopDockEsbPMSC023001701ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001701ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001701ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSC023001701ReqEntityMapBody.put("AppHead", mshopDockEsbPMSC023001701ReqEntityMapAppHead);
        }
        // 客户类型
        mshopDockEsbPMSC023001701ReqEntityMapBody.put("head_cust_type", this.head_cust_type);
        // 交易机构
        mshopDockEsbPMSC023001701ReqEntityMapBody.put("head_sub_branch_code", this.head_sub_branch_code);
        // 交易柜员
        mshopDockEsbPMSC023001701ReqEntityMapBody.put("head_inputuser", this.head_inputuser);
        // 证件类型
        mshopDockEsbPMSC023001701ReqEntityMapBody.put("id_type", this.id_type);
        // 证件号码
        mshopDockEsbPMSC023001701ReqEntityMapBody.put("id_code", this.id_code);
        // 查询起始行数
        if (super.isNotEmpty(this.query_begin_line)) {
            mshopDockEsbPMSC023001701ReqEntityMapBody.put("query_begin_line", this.query_begin_line);
        }
        // 查询条数
        if (super.isNotEmpty(this.query_num)) {
            mshopDockEsbPMSC023001701ReqEntityMapBody.put("query_num", this.query_num);
        }
        mshopDockEsbPMSC023001701ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSC023001701ReqEntityMap.put("Body", mshopDockEsbPMSC023001701ReqEntityMapBody);
		return mshopDockEsbPMSC023001701ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001701ReqEntityMap(Map<String, Object> mshopDockEsbPMSC023001701ReqEntityMap) {

        Map<String, Object> mshopDockEsbPMSC023001701ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPMSC023001701ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSC023001701ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPMSC023001701ReqEntityMap.get("Body");
        if (mshopDockEsbPMSC023001701ReqEntityMapHead != null
        		&& !mshopDockEsbPMSC023001701ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSC023001701ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSC023001701ReqEntityMapHead);
        }
        if (mshopDockEsbPMSC023001701ReqEntityMapBody == null
        		|| mshopDockEsbPMSC023001701ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSC023001701ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSC023001701ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSC023001701ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSC023001701ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001701ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001701ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonReqEntityMap(mshopDockEsbPMSC023001701ReqEntityMapAppHead);
        }
        // 客户类型
        this.head_cust_type = (String) mshopDockEsbPMSC023001701ReqEntityMapBody.get("head_cust_type");
        // 交易机构
        this.head_sub_branch_code = (String) mshopDockEsbPMSC023001701ReqEntityMapBody.get("head_sub_branch_code");
        // 交易柜员
        this.head_inputuser = (String) mshopDockEsbPMSC023001701ReqEntityMapBody.get("head_inputuser");
        // 证件类型
        this.id_type = (String) mshopDockEsbPMSC023001701ReqEntityMapBody.get("id_type");
        // 证件号码
        this.id_code = (String) mshopDockEsbPMSC023001701ReqEntityMapBody.get("id_code");
        // 查询起始行数
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ReqEntityMapBody.get("query_begin_line"))) {
            this.query_begin_line = (String) mshopDockEsbPMSC023001701ReqEntityMapBody.get("query_begin_line");
        }

        // 查询条数
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ReqEntityMapBody.get("query_num"))) {
            this.query_num = (String) mshopDockEsbPMSC023001701ReqEntityMapBody.get("query_num");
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
        if (super.isEmpty(this.id_type)) {
            super.setMessage("该请求参数id_type为空！");
            return false;
        }
        if (super.isEmpty(this.id_code)) {
            super.setMessage("该请求参数id_code为空！");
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
