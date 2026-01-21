package com.cn.lnrcc.utils.sm.tpay;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by puke on 2020/1/9
 */
public class CertUtil_RSA {
	
    private static Logger logger = LoggerFactory.getLogger(CertUtil_RSA.class);

    /** 证书容器，存储对商户请求报文签名私钥证书. */
    private static KeyStore keyStore = null;

    /** 验证银联返回报文签名的公钥证书存储Map. */
    private static Map<String, X509Certificate> certMap = new HashMap<String, X509Certificate>();

    static {
        init();
    }

    private static void init() {
        addProvider();
        initSignCert();
        initVerifyCertFromDir();
    }


    /**
     * 用配置文件acp_sdk.properties中配置的私钥路径和密码 加载签名证书
     */
    private static void initSignCert() {
        if(!"RSA2".equals(SDKConfig.getConfig().getSignType())){
            logger.error("非rsa签名方式，不加载签名证书。");
            return;
        }
        if (SDKConfig.getConfig().getRsaSignCertPath() == null
                || SDKConfig.getConfig().getRsaSignCertPwd() == null
                || SDKConfig.getConfig().getRsaSignCertType() == null) {
            logger.error("ERROR: " + SDKConfig.RSA_SIGN_CERT_PATH + "或" + SDKConfig.RSA_SIGN_CERT_PWD
                    + "或" + SDKConfig.RSA_SIGN_CERT_TYPE + "为空。 停止加载签名证书。");
            return;
        }
        if (null != keyStore) {
            keyStore = null;
        }
        try {
            keyStore = getKeyInfo(SDKConfig.getConfig().getRsaSignCertPath(),
                    SDKConfig.getConfig().getRsaSignCertPwd(), SDKConfig
                            .getConfig().getRsaSignCertType());
            logger.info("InitSignCert Successful. CertId=["
                    + getSignCertId() + "]");
        } catch (IOException e) {
            logger.error("InitSignCert Error", e);
        }
    }

    /**
     * 获取配置文件acp_sdk.properties中配置的签名私钥证书certId
     *
     * @return 证书的物理编号
     */
    public static String getSignCertId() {
        try {
            Enumeration<String> aliasenum = keyStore.aliases();
            String keyAlias = null;
            if (aliasenum.hasMoreElements()) {
                keyAlias = aliasenum.nextElement();
            }
            X509Certificate cert = (X509Certificate) keyStore
                    .getCertificate(keyAlias);
            return new BigInteger(cert.getSerialNumber().toString(), 10).toString(16);
        } catch (Exception e) {
            logger.error("getSignCertId Error", e);
            return null;
        }
    }

    /**
     * 通过keyStore 获取私钥签名证书PrivateKey对象
     *
     * @return
     */
    public static PrivateKey getSignCertPrivateKey() {
        try {
            Enumeration<String> aliasenum = keyStore.aliases();
            String keyAlias = null;
            if (aliasenum.hasMoreElements()) {
                keyAlias = aliasenum.nextElement();
            }
            PrivateKey privateKey = (PrivateKey) keyStore.getKey(keyAlias,
                    SDKConfig.getConfig().getRsaSignCertPwd().toCharArray());
            return privateKey;
        } catch (KeyStoreException e) {
            logger.error("getSignCertPrivateKey Error", e);
            return null;
        } catch (UnrecoverableKeyException e) {
            logger.error("getSignCertPrivateKey Error", e);
            return null;
        } catch (NoSuchAlgorithmException e) {
            logger.error("getSignCertPrivateKey Error", e);
            return null;
        }
    }

    /**
     * 将签名私钥证书文件读取为证书存储对象
     *
     * @param pfxkeyfile
     *            证书文件名
     * @param keypwd
     *            证书密码
     * @param type
     *            证书类型
     * @return 证书对象
     * @throws IOException
     */
    private static KeyStore getKeyInfo(String pfxkeyfile, String keypwd,
                                       String type) throws IOException {
        logger.info("加载签名证书==>" + pfxkeyfile);
        FileInputStream fis = null;
        try {
            KeyStore ks = KeyStore.getInstance(type, "BC");
            logger.info("Load RSA CertPath=[" + pfxkeyfile + "],Pwd=["+ keypwd + "],type=["+type+"]");
            fis = new FileInputStream(pfxkeyfile);
            char[] nPassword = null;
            nPassword = null == keypwd || "".equals(keypwd.trim()) ? null: keypwd.toCharArray();
            if (null != ks) {
                ks.load(fis, nPassword);
            }
            return ks;
        } catch (Exception e) {
            logger.error("getKeyInfo Error", e);
            return null;
        } finally {
            if(null!=fis)
                fis.close();
        }
    }
    /**
     * 添加签名，验签，加密算法提供者
     */
    private static void addProvider(){
        if (Security.getProvider("BC") == null) {
            logger.info("add BC provider");
            Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
        } else {
            Security.removeProvider("BC"); //解决eclipse调试时tomcat自动重新加载时，BC存在不明原因异常的问题。
            Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
            logger.info("re-add BC provider");
        }
        printSysInfo();
    }

