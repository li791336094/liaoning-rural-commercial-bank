package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--客户加入会议成功--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001502-客户加入会议成功V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001502ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

    /** 队列号 */
    private String queueNum = null;

	/**
	 * @return 设备类型
	 */
	public String getDeviceType() {
		return this.DeviceType;
	}

	/**
	 * @param 设备类型
	 */
	public void setDeviceType(String DeviceType) {
		this.DeviceType = DeviceType;
	}

	/**
	 * @return 设备号（用户id）
	 */
	public String getDeviceNum() {
		return this.DeviceNum;
	}

	/**
	 * @param 设备号（用户id）
	 */
	public void setDeviceNum(String DeviceNum) {
		this.DeviceNum = DeviceNum;
	}

	/**
	 * @return 坐席柜员号
	 */
	public String getTellerNo() {
		return this.TellerNo;
	}

	/**
	 * @param 坐席柜员号
	 */
	public void setTellerNo(String TellerNo) {
		this.TellerNo = TellerNo;
	}

	/**
	 * @return 交易码
	 */
	public String getTradeCode() {
		return this.TradeCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTradeCode(String TradeCode) {
		this.TradeCode = TradeCode;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001502ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001502ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001502ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001502ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001502ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001502ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001502ReqEntityMapAppHead);
        }
        // 设备类型
        mshopDockEsbCFTSG012001502ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001502ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001502ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001502ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        // 队列号
        mshopDockEsbCFTSG012001502ReqEntityMapBody.put("queueNum", this.queueNum);
        mshopDockEsbCFTSG012001502ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001502ReqEntityMap.put("Body", mshopDockEsbCFTSG012001502ReqEntityMapBody);
		return mshopDockEsbCFTSG012001502ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001502ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001502ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001502ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001502ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001502ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001502ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001502ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001502ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001502ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001502ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001502ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001502ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001502ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001502ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001502ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001502ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001502ReqEntityMapAppHead);
        }
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001502ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001502ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001502ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001502ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001502ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001502ReqEntityMapBody.get("TradeCode");
        }

        // 队列号
        this.queueNum = (String) mshopDockEsbCFTSG012001502ReqEntityMapBody.get("queueNum");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.DeviceType)) {
            super.setMessage("该请求参数DeviceType为空！");
            return false;
        }
        if (super.isEmpty(this.DeviceNum)) {
            super.setMessage("该请求参数DeviceNum为空！");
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
        if (super.isNotEmpty(this.DeviceType) && this.DeviceType.length() > 20) {
            super.setMessage("该请求参数DeviceType:[" + this.DeviceType + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.DeviceNum) && this.DeviceNum.length() > 50) {
            super.setMessage("该请求参数DeviceNum:[" + this.DeviceNum + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.TellerNo) && this.TellerNo.length() > 10) {
            super.setMessage("该请求参数TellerNo:[" + this.TellerNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.TradeCode) && this.TradeCode.length() > 10) {
            super.setMessage("该请求参数TradeCode:[" + this.TradeCode + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.queueNum) && this.queueNum.length() > 50) {
            super.setMessage("该请求参数queueNum:[" + this.queueNum + "]超过规定最大长度（50位）！");
            return false;
        }
		return true;
	}

}
