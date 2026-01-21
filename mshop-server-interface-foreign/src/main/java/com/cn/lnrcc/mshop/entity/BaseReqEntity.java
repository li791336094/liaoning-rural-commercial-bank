package com.cn.lnrcc.mshop.entity;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.DatatypeConverter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cn.lnrcc.utils.digestAlgorithm.Md5DigestUtil;
//import com.ynet.framework.starter.common.constant.SM2KeyConstant;
import com.ynet.framework.starter.common.util.SM2EncDecUtils;
import com.ynet.framework.starter.common.util.Util;
//import com.cn.lnrcc.utils.sm.SM2EncDecUtils;
//import com.cn.lnrcc.utils.sm.sm2mshop.Util;

public class BaseReqEntity {
	
	private static Logger logger = LoggerFactory.getLogger(BaseReqEntity.class);

	private String appKey;
	private String deviceModel;
	private String timestamp;
	private String sign;
	private String uuid;

	private String message;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAppKey() {
		return appKey;
	}

	public void setAppKey(String appKey) {
		this.appKey = appKey;
	}

	public String getDeviceModel() {
		return deviceModel;
	}

	public void setDeviceModel(String deviceModel) {
		this.deviceModel = deviceModel;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	public String getSign() {
		return sign;
	}

	public void setSign(String sign) {
		this.sign = sign;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	/**
	 * 对报文解密
	 * @param decrypt 密文字符串
	 * @return 返回明文字符串
	 */
	protected String decryptSm2(String decrypt) {
		try {
			return new String(SM2EncDecUtils.decrypt(Util.hexStringToBytes(appKey), Util.hexStringToBytes(decrypt)));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 对报文摘要信息校验
	 * @param digest 待摘要字符串
	 * @return true:校验摘要信息正常 false:校验摘要信息异常
	 */
	protected boolean checkDigest(String digest) {
		try {
			String digest0 = this.digest(digest);
			if (sign.equals(digest0)) {
				return true;
			}
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			this.setMessage("对报文摘要信息校验异常--" + digest);
			return false;
		}
		this.setMessage("对报文摘要信息校验失败--" + digest);
		return false;
	}

	/**
	 * 对报文摘要
	 * @param digest 摘要字符串
	 */
	protected String digest(String digest) {
		try {
			return Md5DigestUtil.getMD5(digest);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			this.setMessage("对报文摘要异常--" + digest);
		}
		this.setMessage("对报文摘要失败--" + digest);
		return null;
	}
	
	protected void setReqEntityMap(Map<String, Object> mpParam) {
		if (mpParam == null) {
			return;
		}
		if (this.isNotEmpty(mpParam.get("deviceModel"))) {
			this.deviceModel = objToString(mpParam.get("deviceModel"));
		}
		if (this.isNotEmpty(mpParam.get("timestamp"))) {
			this.timestamp = objToString(mpParam.get("timestamp"));
		}
		if (this.isNotEmpty(mpParam.get("sign"))) {
			this.sign = objToString(mpParam.get("sign"));
		}
		if (this.isNotEmpty(mpParam.get("uuid"))) {
			this.uuid = objToString(mpParam.get("uuid"));
		}
	}
	
	protected Map<String, Object> getReqEntityMap() {
		Map<String, Object> reqEntityMap = new HashMap<String, Object>();
		if (this.isNotEmpty(this.deviceModel)) {
			reqEntityMap.put("deviceModel", this.deviceModel);
		}
		if (this.isNotEmpty(this.timestamp)) {
			reqEntityMap.put("timestamp", this.timestamp);
		}
		if (this.isNotEmpty(this.sign)) {
			reqEntityMap.put("sign", this.sign);
		}
		if (this.isNotEmpty(this.uuid)) {
			reqEntityMap.put("uuid", this.uuid);
		}
		return reqEntityMap;
	}
	
	/**
	 * 对报文超时时间校验
	 * @param nonceStr 随机字符串 yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
	 * @return true:校验超时时间正常 false:校验超时时间异常
	 */
	protected boolean checkTimeOut(String nonceStr) {
		try {
			String format1 = "yyyyMMddHHmmssSSSSSS";
			String date1 = nonceStr.substring(0, format1.length());
			String timeOut = nonceStr.substring(format1.length(), format1.length() + 2);
			Date date0 = new Date();
			
			SimpleDateFormat dateTime14Fmt = new SimpleDateFormat(format1);
			Date date11 = dateTime14Fmt.parse(date1);
		    Calendar calendar = new GregorianCalendar(); 
		    calendar.setTime(date11);
		    calendar.add(Calendar.MINUTE, Integer.valueOf(timeOut));//把日期往后增加timeOut分钟.正数往后推,负数往前推 
			int i = date0.compareTo(calendar.getTime());
			if (i < 0) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e.getMessage(), e);
		}
		return false;
	}
	
	/**
	 * 获取32位随机字符串
	 * yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
	 * @return
	 */
	protected static String getNonceStr32() {
		StringBuilder sbMchntOrderNo = new StringBuilder();
		sbMchntOrderNo.append(formatDate("yyyyMMddHHmmssSSSSSS"));
		sbMchntOrderNo.append("05");
		sbMchntOrderNo.append(getNonceStr0_Z(10));
		return sbMchntOrderNo.toString();
	}
	/**
	 * 获取32位随机字符串
	 * @param timeout 2位数字、标识超时时间，单位：分钟（1分钟：01）
	 * yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
	 * @return
	 */
	protected static String getNonceStr32(String timeout) {
		StringBuilder sbMchntOrderNo = new StringBuilder();
		sbMchntOrderNo.append(formatDate("yyyyMMddHHmmssSSSSSS"));
		sbMchntOrderNo.append(timeout);
		sbMchntOrderNo.append(getNonceStr0_Z(10));
		return sbMchntOrderNo.toString();
	}
	
	protected static String formatDate(String string) {
		String value = null;
		try {
			SimpleDateFormat dateTime14Fmt = new SimpleDateFormat(string);
			value = dateTime14Fmt.format(new Date());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e.getMessage(), e);
		}
		return value;
	}
	protected static String getNonceStr0_9(int length) {
		long a = (long) (Math.random()*Math.pow(10, length));
		String val = String.valueOf(a);
		for (int i = val.length(); i < length; i++) {
			val = "0" + val;
		}
		return val;
	}
	protected static String getNonceStr0_Z(int length) {
		String val = "";
		String a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 0; i < length; i++) { 
            int rand = (int) (Math.random() * a.length()); 
            val = val + String.valueOf(a.charAt(rand)); 
        } 
		return val;
	}

	protected boolean isNotEmpty(String val) {
		if (val == null || "".equals(val)) {
			return false;
		} else {
			return true;
		}
	}
	
	protected boolean isNotEmpty(Object val) {
		if (val == null) {
			return false;
		} else {
			return true;
		}
	}
	
	protected boolean isEmpty(String val) {
		if (val == null || "".equals(val)) {
			return true;
		} else {
			return false;
		}
	}
	
	protected boolean isEmpty(Object val) {
		if (val == null) {
			return true;
		} else {
			return false;
		}
	}

	protected static String objToString(Object obj) {
		if (obj instanceof String) {
			if (obj != null) {
				return String.valueOf(obj);
			}
		} else if (obj instanceof BigDecimal) {
			if (obj != null) {
				return obj.toString();
			}
		} else if (obj instanceof Integer) {
			if (obj != null) {
				return obj.toString();
			}
		} else if (obj instanceof Double) {
			if (obj != null) {
				return new BigDecimal(obj.toString()).toString();
			}
		} else {
			if (obj != null) {
				return obj.toString();
			}
		}
		return "";
	}
}
