package com.cn.lnrcc.utils.sm;

import java.io.FileInputStream;
import java.math.BigInteger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.util.encoders.Hex;

import com.cn.lnrcc.utils.base.Base64Util;
import com.cn.lnrcc.utils.sm.sm2.CertUtil_SM2;
import com.cn.lnrcc.utils.sm.sm2.CertUtil_SM2Andriod;
import com.cn.lnrcc.utils.sm.sm2.SM2;
import com.cn.lnrcc.utils.sm.sm2.SM2_Result;
import com.cn.lnrcc.utils.sm.sm2.Sm2EncryUtil;

public class Sm2Util {

    private static Logger logger = LoggerFactory.getLogger(Sm2Util.class);

	/** 算法-SM2国密 */
	public static final String ALGORITHM_NAME = "SM2";
    
    /**
     * @SM2签名
     *	
     * @param privateKeyFile      私钥文件
     * @param password      私钥密码
     * @param content      签名原串
     * @param certId    用户标识（此处填写证书序列号）
     * @return
     */
    public static String sign(String privateKeyFile, String password, String content, String encoding, String certId, boolean bl) {
    	logger.info("SM2签名业务开始");
        try {
            SM2 sm2 = new SM2();
            logger.debug("签名原串 => " + content);
            SM2_Result sret = sm2.Sign(certId.getBytes(),
                    content.getBytes(), CertUtil_SM2.initSignCert(privateKeyFile, password), null);

            logger.debug("得到签名：");
            logger.debug("r: "
                    + Hex.toHexString(sm2.BigIntegerToByteArray(sret.r)));
            logger.debug("s: "
                    + Hex.toHexString(sm2.BigIntegerToByteArray(sret.s)));

            String sing = Hex.toHexString(sm2.BigIntegerToByteArray(sret.r)) + Hex.toHexString(sm2.BigIntegerToByteArray(sret.s));

			return Base64Util.encode(Hex.decode(sing));

        } catch (Exception e) {
        	logger.error("Sign Error", e);
            return null;
        }
    }
    
    /**
     * @SM2签名
     *	
     * @param privateKeyFile      私钥文件
     * @param password      私钥密码
     * @param content      签名原串
     * @param certId    用户标识（此处填写证书序列号）
     * @return
     */
    public static String sign(Object object, String privateKeyFile, String password, String content, String encoding, String certId, boolean bl) {
    	logger.info("SM2签名业务开始");
        try {
            SM2 sm2 = new SM2();
            logger.debug("签名原串 => " + content);
            SM2_Result sret = sm2.Sign(certId.getBytes(),
                    content.getBytes(), CertUtil_SM2Andriod.initSignCert(object, privateKeyFile, password), null);

            logger.debug("得到签名：");
            logger.debug("r: "
                    + Hex.toHexString(sm2.BigIntegerToByteArray(sret.r)));
            logger.debug("s: "
                    + Hex.toHexString(sm2.BigIntegerToByteArray(sret.s)));

            String sing = Hex.toHexString(sm2.BigIntegerToByteArray(sret.r)) + Hex.toHexString(sm2.BigIntegerToByteArray(sret.s));

			return Base64Util.encode(Hex.decode(sing));

        } catch (Exception e) {
        	logger.error("Sign Error", e);
            return null;
        }
    }
    
    /**
     * @SM2签名
     * @param privateKeyBase64 私钥
     * @param certId    用户标识（此处填写证书序列号）
     * @param content      签名原串
     * @param encoding    编码格式
     * @return
     */
    public static String sign(String privateKeyBase64, String certId, String content, String encoding, boolean bl) {
    	logger.debug("SM2签名业务开始");
        try {
        	
        	BigInteger privateKey = new BigInteger(Base64Util.decodeString(privateKeyBase64), 16);
        	
            SM2 sm2 = new SM2();
            logger.debug("签名原串 => " + content);
            SM2_Result sret = sm2.Sign(certId.getBytes(),
                    content.getBytes(), privateKey, null);

            logger.debug("得到签名：");
            logger.debug("r: "
                    + Hex.toHexString(sm2.BigIntegerToByteArray(sret.r)));
            logger.debug("s: "
                    + Hex.toHexString(sm2.BigIntegerToByteArray(sret.s)));

            String sing = Hex.toHexString(sm2.BigIntegerToByteArray(sret.r)) + Hex.toHexString(sm2.BigIntegerToByteArray(sret.s));

			return Base64Util.encode(Hex.decode(sing));

        } catch (Exception e) {
        	logger.error("Sign Error", e);
            return null;
        }
    }

