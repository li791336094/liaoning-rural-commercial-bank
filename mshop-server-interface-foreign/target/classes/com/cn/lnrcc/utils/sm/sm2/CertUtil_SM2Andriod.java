package com.cn.lnrcc.utils.sm.sm2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cn.lnrcc.utils.sm.tpay.CerFilter;
import com.cn.lnrcc.utils.sm.tpay.SDKConfig;

import android.content.Context;
import android.content.res.AssetManager;

/**
 * 国密证书工具类
 */
public class CertUtil_SM2Andriod {
	
    private static Logger logger = LoggerFactory.getLogger(CertUtil_SM2Andriod.class);

    /** 签名私钥. */
    private static BigInteger priKey = null;

    private static String signCertId = null;

    /** 验签公钥证书 */
//    private static List<X509Cert_SM2> vryCerts = new ArrayList<X509Cert_SM2>();

    private static List<String> certFiles = new ArrayList<String>();

    private static Map<String, X509Cert_SMAndriod> certMap = new HashMap<String, X509Cert_SMAndriod>();

//    static {
//        init();
//    }

    /**
     * 初始化所有证书.
     */
    private static void init() {
        try {
            initSignCert();//初始化签名私钥证书
            initVerifyCert();//初始化验签公钥
        } catch (Exception e) {
        	logger.info("国密证书初始化失败", e);
        }
    }

    /**
     * 用配置文件acp_sdk.properties中配置的私钥路径和密码 加载签名证书
     */
    private static void initSignCert() throws Exception{
        if (SDKConfig.getConfig().getGmSignCertPath() == null
                || SDKConfig.getConfig().getGmSignCertPwd() == null) {
        	logger.info("signCertPath or signCertPwd is blank!");
            return;
        }

        if(priKey != null) {
            priKey = null;
        }

        byte[] arrayOfByte = getSM2File(SDKConfig.getConfig().getGmSignCertPath());

        PKCS12_SM2 P12 = new PKCS12_SM2(arrayOfByte);

        // 签名私钥
        priKey = P12.getPrivateKey(SDKConfig.getConfig().getGmSignCertPwd());

        logger.debug("私钥："+priKey.toString(16));
        logger.debug("私钥10进制："+ priKey);

        X509Cert_SM2 cert = P12.getPublicCert();

        // 签名certId
        signCertId = cert.getCertId();
    }

    /**
     * 用配置文件acp_sdk.properties中配置的私钥路径和密码 加载签名证书
     */
    public static BigInteger initSignCert(String gmSignCertPath, String gmSignCertPwd) throws Exception{
        if (gmSignCertPath == null
                || gmSignCertPwd == null) {
        	logger.info("signCertPath or signCertPwd is blank!");
            return null;
        }

        if(priKey != null) {
            priKey = null;
        }

        logger.debug("私钥1："+gmSignCertPath);
        byte[] arrayOfByte = getSM2File(gmSignCertPath);
        logger.debug("私钥2："+gmSignCertPath);

        PKCS12_SM2 P12 = new PKCS12_SM2(arrayOfByte);
        logger.debug("私钥3："+gmSignCertPath);

        // 签名私钥
        priKey = P12.getPrivateKey(gmSignCertPwd);

        logger.debug("私钥："+priKey.toString(16));
        logger.debug("私钥10进制："+ priKey);

//        X509Cert_SM2 cert = P12.getPublicCert();
//
//        // 签名certId
//        signCertId = cert.getCertId();
        return priKey;
    }

    /**
     * 用配置文件acp_sdk.properties中配置的私钥路径和密码 加载签名证书
     */
    public static BigInteger initSignCert(Object object, String gmSignCertPath, String gmSignCertPwd) throws Exception{
        if (gmSignCertPath == null
                || gmSignCertPwd == null) {
        	logger.info("signCertPath or signCertPwd is blank!");
            return null;
        }

        if(priKey != null) {
            priKey = null;
        }

        logger.debug("私钥1："+gmSignCertPath);
        byte[] arrayOfByte = getSM2File(object, gmSignCertPath);
        logger.debug("私钥2："+gmSignCertPath);

        PKCS12_SM2 P12 = new PKCS12_SM2(arrayOfByte);
        logger.debug("私钥3："+gmSignCertPath);

        // 签名私钥
        priKey = P12.getPrivateKey(gmSignCertPwd);

        logger.debug("私钥："+priKey.toString(16));
        logger.debug("私钥10进制："+ priKey);

//        X509Cert_SM2 cert = P12.getPublicCert();
//
//        // 签名certId
//        signCertId = cert.getCertId();
        return priKey;
    }

