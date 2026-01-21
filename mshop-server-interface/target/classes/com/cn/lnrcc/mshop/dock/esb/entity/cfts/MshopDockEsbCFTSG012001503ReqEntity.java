package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--客户离开--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001503-客户离开V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001503ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户ID */
    private String CustomerId = null;

    /** 结束原因 */
    private String EndType = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 客户ID
	 */
	public String getCustomerId() {
		return this.CustomerId;
	}

	/**
	 * @param 客户ID
	 */
	public void setCustomerId(String CustomerId) {
		this.CustomerId = CustomerId;
	}

	/**
	 * @return 结束原因
	 */
	public String getEndType() {
		return this.EndType;
	}

	/**
	 * @param 结束原因
	 */
	public void setEndType(String EndType) {
		this.EndType = EndType;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001503ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001503ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001503ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001503ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001503ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001503ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001503ReqEntityMapAppHead);
        }
        // 客户ID
        mshopDockEsbCFTSG012001503ReqEntityMapBody.put("CustomerId", this.CustomerId);
        // 结束原因
        mshopDockEsbCFTSG012001503ReqEntityMapBody.put("EndType", this.EndType);
        // 设备类型
        mshopDockEsbCFTSG012001503ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001503ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001503ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001503ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001503ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001503ReqEntityMap.put("Body", mshopDockEsbCFTSG012001503ReqEntityMapBody);
		return mshopDockEsbCFTSG012001503ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001503ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001503ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001503ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001503ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001503ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001503ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001503ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001503ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001503ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001503ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001503ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001503ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001503ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001503ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001503ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001503ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001503ReqEntityMapAppHead);
        }
        // 客户ID
        this.CustomerId = (String) mshopDockEsbCFTSG012001503ReqEntityMapBody.get("CustomerId");
        // 结束原因
        this.EndType = (String) mshopDockEsbCFTSG012001503ReqEntityMapBody.get("EndType");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001503ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001503ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001503ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001503ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001503ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001503ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.CustomerId)) {
            super.setMessage("该请求参数CustomerId为空！");
            return false;
        }
        if (super.isEmpty(this.EndType)) {
            super.setMessage("该请求参数EndType为空！");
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
        if (super.isNotEmpty(this.CustomerId) && this.CustomerId.length() > 30) {
            super.setMessage("该请求参数CustomerId:[" + this.CustomerId + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.EndType) && this.EndType.length() > 200) {
            super.setMessage("该请求参数EndType:[" + this.EndType + "]超过规定最大长度（200位）！");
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
