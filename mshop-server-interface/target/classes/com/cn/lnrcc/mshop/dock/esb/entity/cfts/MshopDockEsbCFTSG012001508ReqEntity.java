package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--密码验证确认--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001508-密码验证确认V1.1.xlsx
 */
public class MshopDockEsbCFTSG012001508ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 密码 */
    private String Pwd = null;

    /** 账号 */
    private String Accno = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 密码
	 */
	public String getPwd() {
		return this.Pwd;
	}

	/**
	 * @param 密码
	 */
	public void setPwd(String Pwd) {
		this.Pwd = Pwd;
	}

	/**
	 * @return 账号
	 */
	public String getAccno() {
		return this.Accno;
	}

	/**
	 * @param 账号
	 */
	public void setAccno(String Accno) {
		this.Accno = Accno;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001508ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001508ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001508ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001508ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001508ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001508ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001508ReqEntityMapAppHead);
        }
        // 密码
        mshopDockEsbCFTSG012001508ReqEntityMapBody.put("Pwd", this.Pwd);
        // 账号
        mshopDockEsbCFTSG012001508ReqEntityMapBody.put("Accno", this.Accno);
        // 设备类型
        mshopDockEsbCFTSG012001508ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001508ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001508ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001508ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001508ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001508ReqEntityMap.put("Body", mshopDockEsbCFTSG012001508ReqEntityMapBody);
		return mshopDockEsbCFTSG012001508ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001508ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001508ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001508ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001508ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001508ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001508ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001508ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001508ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001508ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001508ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001508ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001508ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001508ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001508ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001508ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001508ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001508ReqEntityMapAppHead);
        }
        // 密码
        this.Pwd = (String) mshopDockEsbCFTSG012001508ReqEntityMapBody.get("Pwd");
        // 账号
        this.Accno = (String) mshopDockEsbCFTSG012001508ReqEntityMapBody.get("Accno");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001508ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001508ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001508ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001508ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001508ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001508ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Pwd)) {
            super.setMessage("该请求参数Pwd为空！");
            return false;
        }
        if (super.isEmpty(this.Accno)) {
            super.setMessage("该请求参数Accno为空！");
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
        if (super.isNotEmpty(this.Pwd) && this.Pwd.length() > 32) {
            super.setMessage("该请求参数Pwd:[" + this.Pwd + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Accno) && this.Accno.length() > 30) {
            super.setMessage("该请求参数Accno:[" + this.Accno + "]超过规定最大长度（30位）！");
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
