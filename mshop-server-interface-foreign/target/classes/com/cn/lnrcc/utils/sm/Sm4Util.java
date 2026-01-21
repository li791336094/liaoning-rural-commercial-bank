package com.cn.lnrcc.utils.sm;

import java.security.Key;
import java.security.SecureRandom;
import java.security.Security;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;

import com.cn.lnrcc.utils.base.Base64Util;
import com.cn.lnrcc.utils.sm.sm4.Sm4SecretKey;

public class Sm4Util {
    private static Logger logger = LoggerFactory.getLogger(Sm4Util.class);
	
	/** 编码格式-UTF-8 */
	private static final String ENCODING = "UTF-8";

	/** 算法-SM4 */
	public static final String ALGORITHM_NAME = "SM4";
	
	/** 
	 * @加密算法/分组加密模式/分组填充方式
	 * @PKCS5Padding-以8个字节为一组进行分组加密
	 * @定义分组加密模式使用：@PKCS5Padding
	 */
	public static final String ALGORITHM_NAME_ECB_PADDING = "SM4/ECB/PKCS5Padding";
	
	/** 128-34位16进制；256-64位16进制 */
	public static final int DEFAULT_KEY_SIZE_128 = 128;
	
	/** 128-34位16进制；256-64位16进制 */
	public static final int DEFAULT_KEY_SIZE_256 = 256;

