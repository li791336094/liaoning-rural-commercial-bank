package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--银行卡OCR识别信息确认--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001521-银行卡OCR识别信息确认V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001521ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 银行卡卡号 */
    private String CardNo = null;

    /** 银行卡照片（前） */
    private String BefBase64 = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 银行卡卡号
	 */
	public String getCardNo() {
		return this.CardNo;
	}

	/**
	 * @param 银行卡卡号
	 */
	public void setCardNo(String CardNo) {
		this.CardNo = CardNo;
	}

	/**
	 * @return 银行卡照片（前）
	 */
	public String getBefBase64() {
		return this.BefBase64;
	}

	/**
	 * @param 银行卡照片（前）
	 */
	public void setBefBase64(String BefBase64) {
		this.BefBase64 = BefBase64;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001521ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001521ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001521ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001521ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001521ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001521ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001521ReqEntityMapAppHead);
        }
        // 银行卡卡号
        mshopDockEsbCFTSG012001521ReqEntityMapBody.put("CardNo", this.CardNo);
        // 银行卡照片（前）
        mshopDockEsbCFTSG012001521ReqEntityMapBody.put("BefBase64", this.BefBase64);
        // 设备类型
        mshopDockEsbCFTSG012001521ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001521ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001521ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001521ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001521ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001521ReqEntityMap.put("Body", mshopDockEsbCFTSG012001521ReqEntityMapBody);
		return mshopDockEsbCFTSG012001521ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001521ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001521ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001521ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001521ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001521ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001521ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001521ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001521ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001521ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001521ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001521ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001521ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001521ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001521ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001521ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001521ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001521ReqEntityMapAppHead);
        }
        // 银行卡卡号
        this.CardNo = (String) mshopDockEsbCFTSG012001521ReqEntityMapBody.get("CardNo");
        // 银行卡照片（前）
        this.BefBase64 = (String) mshopDockEsbCFTSG012001521ReqEntityMapBody.get("BefBase64");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001521ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001521ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001521ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001521ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001521ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001521ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.CardNo)) {
            super.setMessage("该请求参数CardNo为空！");
            return false;
        }
        if (super.isEmpty(this.BefBase64)) {
            super.setMessage("该请求参数BefBase64为空！");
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
        if (super.isNotEmpty(this.CardNo) && this.CardNo.length() > 32) {
            super.setMessage("该请求参数CardNo:[" + this.CardNo + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.BefBase64) && this.BefBase64.length() > 200000) {
            super.setMessage("该请求参数BefBase64:[" + this.BefBase64 + "]超过规定最大长度（200000位）！");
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
