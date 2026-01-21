package com.cn.lnrcc.mshop.dock.esb.entity.prms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--转介关系建立--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P102000802-转介关系建立V1.0.xlsx
 */
public class MshopDockEsbPRMSP102000802ReqEntity extends MshopDockEsbPRMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 活动ID */
    private String activityId = null;

    /** 员工号 */
    private String employeeId = null;

    /** 租户ID */
    private String tenantId = null;

    /** 公众号ID */
    private String wxappid = null;

    /** 扫码客户openId */
    private String customerOpenId = null;

    /** 扫码时间 */
    private String scanTime = null;

	/**
	 * @return 活动ID
	 */
	public String getActivityId() {
		return this.activityId;
	}

	/**
	 * @param 活动ID
	 */
	public void setActivityId(String activityId) {
		this.activityId = activityId;
	}

	/**
	 * @return 员工号
	 */
	public String getEmployeeId() {
		return this.employeeId;
	}

	/**
	 * @param 员工号
	 */
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	/**
	 * @return 租户ID
	 */
	public String getTenantId() {
		return this.tenantId;
	}

	/**
	 * @param 租户ID
	 */
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * @return 公众号ID
	 */
	public String getWxappid() {
		return this.wxappid;
	}

	/**
	 * @param 公众号ID
	 */
	public void setWxappid(String wxappid) {
		this.wxappid = wxappid;
	}

	/**
	 * @return 扫码客户openId
	 */
	public String getCustomerOpenId() {
		return this.customerOpenId;
	}

	/**
	 * @param 扫码客户openId
	 */
	public void setCustomerOpenId(String customerOpenId) {
		this.customerOpenId = customerOpenId;
	}

	/**
	 * @return 扫码时间
	 */
	public String getScanTime() {
		return this.scanTime;
	}

	/**
	 * @param 扫码时间
	 */
	public void setScanTime(String scanTime) {
		this.scanTime = scanTime;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPRMSP102000802ReqEntityMap() {

		Map<String, Object> mshopDockEsbPRMSP102000802ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPRMSP102000802ReqEntityMapBody = new HashMap<String, Object>();
//        Map<String, Object> mshopDockEsbPRMSP102000802ReqEntityMapAppHead = super.getMshopDockEsbPRMSCommonReqEntityMap();
//        if (mshopDockEsbPRMSP102000802ReqEntityMapAppHead != null) {
//            mshopDockEsbPRMSP102000802ReqEntityMapBody.put("AppHead", mshopDockEsbPRMSP102000802ReqEntityMapAppHead);
//        }
        // 活动ID
        mshopDockEsbPRMSP102000802ReqEntityMapBody.put("activityId", this.activityId);
        // 员工号
        mshopDockEsbPRMSP102000802ReqEntityMapBody.put("employeeId", this.employeeId);
        // 租户ID
        mshopDockEsbPRMSP102000802ReqEntityMapBody.put("tenantId", this.tenantId);
        // 公众号ID
        mshopDockEsbPRMSP102000802ReqEntityMapBody.put("wxappid", this.wxappid);
        // 扫码客户openId
        mshopDockEsbPRMSP102000802ReqEntityMapBody.put("customerOpenId", this.customerOpenId);
        // 扫码时间
        mshopDockEsbPRMSP102000802ReqEntityMapBody.put("scanTime", this.scanTime);
        mshopDockEsbPRMSP102000802ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPRMSP102000802ReqEntityMap.put("Body", mshopDockEsbPRMSP102000802ReqEntityMapBody);
		return mshopDockEsbPRMSP102000802ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPRMSP102000802ReqEntityMap(Map<String, Object> mshopDockEsbPRMSP102000802ReqEntityMap) {

        Map<String, Object> mshopDockEsbPRMSP102000802ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPRMSP102000802ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPRMSP102000802ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPRMSP102000802ReqEntityMap.get("Body");
        if (mshopDockEsbPRMSP102000802ReqEntityMapHead != null
        		&& !mshopDockEsbPRMSP102000802ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPRMSP102000802ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPRMSP102000802ReqEntityMapHead);
        }
        if (mshopDockEsbPRMSP102000802ReqEntityMapBody == null
        		|| mshopDockEsbPRMSP102000802ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPRMSP102000802ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPRMSP102000802ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPRMSP102000802ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPRMSP102000802ReqEntityMapAppHead != null) {
            super.setMshopDockEsbPRMSCommonReqEntityMap(mshopDockEsbPRMSP102000802ReqEntityMapAppHead);
        }
        // 活动ID
        this.activityId = (String) mshopDockEsbPRMSP102000802ReqEntityMapBody.get("activityId");
        // 员工号
        this.employeeId = (String) mshopDockEsbPRMSP102000802ReqEntityMapBody.get("employeeId");
        // 租户ID
        this.tenantId = (String) mshopDockEsbPRMSP102000802ReqEntityMapBody.get("tenantId");
        // 公众号ID
        this.wxappid = (String) mshopDockEsbPRMSP102000802ReqEntityMapBody.get("wxappid");
        // 扫码客户openId
        this.customerOpenId = (String) mshopDockEsbPRMSP102000802ReqEntityMapBody.get("customerOpenId");
        // 扫码时间
        this.scanTime = (String) mshopDockEsbPRMSP102000802ReqEntityMapBody.get("scanTime");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.activityId)) {
            super.setMessage("该请求参数activityId为空！");
            return false;
        }
        if (super.isEmpty(this.employeeId)) {
            super.setMessage("该请求参数employeeId为空！");
            return false;
        }
//        if (super.isEmpty(this.tenantId)) {
//            super.setMessage("该请求参数tenantId为空！");
//            return false;
//        }
//        if (super.isEmpty(this.wxappid)) {
//            super.setMessage("该请求参数wxappid为空！");
//            return false;
//        }
        if (super.isEmpty(this.customerOpenId)) {
            super.setMessage("该请求参数customerOpenId为空！");
            return false;
        }
        if (super.isEmpty(this.scanTime)) {
            super.setMessage("该请求参数scanTime为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.activityId) && this.activityId.length() > 100) {
            super.setMessage("该请求参数activityId:[" + this.activityId + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.employeeId) && this.employeeId.length() > 100) {
            super.setMessage("该请求参数employeeId:[" + this.employeeId + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.tenantId) && this.tenantId.length() > 100) {
            super.setMessage("该请求参数tenantId:[" + this.tenantId + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.wxappid) && this.wxappid.length() > 100) {
            super.setMessage("该请求参数wxappid:[" + this.wxappid + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.customerOpenId) && this.customerOpenId.length() > 100) {
            super.setMessage("该请求参数customerOpenId:[" + this.customerOpenId + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.scanTime) && this.scanTime.length() > 100) {
            super.setMessage("该请求参数scanTime:[" + this.scanTime + "]超过规定最大长度（100位）！");
            return false;
        }
		return true;
	}

}