    /**
     * @SM2验签
     * @param sign      hex签名串
     * @param content  原始串
     * @param encoding  编码
     * @param certId    证书序列号
     * @return
     */
    public static boolean validate(String publicKeyFile, String sign, String content, String encoding, String certId) {
    	logger.info("SM2验签业务开始");
        try {

            String pubKeystr = Hex.toHexString(CertUtil_SM2.initVerifyCert(publicKeyFile, certId).getPublicKey());

            SM2 sm2 = new SM2();

            String publicKeyXHex = pubKeystr.substring(0, pubKeystr.length() / 2);
            String publicKeyYHex = pubKeystr.substring(pubKeystr.length() / 2);

            logger.debug("公钥X坐标PublicKeyXHex: " + publicKeyXHex);
            logger.debug("公钥Y坐标PublicKeyYHex: " + publicKeyYHex);

            ECPoint PA = sm2.GetPoint(new BigInteger(publicKeyXHex, 16), new BigInteger(publicKeyYHex, 16));

            String signRHex = sign.substring(0, sign.length() / 2);
            String signSHex = sign.substring(sign.length() / 2);
            Boolean result = sm2.Verify(content.getBytes(encoding),
                    certId.getBytes(encoding), PA, new BigInteger(signRHex, 16),
                    new BigInteger(signSHex, 16));

            return result;
        } catch (Exception e) {
        	logger.error(e.getMessage(), e);
        }
        return false;
    }

    /**
     * 验签
     * @param sign      hex签名串
     * @param content  原始串
     * @param encoding  编码
     * @param certId    证书序列号
     * @return
     */
    public static boolean validate(String publicKeyFile, String sign, String content, String encoding, String certId, String certIdHex) {
    	logger.info("SM2验签业务开始");
        try {

            String pubKeystr = Hex.toHexString(CertUtil_SM2.initVerifyCert(publicKeyFile, certIdHex).getPublicKey());

            SM2 sm2 = new SM2();

            String publicKeyXHex = pubKeystr.substring(0, pubKeystr.length() / 2);
            String publicKeyYHex = pubKeystr.substring(pubKeystr.length() / 2);

            logger.debug("公钥X坐标PublicKeyXHex: " + publicKeyXHex);
            logger.debug("公钥Y坐标PublicKeyYHex: " + publicKeyYHex);

            ECPoint PA = sm2.GetPoint(new BigInteger(publicKeyXHex, 16), new BigInteger(publicKeyYHex, 16));

            String signRHex = sign.substring(0, sign.length() / 2);
            String signSHex = sign.substring(sign.length() / 2);
            Boolean result = sm2.Verify(content.getBytes(encoding),
                    certId.getBytes(encoding), PA, new BigInteger(signRHex, 16),
                    new BigInteger(signSHex, 16));

            return result;
        } catch (Exception e) {
        	logger.error(e.getMessage(), e);
        }
        return false;
    }

    /**
     * 验签
     * @param sign      hex签名串
     * @param content  原始串
     * @param encoding  编码
     * @param certId    证书序列号
     * @return
     */
    public static boolean validate(Object object, String publicKeyFile, String sign, String content, String encoding, String certId, String certIdHex) {
    	logger.info("SM2验签业务开始");
        try {

            String pubKeystr = Hex.toHexString(CertUtil_SM2Andriod.initVerifyCert(object, publicKeyFile, certIdHex).getPublicKey());

            SM2 sm2 = new SM2();

            String publicKeyXHex = pubKeystr.substring(0, pubKeystr.length() / 2);
            String publicKeyYHex = pubKeystr.substring(pubKeystr.length() / 2);

            logger.debug("公钥X坐标PublicKeyXHex: " + publicKeyXHex);
            logger.debug("公钥Y坐标PublicKeyYHex: " + publicKeyYHex);

            ECPoint PA = sm2.GetPoint(new BigInteger(publicKeyXHex, 16), new BigInteger(publicKeyYHex, 16));

            String signRHex = sign.substring(0, sign.length() / 2);
            String signSHex = sign.substring(sign.length() / 2);
            Boolean result = sm2.Verify(content.getBytes(encoding),
                    certId.getBytes(encoding), PA, new BigInteger(signRHex, 16),
                    new BigInteger(signSHex, 16));

            return result;
        } catch (Exception e) {
        	logger.error(e.getMessage(), e);
        }
        return false;
    }

