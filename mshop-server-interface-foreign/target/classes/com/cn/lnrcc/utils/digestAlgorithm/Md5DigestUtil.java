package com.cn.lnrcc.utils.digestAlgorithm;

import java.security.MessageDigest;

/**
 * @MD5摘要算法（MD和SHA）
 * @author baohongli
 *
 */
public class Md5DigestUtil {

	public static String ALGORITHMS_MD5 = "MD5";

	public static String getMD5(String message) throws Exception {
		// 1、创建一个提供信息摘要算法的对象，初始化为md5算法对象
		MessageDigest md = MessageDigest.getInstance(ALGORITHMS_MD5);
		// 2、将消息变成byte数组
		byte[] input = message.getBytes();
		// 3、计算后获得字节数组，这就是那128位了
		byte[] buff = md.digest(input);
		// 4、把数组每一个字节(一个字节占八位)换成16进制连成md5字符串
		return bytesToHex(buff);
	}

	private static String bytesToHex(byte[] bytes) throws Exception {
		StringBuffer md5str = new StringBuffer();
		// 把数组每一字节换成16进制连成md5字符串
		for(int i=0; i<bytes.length; i++){
			 int val = bytes[i] & 0xFF;
			if(val<16){
				md5str.append("0");
			}
			md5str.append(Integer.toHexString(val));
		}
		return md5str.toString();
	}
}
