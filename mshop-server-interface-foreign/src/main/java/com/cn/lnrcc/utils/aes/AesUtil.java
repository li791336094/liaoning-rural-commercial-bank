package com.cn.lnrcc.utils.aes;

import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import com.cn.lnrcc.utils.base.Base64Util;

public class AesUtil {

	/** 算法-AES */
	public static final String ALGORITHM_NAME = "AES";
	
	/** 
	 * @java使用AES加密解密 AES-128-ECB加密
	 */
	public static final String ALGORITHM_NAME_ECB_PADDING = "AES/ECB/PKCS5Padding";
	
	/**
	 * @加密用的Key 可以用26个字母和数字组成 使用AES-128-CBC加密模式，key需要为16位
	 */
	public static final String ALGORITHM_NAME_CBC_PADDING = "AES/CBC/PKCS5Padding";
	
	public static final String SECURE_RANDOM_SHA1PRNG = "SHA1PRNG";

	/** AES分组密码长度-128、192、256 */
	public static final int DEFAULT_KEY_SIZE_128 = 128;
	/** AES分组密码长度-128、192、256 */
	public static final int DEFAULT_KEY_SIZE_192 = 192;
	/** AES分组密码长度-128、192、256 */
	public static final int DEFAULT_KEY_SIZE_256 = 256;
	
	public static void main(String[] args) throws Exception {
		long start = System.currentTimeMillis();
	    // true-增强(密钥长度增加16位) false-普通
		boolean enhanFlag = false;
		int length = 16;
		String key = getSecretKeyString(length, enhanFlag);
	    String content = "url：findNames.action46546464646f4asdfasdfads阿萨的浪费你拉屎的法律吉萨大了放假啦";
	    System.out.println("加密前：" + content);
        System.out.println("加密密钥和解密密钥：" + key);
        String encrypt = encrypt(content, key, enhanFlag);
        System.out.println("加密后：" + encrypt);
        String decrypt = decrypt(encrypt, key, enhanFlag);
        System.out.println("解密后：" + decrypt);
		long end = System.currentTimeMillis();
        System.out.println("消耗的时间：" + (end - start)
        		+ "--enhanFlag:" + enhanFlag
        		+ "--length:" + length);
    }
	
	/**
	 * @获取AES算法秘钥（字符）
	 * @param length 长度（默认64）(16、32、64)
     * @param enhanFlag true-增强(密钥长度增加16位) false-普通
	 * @return
	 * @throws Exception
	 */
	public static String getSecretKeyString(int length, boolean enhanFlag) throws Exception {
		if (length < 16) {
			length = 64;
		}
		AesUtil aesUtil = new AesUtil();
		StringBuilder sbSecretKey = new StringBuilder();
		if (enhanFlag) {
			sbSecretKey.append(aesUtil.getNonceStr0_Z(16));
		}
		sbSecretKey.append(aesUtil.getKey0_Z("AES", length));
	    // 获得密钥
	    return sbSecretKey.toString();
	}
    
    /**
     * @AES加密为base 64 code
     * @CBC模式，需要一个向量iv，可增加加密算法的强度
     * @param content 待加密的内容
     * @param encryptKey 加密密钥
     * @param enhanFlag true-增强(密钥长度增加16位) false-普通
     * @return 加密后的base 64 code
     */
    public static String encrypt(String content, String encryptKey, boolean enhanFlag) throws Exception {
    	if (enhanFlag) {
            return Base64Util.encode(encryptToBytesCbc(content, encryptKey));
    	} else {
          return Base64Util.encode(encryptToBytesEcb(content, encryptKey));
    	}
    }

    /**
     * @AES解密
     * @param encryptStr 待解密的base 64 code
     * @param decryptKey 解密密钥
     * @param enhanFlag true-增强(密钥长度增加16位) false-普通
     * @return 解密后的string
     */
    public static String decrypt(String encryptStr, String decryptKey, boolean enhanFlag) throws Exception {
    	if (enhanFlag) {
            return decryptByBytesCbc(Base64Util.decodeByte(encryptStr), decryptKey);
    	} else {
          return decryptByBytesEcb(Base64Util.decodeByte(encryptStr), decryptKey);
    	}
    }
    
    /**
     * @AES加密
     * @param content 待加密的内容
     * @param encryptKey 加密密钥
     * @return 加密后的byte[]
     */
    private static byte[] encryptToBytesEcb(String content, String encryptKey) throws Exception {
        //生成一个密钥
        Cipher cipher = Cipher.getInstance(ALGORITHM_NAME_ECB_PADDING);
        SecretKeySpec keyspec = getSecretKey(encryptKey);
        cipher.init(Cipher.ENCRYPT_MODE, keyspec);
        return cipher.doFinal(content.getBytes("utf-8"));
    }
    
