package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--取消排队--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002302-取消排队V1.3.xlsx
 */
public class MshopDockEsbCFTSC022002302ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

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
	public Map<String, Object> getMshopDockEsbCFTSC022002302ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSC022002302ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC022002302ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC022002302ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSC022002302ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSC022002302ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSC022002302ReqEntityMapAppHead);
        }
        // 队列日期
        if (super.isNotEmpty(this.queueDate)) {
            mshopDockEsbCFTSC022002302ReqEntityMapBody.put("queueDate", this.queueDate);
        }
        // 队列号
        mshopDockEsbCFTSC022002302ReqEntityMapBody.put("queueNum", this.queueNum);
        // 设备类型
        mshopDockEsbCFTSC022002302ReqEntityMapBody.put("deviceType", this.deviceType);
        // 设备编号
        mshopDockEsbCFTSC022002302ReqEntityMapBody.put("deviceNum", this.deviceNum);
        mshopDockEsbCFTSC022002302ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSC022002302ReqEntityMap.put("Body", mshopDockEsbCFTSC022002302ReqEntityMapBody);
		return mshopDockEsbCFTSC022002302ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC022002302ReqEntityMap(Map<String, Object> mshopDockEsbCFTSC022002302ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSC022002302ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSC022002302ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSC022002302ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSC022002302ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSC022002302ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSC022002302ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSC022002302ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSC022002302ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSC022002302ReqEntityMapBody == null
        		|| mshopDockEsbCFTSC022002302ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSC022002302ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSC022002302ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSC022002302ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSC022002302ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSC022002302ReqEntityMapAppHead);
        }
        // 队列日期
        if (super.isNotEmpty(mshopDockEsbCFTSC022002302ReqEntityMapBody.get("queueDate"))) {
            this.queueDate = (String) mshopDockEsbCFTSC022002302ReqEntityMapBody.get("queueDate");
        }

        // 队列号
        this.queueNum = (String) mshopDockEsbCFTSC022002302ReqEntityMapBody.get("queueNum");
        // 设备类型
        this.deviceType = (String) mshopDockEsbCFTSC022002302ReqEntityMapBody.get("deviceType");
        // 设备编号
        this.deviceNum = (String) mshopDockEsbCFTSC022002302ReqEntityMapBody.get("deviceNum");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.queueNum)) {
            super.setMessage("该请求参数queueNum为空！");
            return false;
        }
        if (super.isEmpty(this.deviceType)) {
            super.setMessage("该请求参数deviceType为空！");
            return false;
        }
        if (super.isEmpty(this.deviceNum)) {
            super.setMessage("该请求参数deviceNum为空！");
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
