package com.cn.lnrcc.utils.digestAlgorithm;

import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import com.cn.lnrcc.utils.base.Base64Util;

/**
 * HMAC摘要算法（MD和SHA）
 * @author baohongli
 *
 */
public class HMacDigestUtil {

	/**
	 * 使用SHA算法秘钥
	 * @param secretKey 算法秘钥
	 * @param content 摘要内容
	 * @param algorithms 算法
	 * @return
	 * @throws Exception
	 */
	public static String encodeHMacSHA(String secretKey, String content, String algorithms) throws Exception {
		// 还原密钥
		SecretKey restoreSecretKey = new SecretKeySpec(Base64Util.decodeByte(secretKey), algorithms);
		// 实例化mac
        Mac mac = Mac.getInstance(restoreSecretKey.getAlgorithm());
        // 初始化mac
        mac.init(restoreSecretKey);
        // 执行摘要
        byte[] hmacMDBytes = mac.doFinal(Base64Util.decodeByte(content));
	    return Base64Util.encode(hmacMDBytes);
	}

	/**
	 * 使用SHA算法秘钥
	 * @param secretKey 算法秘钥
	 * @param content 摘要内容
	 * @param algorithms 算法
	 * @param encode 格式
	 * @return
	 * @throws Exception
	 */
	public static String encodeHMacSHA(String secretKey, String content, String algorithms, String encode) throws Exception {
		// 还原密钥
		SecretKey restoreSecretKey = new SecretKeySpec(Base64Util.decodeByte(secretKey), algorithms);
		// 实例化mac
        Mac mac = Mac.getInstance(restoreSecretKey.getAlgorithm());
        // 初始化mac
        mac.init(restoreSecretKey);
        // 执行摘要
        byte[] hmacMDBytes = mac.doFinal(content.getBytes(encode));
	    return Base64Util.encode(hmacMDBytes);
	}
	
	/**
	 * 获取摘要算法秘钥
	 * @param algorithms 算法
	 * @return
	 * @throws Exception
	 */
	public static SecretKey getSecretKey(String algorithms) throws Exception {
		// 得到密钥
		KeyGenerator keyGenerator = KeyGenerator.getInstance(algorithms);
	    // 生成密钥
		return keyGenerator.generateKey();
	}
	
	/**
	 * 获取摘要算法秘钥（字节）
	 * @param algorithms 算法
	 * @return
	 * @throws Exception
	 */
	public static byte[] getSecretKeyByte(String algorithms) throws Exception {
	    // 生成密钥
	    SecretKey secretKey = getSecretKey(algorithms);
	    // 获得密钥
	    return secretKey.getEncoded();
	}

	/**
	 * 获取摘要算法秘钥（字符）
	 * @param algorithms 算法
	 * @return
	 * @throws Exception
	 */
	public static String getSecretKeyString(String algorithms) throws Exception {
	    // 获得密钥
	    return Base64Util.encode(getSecretKeyByte(algorithms));
	}
}
