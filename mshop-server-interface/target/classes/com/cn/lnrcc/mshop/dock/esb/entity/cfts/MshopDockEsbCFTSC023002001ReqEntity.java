package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--排队人数查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002001-排队人数查询V1.1.xlsx
 */
public class MshopDockEsbCFTSC023002001ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 队列日期 */
    private String queueDate = null;

    /** 队列号 */
    private String queueNum = null;

    /** 设备类型 */
    private String deviceType = null;

    /** 设备编号 */
    private String deviceNum = null;

	/**
	 * @return 队列日期
	 */
	public String getQueueDate() {
		return this.queueDate;
	}

	/**
	 * @param 队列日期
	 */
	public void setQueueDate(String queueDate) {
		this.queueDate = queueDate;
	}

	/**
	 * @return 队列号
	 */
	public String getQueueNum() {
		return this.queueNum;
	}

	/**
	 * @param 队列号
	 */
	public void setQueueNum(String queueNum) {
		this.queueNum = queueNum;
	}

	/**
	 * @return 设备类型
	 */
	public String getDeviceType() {
		return this.deviceType;
	}

	/**
	 * @param 设备类型
	 */
	public void setDeviceType(String deviceType) {
		this.deviceType = deviceType;
	}

	/**
	 * @return 设备编号
	 */
	public String getDeviceNum() {
		return this.deviceNum;
	}

	/**
	 * @param 设备编号
	 */
	public void setDeviceNum(String deviceNum) {
		this.deviceNum = deviceNum;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSC023002001ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSC023002001ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC023002001ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC023002001ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSC023002001ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSC023002001ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSC023002001ReqEntityMapAppHead);
        }
        // 队列日期
        mshopDockEsbCFTSC023002001ReqEntityMapBody.put("queueDate", this.queueDate);
        // 队列号
        mshopDockEsbCFTSC023002001ReqEntityMapBody.put("queueNum", this.queueNum);
        // 设备类型
        if (super.isNotEmpty(this.deviceType)) {
            mshopDockEsbCFTSC023002001ReqEntityMapBody.put("deviceType", this.deviceType);
        }
        // 设备编号
        if (super.isNotEmpty(this.deviceNum)) {
            mshopDockEsbCFTSC023002001ReqEntityMapBody.put("deviceNum", this.deviceNum);
        }
        mshopDockEsbCFTSC023002001ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSC023002001ReqEntityMap.put("Body", mshopDockEsbCFTSC023002001ReqEntityMapBody);
		return mshopDockEsbCFTSC023002001ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC023002001ReqEntityMap(Map<String, Object> mshopDockEsbCFTSC023002001ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSC023002001ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSC023002001ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSC023002001ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSC023002001ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSC023002001ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSC023002001ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSC023002001ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSC023002001ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSC023002001ReqEntityMapBody == null
        		|| mshopDockEsbCFTSC023002001ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSC023002001ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSC023002001ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSC023002001ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSC023002001ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSC023002001ReqEntityMapAppHead);
        }
        // 队列日期
        this.queueDate = (String) mshopDockEsbCFTSC023002001ReqEntityMapBody.get("queueDate");
        // 队列号
        this.queueNum = (String) mshopDockEsbCFTSC023002001ReqEntityMapBody.get("queueNum");
        // 设备类型
        if (super.isNotEmpty(mshopDockEsbCFTSC023002001ReqEntityMapBody.get("deviceType"))) {
            this.deviceType = (String) mshopDockEsbCFTSC023002001ReqEntityMapBody.get("deviceType");
        }

        // 设备编号
        if (super.isNotEmpty(mshopDockEsbCFTSC023002001ReqEntityMapBody.get("deviceNum"))) {
            this.deviceNum = (String) mshopDockEsbCFTSC023002001ReqEntityMapBody.get("deviceNum");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.queueDate)) {
            super.setMessage("该请求参数queueDate为空！");
            return false;
        }
        if (super.isEmpty(this.queueNum)) {
            super.setMessage("该请求参数queueNum为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.queueDate) && this.queueDate.length() > 8) {
            super.setMessage("该请求参数queueDate:[" + this.queueDate + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.queueNum) && this.queueNum.length() > 16) {
            super.setMessage("该请求参数queueNum:[" + this.queueNum + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.deviceType) && this.deviceType.length() > 8) {
            super.setMessage("该请求参数deviceType:[" + this.deviceType + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 128) {
            super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（128位）！");
            return false;
        }
		return true;
	}

}