    private static void initVerifyCertFromDir() {
        String dir = SDKConfig.getConfig().getRsaVerifyCertPath();
        CertificateFactory cf = null;
        FileInputStream in = null;
        try {
            cf = CertificateFactory.getInstance("X.509", "BC");
            File fileDir = new File(dir);
            File[] files = fileDir.listFiles(new CerFilter());
            for (int i = 0; i < files.length; i++) {
                File file = files[i];
                in = new FileInputStream(file.getAbsolutePath());
                X509Certificate validateCert = (X509Certificate) cf.generateCertificate(in);
                certMap.put(new BigInteger(validateCert.getSerialNumber().toString(), 10).toString(16),
                        validateCert);
                // 打印证书加载信息,供测试阶段调试
                logger.info("[" + file.getAbsolutePath() + "][CertId="
                        + new BigInteger(validateCert.getSerialNumber().toString(), 10).toString(16) + "]");
            }
            logger.info("LoadVerifyCert Successful");
        } catch (CertificateException e) {
            logger.error("LoadVerifyCert Error", e);
        } catch (FileNotFoundException e) {
            logger.error("LoadVerifyCert Error File Not Found", e);
        } catch (NoSuchProviderException e) {
            logger.error("LoadVerifyCert Error No BC Provider", e);
        } finally {
            if (null != in) {
                try {
                    in.close();
                } catch (IOException e) {
                    logger.error(e.toString());
                }
            }
        }
    }

    /**
     * 通过certId获取验签证书Map中对应证书PublicKey
     *
     * @param certId 证书物理序号
     * @return 通过证书编号获取到的公钥
     */
    public static PublicKey getValidatePublicKey(String certId) {
        X509Certificate cf = null;
        if (certMap.containsKey(certId)) {
            // 存在certId对应的证书对象
            cf = certMap.get(certId);
            return cf.getPublicKey();
        } else {
            // 不存在则重新Load证书文件目录
            initVerifyCertFromDir();
            if (certMap.containsKey(certId)) {
                // 存在certId对应的证书对象
                cf = certMap.get(certId);
                return cf.getPublicKey();
            } else {
                logger.error("缺少certId=[" + certId + "]对应的验签证书.");
                return null;
            }
        }
    }

    /**
     * 打印系统环境信息
     */
    private static void printSysInfo() {
        logger.info("================= SYS INFO begin====================");
        logger.info("os_name:" + System.getProperty("os.name"));
        logger.info("os_arch:" + System.getProperty("os.arch"));
        logger.info("os_version:" + System.getProperty("os.version"));
        logger.info("java_vm_specification_version:"
                + System.getProperty("java.vm.specification.version"));
        logger.info("java_vm_specification_vendor:"
                + System.getProperty("java.vm.specification.vendor"));
        logger.info("java_vm_specification_name:"
                + System.getProperty("java.vm.specification.name"));
        logger.info("java_vm_version:"
                + System.getProperty("java.vm.version"));
        logger.info("java_vm_name:" + System.getProperty("java.vm.name"));
        logger.info("java.version:" + System.getProperty("java.version"));
        logger.info("java.vm.vendor=[" + System.getProperty("java.vm.vendor") + "]");
        logger.info("java.version=[" + System.getProperty("java.version") + "]");
        printProviders();
        logger.info("================= SYS INFO end=====================");
    }

    /**
     * 打jre中印算法提供者列表
     */
    private static void printProviders() {
        logger.info("Providers List:");
        Provider[] providers = Security.getProviders();
        for (int i = 0; i < providers.length; i++) {
            logger.info(i + 1 + "." + providers[i].getName());
        }
    }

}
