package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--队列信息组--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002004-渠道客户经理代叫号查询V1.1.xlsx
 */
public class MshopDockEsbBSSC023002004ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 排队号 */
    private String QueueNo = null;

    /** 队列号校验码 */
    private String QueueTpChkCode = null;

    /** 客户名称 */
    private String CustName = null;

    /** 排队状态 */
    private String QueueTpStatus = null;

	/**
	 * @return 排队号
	 */
	public String getQueueNo() {
		return this.QueueNo;
	}

	/**
	 * @param 排队号
	 */
	public void setQueueNo(String QueueNo) {
		this.QueueNo = QueueNo;
	}

	/**
	 * @return 队列号校验码
	 */
	public String getQueueTpChkCode() {
		return this.QueueTpChkCode;
	}

	/**
	 * @param 队列号校验码
	 */
	public void setQueueTpChkCode(String QueueTpChkCode) {
		this.QueueTpChkCode = QueueTpChkCode;
	}

	/**
	 * @return 客户名称
	 */
	public String getCustName() {
		return this.CustName;
	}

	/**
	 * @param 客户名称
	 */
	public void setCustName(String CustName) {
		this.CustName = CustName;
	}

	/**
	 * @return 排队状态
	 */
	public String getQueueTpStatus() {
		return this.QueueTpStatus;
	}

	/**
	 * @param 排队状态
	 */
	public void setQueueTpStatus(String QueueTpStatus) {
		this.QueueTpStatus = QueueTpStatus;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023002004ListRespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023002004ListRespEntityMap = new HashMap<String, Object>();
        // 排队号
        if (super.isNotEmpty(this.QueueNo)) {
            mshopDockEsbBSSC023002004ListRespEntityMap.put("QueueNo", this.QueueNo);
        }
        // 队列号校验码
        if (super.isNotEmpty(this.QueueTpChkCode)) {
            mshopDockEsbBSSC023002004ListRespEntityMap.put("QueueTpChkCode", this.QueueTpChkCode);
        }
        // 客户名称
        if (super.isNotEmpty(this.CustName)) {
            mshopDockEsbBSSC023002004ListRespEntityMap.put("CustName", this.CustName);
        }
        // 排队状态
        if (super.isNotEmpty(this.QueueTpStatus)) {
            mshopDockEsbBSSC023002004ListRespEntityMap.put("QueueTpStatus", this.QueueTpStatus);
        }
		return mshopDockEsbBSSC023002004ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023002004ListRespEntityMap(Map<String, Object> mshopDockEsbBSSC023002004ListRespEntityMap) {

        // 排队号
        if (super.isNotEmpty(mshopDockEsbBSSC023002004ListRespEntityMap.get("QueueNo"))) {
            this.QueueNo = (String) mshopDockEsbBSSC023002004ListRespEntityMap.get("QueueNo");
        }

        // 队列号校验码
        if (super.isNotEmpty(mshopDockEsbBSSC023002004ListRespEntityMap.get("QueueTpChkCode"))) {
            this.QueueTpChkCode = (String) mshopDockEsbBSSC023002004ListRespEntityMap.get("QueueTpChkCode");
        }

        // 客户名称
        if (super.isNotEmpty(mshopDockEsbBSSC023002004ListRespEntityMap.get("CustName"))) {
            this.CustName = (String) mshopDockEsbBSSC023002004ListRespEntityMap.get("CustName");
        }

        // 排队状态
        if (super.isNotEmpty(mshopDockEsbBSSC023002004ListRespEntityMap.get("QueueTpStatus"))) {
            this.QueueTpStatus = (String) mshopDockEsbBSSC023002004ListRespEntityMap.get("QueueTpStatus");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023002004ListRespEntity(MshopDockEsbBSSC023002004ListRespEntity mshopDockEsbBSSC023002004ListRespEntity) {

        // 排队号
        this.QueueNo = mshopDockEsbBSSC023002004ListRespEntity.getQueueNo();

        // 队列号校验码
        this.QueueTpChkCode = mshopDockEsbBSSC023002004ListRespEntity.getQueueTpChkCode();

        // 客户名称
        this.CustName = mshopDockEsbBSSC023002004ListRespEntity.getCustName();

        // 排队状态
        this.QueueTpStatus = mshopDockEsbBSSC023002004ListRespEntity.getQueueTpStatus();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.QueueNo) && this.QueueNo.length() > 36) {
            super.setMessage("该请求参数QueueNo:[" + this.QueueNo + "]超过规定最大长度（36位）！");
            return false;
        }
        if (super.isNotEmpty(this.QueueTpChkCode) && this.QueueTpChkCode.length() > 10) {
            super.setMessage("该请求参数QueueTpChkCode:[" + this.QueueTpChkCode + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.CustName) && this.CustName.length() > 100) {
            super.setMessage("该请求参数CustName:[" + this.CustName + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.QueueTpStatus) && this.QueueTpStatus.length() > 100) {
            super.setMessage("该请求参数QueueTpStatus:[" + this.QueueTpStatus + "]超过规定最大长度（100位）！");
            return false;
        }
		return true;
	}

}
