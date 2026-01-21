package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--申请排队--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002301-申请排队V1.6.xlsx
 */
public class MshopDockEsbCFTSC022002301ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 位置信息 */
    private String location = null;

    /** 业务类型 */
    private String busType = null;

    /** 登入状态 */
    private String loginState = null;

    /** 设备类型 */
    private String deviceType = null;

    /** 设备编号 */
    private String deviceNum = null;

    /** 用户ID */
    private String userId = null;

    /** 视频流程标志 */
    private String judgeFlag = null;

    /** 证件类型 */
    private String idType = null;

    /** 证件号码 */
    private String idNo = null;

    /** 账号 */
    private String accountNum = null;

    /** 交易码 */
    private String tranCode = null;

    /** 交易名称 */
    private String tranName = null;

    /** 设备IP */
    private String sendDeviceIP = null;

    /** 设备指纹 */
    private String sendDeviceOID = null;

    /** token */
    private String token = null;

	/**
	 * @return 位置信息
	 */
	public String getLocation() {
		return this.location;
	}

	/**
	 * @param 位置信息
	 */
	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * @return 业务类型
	 */
	public String getBusType() {
		return this.busType;
	}

	/**
	 * @param 业务类型
	 */
	public void setBusType(String busType) {
		this.busType = busType;
	}

	/**
	 * @return 登入状态
	 */
	public String getLoginState() {
		return this.loginState;
	}

	/**
	 * @param 登入状态
	 */
	public void setLoginState(String loginState) {
		this.loginState = loginState;
	}

	/**
	 * @return 设备类型
	 */
	public String getDeviceType() {
		return this.deviceType;
	}

	/**
	 * @param 设备类型
	 */
	public void setDeviceType(String deviceType) {
		this.deviceType = deviceType;
	}

	/**
	 * @return 设备编号
	 */
	public String getDeviceNum() {
		return this.deviceNum;
	}

	/**
	 * @param 设备编号
	 */
	public void setDeviceNum(String deviceNum) {
		this.deviceNum = deviceNum;
	}

	/**
	 * @return 用户ID
	 */
	public String getUserId() {
		return this.userId;
	}

	/**
	 * @param 用户ID
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * @return 视频流程标志
	 */
	public String getJudgeFlag() {
		return this.judgeFlag;
	}

	/**
	 * @param 视频流程标志
	 */
	public void setJudgeFlag(String judgeFlag) {
		this.judgeFlag = judgeFlag;
	}

	/**
	 * @return 证件类型
	 */
	public String getIdType() {
		return this.idType;
	}

	/**
	 * @param 证件类型
	 */
	public void setIdType(String idType) {
		this.idType = idType;
	}

	/**
	 * @return 证件号码
	 */
	public String getIdNo() {
		return this.idNo;
	}

	/**
	 * @param 证件号码
	 */
	public void setIdNo(String idNo) {
		this.idNo = idNo;
	}

	/**
	 * @return 账号
	 */
	public String getAccountNum() {
		return this.accountNum;
	}

	/**
	 * @param 账号
	 */
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}

	/**
	 * @return 交易码
	 */
	public String getTranCode() {
		return this.tranCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	/**
	 * @return 交易名称
	 */
	public String getTranName() {
		return this.tranName;
	}

	/**
	 * @param 交易名称
	 */
	public void setTranName(String tranName) {
		this.tranName = tranName;
	}

	/**
	 * @return 设备IP
	 */
	public String getSendDeviceIP() {
		return this.sendDeviceIP;
	}

	/**
	 * @param 设备IP
	 */
	public void setSendDeviceIP(String sendDeviceIP) {
		this.sendDeviceIP = sendDeviceIP;
	}

	/**
	 * @return 设备指纹
	 */
	public String getSendDeviceOID() {
		return this.sendDeviceOID;
	}

	/**
	 * @param 设备指纹
	 */
	public void setSendDeviceOID(String sendDeviceOID) {
		this.sendDeviceOID = sendDeviceOID;
	}

	/**
	 * @return token
	 */
	public String getToken() {
		return this.token;
	}

	/**
	 * @param token
	 */
	public void setToken(String token) {
		this.token = token;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSC022002301ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSC022002301ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC022002301ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC022002301ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSC022002301ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSC022002301ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSC022002301ReqEntityMapAppHead);
        }
        // 位置信息
        if (super.isNotEmpty(this.location)) {
            mshopDockEsbCFTSC022002301ReqEntityMapBody.put("location", this.location);
        }
        // 业务类型
        mshopDockEsbCFTSC022002301ReqEntityMapBody.put("busType", this.busType);
        // 登入状态
        mshopDockEsbCFTSC022002301ReqEntityMapBody.put("loginState", this.loginState);
        // 设备类型
        mshopDockEsbCFTSC022002301ReqEntityMapBody.put("deviceType", this.deviceType);
        // 设备编号
        mshopDockEsbCFTSC022002301ReqEntityMapBody.put("deviceNum", this.deviceNum);
        // 用户ID
        mshopDockEsbCFTSC022002301ReqEntityMapBody.put("userId", this.userId);
        // 视频流程标志
        mshopDockEsbCFTSC022002301ReqEntityMapBody.put("judgeFlag", this.judgeFlag);
        // 证件类型
        if (super.isNotEmpty(this.idType)) {
            mshopDockEsbCFTSC022002301ReqEntityMapBody.put("idType", this.idType);
        }
        // 证件号码
        if (super.isNotEmpty(this.idNo)) {
            mshopDockEsbCFTSC022002301ReqEntityMapBody.put("idNo", this.idNo);
        }
        // 账号
        if (super.isNotEmpty(this.accountNum)) {
            mshopDockEsbCFTSC022002301ReqEntityMapBody.put("accountNum", this.accountNum);
        }
        // 交易码
        if (super.isNotEmpty(this.tranCode)) {
            mshopDockEsbCFTSC022002301ReqEntityMapBody.put("tranCode", this.tranCode);
        }
        // 交易名称
        if (super.isNotEmpty(this.tranName)) {
            mshopDockEsbCFTSC022002301ReqEntityMapBody.put("tranName", this.tranName);
        }
        // 设备IP
        if (super.isNotEmpty(this.sendDeviceIP)) {
            mshopDockEsbCFTSC022002301ReqEntityMapBody.put("sendDeviceIP", this.sendDeviceIP);
        }
        // 设备指纹
        if (super.isNotEmpty(this.sendDeviceOID)) {
            mshopDockEsbCFTSC022002301ReqEntityMapBody.put("sendDeviceOID", this.sendDeviceOID);
        }
        // token
        mshopDockEsbCFTSC022002301ReqEntityMapBody.put("token", this.token);
        mshopDockEsbCFTSC022002301ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSC022002301ReqEntityMap.put("Body", mshopDockEsbCFTSC022002301ReqEntityMapBody);
		return mshopDockEsbCFTSC022002301ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC022002301ReqEntityMap(Map<String, Object> mshopDockEsbCFTSC022002301ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSC022002301ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSC022002301ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSC022002301ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSC022002301ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSC022002301ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSC022002301ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSC022002301ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSC022002301ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSC022002301ReqEntityMapBody == null
        		|| mshopDockEsbCFTSC022002301ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSC022002301ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSC022002301ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSC022002301ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSC022002301ReqEntityMapAppHead);
        }
        // 位置信息
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301ReqEntityMapBody.get("location"))) {
            this.location = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("location");
        }

        // 业务类型
        this.busType = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("busType");
        // 登入状态
        this.loginState = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("loginState");
        // 设备类型
        this.deviceType = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("deviceType");
        // 设备编号
        this.deviceNum = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("deviceNum");
        // 用户ID
        this.userId = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("userId");
        // 视频流程标志
        this.judgeFlag = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("judgeFlag");
        // 证件类型
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301ReqEntityMapBody.get("idType"))) {
            this.idType = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("idType");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301ReqEntityMapBody.get("idNo"))) {
            this.idNo = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("idNo");
        }

        // 账号
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301ReqEntityMapBody.get("accountNum"))) {
            this.accountNum = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("accountNum");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301ReqEntityMapBody.get("tranCode"))) {
            this.tranCode = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("tranCode");
        }

        // 交易名称
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301ReqEntityMapBody.get("tranName"))) {
            this.tranName = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("tranName");
        }

        // 设备IP
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301ReqEntityMapBody.get("sendDeviceIP"))) {
            this.sendDeviceIP = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("sendDeviceIP");
        }

        // 设备指纹
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301ReqEntityMapBody.get("sendDeviceOID"))) {
            this.sendDeviceOID = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("sendDeviceOID");
        }

        // token
        this.token = (String) mshopDockEsbCFTSC022002301ReqEntityMapBody.get("token");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.busType)) {
            super.setMessage("该请求参数busType为空！");
            return false;
        }
        if (super.isEmpty(this.loginState)) {
            super.setMessage("该请求参数loginState为空！");
            return false;
        }
        if (super.isEmpty(this.deviceType)) {
            super.setMessage("该请求参数deviceType为空！");
            return false;
        }
        if (super.isEmpty(this.deviceNum)) {
            super.setMessage("该请求参数deviceNum为空！");
            return false;
        }
        if (super.isEmpty(this.userId)) {
            super.setMessage("该请求参数userId为空！");
            return false;
        }
        if (super.isEmpty(this.judgeFlag)) {
            super.setMessage("该请求参数judgeFlag为空！");
            return false;
        }
        if (super.isEmpty(this.token)) {
            super.setMessage("该请求参数token为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.location) && this.location.length() > 64) {
            super.setMessage("该请求参数location:[" + this.location + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.busType) && this.busType.length() > 1) {
            super.setMessage("该请求参数busType:[" + this.busType + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.loginState) && this.loginState.length() > 20) {
            super.setMessage("该请求参数loginState:[" + this.loginState + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.deviceType) && this.deviceType.length() > 8) {
            super.setMessage("该请求参数deviceType:[" + this.deviceType + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 128) {
            super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.userId) && this.userId.length() > 300) {
            super.setMessage("该请求参数userId:[" + this.userId + "]超过规定最大长度（300位）！");
            return false;
        }
        if (super.isNotEmpty(this.judgeFlag) && this.judgeFlag.length() > 8) {
            super.setMessage("该请求参数judgeFlag:[" + this.judgeFlag + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.idType) && this.idType.length() > 8) {
            super.setMessage("该请求参数idType:[" + this.idType + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.idNo) && this.idNo.length() > 24) {
            super.setMessage("该请求参数idNo:[" + this.idNo + "]超过规定最大长度（24位）！");
            return false;
        }
        if (super.isNotEmpty(this.accountNum) && this.accountNum.length() > 30) {
            super.setMessage("该请求参数accountNum:[" + this.accountNum + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.tranCode) && this.tranCode.length() > 10) {
            super.setMessage("该请求参数tranCode:[" + this.tranCode + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.tranName) && this.tranName.length() > 50) {
            super.setMessage("该请求参数tranName:[" + this.tranName + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.sendDeviceIP) && this.sendDeviceIP.length() > 30) {
            super.setMessage("该请求参数sendDeviceIP:[" + this.sendDeviceIP + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.sendDeviceOID) && this.sendDeviceOID.length() > 200) {
            super.setMessage("该请求参数sendDeviceOID:[" + this.sendDeviceOID + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.token) && this.token.length() > 256) {
            super.setMessage("该请求参数token:[" + this.token + "]超过规定最大长度（256位）！");
            return false;
        }
		return true;
	}

}
