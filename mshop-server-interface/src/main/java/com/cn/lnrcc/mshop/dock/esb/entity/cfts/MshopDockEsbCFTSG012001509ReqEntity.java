package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--密码重置确认--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001509-密码重置确认V1.1.xlsx
 */
public class MshopDockEsbCFTSG012001509ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 重置密码 */
    private String NewPwd = null;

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
	 * @return 重置密码
	 */
	public String getNewPwd() {
		return this.NewPwd;
	}

	/**
	 * @param 重置密码
	 */
	public void setNewPwd(String NewPwd) {
		this.NewPwd = NewPwd;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001509ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001509ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001509ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001509ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001509ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001509ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001509ReqEntityMapAppHead);
        }
        // 重置密码
        mshopDockEsbCFTSG012001509ReqEntityMapBody.put("NewPwd", this.NewPwd);
        // 账号
        mshopDockEsbCFTSG012001509ReqEntityMapBody.put("Accno", this.Accno);
        // 设备类型
        mshopDockEsbCFTSG012001509ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001509ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001509ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001509ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001509ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001509ReqEntityMap.put("Body", mshopDockEsbCFTSG012001509ReqEntityMapBody);
		return mshopDockEsbCFTSG012001509ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001509ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001509ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001509ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001509ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001509ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001509ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001509ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001509ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001509ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001509ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001509ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001509ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001509ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001509ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001509ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001509ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001509ReqEntityMapAppHead);
        }
        // 重置密码
        this.NewPwd = (String) mshopDockEsbCFTSG012001509ReqEntityMapBody.get("NewPwd");
        // 账号
        this.Accno = (String) mshopDockEsbCFTSG012001509ReqEntityMapBody.get("Accno");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001509ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001509ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001509ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001509ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001509ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001509ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.NewPwd)) {
            super.setMessage("该请求参数NewPwd为空！");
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
        if (super.isNotEmpty(this.NewPwd) && this.NewPwd.length() > 64) {
            super.setMessage("该请求参数NewPwd:[" + this.NewPwd + "]超过规定最大长度（64位）！");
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