    /**
     * @AES加密
     * @CBC模式，需要一个向量iv，可增加加密算法的强度
     * @param content 待加密的内容
     * @param encryptKey 加密密钥
     * @return 加密后的byte[]
     */
    private static byte[] encryptToBytesCbc(String content, String encryptKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM_NAME_CBC_PADDING);
        IvParameterSpec ivspec = getIvParameter(encryptKey.substring(0, 16));
        SecretKeySpec keyspec = getSecretKey(encryptKey.substring(16));
        cipher.init(Cipher.ENCRYPT_MODE, keyspec, ivspec);
        return cipher.doFinal(content.getBytes("utf-8"));
    }
    
    /**
     * @AES解密
     * @param encryptBytes 待解密的byte[]
     * @param decryptKey 解密密钥（最少32位，并且32位的倍数）
     * @return 解密后的String
     */
    private static String decryptByBytesEcb(byte[] encryptBytes, String decryptKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM_NAME_ECB_PADDING);
        SecretKeySpec keyspec = getSecretKey(decryptKey);
        cipher.init(Cipher.DECRYPT_MODE, keyspec);
        byte[] decryptBytes = cipher.doFinal(encryptBytes);
        return new String(decryptBytes);
    }
    
    /**
     * @AES解密
     * @CBC模式，需要一个向量iv，可增加加密算法的强度
     * @param encryptBytes 待解密的byte[]
     * @param decryptKey 解密密钥（最少32位，并且32位的倍数）
     * @return 解密后的String
     */
    private static String decryptByBytesCbc(byte[] encryptBytes, String decryptKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM_NAME_CBC_PADDING);
        IvParameterSpec ivspec = getIvParameter(decryptKey.substring(0, 16));
        SecretKeySpec keyspec = getSecretKey(decryptKey.substring(16));
        cipher.init(Cipher.DECRYPT_MODE, keyspec, ivspec);
        byte[] decryptBytes = cipher.doFinal(encryptBytes);
        return new String(decryptBytes);
    }
	
    /**
     * @生成加密秘钥
     * @return
     */
    private static SecretKeySpec getSecretKey(String key, int keyLength) {
        //返回生成指定算法密钥生成器的 KeyGenerator 对象
        try {
            KeyGenerator kg = KeyGenerator.getInstance(ALGORITHM_NAME);
            // 此类提供加密的强随机数生成器 (RNG)，该实现在windows上每次生成的key都相同，但是在部分linux或solaris系统上则不同。
            // SecureRandom random = new SecureRandom(key.getBytes());
            // 指定算法名称，不同的系统上生成的key是相同的。
            SecureRandom random = SecureRandom.getInstance(SECURE_RANDOM_SHA1PRNG);
            random.setSeed(key.getBytes());
            //AES 要求密钥长度为 128
            if (keyLength < 128) {
            	keyLength = DEFAULT_KEY_SIZE_256;
            }
            kg.init(keyLength, random);
            //生成一个密钥
            SecretKey secretKey = kg.generateKey();
            // 转换为AES专用密钥
            return new SecretKeySpec(secretKey.getEncoded(), ALGORITHM_NAME);
        } catch (Exception e) {
        	e.printStackTrace();
        }
        return null;
    }
	
    /**
     * @生成加密秘钥
     * @return
     */
    private static SecretKeySpec getSecretKey(String key) {
        //返回生成指定算法密钥生成器的 KeyGenerator 对象
        try {
            KeyGenerator kg = KeyGenerator.getInstance(ALGORITHM_NAME);
            // 此类提供加密的强随机数生成器 (RNG)，该实现在windows上每次生成的key都相同，但是在部分linux或solaris系统上则不同。
            // SecureRandom random = new SecureRandom(key.getBytes());
            // 指定算法名称，不同的系统上生成的key是相同的。
            SecureRandom random = SecureRandom.getInstance(SECURE_RANDOM_SHA1PRNG);
            random.setSeed(key.getBytes());
            //AES 要求密钥长度为 256
            kg.init(DEFAULT_KEY_SIZE_256, random);
            //生成一个密钥
            SecretKey secretKey = kg.generateKey();
            // 转换为AES专用密钥
            return new SecretKeySpec(secretKey.getEncoded(), ALGORITHM_NAME);
        } catch (Exception e) {
        	e.printStackTrace();
        }
        return null;
    }
	
    /**
     * @生成加密秘钥--向量iv
     * @CBC模式，需要一个向量iv，可增加加密算法的强度
     * @return
     */
    private static IvParameterSpec getIvParameter(String key, int keyLength) {
        try {
            return new IvParameterSpec(key.getBytes());
        } catch (Exception e) {
        	e.printStackTrace();
        }
        return null;
    }
	
    /**
     * @生成加密秘钥--向量iv
     * @CBC模式，需要一个向量iv，可增加加密算法的强度
     * @return
     */
    private static IvParameterSpec getIvParameter(String key) {
        try {
            return new IvParameterSpec(key.getBytes());
        } catch (Exception e) {
        	e.printStackTrace();
        }
        return null;
    }
	
	/**
	 * @获取指定字符的key, 最短长度：key
	 * @补位字符为0-Z的随机字符串
	 * @return
	 */
	protected String getKey0_Z(String key, int length) {
		StringBuilder sbMchntOrderNo = new StringBuilder();
		sbMchntOrderNo.append(key);
		if (length > sbMchntOrderNo.length()) {
			int length0 = length - sbMchntOrderNo.length();
			sbMchntOrderNo.append(getNonceStr0_Z(length0));
		}
		return sbMchntOrderNo.toString();
	}
	
	protected String getNonceStr0_Z(int length) {
		String val = "";
		String a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 0; i < length; i++) 
        { 
            int rand = (int) (Math.random() * a.length()); 
            val = val + String.valueOf(a.charAt(rand)); 
        } 
		return val;
	}
	
	protected String formatDate(String format) {
		String strReturn = null;
		try {
			SimpleDateFormat sf = new SimpleDateFormat(format);
			strReturn = sf.format(new Date());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return strReturn;
	}
}
