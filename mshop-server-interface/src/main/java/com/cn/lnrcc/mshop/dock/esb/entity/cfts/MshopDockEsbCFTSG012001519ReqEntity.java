package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--手机端选择时间段确认--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001519-手机端选择时间段确认V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001519ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 预约时间段 */
    private String TimeRange = null;

    /** 信息是否有误 */
    private String IsSuccess = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 预约时间段
	 */
	public String getTimeRange() {
		return this.TimeRange;
	}

	/**
	 * @param 预约时间段
	 */
	public void setTimeRange(String TimeRange) {
		this.TimeRange = TimeRange;
	}

	/**
	 * @return 信息是否有误
	 */
	public String getIsSuccess() {
		return this.IsSuccess;
	}

	/**
	 * @param 信息是否有误
	 */
	public void setIsSuccess(String IsSuccess) {
		this.IsSuccess = IsSuccess;
	}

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001519ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001519ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001519ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001519ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001519ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001519ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001519ReqEntityMapAppHead);
        }
        // 预约时间段
        mshopDockEsbCFTSG012001519ReqEntityMapBody.put("TimeRange", this.TimeRange);
        // 信息是否有误
        mshopDockEsbCFTSG012001519ReqEntityMapBody.put("IsSuccess", this.IsSuccess);
        // 设备类型
        mshopDockEsbCFTSG012001519ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001519ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001519ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001519ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001519ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001519ReqEntityMap.put("Body", mshopDockEsbCFTSG012001519ReqEntityMapBody);
		return mshopDockEsbCFTSG012001519ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001519ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001519ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001519ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001519ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001519ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001519ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001519ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001519ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001519ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001519ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001519ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001519ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001519ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001519ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001519ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001519ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001519ReqEntityMapAppHead);
        }
        // 预约时间段
        this.TimeRange = (String) mshopDockEsbCFTSG012001519ReqEntityMapBody.get("TimeRange");
        // 信息是否有误
        this.IsSuccess = (String) mshopDockEsbCFTSG012001519ReqEntityMapBody.get("IsSuccess");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001519ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001519ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001519ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001519ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001519ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001519ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.TimeRange)) {
            super.setMessage("该请求参数TimeRange为空！");
            return false;
        }
        if (super.isEmpty(this.IsSuccess)) {
            super.setMessage("该请求参数IsSuccess为空！");
            return false;
        }
        if (super.isEmpty(this.DeviceType)) {
            super.setMessage("该请求参数DeviceType为空！");
            return false;
        }
        if (super.isEmpty(this.DeviceNum)) {
            super.setMessage("该请求参数DeviceNum为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.TimeRange) && this.TimeRange.length() > 32) {
            super.setMessage("该请求参数TimeRange:[" + this.TimeRange + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IsSuccess) && this.IsSuccess.length() > 8) {
            super.setMessage("该请求参数IsSuccess:[" + this.IsSuccess + "]超过规定最大长度（8位）！");
            return false;
        }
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
		return true;
	}

}
