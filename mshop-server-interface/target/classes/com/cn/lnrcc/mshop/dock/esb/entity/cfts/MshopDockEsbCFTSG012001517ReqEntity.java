package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--营业网点选择数据确认--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001517-营业网点选择数据确认V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001517ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String OrgNo = null;

    /** 机构名称 */
    private String OrgName = null;

    /** 查询关键字 */
    private String KeyWords = null;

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
	 * @return 机构号
	 */
	public String getOrgNo() {
		return this.OrgNo;
	}

	/**
	 * @param 机构号
	 */
	public void setOrgNo(String OrgNo) {
		this.OrgNo = OrgNo;
	}

	/**
	 * @return 机构名称
	 */
	public String getOrgName() {
		return this.OrgName;
	}

	/**
	 * @param 机构名称
	 */
	public void setOrgName(String OrgName) {
		this.OrgName = OrgName;
	}

	/**
	 * @return 查询关键字
	 */
	public String getKeyWords() {
		return this.KeyWords;
	}

	/**
	 * @param 查询关键字
	 */
	public void setKeyWords(String KeyWords) {
		this.KeyWords = KeyWords;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001517ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001517ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001517ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001517ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001517ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001517ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001517ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbCFTSG012001517ReqEntityMapBody.put("OrgNo", this.OrgNo);
        // 机构名称
        mshopDockEsbCFTSG012001517ReqEntityMapBody.put("OrgName", this.OrgName);
        // 查询关键字
        mshopDockEsbCFTSG012001517ReqEntityMapBody.put("KeyWords", this.KeyWords);
        // 信息是否有误
        mshopDockEsbCFTSG012001517ReqEntityMapBody.put("IsSuccess", this.IsSuccess);
        // 设备类型
        mshopDockEsbCFTSG012001517ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001517ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001517ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001517ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001517ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001517ReqEntityMap.put("Body", mshopDockEsbCFTSG012001517ReqEntityMapBody);
		return mshopDockEsbCFTSG012001517ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001517ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001517ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001517ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001517ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001517ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001517ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001517ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001517ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001517ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001517ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001517ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001517ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001517ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001517ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001517ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001517ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001517ReqEntityMapAppHead);
        }
        // 机构号
        this.OrgNo = (String) mshopDockEsbCFTSG012001517ReqEntityMapBody.get("OrgNo");
        // 机构名称
        this.OrgName = (String) mshopDockEsbCFTSG012001517ReqEntityMapBody.get("OrgName");
        // 查询关键字
        this.KeyWords = (String) mshopDockEsbCFTSG012001517ReqEntityMapBody.get("KeyWords");
        // 信息是否有误
        this.IsSuccess = (String) mshopDockEsbCFTSG012001517ReqEntityMapBody.get("IsSuccess");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001517ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001517ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001517ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001517ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001517ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001517ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.OrgNo)) {
            super.setMessage("该请求参数OrgNo为空！");
            return false;
        }
        if (super.isEmpty(this.OrgName)) {
            super.setMessage("该请求参数OrgName为空！");
            return false;
        }
//        if (super.isEmpty(this.KeyWords)) {
//            super.setMessage("该请求参数KeyWords为空！");
//            return false;
//        }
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
        if (super.isNotEmpty(this.OrgNo) && this.OrgNo.length() > 10) {
            super.setMessage("该请求参数OrgNo:[" + this.OrgNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.OrgName) && this.OrgName.length() > 200) {
            super.setMessage("该请求参数OrgName:[" + this.OrgName + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.KeyWords) && this.KeyWords.length() > 16) {
            super.setMessage("该请求参数KeyWords:[" + this.KeyWords + "]超过规定最大长度（16位）！");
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
