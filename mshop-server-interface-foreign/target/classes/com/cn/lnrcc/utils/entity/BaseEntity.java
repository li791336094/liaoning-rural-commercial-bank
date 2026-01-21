package com.cn.lnrcc.utils.entity;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Map;

import com.cn.lnrcc.utils.base.Base64Util;
import com.cn.lnrcc.utils.digestAlgorithm.HMacDigestUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.rsa.RSAUtil;
import com.cn.lnrcc.utils.sm.Sm2Util;
import com.cn.lnrcc.utils.xml.XmlUtil;

public class BaseEntity {

	private String respCode;
	private String respMsg;
	private String message;
	private String privateKeyBase;
	private String publicKeyBase;
	private String passwordBase;
	private boolean certsFlagBase;
	private Object objectBase;

	public String getRespCode() {
		return respCode;
	}

	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}

	public String getRespMsg() {
		return respMsg;
	}

	public void setRespMsg(String respMsg) {
		this.respMsg = respMsg;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	protected void setPrivateKeyBase(String privateKeyBase) {
		this.privateKeyBase = privateKeyBase;
	}

	protected void setPublicKeyBase(String publicKeyBase) {
		this.publicKeyBase = publicKeyBase;
	}

	protected void setPasswordBase(String passwordBase) {
		this.passwordBase = passwordBase;
	}

	protected void setCertsFlagBase(boolean certsFlagBase) {
		this.certsFlagBase = certsFlagBase;
	}

	protected void setObjectBase(Object objectBase) {
		this.objectBase = objectBase;
	}

	/**
	 * @param privateKeyBase 私钥证书
	 * @param passwordBase 密码
	 * @param publicKeyBase 公钥证书
	 * @param certsFlagBase 证书标识：true-文件格式证书 false-字符串格式证书（目前只支持true类型）
	 * @param objectBase 特殊客户端加载证书，默认值为null
	 */
	public BaseEntity(String privateKeyBase, String passwordBase, String publicKeyBase, boolean certsFlagBase, Object objectBase) {
		this.privateKeyBase = privateKeyBase;
		this.publicKeyBase = publicKeyBase;
		this.passwordBase = passwordBase;
		this.certsFlagBase = certsFlagBase;
		this.objectBase = objectBase;
	}

	/**
	 * @param publicKeyBase 公钥证书
	 * @param certsFlagBase 证书标识：true-文件格式证书 false-字符串格式证书（目前只支持true类型）
	 */
	public BaseEntity(String publicKeyBase, boolean certsFlagBase) {
		this.publicKeyBase = publicKeyBase;
		this.certsFlagBase = certsFlagBase;
	}

	public BaseEntity() {}
	
	/**
	 * 对报文解密
	 * @param decrypt 密文字符串
	 * @param encode 编码格式
	 * @return 返回明文字符串
	 */
	protected String decrypt(String decrypt, String encode) {
		try {
			if (this.certsFlagBase) {
				if (this.objectBase == null) {
					return RSAUtil.decrypt(RSAUtil.getPrivateKeyPKCS12File(privateKeyBase, passwordBase), decrypt);
				} else {
					return RSAUtil.decrypt(RSAUtil.getPrivateKeyPKCS12File(this.objectBase, privateKeyBase, passwordBase), decrypt);
				}
			} else {
				return RSAUtil.decrypt(Base64Util.decodeString(privateKeyBase, encode), Base64Util.decodeString(passwordBase, encode), decrypt);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * 对报文验签
	 * @param signNew 待验签符串
	 * @param signOld 验签字符串
	 * @param encode 编码格式
	 * @param signType 加签算法
	 * @return true:验签正常 false:验签异常
	 */
	protected boolean checkSign(String signNew, String signOld, String encode, String signType) {
		try {
			if (this.certsFlagBase) {
				if (this.objectBase == null) {
					return RSAUtil.check(RSAUtil.getPublicKeyFile(publicKeyBase), signNew, signOld, encode, signType);
				} else {
					return RSAUtil.check(RSAUtil.getPublicKey(RSAUtil.getPublicKeyFile(this.objectBase, publicKeyBase)), signNew, signOld, encode, signType);
				}
			} else {
				return RSAUtil.check(RSAUtil.getPublicKey(publicKeyBase), signNew, signOld, encode, signType);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * 对报文摘要信息校验
	 * @param digestNew 待摘要字符串
	 * @param digestOld 摘要字符串
	 * @param encode 编码格式
	 * @param secretKey 摘要秘钥
	 * @param signType 摘要算法
	 * @return true:校验摘要信息正常 false:校验摘要信息异常
	 */
	protected boolean checkDigest(String digestNew, String digestOld, String encode, String secretKey, String digestType) {
		try {
			if (digestOld != null && digestOld.equals(HMacDigestUtil.encodeHMacSHA(decrypt(secretKey, encode), digestNew, digestType, encode))) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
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
		}
		return false;
	}

	/**
	 * 对报文加密
	 * @param sign 明文字符串
	 * @param encode 编码格式
	 * @return 返回密文字符串
	 */
	protected String encrypt(String encrypt, String encode) {
		try {
			if (this.certsFlagBase) {

				if (this.objectBase == null) {
					return RSAUtil.encrypt(RSAUtil.getPublicKeyFile(publicKeyBase), encrypt);
				} else {
					return RSAUtil.encrypt(RSAUtil.getPublicKey(RSAUtil.getPublicKeyFile(this.objectBase, publicKeyBase)), encrypt);
				}
			} else {
				return RSAUtil.encrypt(RSAUtil.getPublicKey(publicKeyBase), encrypt);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 对报文加签
	 * @param sign 加签字符串
	 * @param encode 编码格式
	 * @param signType 加签算法
	 */
	protected String sign(String sign, String encode, String signType) {
		try {
			if (this.certsFlagBase) {
				if (this.objectBase == null) {
					return RSAUtil.sign(RSAUtil.getPrivateKeyPKCS12File(privateKeyBase, passwordBase), sign, encode, signType);
				} else {
					return RSAUtil.sign(RSAUtil.getPrivateKeyPKCS12File(this.objectBase, privateKeyBase, passwordBase), sign, encode, signType);
				}
			} else {
				return RSAUtil.sign(Base64Util.decodeString(privateKeyBase, encode), Base64Util.decodeString(passwordBase, encode), sign, encode, signType);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 对报文摘要
	 * @param digest 摘要字符串
	 * @param encode 编码格式
	 * @param secretKey 摘要秘钥
	 * @param signType 摘要算法
	 */
	protected String digest(String digest, String encode, String secretKey, String digestType) {
		try {
			return HMacDigestUtil.encodeHMacSHA(secretKey, digest, digestType, encode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * 获取摘要算法秘钥（字符）
	 * @param algorithms 算法
	 * @return
	 * @throws Exception
	 */
	protected String getSecretKeyString(String algorithms) {
		try {
		    // 获得密钥
		    return HMacDigestUtil.getSecretKeyString(algorithms);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 对Map报文格式转换json字符串
	 * @param Map报文格式
	 */
	protected String mapToJson(Map<String, Object> entityMap) {
		try {
			return JsonUtil.mapToJson(entityMap);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 对json字符串转换Object报文格式
	 * @param json字符串
	 */
	protected static Object jsonToObject(String json, Class<?> clazz) {
		try {
			return JsonUtil.jsonToObject(json, clazz);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 对Map报文格式转换json字符串
	 * @param Map报文格式
	 */
	protected String mapToXml(Map<String, Object> entityMap, String encode) {
		try {
			return XmlUtil.mapToXml(entityMap, encode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 对Map报文格式转换Object报文格式
	 * @param Map报文格式
	 */
	protected static Object mapToObject(Map<String, Object> entityMap, Class<?> clazz) {
		try {
			return JsonUtil.mapToObject(entityMap, clazz);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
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
		} else {
			if (obj != null) {
				return obj.toString();
			}
		}
		return "";
	}
}
