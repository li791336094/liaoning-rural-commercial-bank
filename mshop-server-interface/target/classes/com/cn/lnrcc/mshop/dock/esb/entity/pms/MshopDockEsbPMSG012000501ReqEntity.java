package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--营销平台活动凭证领取--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012000501-营销平台活动凭证领取V1.3.xlsx
 */
public class MshopDockEsbPMSG012000501ReqEntity extends MshopDockEsbPMSCommonReqEntity implements Serializable {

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

    /** 客户名称 */
    private String cust_name = null;

    /** 手机号 */
    private String telph_no = null;

    /** 活动ID */
    private String activitypl_id = null;

    /** 账号 */
    private String settle_no = null;

    /** 子账户序号 */
    private String settle_seno = null;

    /** 面额 */
    private String config_denomi = null;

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
	 * @return 手机号
	 */
	public String getTelph_no() {
		return this.telph_no;
	}

	/**
	 * @param 手机号
	 */
	public void setTelph_no(String telph_no) {
		this.telph_no = telph_no;
	}

	/**
	 * @return 活动ID
	 */
	public String getActivitypl_id() {
		return this.activitypl_id;
	}

	/**
	 * @param 活动ID
	 */
	public void setActivitypl_id(String activitypl_id) {
		this.activitypl_id = activitypl_id;
	}

	/**
	 * @return 账号
	 */
	public String getSettle_no() {
		return this.settle_no;
	}

	/**
	 * @param 账号
	 */
	public void setSettle_no(String settle_no) {
		this.settle_no = settle_no;
	}

	/**
	 * @return 子账户序号
	 */
	public String getSettle_seno() {
		return this.settle_seno;
	}

	/**
	 * @param 子账户序号
	 */
	public void setSettle_seno(String settle_seno) {
		this.settle_seno = settle_seno;
	}

	/**
	 * @return 面额
	 */
	public String getConfig_denomi() {
		return this.config_denomi;
	}

