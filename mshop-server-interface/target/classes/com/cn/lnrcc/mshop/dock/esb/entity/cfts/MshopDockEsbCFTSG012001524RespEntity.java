package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--用户申请--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001524-用户申请V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001524RespEntity extends MshopDockEsbCFTSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 用户设备唯一标识 */
    private String USERFLAG = null;

    /** 软视频接入服务器IP */
    private String IP = null;

    /** 动态签名密码 */
    private String PASSWORD = null;

    /** 多媒体用户名 */
    private String USERNAME = null;

    /** 多媒体用户ID */
    private String USERID = null;

    /** 异常会话ID */
    private String MMID = null;

    /** 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频） */
    private String SERVICETYPE = null;

    /** 接入公钥 */
    private String access_public_key = null;

    /** 用户签名 */
    private String skey = null;

    /** 接入ip */
    private String access_ip = null;

    /** 时间戳 */
    private String TIMESTAMP = null;

    /** 软视频APPID */
    private String VIDEOAPPID = null;

    /** 软视频接入服务器PORT */
    private String PORT = null;

    /** 异常会话日期 */
    private String MMDATE = null;

    /** 视频技能 */
    private String VIDEOFLAG = null;

    /** 视频流程标志 */
    private String JUDGEFLAG = null;

	/**
	 * @return 用户设备唯一标识
	 */
	public String getUSERFLAG() {
		return this.USERFLAG;
	}

	/**
	 * @param 用户设备唯一标识
	 */
	public void setUSERFLAG(String USERFLAG) {
		this.USERFLAG = USERFLAG;
	}

	/**
	 * @return 软视频接入服务器IP
	 */
	public String getIP() {
		return this.IP;
	}

	/**
	 * @param 软视频接入服务器IP
	 */
	public void setIP(String IP) {
		this.IP = IP;
	}

	/**
	 * @return 动态签名密码
	 */
	public String getPASSWORD() {
		return this.PASSWORD;
	}

	/**
	 * @param 动态签名密码
	 */
	public void setPASSWORD(String PASSWORD) {
		this.PASSWORD = PASSWORD;
	}

	/**
	 * @return 多媒体用户名
	 */
	public String getUSERNAME() {
		return this.USERNAME;
	}

	/**
	 * @param 多媒体用户名
	 */
	public void setUSERNAME(String USERNAME) {
		this.USERNAME = USERNAME;
	}

	/**
	 * @return 多媒体用户ID
	 */
	public String getUSERID() {
		return this.USERID;
	}

	/**
	 * @param 多媒体用户ID
	 */
	public void setUSERID(String USERID) {
		this.USERID = USERID;
	}

	/**
	 * @return 异常会话ID
	 */
	public String getMMID() {
		return this.MMID;
	}

	/**
	 * @param 异常会话ID
	 */
	public void setMMID(String MMID) {
		this.MMID = MMID;
	}

	/**
	 * @return 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频）
	 */
	public String getSERVICETYPE() {
		return this.SERVICETYPE;
	}

	/**
	 * @param 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频）
	 */
	public void setSERVICETYPE(String SERVICETYPE) {
		this.SERVICETYPE = SERVICETYPE;
	}

	/**
	 * @return 接入公钥
	 */
	public String getAccess_public_key() {
		return this.access_public_key;
	}

	/**
	 * @param 接入公钥
	 */
	public void setAccess_public_key(String access_public_key) {
		this.access_public_key = access_public_key;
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
	public String getAccess_ip() {
		return this.access_ip;
	}

	/**
	 * @param 接入ip
	 */
	public void setAccess_ip(String access_ip) {
		this.access_ip = access_ip;
	}

	/**
	 * @return 时间戳
	 */
	public String getTIMESTAMP() {
		return this.TIMESTAMP;
	}

	/**
	 * @param 时间戳
	 */
	public void setTIMESTAMP(String TIMESTAMP) {
		this.TIMESTAMP = TIMESTAMP;
	}

	/**
	 * @return 软视频APPID
	 */
	public String getVIDEOAPPID() {
		return this.VIDEOAPPID;
	}

	/**
	 * @param 软视频APPID
	 */
	public void setVIDEOAPPID(String VIDEOAPPID) {
		this.VIDEOAPPID = VIDEOAPPID;
	}

	/**
	 * @return 软视频接入服务器PORT
	 */
	public String getPORT() {
		return this.PORT;
	}

	/**
	 * @param 软视频接入服务器PORT
	 */
	public void setPORT(String PORT) {
		this.PORT = PORT;
	}

	/**
	 * @return 异常会话日期
	 */
	public String getMMDATE() {
		return this.MMDATE;
	}

	/**
	 * @param 异常会话日期
	 */
	public void setMMDATE(String MMDATE) {
		this.MMDATE = MMDATE;
	}

	/**
	 * @return 视频技能
	 */
	public String getVIDEOFLAG() {
		return this.VIDEOFLAG;
	}

	/**
	 * @param 视频技能
	 */
	public void setVIDEOFLAG(String VIDEOFLAG) {
		this.VIDEOFLAG = VIDEOFLAG;
	}

	/**
	 * @return 视频流程标志
	 */
	public String getJUDGEFLAG() {
		return this.JUDGEFLAG;
	}

	/**
	 * @param 视频流程标志
	 */
	public void setJUDGEFLAG(String JUDGEFLAG) {
		this.JUDGEFLAG = JUDGEFLAG;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001524RespEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001524RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001524RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001524RespEntityMapAppHead = super.getMshopDockEsbCFTSCommonRespEntityMap();
        if (mshopDockEsbCFTSG012001524RespEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001524RespEntityMapAppHead);
        }
        // 用户设备唯一标识
        if (super.isNotEmpty(this.USERFLAG)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("USERFLAG", this.USERFLAG);
        }
        // 软视频接入服务器IP
        if (super.isNotEmpty(this.IP)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("IP", this.IP);
        }
        // 动态签名密码
        if (super.isNotEmpty(this.PASSWORD)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("PASSWORD", this.PASSWORD);
        }
        // 多媒体用户名
        if (super.isNotEmpty(this.USERNAME)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("USERNAME", this.USERNAME);
        }
        // 多媒体用户ID
        if (super.isNotEmpty(this.USERID)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("USERID", this.USERID);
        }
        // 异常会话ID
        if (super.isNotEmpty(this.MMID)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("MMID", this.MMID);
        }
        // 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频）
        if (super.isNotEmpty(this.SERVICETYPE)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("SERVICETYPE", this.SERVICETYPE);
        }
        // 接入公钥
        if (super.isNotEmpty(this.access_public_key)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("access_public_key", this.access_public_key);
        }
        // 用户签名
        if (super.isNotEmpty(this.skey)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("skey", this.skey);
        }
        // 接入ip
        if (super.isNotEmpty(this.access_ip)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("access_ip", this.access_ip);
        }
        // 时间戳
        if (super.isNotEmpty(this.TIMESTAMP)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("TIMESTAMP", this.TIMESTAMP);
        }
        // 软视频APPID
        if (super.isNotEmpty(this.VIDEOAPPID)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("VIDEOAPPID", this.VIDEOAPPID);
        }
        // 软视频接入服务器PORT
        if (super.isNotEmpty(this.PORT)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("PORT", this.PORT);
        }
        // 异常会话日期
        if (super.isNotEmpty(this.MMDATE)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("MMDATE", this.MMDATE);
        }
        // 视频技能
        if (super.isNotEmpty(this.VIDEOFLAG)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("VIDEOFLAG", this.VIDEOFLAG);
        }
        // 视频流程标志
        if (super.isNotEmpty(this.JUDGEFLAG)) {
            mshopDockEsbCFTSG012001524RespEntityMapBody.put("JUDGEFLAG", this.JUDGEFLAG);
        }
        mshopDockEsbCFTSG012001524RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001524RespEntityMap.put("Body", mshopDockEsbCFTSG012001524RespEntityMapBody);
		return mshopDockEsbCFTSG012001524RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001524RespEntityMap(Map<String, Object> mshopDockEsbCFTSG012001524RespEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001524RespEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001524RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001524RespEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001524RespEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001524RespEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001524RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001524RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001524RespEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001524RespEntityMapBody == null
        		|| mshopDockEsbCFTSG012001524RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001524RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001524RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001524RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001524RespEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonRespEntityMap(mshopDockEsbCFTSG012001524RespEntityMapAppHead);
        }
        // 用户设备唯一标识
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("USERFLAG"))) {
            this.USERFLAG = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("USERFLAG");
        }

        // 软视频接入服务器IP
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("IP"))) {
            this.IP = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("IP");
        }

        // 动态签名密码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("PASSWORD"))) {
            this.PASSWORD = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("PASSWORD");
        }

        // 多媒体用户名
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("USERNAME"))) {
            this.USERNAME = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("USERNAME");
        }

        // 多媒体用户ID
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("USERID"))) {
            this.USERID = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("USERID");
        }

        // 异常会话ID
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("MMID"))) {
            this.MMID = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("MMID");
        }

        // 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频）
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("SERVICETYPE"))) {
            this.SERVICETYPE = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("SERVICETYPE");
        }

        // 接入公钥
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("access_public_key"))) {
            this.access_public_key = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("access_public_key");
        }

        // 用户签名
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("skey"))) {
            this.skey = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("skey");
        }

        // 接入ip
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("access_ip"))) {
            this.access_ip = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("access_ip");
        }

        // 时间戳
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("TIMESTAMP"))) {
            this.TIMESTAMP = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("TIMESTAMP");
        }

        // 软视频APPID
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("VIDEOAPPID"))) {
            this.VIDEOAPPID = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("VIDEOAPPID");
        }

        // 软视频接入服务器PORT
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("PORT"))) {
            this.PORT = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("PORT");
        }

        // 异常会话日期
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("MMDATE"))) {
            this.MMDATE = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("MMDATE");
        }

        // 视频技能
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("VIDEOFLAG"))) {
            this.VIDEOFLAG = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("VIDEOFLAG");
        }

        // 视频流程标志
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524RespEntityMapBody.get("JUDGEFLAG"))) {
            this.JUDGEFLAG = (String) mshopDockEsbCFTSG012001524RespEntityMapBody.get("JUDGEFLAG");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.USERFLAG) && this.USERFLAG.length() > 10) {
            super.setMessage("该请求参数USERFLAG:[" + this.USERFLAG + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.IP) && this.IP.length() > 10) {
            super.setMessage("该请求参数IP:[" + this.IP + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.PASSWORD) && this.PASSWORD.length() > 40) {
            super.setMessage("该请求参数PASSWORD:[" + this.PASSWORD + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.USERNAME) && this.USERNAME.length() > 40) {
            super.setMessage("该请求参数USERNAME:[" + this.USERNAME + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.USERID) && this.USERID.length() > 10) {
            super.setMessage("该请求参数USERID:[" + this.USERID + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.MMID) && this.MMID.length() > 20) {
            super.setMessage("该请求参数MMID:[" + this.MMID + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.SERVICETYPE) && this.SERVICETYPE.length() > 10) {
            super.setMessage("该请求参数SERVICETYPE:[" + this.SERVICETYPE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.access_public_key) && this.access_public_key.length() > 64) {
            super.setMessage("该请求参数access_public_key:[" + this.access_public_key + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.skey) && this.skey.length() > 64) {
            super.setMessage("该请求参数skey:[" + this.skey + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.access_ip) && this.access_ip.length() > 16) {
            super.setMessage("该请求参数access_ip:[" + this.access_ip + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.TIMESTAMP) && this.TIMESTAMP.length() > 10) {
            super.setMessage("该请求参数TIMESTAMP:[" + this.TIMESTAMP + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.VIDEOAPPID) && this.VIDEOAPPID.length() > 10) {
            super.setMessage("该请求参数VIDEOAPPID:[" + this.VIDEOAPPID + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.PORT) && this.PORT.length() > 10) {
            super.setMessage("该请求参数PORT:[" + this.PORT + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.MMDATE) && this.MMDATE.length() > 10) {
            super.setMessage("该请求参数MMDATE:[" + this.MMDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.VIDEOFLAG) && this.VIDEOFLAG.length() > 10) {
            super.setMessage("该请求参数VIDEOFLAG:[" + this.VIDEOFLAG + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.JUDGEFLAG) && this.JUDGEFLAG.length() > 10) {
            super.setMessage("该请求参数JUDGEFLAG:[" + this.JUDGEFLAG + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