	static{
		try{
			Security.removeProvider(BouncyCastleProvider.PROVIDER_NAME);
			Security.addProvider(new BouncyCastleProvider());
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) throws Exception {
		String data = "asdfasdfsadfsadfsadfadsfsadfsadfdsf34213(^%&%$&$&%114周昂法国欧吉安是否阿瑟东金佛按多少积分";
		System.out.println("Data原文：" + data);
//		String hexKey = generateKeyStr();
		String hexKey = Sm4SecretKey.passToSecretKeyBase64("164131134", ENCODING);
		System.out.println("SM4密钥：" + Base64Util.decodeString(hexKey, ENCODING));
		System.out.println("SM4密钥：" + hexKey);
		String dataSecret = encryptSm4(hexKey, data);
		System.out.println("Data加密后密文：" + dataSecret);
		String data1= decryptSm4(hexKey, dataSecret, ENCODING, true);
		System.out.println("Data加密后在解密原文：" + data1);
		System.out.println("Data加密前和解密后是否一致：" + (data.equals(data1)));
	}
	
	/**
	 * @自动生成对称密钥 默认：编码格式-UTF-8
	 * @SM4无线局域网标准的分组数据算法。
	 * @return Base64格式密钥
	 * @throws Exception
	 */
	public static String generateKeyStr() throws Exception {
		return Base64Util.encode(ByteUtils.toHexString(generateKey()), ENCODING);
	}
	
	/**
	 * @自动生成对称密钥 默认：编码格式-UTF-8
	 * @SM4无线局域网标准的分组数据算法。
	 * @param encode 编码格式
	 * @return Base64格式密钥
	 * @throws Exception
	 */
	public static String generateKeyStr(String encode) throws Exception {
		return Base64Util.encode(ByteUtils.toHexString(generateKey()), encode);
	}
	
	/**
	 * @SM4加密
	 * @param secretKey Base64格式密钥字符串
	 * @param data 原文
	 * @return
	 * @throws Exception
	 */
	public static String encryptSm4(String secretKey, String data) throws Exception {
		logger.info("SM4加密业务--字符");
		byte[] keyData = ByteUtils.fromHexString(Base64Util.decodeString(secretKey, ENCODING));
		byte[] srcData = data.getBytes(ENCODING);
		byte[] cipherData = encryptEcbPadding(keyData, srcData);
		return Base64Util.encode(ByteUtils.toHexString(cipherData), ENCODING);
	}
	
	/**
	 * @SM4加密
	 * @param secretKey Base64格式密钥字符串
	 * @param data 原文
	 * @return
	 * @throws Exception
	 */
	public static String encryptSm4(String secretKey, byte[] data) throws Exception {
		logger.info("SM4加密业务--字节");
		byte[] keyData = ByteUtils.fromHexString(Base64Util.decodeString(secretKey, ENCODING));
		byte[] cipherData = encryptEcbPadding(keyData, data);
		return Base64Util.encode(ByteUtils.toHexString(cipherData), ENCODING);
	}
	
	/**
	 * @SM4加密
	 * @param secretKey Base64格式密钥字符串
	 * @param data 原文
	 * @param encode 编码格式
	 * @return
	 * @throws Exception
	 */
	public static String encryptSm4(String secretKey, String data, String encode) throws Exception {
		logger.info("SM4加密业务--字符--指定编码");
		byte[] keyData = ByteUtils.fromHexString(Base64Util.decodeString(secretKey, encode));
		byte[] srcData = data.getBytes(encode);
		byte[] cipherData = encryptEcbPadding(keyData, srcData);
		return Base64Util.encode(ByteUtils.toHexString(cipherData), encode);
	}
	
	/**
	 * @SM4加密
	 * @param secretKey Base64格式密钥字符串
	 * @param data 原文
	 * @param encode 编码格式
	 * @return
	 * @throws Exception
	 */
	public static String encryptSm4(String secretKey, byte[] data, String encode) throws Exception {
		logger.info("SM4加密业务--字节--指定编码");
		byte[] keyData = ByteUtils.fromHexString(Base64Util.decodeString(secretKey, encode));
		byte[] cipherData = encryptEcbPadding(keyData, data);
		return Base64Util.encode(ByteUtils.toHexString(cipherData), encode);
	}
	
	/**
	 * @SM4解密
	 * @param secretKey Base64格式密钥字符串
	 * @param data 密文
	 * @return
	 * @throws Exception
	 */
	public static byte[] decryptSm4(String secretKey, String data) throws Exception {
		logger.info("SM4解密业务--返回字节");
		byte[] keyData = ByteUtils.fromHexString(Base64Util.decodeString(secretKey, ENCODING));
		byte[] cipherData = ByteUtils.fromHexString(Base64Util.decodeString(data, ENCODING));
		byte[] srcData = decryptEcbPadding(keyData, cipherData);
		return srcData;
	}
	
	/**
	 * @SM4解密
	 * @param secretKey Base64格式密钥字符串
	 * @param data 密文
	 * @param encode 编码格式
	 * @return
	 * @throws Exception
	 */
	public static byte[] decryptSm4(String secretKey, String data, String encode) throws Exception {
		logger.info("SM4解密业务--指定编码--返回字节");
		byte[] keyData = ByteUtils.fromHexString(Base64Util.decodeString(secretKey, encode));
		byte[] cipherData = ByteUtils.fromHexString(Base64Util.decodeString(data, encode));
		byte[] srcData = decryptEcbPadding(keyData, cipherData);
		return srcData;
	}
	
	/**
	 * @SM4解密
	 * @param secretKey Base64格式密钥字符串
	 * @param data 密文
	 * @return
	 * @throws Exception
	 */
	public static String decryptSm4(String secretKey, String data, boolean bl) throws Exception {
		logger.info("SM4解密业务--返回字符");
		byte[] keyData = ByteUtils.fromHexString(Base64Util.decodeString(secretKey, ENCODING));
		byte[] cipherData = ByteUtils.fromHexString(Base64Util.decodeString(data, ENCODING));
		byte[] srcData = decryptEcbPadding(keyData, cipherData);
		return new String(srcData, ENCODING);
	}
	
	/**
	 * @SM4解密
	 * @param secretKey Base64格式密钥字符串
	 * @param data 密文
	 * @param encode 编码格式
	 * @return
	 * @throws Exception
	 */
	public static String decryptSm4(String secretKey, String data, String encode, boolean bl) throws Exception {
		logger.info("SM4解密业务--返回字符--指定编码");
		byte[] keyData = ByteUtils.fromHexString(Base64Util.decodeString(secretKey, encode));
		byte[] cipherData = ByteUtils.fromHexString(Base64Util.decodeString(data, encode));
		byte[] srcData = decryptEcbPadding(keyData, cipherData);
		return new String(srcData, encode);
	}
	
	/**
	 * @加密
	 * @param key 16进制密钥
	 * @param data 加密原文
	 * @return
	 * @throws Exception
	 */
	private static byte[] encryptEcbPadding(byte[] key, byte[] data) throws Exception {
		Cipher cipher = generateEcbCipher(ALGORITHM_NAME_ECB_PADDING, Cipher.ENCRYPT_MODE, key);
		return cipher.doFinal(data);
	}
	
	/**
	 * @解密
	 * @param key 16进制密钥
	 * @param data 解密原文
	 * @return
	 * @throws Exception
	 */
	private static byte[] decryptEcbPadding(byte[] key, byte[] data) throws Exception {
		Cipher cipher = generateEcbCipher(ALGORITHM_NAME_ECB_PADDING, Cipher.DECRYPT_MODE, key);
		return cipher.doFinal(data);
	}
	
	/**
	 * @生成ECB密钥
	 * @param algorithmName 算法
	 * @param mode 加密、解密
	 * @param key 16进制密钥
	 * @return
	 * @throws Exception
	 */
	private static Cipher generateEcbCipher(String algorithmName, int mode, byte[] key) throws Exception {
		Cipher cipher = Cipher.getInstance(algorithmName, BouncyCastleProvider.PROVIDER_NAME);
		Key sm4Key = new SecretKeySpec(key, ALGORITHM_NAME);
		cipher.init(mode, sm4Key);
		return cipher;
	}

	/**
	 * @自动生成对称密钥(128位)
	 * @SM4无线局域网标准的分组数据算法。对称加密，密钥长度和分组长度均为128位。
	 * @return
	 * @throws Exception
	 */
	private static byte[] generateKey() throws Exception {
		return generateKey(DEFAULT_KEY_SIZE_128);
	}
	
	/**
	 * @自动生成对称密钥
	 * @SM4无线局域网标准的分组数据算法。
	 * @param keySize 密钥长度（128、256）
	 * @return
	 * @throws Exception
	 */
	private static byte[] generateKey(int keySize) throws Exception {
		KeyGenerator kg = KeyGenerator.getInstance(ALGORITHM_NAME, BouncyCastleProvider.PROVIDER_NAME);
		kg.init(keySize, new SecureRandom());
		return kg.generateKey().getEncoded();
	}
}
