package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013000303-营销活动明细团购信息查询V1.3.xlsx
 */
public class MshopDockEsbPMSG013000303ReqEntity extends MshopDockEsbPMSCommonReqEntity implements Serializable {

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

    /** 活动编号 */
    private String mark_no = null;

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
	 * @return 活动编号
	 */
	public String getMark_no() {
		return this.mark_no;
	}

	/**
	 * @param 活动编号
	 */
	public void setMark_no(String mark_no) {
		this.mark_no = mark_no;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSG013000303ReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSG013000303ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000303ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000303ReqEntityMapAppHead = super.getMshopDockEsbPMSCommonReqEntityMap();
        if (mshopDockEsbPMSG013000303ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000303ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000303ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSG013000303ReqEntityMapBody.put("AppHead", mshopDockEsbPMSG013000303ReqEntityMapAppHead);
        }
        // 客户类型
        mshopDockEsbPMSG013000303ReqEntityMapBody.put("head_cust_type", this.head_cust_type);
        // 交易机构
        mshopDockEsbPMSG013000303ReqEntityMapBody.put("head_sub_branch_code", this.head_sub_branch_code);
        // 交易柜员
        mshopDockEsbPMSG013000303ReqEntityMapBody.put("head_inputuser", this.head_inputuser);
        // 产品代码
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSG013000303ReqEntityMapBody.put("prod_code", this.prod_code);
        }
        // 法人机构号
        if (super.isNotEmpty(this.branch_no)) {
            mshopDockEsbPMSG013000303ReqEntityMapBody.put("branch_no", this.branch_no);
        }
        // 活动编号
        if (super.isNotEmpty(this.mark_no)) {
            mshopDockEsbPMSG013000303ReqEntityMapBody.put("mark_no", this.mark_no);
        }
        mshopDockEsbPMSG013000303ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSG013000303ReqEntityMap.put("Body", mshopDockEsbPMSG013000303ReqEntityMapBody);
		return mshopDockEsbPMSG013000303ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG013000303ReqEntityMap(Map<String, Object> mshopDockEsbPMSG013000303ReqEntityMap) {

        Map<String, Object> mshopDockEsbPMSG013000303ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPMSG013000303ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSG013000303ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPMSG013000303ReqEntityMap.get("Body");
        if (mshopDockEsbPMSG013000303ReqEntityMapHead != null
        		&& !mshopDockEsbPMSG013000303ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSG013000303ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSG013000303ReqEntityMapHead);
        }
        if (mshopDockEsbPMSG013000303ReqEntityMapBody == null
        		|| mshopDockEsbPMSG013000303ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSG013000303ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSG013000303ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSG013000303ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSG013000303ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000303ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000303ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonReqEntityMap(mshopDockEsbPMSG013000303ReqEntityMapAppHead);
        }
        // 客户类型
        this.head_cust_type = (String) mshopDockEsbPMSG013000303ReqEntityMapBody.get("head_cust_type");
        // 交易机构
        this.head_sub_branch_code = (String) mshopDockEsbPMSG013000303ReqEntityMapBody.get("head_sub_branch_code");
        // 交易柜员
        this.head_inputuser = (String) mshopDockEsbPMSG013000303ReqEntityMapBody.get("head_inputuser");
        // 产品代码
        if (super.isNotEmpty(mshopDockEsbPMSG013000303ReqEntityMapBody.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSG013000303ReqEntityMapBody.get("prod_code");
        }

        // 法人机构号
        if (super.isNotEmpty(mshopDockEsbPMSG013000303ReqEntityMapBody.get("branch_no"))) {
            this.branch_no = (String) mshopDockEsbPMSG013000303ReqEntityMapBody.get("branch_no");
        }

        // 活动编号
        if (super.isNotEmpty(mshopDockEsbPMSG013000303ReqEntityMapBody.get("mark_no"))) {
            this.mark_no = (String) mshopDockEsbPMSG013000303ReqEntityMapBody.get("mark_no");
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
        if (super.isNotEmpty(this.prod_code) && this.prod_code.length() > 16) {
            super.setMessage("该请求参数prod_code:[" + this.prod_code + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.branch_no) && this.branch_no.length() > 32) {
            super.setMessage("该请求参数branch_no:[" + this.branch_no + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_no) && this.mark_no.length() > 12) {
            super.setMessage("该请求参数mark_no:[" + this.mark_no + "]超过规定最大长度（12位）！");
            return false;
        }
		return true;
	}

}
