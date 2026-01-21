package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--Pad端数据上传--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001523-Pad端数据上传V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001523ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 设备号 */
    private String DeviceId = null;

    /** 流水号 */
    private String Seqno = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 设备号
	 */
	public String getDeviceId() {
		return this.DeviceId;
	}

	/**
	 * @param 设备号
	 */
	public void setDeviceId(String DeviceId) {
		this.DeviceId = DeviceId;
	}

	/**
	 * @return 流水号
	 */
	public String getSeqno() {
		return this.Seqno;
	}

	/**
	 * @param 流水号
	 */
	public void setSeqno(String Seqno) {
		this.Seqno = Seqno;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001523ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001523ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001523ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001523ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001523ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001523ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001523ReqEntityMapAppHead);
        }
        // 设备号
        mshopDockEsbCFTSG012001523ReqEntityMapBody.put("DeviceId", this.DeviceId);
        // 流水号
        mshopDockEsbCFTSG012001523ReqEntityMapBody.put("Seqno", this.Seqno);
        // 设备类型
        mshopDockEsbCFTSG012001523ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001523ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001523ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001523ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001523ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001523ReqEntityMap.put("Body", mshopDockEsbCFTSG012001523ReqEntityMapBody);
		return mshopDockEsbCFTSG012001523ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001523ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001523ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001523ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001523ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001523ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001523ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001523ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001523ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001523ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001523ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001523ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001523ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001523ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001523ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001523ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001523ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001523ReqEntityMapAppHead);
        }
        // 设备号
        this.DeviceId = (String) mshopDockEsbCFTSG012001523ReqEntityMapBody.get("DeviceId");
        // 流水号
        this.Seqno = (String) mshopDockEsbCFTSG012001523ReqEntityMapBody.get("Seqno");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001523ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001523ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001523ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001523ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001523ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001523ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.DeviceId)) {
            super.setMessage("该请求参数DeviceId为空！");
            return false;
        }
        if (super.isEmpty(this.Seqno)) {
            super.setMessage("该请求参数Seqno为空！");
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
        if (super.isNotEmpty(this.DeviceId) && this.DeviceId.length() > 64) {
            super.setMessage("该请求参数DeviceId:[" + this.DeviceId + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.Seqno) && this.Seqno.length() > 64) {
            super.setMessage("该请求参数Seqno:[" + this.Seqno + "]超过规定最大长度（64位）！");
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
