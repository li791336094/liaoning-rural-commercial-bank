package com.cn.lnrcc.utils.digestAlgorithm;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.bouncycastle.crypto.digests.SM3Digest;
import org.bouncycastle.util.encoders.Hex;

import com.cn.lnrcc.utils.base.Base64Util;

/**
 * 国密Sm3摘要算法（sm3）
 * @author baohongli
 *
 */
public class Sm3DigestUtil {

	public static String ALGORITHMS_sm3 = "sm3";
	public static String ALGORITHMS_sm3_NAME = "国密Sm3摘要算法";
	
	/**
	 * 使用Sm3算法秘钥
	 * @param secretKey 算法秘钥
	 * @param content 摘要内容
	 * @return
	 * @throws Exception
	 */
	public static String encodeSm3(String secretKey, String content) throws Exception {
        byte[] md = new byte[32];
		// 算法秘钥 + 摘要内容
        byte[] msg1 = (secretKey + "_-_" + content).getBytes();
        SM3Digest sm3 = new SM3Digest();
        // 执行摘要
        sm3.update(msg1, 0, msg1.length);
        sm3.doFinal(md, 0);
        String secretContent = Base64Util.encode(Hex.encode(md));
        return secretContent.toUpperCase();
	}

	/**
	 * 使用Sm3算法秘钥
	 * @param secretKey 算法秘钥
	 * @param content 摘要内容
	 * @param encode 格式
	 * @return
	 * @throws Exception
	 */
	public static String encodeSm3(String secretKey, String content, String encode) throws Exception {
        byte[] md = new byte[32];
		// 算法秘钥 + 摘要内容
        byte[] msg1 = (secretKey + "_-_" + content).getBytes(encode);
        SM3Digest sm3 = new SM3Digest();
        // 执行摘要
        sm3.update(msg1, 0, msg1.length);
        sm3.doFinal(md, 0);
        String secretContent = Base64Util.encode(Hex.encode(md));
        return secretContent.toUpperCase();
	}
	
	/**
	 * 获取摘要算法秘钥（字符）
	 * @param length 长度（默认128）(32、64、128)
	 * @return
	 * @throws Exception
	 */
	public static String getSecretKeyString(int length) throws Exception {
		if (length <= 10) {
			length = 128;
		}
	    // 获得密钥
	    return new Sm3DigestUtil().getKey0_Z("SM3", length);
	}
	
	/**
	 * @获取指定字符的key, 最短长度：key+yyyyMMddHHmmssSSS的长度
	 * @补位字符为0-Z的随机字符串
	 * @return
	 */
	protected String getKey0_Z(String key, int length) {
		StringBuilder sbMchntOrderNo = new StringBuilder();
		sbMchntOrderNo.append(key);
		sbMchntOrderNo.append(this.formatDate("yyyyMMddHHmmssSSS"));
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

//	public static void main(String[] args) throws Exception {
//		Sm3DigestUtil aa = new Sm3DigestUtil();
//		String check = "authCode=JP4XjVkq0y3DJiu1P/ABHjcLmLBV3QRLqkU8eorsOqs7DNiG1HA0+Rxhnefy/MnsWXbOj4xLYi2FDD5RGy4eMB9UFL+izvdTxAUBZ8y9kO8Bxqb/DtdLtIfpSplezyhSg+Mxydh3qx+CyiySjo9S9VefJGN6+NR6Lq4fkENlfrF8X6T9nXuhLwoSKmt1i6c3jgdPlF4iIXKzh5//lyB1sxDKX9nHI1Fn5KZ08PYdQA+hCJYZ62XAzCgKaDtnbXv186tNpj/Kox6WN5g9LY9KePecAI16+Hzf+PbZEWbzqX6vbmT/QCCawqYWt0uCPC83YSQJ5wbI/p/IoAInSjF7Iw==&body=零售商品 商品总计：33&clientIp=114.115.156.86&digestSecretKey=lg2PT7ZvanpEyKk6WDmBfV7f65lQRB3So8D7Xla0nmA= &digestType=HmacSHA256&encode=UTF-8&mchntNo=454NXJH5998001H&nonceStr=20200604180637633136030096247500&notifyUrl=https://tp5.tincent.me/petrifaction/pay/Paycallback/orderPay&operatorId=100101&payChannel=06&payType=07&signType=SHA256withRSA&subTradeNo=20200604180637633136030096247500&transAmt=M5CQyqyLiFwjxFCNYEde18mfcgxNWep5X9nocSPw9kMerJVuOi9ZpoIP8maKD42HF0WNapsXicgHPh+wHJ9h0wmDcLgOrE01sepvLxDIrznsLQcev3lHk6I7IJWa0cQAoqWUqP4AmmqYHbHWSYWMKtBwcobEmdJpwwMSXdh49RWHnG5imddTTtoKqkNLPJeDEuOgzFjQ6T/p9ItQHmcsOcQEqT/7AhBGoXvZpnHTCiZPPRDDIyTJ/ARJzfMxpDpSVK7uJqCfjjxmKfllNk0HLj03HB4IjWCER+XL0COCM/zkb6+rrbdtRndPfTaZrn0HPjXavaBqEwZT2Hn8ni/pUg==&txnChannel=6001&versionName=ver.fspbCnpc.1.1.1&wechatAppId=iwOIqE8/LwGioqizL5gebVtcnRDlIHWVsDj2YVRhGqVPPm+Oa98EOjjgMEUGPn7rT2txm4iJ3pKaRM4lItZqqCvmUZPkXcbQB9DE00GDq8Wc/UP0CHWcZerRd198NFh+Tex37hurmLDXu/9oUq+nZFANUC96YTMeawyg7CMEww/AHv1aoje4QW/glxCkm7huikIslIKuIiP/uyzxCou2kIMnPs1Kc5rxrqcLPXsFDqxUuFtfFomyHDjm//ULsPa3pjKaMrFb2/UZqo/8Tm+MxLfOmx1FmI0rhvnI/MSO8YBKAEn/lj5CtQ2l5o8x4Eh8yVtQYhgSX5w2I6xxshEKvA==";
//		String secretKey = aa.getSecretKeyString(32);
//		System.out.println("摘要内容:" + check);
//		System.out.println("----密钥:" + secretKey);
//		System.out.println("----算法:" + "Sm3");
//		String checkS = aa.encodeSm3(secretKey, check, "UTF-8");
//		System.out.println("摘要结果:" + checkS);
//	}
}