    /**
     * @验签
     * @param publicKeyBase64 公钥
     * @param sign      hex签名串
     * @param content  原始串
     * @param encoding  编码
     * @param certId    证书序列号
     * @return
     */
    public static boolean validate(String publicKeyBase64, String sign, String content, String encoding, String certId, boolean bl) {
    	logger.debug("SM2验签业务开始");
        try {

            String publicKeyHex = Base64Util.decodeString(publicKeyBase64);

            SM2 sm2 = new SM2();

            String publicKeyXHex = publicKeyHex.substring(0, publicKeyHex.length() / 2);
            String publicKeyYHex = publicKeyHex.substring(publicKeyHex.length() / 2);

            logger.debug("公钥X坐标PublicKeyXHex: " + publicKeyXHex);
            logger.debug("公钥Y坐标PublicKeyYHex: " + publicKeyYHex);

            ECPoint PA = sm2.GetPoint(new BigInteger(publicKeyXHex, 16), new BigInteger(publicKeyYHex, 16));

            String signRHex = sign.substring(0, sign.length() / 2);
            String signSHex = sign.substring(sign.length() / 2);
            Boolean result = sm2.Verify(content.getBytes(encoding),
                    certId.getBytes(encoding), PA, new BigInteger(signRHex, 16),
                    new BigInteger(signSHex, 16));

            return result;
        } catch (Exception e) {
        	logger.error(e.getMessage(), e);
        }
        return false;
    }

    /**
     * @SM2加密
     * @param publicKeyBase64 公钥Base64编码
     * @param content  原始串
     * @return
     */
    public static String encrypt(String publicKeyBase64, String content) throws Exception {
    	logger.info("SM2加密业务开始--公钥Base64编码");
        String pubKeystr = Base64Util.decodeString(publicKeyBase64);
        
        SM2 sm2 = new SM2();

        String publicKeyXHex = pubKeystr.substring(0, pubKeystr.length() / 2);
        String publicKeyYHex = pubKeystr.substring(pubKeystr.length() / 2);

        logger.debug("公钥X坐标PublicKeyXHex: " + publicKeyXHex);
        logger.debug("公钥Y坐标PublicKeyYHex: " + publicKeyYHex);

        ECPoint publicKey = sm2.GetPoint(new BigInteger(publicKeyXHex, 16), new BigInteger(publicKeyYHex, 16));
        
        Sm2EncryUtil sm2EncryUtil = new Sm2EncryUtil();
        byte[] secretByte = sm2EncryUtil.encrypt(content, publicKey);
		return Base64Util.encode(secretByte);
    }

    /**
     * @SM2加密
     * @param publicKeyFile 公钥文件
     * @param content  原始串
     * @return
     */
    public static String encrypt(String publicKeyFile, String content, String certId) throws Exception {
    	logger.info("SM2加密业务开始--公钥文件");
        String pubKeystr = Hex.toHexString(CertUtil_SM2.initVerifyCert(publicKeyFile, new BigInteger(certId).toString(16)).getPublicKey());

        SM2 sm2 = new SM2();

        String publicKeyXHex = pubKeystr.substring(0, pubKeystr.length() / 2);
        String publicKeyYHex = pubKeystr.substring(pubKeystr.length() / 2);

        logger.debug("公钥X坐标PublicKeyXHex: " + publicKeyXHex);
        logger.debug("公钥Y坐标PublicKeyYHex: " + publicKeyYHex);

        ECPoint publicKey = sm2.GetPoint(new BigInteger(publicKeyXHex, 16), new BigInteger(publicKeyYHex, 16));
        
        Sm2EncryUtil sm2EncryUtil = new Sm2EncryUtil();
        byte[] secretByte = sm2EncryUtil.encrypt(content, publicKey);
		return Base64Util.encode(secretByte);
    }

