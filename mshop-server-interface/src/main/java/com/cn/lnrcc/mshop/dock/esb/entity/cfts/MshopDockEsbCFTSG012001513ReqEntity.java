package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--签名信息确认--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001513-签名信息确认V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001513ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 签名base64 */
    private String SignBase64 = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 签名base64
	 */
	public String getSignBase64() {
		return this.SignBase64;
	}

	/**
	 * @param 签名base64
	 */
	public void setSignBase64(String SignBase64) {
		this.SignBase64 = SignBase64;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001513ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001513ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001513ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001513ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001513ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001513ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001513ReqEntityMapAppHead);
        }
        // 签名base64
        mshopDockEsbCFTSG012001513ReqEntityMapBody.put("SignBase64", this.SignBase64);
        // 设备类型
        mshopDockEsbCFTSG012001513ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001513ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001513ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001513ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001513ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001513ReqEntityMap.put("Body", mshopDockEsbCFTSG012001513ReqEntityMapBody);
		return mshopDockEsbCFTSG012001513ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001513ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001513ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001513ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001513ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001513ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001513ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001513ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001513ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001513ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001513ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001513ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001513ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001513ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001513ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001513ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001513ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001513ReqEntityMapAppHead);
        }
        // 签名base64
        this.SignBase64 = (String) mshopDockEsbCFTSG012001513ReqEntityMapBody.get("SignBase64");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001513ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001513ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001513ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001513ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001513ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001513ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.SignBase64)) {
            super.setMessage("该请求参数SignBase64为空！");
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
        if (super.isNotEmpty(this.SignBase64) && this.SignBase64.length() > 400000) {
            super.setMessage("该请求参数SignBase64:[" + this.SignBase64 + "]超过规定最大长度（400000位）！");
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
