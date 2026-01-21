package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--现场照片信息接收--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001504-现场照片信息接收V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001504ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 图片BASE64 */
    private String Data = null;

    /** 经度 */
    private String Longitude = null;

    /** 纬度 */
    private String Latitude = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 图片BASE64
	 */
	public String getData() {
		return this.Data;
	}

	/**
	 * @param 图片BASE64
	 */
	public void setData(String Data) {
		this.Data = Data;
	}

	/**
	 * @return 经度
	 */
	public String getLongitude() {
		return this.Longitude;
	}

	/**
	 * @param 经度
	 */
	public void setLongitude(String Longitude) {
		this.Longitude = Longitude;
	}

	/**
	 * @return 纬度
	 */
	public String getLatitude() {
		return this.Latitude;
	}

	/**
	 * @param 纬度
	 */
	public void setLatitude(String Latitude) {
		this.Latitude = Latitude;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001504ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001504ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001504ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001504ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001504ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001504ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001504ReqEntityMapAppHead);
        }
        // 图片BASE64
        mshopDockEsbCFTSG012001504ReqEntityMapBody.put("Data", this.Data);
        // 经度
        mshopDockEsbCFTSG012001504ReqEntityMapBody.put("Longitude", this.Longitude);
        // 纬度
        mshopDockEsbCFTSG012001504ReqEntityMapBody.put("Latitude", this.Latitude);
        // 设备类型
        mshopDockEsbCFTSG012001504ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001504ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001504ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001504ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001504ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001504ReqEntityMap.put("Body", mshopDockEsbCFTSG012001504ReqEntityMapBody);
		return mshopDockEsbCFTSG012001504ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001504ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001504ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001504ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001504ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001504ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001504ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001504ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001504ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001504ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001504ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001504ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001504ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001504ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001504ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001504ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001504ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001504ReqEntityMapAppHead);
        }
        // 图片BASE64
        this.Data = (String) mshopDockEsbCFTSG012001504ReqEntityMapBody.get("Data");
        // 经度
        this.Longitude = (String) mshopDockEsbCFTSG012001504ReqEntityMapBody.get("Longitude");
        // 纬度
        this.Latitude = (String) mshopDockEsbCFTSG012001504ReqEntityMapBody.get("Latitude");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001504ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001504ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001504ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001504ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001504ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001504ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Data)) {
            super.setMessage("该请求参数Data为空！");
            return false;
        }
        if (super.isEmpty(this.Longitude)) {
            super.setMessage("该请求参数Longitude为空！");
            return false;
        }
        if (super.isEmpty(this.Latitude)) {
            super.setMessage("该请求参数Latitude为空！");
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
        if (super.isNotEmpty(this.Data) && this.Data.length() > 400000) {
            super.setMessage("该请求参数Data:[" + this.Data + "]超过规定最大长度（400000位）！");
            return false;
        }
        if (super.isNotEmpty(this.Longitude) && this.Longitude.length() > 20) {
            super.setMessage("该请求参数Longitude:[" + this.Longitude + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.Latitude) && this.Latitude.length() > 20) {
            super.setMessage("该请求参数Latitude:[" + this.Latitude + "]超过规定最大长度（20位）！");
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
