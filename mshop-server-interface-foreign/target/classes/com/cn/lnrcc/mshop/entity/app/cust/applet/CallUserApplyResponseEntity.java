package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 调用用户申请应答报文 */
public class CallUserApplyResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 用户设备唯一标识 */
	private String userflag = null;

	/** 软视频接入服务器IP */
	private String ip = null;

	/** 动态签名密码 */
	private String password = null;

	/** 多媒体用户名 */
	private String username = null;

	/** 多媒体用户ID */
	private String userid = null;

	/** 异常会话ID */
	private String mmid = null;

	/** 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频） */
	private String servicetype = null;

	/** 接入公钥 */
	private String accessPublicKey = null;

	/** 用户签名 */
	private String skey = null;

	/** 接入ip */
	private String accessIp = null;

	/** 时间戳 */
	private String timestamp = null;

	/** 软视频APPID */
	private String videoappid = null;

	/** 软视频接入服务器PORT */
	private String port = null;

	/** 异常会话日期 */
	private String mmdate = null;

	/** 视频技能 */
	private String videoflag = null;

	/** 视频流程标志 */
	private String judgeflag = null;

	/**
	 * @return 错误码
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * @param 错误码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return 错误信息
	 */
	public String getErrorMsg() {
		return this.errorMsg;
	}

	/**
	 * @param 错误信息
	 */
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	/**
	 * @return 随机字符串
	 */
	public String getNonceStr() {
		return this.nonceStr;
	}

	/**
	 * @param 随机字符串
	 */
	public void setNonceStr(String nonceStr) {
		this.nonceStr = nonceStr;
	}

	/**
	 * @return 用户设备唯一标识
	 */
	public String getUserflag() {
		return this.userflag;
	}

	/**
	 * @param 用户设备唯一标识
	 */
	public void setUserflag(String userflag) {
		this.userflag = userflag;
	}

	/**
	 * @return 软视频接入服务器IP
	 */
	public String getIp() {
		return this.ip;
	}

	/**
	 * @param 软视频接入服务器IP
	 */
	public void setIp(String ip) {
		this.ip = ip;
	}

	/**
	 * @return 动态签名密码
	 */
	public String getPassword() {
		return this.password;
	}

	/**
	 * @param 动态签名密码
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return 多媒体用户名
	 */
	public String getUsername() {
		return this.username;
	}

	/**
	 * @param 多媒体用户名
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * @return 多媒体用户ID
	 */
	public String getUserid() {
		return this.userid;
	}

	/**
	 * @param 多媒体用户ID
	 */
	public void setUserid(String userid) {
		this.userid = userid;
	}

	/**
	 * @return 异常会话ID
	 */
	public String getMmid() {
		return this.mmid;
	}

	/**
	 * @param 异常会话ID
	 */
	public void setMmid(String mmid) {
		this.mmid = mmid;
	}

	/**
	 * @return 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频）
	 */
	public String getServicetype() {
		return this.servicetype;
	}

	/**
	 * @param 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频）
	 */
	public void setServicetype(String servicetype) {
		this.servicetype = servicetype;
	}

	/**
	 * @return 接入公钥
	 */
	public String getAccessPublicKey() {
		return this.accessPublicKey;
	}

	/**
	 * @param 接入公钥
	 */
	public void setAccessPublicKey(String accessPublicKey) {
		this.accessPublicKey = accessPublicKey;
	}

	/**
	 * @return 用户签名
	 */
	public String getSkey() {
		return this.skey;
	}

	/**
	 * @param 用户签名
	 */
	public void setSkey(String skey) {
		this.skey = skey;
	}

	/**
	 * @return 接入ip
	 */
	public String getAccessIp() {
		return this.accessIp;
	}

	/**
	 * @param 接入ip
	 */
	public void setAccessIp(String accessIp) {
		this.accessIp = accessIp;
	}

	/**
	 * @return 时间戳
	 */
	public String getTimestamp() {
		return this.timestamp;
	}

	/**
	 * @param 时间戳
	 */
	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return 软视频APPID
	 */
	public String getVideoappid() {
		return this.videoappid;
	}

	/**
	 * @param 软视频APPID
	 */
	public void setVideoappid(String videoappid) {
		this.videoappid = videoappid;
	}

	/**
	 * @return 软视频接入服务器PORT
	 */
	public String getPort() {
		return this.port;
	}

	/**
	 * @param 软视频接入服务器PORT
	 */
	public void setPort(String port) {
		this.port = port;
	}

	/**
	 * @return 异常会话日期
	 */
	public String getMmdate() {
		return this.mmdate;
	}

	/**
	 * @param 异常会话日期
	 */
	public void setMmdate(String mmdate) {
		this.mmdate = mmdate;
	}

	/**
	 * @return 视频技能
	 */
	public String getVideoflag() {
		return this.videoflag;
	}

	/**
	 * @param 视频技能
	 */
	public void setVideoflag(String videoflag) {
		this.videoflag = videoflag;
	}

	/**
	 * @return 视频流程标志
	 */
	public String getJudgeflag() {
		return this.judgeflag;
	}

	/**
	 * @param 视频流程标志
	 */
	public void setJudgeflag(String judgeflag) {
		this.judgeflag = judgeflag;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCallUserApplyResponseEntityMap() {

		Map<String, Object> callUserApplyResponseEntityMap = new HashMap<String, Object>();
		callUserApplyResponseEntityMap.put("header", this.getCallUserApplyResponseEntityHeaderMap());
		callUserApplyResponseEntityMap.put("body", this.getCallUserApplyResponseEntityBodyMap());
		return callUserApplyResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCallUserApplyResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCallUserApplyResponseEntityBodyMap() {

		Map<String, Object> callUserApplyResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			callUserApplyResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			callUserApplyResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			callUserApplyResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.userflag)) {
			// 用户设备唯一标识
			callUserApplyResponseEntityBodyMap.put("userflag", this.userflag);
		}
		if (super.isNotEmpty(this.ip)) {
			// 软视频接入服务器IP
			callUserApplyResponseEntityBodyMap.put("ip", this.ip);
		}
		if (super.isNotEmpty(this.password)) {
			// 动态签名密码
			callUserApplyResponseEntityBodyMap.put("password", this.password);
		}
		if (super.isNotEmpty(this.username)) {
			// 多媒体用户名
			callUserApplyResponseEntityBodyMap.put("username", this.username);
		}
		if (super.isNotEmpty(this.userid)) {
			// 多媒体用户ID
			callUserApplyResponseEntityBodyMap.put("userid", this.userid);
		}
		if (super.isNotEmpty(this.mmid)) {
			// 异常会话ID
			callUserApplyResponseEntityBodyMap.put("mmid", this.mmid);
		}
		if (super.isNotEmpty(this.servicetype)) {
			// 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频）
			callUserApplyResponseEntityBodyMap.put("servicetype", this.servicetype);
		}
		if (super.isNotEmpty(this.accessPublicKey)) {
			// 接入公钥
			callUserApplyResponseEntityBodyMap.put("accessPublicKey", this.accessPublicKey);
		}
		if (super.isNotEmpty(this.skey)) {
			// 用户签名
			callUserApplyResponseEntityBodyMap.put("skey", this.skey);
		}
		if (super.isNotEmpty(this.accessIp)) {
			// 接入ip
			callUserApplyResponseEntityBodyMap.put("accessIp", this.accessIp);
		}
		if (super.isNotEmpty(this.timestamp)) {
			// 时间戳
			callUserApplyResponseEntityBodyMap.put("timestamp", this.timestamp);
		}
		if (super.isNotEmpty(this.videoappid)) {
			// 软视频APPID
			callUserApplyResponseEntityBodyMap.put("videoappid", this.videoappid);
		}
		if (super.isNotEmpty(this.port)) {
			// 软视频接入服务器PORT
			callUserApplyResponseEntityBodyMap.put("port", this.port);
		}
		if (super.isNotEmpty(this.mmdate)) {
			// 异常会话日期
			callUserApplyResponseEntityBodyMap.put("mmdate", this.mmdate);
		}
		if (super.isNotEmpty(this.videoflag)) {
			// 视频技能
			callUserApplyResponseEntityBodyMap.put("videoflag", this.videoflag);
		}
		if (super.isNotEmpty(this.judgeflag)) {
			// 视频流程标志
			callUserApplyResponseEntityBodyMap.put("judgeflag", this.judgeflag);
		}
		return callUserApplyResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCallUserApplyResponseEntityMap(Map<String, Object> callUserApplyResponseEntityMap) {

        this.setCallUserApplyResponseEntityHeaderMap((Map<String, Object>) callUserApplyResponseEntityMap.get("header"));
        this.setCallUserApplyResponseEntityBodyMap((Map<String, Object>) callUserApplyResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCallUserApplyResponseEntityHeaderMap(Map<String, Object> callUserApplyResponseEntityHeaderMap) {

        super.setRespEntityMap(callUserApplyResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCallUserApplyResponseEntityBodyMap(Map<String, Object> callUserApplyResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(callUserApplyResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(callUserApplyResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(callUserApplyResponseEntityBodyMap.get("nonceStr"));
		}

		// 用户设备唯一标识
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("userflag"))) {
			this.userflag = objToString(callUserApplyResponseEntityBodyMap.get("userflag"));
		}

		// 软视频接入服务器IP
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("ip"))) {
			this.ip = objToString(callUserApplyResponseEntityBodyMap.get("ip"));
		}

		// 动态签名密码
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("password"))) {
			this.password = objToString(callUserApplyResponseEntityBodyMap.get("password"));
		}

		// 多媒体用户名
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("username"))) {
			this.username = objToString(callUserApplyResponseEntityBodyMap.get("username"));
		}

		// 多媒体用户ID
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("userid"))) {
			this.userid = objToString(callUserApplyResponseEntityBodyMap.get("userid"));
		}

		// 异常会话ID
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("mmid"))) {
			this.mmid = objToString(callUserApplyResponseEntityBodyMap.get("mmid"));
		}

		// 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频）
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("servicetype"))) {
			this.servicetype = objToString(callUserApplyResponseEntityBodyMap.get("servicetype"));
		}

		// 接入公钥
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("accessPublicKey"))) {
			this.accessPublicKey = objToString(callUserApplyResponseEntityBodyMap.get("accessPublicKey"));
		}

		// 用户签名
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("skey"))) {
			this.skey = objToString(callUserApplyResponseEntityBodyMap.get("skey"));
		}

		// 接入ip
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("accessIp"))) {
			this.accessIp = objToString(callUserApplyResponseEntityBodyMap.get("accessIp"));
		}

		// 时间戳
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("timestamp"))) {
			this.timestamp = objToString(callUserApplyResponseEntityBodyMap.get("timestamp"));
		}

		// 软视频APPID
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("videoappid"))) {
			this.videoappid = objToString(callUserApplyResponseEntityBodyMap.get("videoappid"));
		}

		// 软视频接入服务器PORT
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("port"))) {
			this.port = objToString(callUserApplyResponseEntityBodyMap.get("port"));
		}

		// 异常会话日期
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("mmdate"))) {
			this.mmdate = objToString(callUserApplyResponseEntityBodyMap.get("mmdate"));
		}

		// 视频技能
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("videoflag"))) {
			this.videoflag = objToString(callUserApplyResponseEntityBodyMap.get("videoflag"));
		}

		// 视频流程标志
		if (super.isNotEmpty(callUserApplyResponseEntityBodyMap.get("judgeflag"))) {
			this.judgeflag = objToString(callUserApplyResponseEntityBodyMap.get("judgeflag"));
		}

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		if (this.isEmpty(this.errorCode)) {
			super.setMessage("该请求参数errorCode为空！");
			return false;
		}
		if (this.isEmpty(this.errorMsg)) {
			super.setMessage("该请求参数errorMsg为空！");
			return false;
		}
		if (this.isEmpty(this.nonceStr)) {
			super.setMessage("该请求参数nonceStr为空！");
			return false;
		}
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		if (this.isNotEmpty(this.errorCode) && this.errorCode.length() > 10) {
			super.setMessage("该请求参数errorCode:[" + this.errorCode + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.errorMsg) && this.errorMsg.length() > 1) {
			super.setMessage("该请求参数errorMsg:[" + this.errorMsg + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.userflag) && this.userflag.length() > 10) {
			super.setMessage("该请求参数userflag:[" + this.userflag + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.ip) && this.ip.length() > 10) {
			super.setMessage("该请求参数ip:[" + this.ip + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.password) && this.password.length() > 40) {
			super.setMessage("该请求参数password:[" + this.password + "]超过规定最大长度（40位）！");
			return false;
		}
		if (this.isNotEmpty(this.username) && this.username.length() > 40) {
			super.setMessage("该请求参数username:[" + this.username + "]超过规定最大长度（40位）！");
			return false;
		}
		if (this.isNotEmpty(this.userid) && this.userid.length() > 10) {
			super.setMessage("该请求参数userid:[" + this.userid + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.mmid) && this.mmid.length() > 20) {
			super.setMessage("该请求参数mmid:[" + this.mmid + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.servicetype) && this.servicetype.length() > 10) {
			super.setMessage("该请求参数servicetype:[" + this.servicetype + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.accessPublicKey) && this.accessPublicKey.length() > 64) {
			super.setMessage("该请求参数accessPublicKey:[" + this.accessPublicKey + "]超过规定最大长度（64位）！");
			return false;
		}
		if (this.isNotEmpty(this.skey) && this.skey.length() > 64) {
			super.setMessage("该请求参数skey:[" + this.skey + "]超过规定最大长度（64位）！");
			return false;
		}
		if (this.isNotEmpty(this.accessIp) && this.accessIp.length() > 16) {
			super.setMessage("该请求参数accessIp:[" + this.accessIp + "]超过规定最大长度（16位）！");
			return false;
		}
		if (this.isNotEmpty(this.timestamp) && this.timestamp.length() > 10) {
			super.setMessage("该请求参数timestamp:[" + this.timestamp + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.videoappid) && this.videoappid.length() > 10) {
			super.setMessage("该请求参数videoappid:[" + this.videoappid + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.port) && this.port.length() > 10) {
			super.setMessage("该请求参数port:[" + this.port + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.mmdate) && this.mmdate.length() > 10) {
			super.setMessage("该请求参数mmdate:[" + this.mmdate + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.videoflag) && this.videoflag.length() > 10) {
			super.setMessage("该请求参数videoflag:[" + this.videoflag + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.judgeflag) && this.judgeflag.length() > 10) {
			super.setMessage("该请求参数judgeflag:[" + this.judgeflag + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(accessIp)) {
			sb.append("&accessIp=" + accessIp);
		}
		if(super.isNotEmpty(accessPublicKey)) {
			sb.append("&accessPublicKey=" + accessPublicKey);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(ip)) {
			sb.append("&ip=" + ip);
		}
		if(super.isNotEmpty(judgeflag)) {
			sb.append("&judgeflag=" + judgeflag);
		}
		if(super.isNotEmpty(mmdate)) {
			sb.append("&mmdate=" + mmdate);
		}
		if(super.isNotEmpty(mmid)) {
			sb.append("&mmid=" + mmid);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(password)) {
			sb.append("&password=" + password);
		}
		if(super.isNotEmpty(port)) {
			sb.append("&port=" + port);
		}
		if(super.isNotEmpty(servicetype)) {
			sb.append("&servicetype=" + servicetype);
		}
		if(super.isNotEmpty(skey)) {
			sb.append("&skey=" + skey);
		}
		if(super.isNotEmpty(timestamp)) {
			sb.append("&timestamp=" + timestamp);
		}
		if(super.isNotEmpty(userflag)) {
			sb.append("&userflag=" + userflag);
		}
		if(super.isNotEmpty(userid)) {
			sb.append("&userid=" + userid);
		}
		if(super.isNotEmpty(username)) {
			sb.append("&username=" + username);
		}
		if(super.isNotEmpty(videoappid)) {
			sb.append("&videoappid=" + videoappid);
		}
		if(super.isNotEmpty(videoflag)) {
			sb.append("&videoflag=" + videoflag);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
