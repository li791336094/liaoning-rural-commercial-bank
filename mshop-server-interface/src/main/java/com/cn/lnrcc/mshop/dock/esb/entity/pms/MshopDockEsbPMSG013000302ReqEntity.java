package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动明细信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013000302-营销平台活动明细信息查询V1.4.xlsx
 */
public class MshopDockEsbPMSG013000302ReqEntity extends MshopDockEsbPMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户类型 */
    private String head_cust_type = null;

    /** 交易机构 */
    private String head_sub_branch_code = null;

    /** 交易柜员 */
    private String head_inputuser = null;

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
	public Map<String, Object> getMshopDockEsbPMSG013000302ReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSG013000302ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000302ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000302ReqEntityMapAppHead = super.getMshopDockEsbPMSCommonReqEntityMap();
        if (mshopDockEsbPMSG013000302ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000302ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000302ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSG013000302ReqEntityMapBody.put("AppHead", mshopDockEsbPMSG013000302ReqEntityMapAppHead);
        }
        // 客户类型
        mshopDockEsbPMSG013000302ReqEntityMapBody.put("head_cust_type", this.head_cust_type);
        // 交易机构
        mshopDockEsbPMSG013000302ReqEntityMapBody.put("head_sub_branch_code", this.head_sub_branch_code);
        // 交易柜员
        mshopDockEsbPMSG013000302ReqEntityMapBody.put("head_inputuser", this.head_inputuser);
        // 活动编号
        mshopDockEsbPMSG013000302ReqEntityMapBody.put("mark_no", this.mark_no);
        mshopDockEsbPMSG013000302ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSG013000302ReqEntityMap.put("Body", mshopDockEsbPMSG013000302ReqEntityMapBody);
		return mshopDockEsbPMSG013000302ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG013000302ReqEntityMap(Map<String, Object> mshopDockEsbPMSG013000302ReqEntityMap) {

        Map<String, Object> mshopDockEsbPMSG013000302ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPMSG013000302ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSG013000302ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPMSG013000302ReqEntityMap.get("Body");
        if (mshopDockEsbPMSG013000302ReqEntityMapHead != null
        		&& !mshopDockEsbPMSG013000302ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSG013000302ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSG013000302ReqEntityMapHead);
        }
        if (mshopDockEsbPMSG013000302ReqEntityMapBody == null
        		|| mshopDockEsbPMSG013000302ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSG013000302ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSG013000302ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSG013000302ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSG013000302ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000302ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000302ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonReqEntityMap(mshopDockEsbPMSG013000302ReqEntityMapAppHead);
        }
        // 客户类型
        this.head_cust_type = (String) mshopDockEsbPMSG013000302ReqEntityMapBody.get("head_cust_type");
        // 交易机构
        this.head_sub_branch_code = (String) mshopDockEsbPMSG013000302ReqEntityMapBody.get("head_sub_branch_code");
        // 交易柜员
        this.head_inputuser = (String) mshopDockEsbPMSG013000302ReqEntityMapBody.get("head_inputuser");
        // 活动编号
        this.mark_no = (String) mshopDockEsbPMSG013000302ReqEntityMapBody.get("mark_no");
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
        if (super.isEmpty(this.mark_no)) {
            super.setMessage("该请求参数mark_no为空！");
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
        if (super.isNotEmpty(this.mark_no) && this.mark_no.length() > 12) {
            super.setMessage("该请求参数mark_no:[" + this.mark_no + "]超过规定最大长度（12位）！");
            return false;
        }
		return true;
	}

}