    public static BigInteger getPrivateKey(){
        return priKey;
    }


    public static String getSignCertId(){
        return signCertId;
    }


    public static byte[] getPublicKey(String certId){
        return getVryCert(certId).getPublicKey();
    }


    public static X509Cert_SMAndriod getVryCert(String certId){
        return certMap.get(certId);
    }

    /**
     * 用配置文件acp_sdk.properties配置路径 加载银联公钥验签证书
     */
    private static void initVerifyCert() throws Exception{
    	logger.info("加载验签公钥证书==>"+SDKConfig.getConfig().getGmVerifyCertPath());
        if (SDKConfig.getConfig().getGmVerifyCertPath() != null && !"".equals(SDKConfig.getConfig().getGmVerifyCertPath().trim())) {
            readCertFile(SDKConfig.getConfig().getGmVerifyCertPath());

            for(int i = 0; i < certFiles.size(); i++) {
            	X509Cert_SMAndriod certSm2 = new X509Cert_SMAndriod(certFiles.get(i));
//                vryCerts.add(certSm2);
                certMap.put(certSm2.getCertId(), certSm2);
            }
            logger.info("Load VerifyCert Successful");
            logger.debug("certMap=>" + certMap);
        } else {
        	logger.info("WARN: tsdk.gm.verifyCertPath is empty");
        }
    }
    public static X509Cert_SMAndriod initVerifyCert(String gmVerifyCertPath, String certId) throws Exception{
    	logger.info("加载验签公钥证书==>"+gmVerifyCertPath);
        if (gmVerifyCertPath != null && !"".equals(gmVerifyCertPath.trim())) {
            readCertFile(gmVerifyCertPath);

            for(int i = 0; i < certFiles.size(); i++) {
            	X509Cert_SMAndriod certSm2 = new X509Cert_SMAndriod(certFiles.get(i));
//                vryCerts.add(certSm2);
                certMap.put(certSm2.getCertId(), certSm2);
            }
            logger.info("Load VerifyCert Successful");
            logger.debug("certMap=>" + certMap);
        } else {
        	logger.info("WARN: tsdk.gm.verifyCertPath is empty");
        }
        return certMap.get(certId);
    }
    public static X509Cert_SMAndriod initVerifyCert(Object object, String gmVerifyCertPath, String certId) throws Exception{
    	logger.info("加载验签公钥证书==>"+gmVerifyCertPath);
        if (gmVerifyCertPath != null && !"".equals(gmVerifyCertPath.trim())) {
//            readCertFile(gmVerifyCertPath);
//
//            for(int i = 0; i < certFiles.size(); i++) {
//                X509Cert_SM2 certSm2 = new X509Cert_SM2(object, certFiles.get(i));
////                vryCerts.add(certSm2);
//                certMap.put(certSm2.getCertId(), certSm2);
//            }

        	X509Cert_SMAndriod certSm2 = new X509Cert_SMAndriod(object, gmVerifyCertPath);
            certMap.put(certSm2.getCertId(), certSm2);
            logger.info("Load VerifyCert Successful");
            logger.debug("certMap=>" + certMap);
        } else {
        	logger.info("WARN: tsdk.gm.verifyCertPath is empty");
        }
        return certMap.get(certId);
    }

    public static void readCertFile(String filePath) {
        File file = new File(filePath);
        if(file.isDirectory()){
            for(File f : file.listFiles(new CerFilter())){
                readCertFile(f.getAbsolutePath());
            }
        }else if(file.exists()){
            certFiles.add(file.getAbsolutePath());
        }
    }

	/**
	 * 读取SM2文件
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

	/**
	 * 读取SM2文件
	 *
	 * @param filePath
	 * @return
	 * @throws Exception
	 */
	public static byte[] getSM2File(Object object, String filePath) throws Exception {

		InputStream crls = null;
		try{
	   		Context context = (Context) object;
	        AssetManager assetManager = context.getAssets();
	        crls = assetManager.open(filePath);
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

	/**
	 * 设置SM2文件
	 *
	 * @param filePath
	 * @return
	 * @throws Exception
	 */
	public static void setSM2File(String filePath, byte[] secretKeyByte) throws Exception {

		FileOutputStream fos = null;
		try {
			fos = new FileOutputStream(filePath);
			
			fos.write(secretKeyByte, 0, secretKeyByte.length);

		} finally {
			if(fos != null){
				fos.close();
			}
		}
	}

}