    /**
     * @SM2加密
     * @param publicKeyFile 公钥文件
     * @param content  原始串
     * @return
     */
    public static String encrypt(Object object, String publicKeyFile, String content, String certId) throws Exception {
    	logger.info("SM2加密业务开始--公钥文件");
        String pubKeystr = Hex.toHexString(CertUtil_SM2Andriod.initVerifyCert(object, publicKeyFile, new BigInteger(certId).toString(16)).getPublicKey());

        SM2 sm2 = new SM2();

        String publicKeyXHex = pubKeystr.substring(0, pubKeystr.length() / 2);
        String publicKeyYHex = pubKeystr.substring(pubKeystr.length() / 2);

        logger.debug("公钥X坐标PublicKeyXHex: " + publicKeyXHex);
        logger.debug("公钥Y坐标PublicKeyYHex: " + publicKeyYHex);

        ECPoint publicKey = sm2.GetPoint(new BigInteger(publicKeyXHex, 16), new BigInteger(publicKeyYHex, 16));
        
        Sm2EncryUtil sm2EncryUtil = new Sm2EncryUtil();
        byte[] secretByte = sm2EncryUtil.encrypt(content, publicKey);
		return Base64Util.encode(secretByte);
    }
    
    /**
     * @SM2解密
     * @param privateKeyBase64 私钥Base64编码
     * @param secretNote 加密密文
     * @return
     */
    public static String decrypt(String privateKeyBase64, String secretNote) throws Exception {
    	logger.info("SM2解密业务开始--私钥Base64编码");
		byte[] secretByte = Base64Util.decodeByte(secretNote);
        
        BigInteger privateKey = new BigInteger(Base64Util.decodeString(privateKeyBase64), 16);

        Sm2EncryUtil sm2EncryUtil = new Sm2EncryUtil();
        return new String(sm2EncryUtil.decrypt(secretByte, privateKey));
    }
    
    /**
     * @SM2解密
     * @param privateKeyFile 私钥文件
     * @param password 私钥密码
     * @param secretNote 加密密文
     * @param encoding 编码格式
     * @return
     */
    public static String decrypt(String privateKeyFile, String password, String secretNote) throws Exception {
    	logger.info("SM2解密业务开始--私钥文件");
		byte[] secretByte = Base64Util.decodeByte(secretNote);
        
        BigInteger privateKey = CertUtil_SM2.initSignCert(privateKeyFile, password);

        Sm2EncryUtil sm2EncryUtil = new Sm2EncryUtil();
        return new String(sm2EncryUtil.decrypt(secretByte, privateKey));
    }
    
    /**
     * @SM2解密
     * @param privateKeyFile 私钥文件
     * @param password 私钥密码
     * @param secretNote 加密密文
     * @param encoding 编码格式
     * @return
     */
    public static String decrypt(Object object, String privateKeyFile, String password, String secretNote) throws Exception {
    	logger.info("SM2解密业务开始--私钥文件");
		byte[] secretByte = Base64Util.decodeByte(secretNote);
        
        BigInteger privateKey = CertUtil_SM2Andriod.initSignCert(object, privateKeyFile, password);

        Sm2EncryUtil sm2EncryUtil = new Sm2EncryUtil();
        return new String(sm2EncryUtil.decrypt(secretByte, privateKey));
    }

	/**
	 * @读取SM2文件
	 *
	 * @param filePath
	 * @return
	 * @throws Exception
	 */
	public static byte[] getSM2File(String filePath) throws Exception {

		FileInputStream crls = null;
		try{
			crls = new FileInputStream(filePath);
			byte[] out = new byte[crls.available()];
			byte[] buffer = new byte[65536];

			int offset = 0;
			int rLength;

			while ((rLength = crls.read(buffer, 0, buffer.length)) != -1) {
				System.arraycopy(buffer, 0, out, offset, rLength);
				offset += rLength;
			}

			byte[] arrayOfByte1 = out;
			return arrayOfByte1;
		} finally {
			if(crls != null){
				crls.close();
			}
		}
	}
}
