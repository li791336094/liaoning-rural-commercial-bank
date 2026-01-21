package com.cn.lnrcc.utils.sm.sm2;

import java.math.BigInteger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.util.encoders.Hex;

import com.cn.lnrcc.utils.sm.Sm2Util;

public class SecureUtil_SM2 {
    private static Logger logger = LoggerFactory.getLogger(Sm2Util.class);

    /**
     * SM2签名
     *
     * @param data      签名原串
     * @param encoding  编码
     * @param userId    用户标识（此处填写证书序列号）
     * @return
     */
    public static String sign(String data, String encoding, String userId) {
        try {
            SM2 sm2 = new SM2();
            logger.debug("签名原串 => " + data);
            SM2_Result sret = sm2.Sign(userId.getBytes(),
                    data.getBytes(), CertUtil_SM2.getPrivateKey(), null);

            logger.debug("得到签名：");
            logger.debug("r: "
                    + Hex.toHexString(sm2.BigIntegerToByteArray(sret.r)));
            logger.debug("s: "
                    + Hex.toHexString(sm2.BigIntegerToByteArray(sret.s)));

            return Hex.toHexString(sm2.BigIntegerToByteArray(sret.r))
                    + Hex.toHexString(sm2.BigIntegerToByteArray(sret.s));

        } catch (Exception e) {
        	logger.info("Sign Error", e);
            return null;
        }
    }

    /**
     * 验签
     * @param sign      hex签名串
     * @param origData  原始串
     * @param encoding  编码
     * @param certId    证书序列号
     * @return
     */
    public static boolean validate(String sign, String origData, String encoding, String certId) {

        try {

            String pubKeystr = Hex.toHexString(CertUtil_SM2.getVryCert(certId).getPublicKey());

            SM2 sm2 = new SM2();

            String publicKeyXHex = pubKeystr.substring(0, pubKeystr.length() / 2);
            String publicKeyYHex = pubKeystr.substring(pubKeystr.length() / 2);

            logger.debug("公钥X坐标PublicKeyXHex: " + publicKeyXHex);
            logger.debug("公钥Y坐标PublicKeyYHex: " + publicKeyYHex);

            ECPoint PA = sm2.GetPoint(new BigInteger(publicKeyXHex, 16), new BigInteger(publicKeyYHex, 16));

            String signRHex = sign.substring(0, sign.length() / 2);
            String signSHex = sign.substring(sign.length() / 2);
            Boolean result = sm2.Verify(origData.getBytes(encoding),
                    certId.getBytes(encoding), PA, new BigInteger(signRHex, 16),
                    new BigInteger(signSHex, 16));

            return result;
        } catch (Exception e) {
        	logger.info(e.getMessage(), e);
        }
        return false;
    }
}
