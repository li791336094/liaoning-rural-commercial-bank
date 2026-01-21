package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--进出房间回调--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001525-进出房间回调V1.1.xlsx
 */
public class MshopDockEsbCFTSG012001525ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 事件类型 */
    private String EVENTTYPE = null;

    /** 用户ID */
    private String USERID = null;

    /** 房间号 */
    private String ROOMID = null;

    /** 角色类型 */
    private String ROLE = null;

    /** 原因 */
    private String REASON = null;

	/**
	 * @return 事件类型
	 */
	public String getEVENTTYPE() {
		return this.EVENTTYPE;
	}

	/**
	 * @param 事件类型
	 */
	public void setEVENTTYPE(String EVENTTYPE) {
		this.EVENTTYPE = EVENTTYPE;
	}

	/**
	 * @return 用户ID
	 */
	public String getUSERID() {
		return this.USERID;
	}

	/**
	 * @param 用户ID
	 */
	public void setUSERID(String USERID) {
		this.USERID = USERID;
	}

	/**
	 * @return 房间号
	 */
	public String getROOMID() {
		return this.ROOMID;
	}

	/**
	 * @param 房间号
	 */
	public void setROOMID(String ROOMID) {
		this.ROOMID = ROOMID;
	}

	/**
	 * @return 角色类型
	 */
	public String getROLE() {
		return this.ROLE;
	}

	/**
	 * @param 角色类型
	 */
	public void setROLE(String ROLE) {
		this.ROLE = ROLE;
	}

	/**
	 * @return 原因
	 */
	public String getREASON() {
		return this.REASON;
	}

	/**
	 * @param 原因
	 */
	public void setREASON(String REASON) {
		this.REASON = REASON;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001525ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001525ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001525ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001525ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001525ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001525ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001525ReqEntityMapAppHead);
        }
        // 事件类型
        mshopDockEsbCFTSG012001525ReqEntityMapBody.put("EVENTTYPE", this.EVENTTYPE);
        // 用户ID
        mshopDockEsbCFTSG012001525ReqEntityMapBody.put("USERID", this.USERID);
        // 房间号
        mshopDockEsbCFTSG012001525ReqEntityMapBody.put("ROOMID", this.ROOMID);
        // 角色类型
        if (super.isNotEmpty(this.ROLE)) {
            mshopDockEsbCFTSG012001525ReqEntityMapBody.put("ROLE", this.ROLE);
        }
        // 原因
        if (super.isNotEmpty(this.REASON)) {
            mshopDockEsbCFTSG012001525ReqEntityMapBody.put("REASON", this.REASON);
        }
        mshopDockEsbCFTSG012001525ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001525ReqEntityMap.put("Body", mshopDockEsbCFTSG012001525ReqEntityMapBody);
		return mshopDockEsbCFTSG012001525ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001525ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001525ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001525ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001525ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001525ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001525ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001525ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001525ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001525ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001525ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001525ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001525ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001525ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001525ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001525ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001525ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001525ReqEntityMapAppHead);
        }
        // 事件类型
        this.EVENTTYPE = (String) mshopDockEsbCFTSG012001525ReqEntityMapBody.get("EVENTTYPE");
        // 用户ID
        this.USERID = (String) mshopDockEsbCFTSG012001525ReqEntityMapBody.get("USERID");
        // 房间号
        this.ROOMID = (String) mshopDockEsbCFTSG012001525ReqEntityMapBody.get("ROOMID");
        // 角色类型
        if (super.isNotEmpty(mshopDockEsbCFTSG012001525ReqEntityMapBody.get("ROLE"))) {
            this.ROLE = (String) mshopDockEsbCFTSG012001525ReqEntityMapBody.get("ROLE");
        }

        // 原因
        if (super.isNotEmpty(mshopDockEsbCFTSG012001525ReqEntityMapBody.get("REASON"))) {
            this.REASON = (String) mshopDockEsbCFTSG012001525ReqEntityMapBody.get("REASON");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.EVENTTYPE)) {
            super.setMessage("该请求参数EVENTTYPE为空！");
            return false;
        }
        if (super.isEmpty(this.USERID)) {
            super.setMessage("该请求参数USERID为空！");
            return false;
        }
        if (super.isEmpty(this.ROOMID)) {
            super.setMessage("该请求参数ROOMID为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.EVENTTYPE) && this.EVENTTYPE.length() > 20) {
            super.setMessage("该请求参数EVENTTYPE:[" + this.EVENTTYPE + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.USERID) && this.USERID.length() > 20) {
            super.setMessage("该请求参数USERID:[" + this.USERID + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.ROOMID) && this.ROOMID.length() > 20) {
            super.setMessage("该请求参数ROOMID:[" + this.ROOMID + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.ROLE) && this.ROLE.length() > 10) {
            super.setMessage("该请求参数ROLE:[" + this.ROLE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.REASON) && this.REASON.length() > 2) {
            super.setMessage("该请求参数REASON:[" + this.REASON + "]超过规定最大长度（2位）！");
            return false;
        }
		return true;
	}

}