	/**
	 * @param 面额
	 */
	public void setConfig_denomi(String config_denomi) {
		this.config_denomi = config_denomi;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSG012000501ReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSG012000501ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG012000501ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG012000501ReqEntityMapAppHead = super.getMshopDockEsbPMSCommonReqEntityMap();
        if (mshopDockEsbPMSG012000501ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSG012000501ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG012000501ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSG012000501ReqEntityMapBody.put("AppHead", mshopDockEsbPMSG012000501ReqEntityMapAppHead);
        }
        // 客户类型
        mshopDockEsbPMSG012000501ReqEntityMapBody.put("head_cust_type", this.head_cust_type);
        // 交易机构
        mshopDockEsbPMSG012000501ReqEntityMapBody.put("head_sub_branch_code", this.head_sub_branch_code);
        // 交易柜员
        mshopDockEsbPMSG012000501ReqEntityMapBody.put("head_inputuser", this.head_inputuser);
        // 证件类型
        mshopDockEsbPMSG012000501ReqEntityMapBody.put("id_type", this.id_type);
        // 证件号码
        mshopDockEsbPMSG012000501ReqEntityMapBody.put("id_code", this.id_code);
        // 客户名称
        if (super.isNotEmpty(this.cust_name)) {
            mshopDockEsbPMSG012000501ReqEntityMapBody.put("cust_name", this.cust_name);
        }
        // 手机号
        if (super.isNotEmpty(this.telph_no)) {
            mshopDockEsbPMSG012000501ReqEntityMapBody.put("telph_no", this.telph_no);
        }
        // 活动ID
        if (super.isNotEmpty(this.activitypl_id)) {
            mshopDockEsbPMSG012000501ReqEntityMapBody.put("activitypl_id", this.activitypl_id);
        }
        // 账号
        if (super.isNotEmpty(this.settle_no)) {
            mshopDockEsbPMSG012000501ReqEntityMapBody.put("settle_no", this.settle_no);
        }
        // 子账户序号
        if (super.isNotEmpty(this.settle_seno)) {
            mshopDockEsbPMSG012000501ReqEntityMapBody.put("settle_seno", this.settle_seno);
        }
        // 面额
        if (super.isNotEmpty(this.config_denomi)) {
            mshopDockEsbPMSG012000501ReqEntityMapBody.put("config_denomi", this.config_denomi);
        }
        mshopDockEsbPMSG012000501ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSG012000501ReqEntityMap.put("Body", mshopDockEsbPMSG012000501ReqEntityMapBody);
		return mshopDockEsbPMSG012000501ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG012000501ReqEntityMap(Map<String, Object> mshopDockEsbPMSG012000501ReqEntityMap) {

        Map<String, Object> mshopDockEsbPMSG012000501ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPMSG012000501ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSG012000501ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPMSG012000501ReqEntityMap.get("Body");
        if (mshopDockEsbPMSG012000501ReqEntityMapHead != null
        		&& !mshopDockEsbPMSG012000501ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSG012000501ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSG012000501ReqEntityMapHead);
        }
        if (mshopDockEsbPMSG012000501ReqEntityMapBody == null
        		|| mshopDockEsbPMSG012000501ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSG012000501ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSG012000501ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSG012000501ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSG012000501ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSG012000501ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG012000501ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonReqEntityMap(mshopDockEsbPMSG012000501ReqEntityMapAppHead);
        }
        // 客户类型
        this.head_cust_type = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("head_cust_type");
        // 交易机构
        this.head_sub_branch_code = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("head_sub_branch_code");
        // 交易柜员
        this.head_inputuser = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("head_inputuser");
        // 证件类型
        this.id_type = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("id_type");
        // 证件号码
        this.id_code = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("id_code");
        // 客户名称
        if (super.isNotEmpty(mshopDockEsbPMSG012000501ReqEntityMapBody.get("cust_name"))) {
            this.cust_name = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("cust_name");
        }

        // 手机号
        if (super.isNotEmpty(mshopDockEsbPMSG012000501ReqEntityMapBody.get("telph_no"))) {
            this.telph_no = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("telph_no");
        }

        // 活动ID
        if (super.isNotEmpty(mshopDockEsbPMSG012000501ReqEntityMapBody.get("activitypl_id"))) {
            this.activitypl_id = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("activitypl_id");
        }

        // 账号
        if (super.isNotEmpty(mshopDockEsbPMSG012000501ReqEntityMapBody.get("settle_no"))) {
            this.settle_no = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("settle_no");
        }

        // 子账户序号
        if (super.isNotEmpty(mshopDockEsbPMSG012000501ReqEntityMapBody.get("settle_seno"))) {
            this.settle_seno = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("settle_seno");
        }

        // 面额
        if (super.isNotEmpty(mshopDockEsbPMSG012000501ReqEntityMapBody.get("config_denomi"))) {
            this.config_denomi = (String) mshopDockEsbPMSG012000501ReqEntityMapBody.get("config_denomi");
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
        if (super.isNotEmpty(this.cust_name) && this.cust_name.length() > 64) {
            super.setMessage("该请求参数cust_name:[" + this.cust_name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.telph_no) && this.telph_no.length() > 12) {
            super.setMessage("该请求参数telph_no:[" + this.telph_no + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.activitypl_id) && this.activitypl_id.length() > 12) {
            super.setMessage("该请求参数activitypl_id:[" + this.activitypl_id + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.settle_no) && this.settle_no.length() > 32) {
            super.setMessage("该请求参数settle_no:[" + this.settle_no + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.settle_seno) && this.settle_seno.length() > 8) {
            super.setMessage("该请求参数settle_seno:[" + this.settle_seno + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.config_denomi) && this.config_denomi.length() > 18) {
            super.setMessage("该请求参数config_denomi:[" + this.config_denomi + "]超过规定最大长度（18位）！");
            return false;
        }
		return true;
	}

}
