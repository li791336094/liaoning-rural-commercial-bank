package com.cn.lnrcc.utils.sm.sm4;

import java.io.UnsupportedEncodingException;

import org.bouncycastle.crypto.digests.SM3Digest;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;

import com.cn.lnrcc.utils.base.Base64Util;

public class Sm4SecretKey {

	public static String passToSecretKeyBase64(String password, String encode) throws Exception {
		return Base64Util.encode(ByteUtils.toHexString(passToSecretKey(password, encode)));
	}
	
	public static String passToSecretKeyHex(String password, String encode) throws Exception {
		return ByteUtils.toHexString(passToSecretKey(password, encode));
	}

	public static byte[] passToSecretKey(String password, String encode) throws Exception {
        if ((password == null) || (password.length() == 0))
            throw new Exception("SM2File password should not be null");
        byte[] passwordBytes;
        try {
        	if (encode == null || "".equals(encode)) {
        		encode = "UTF-8";
        	}
            passwordBytes = password.getBytes(encode);
        } catch (UnsupportedEncodingException e) {
            throw new Exception("SM2File password decoding failure", e);
        }
        byte[] iv;
        byte[] sm4;
        try {
            byte[] hash = KDF(passwordBytes);
            iv = new byte[16];
            System.arraycopy(hash, 0, iv, 0, 16);
            sm4 = new byte[16];
            System.arraycopy(hash, 16, sm4, 0, 16);
        } catch (Exception e) {
            throw new Exception("SM2File KDF failure", e);
        }
        return sm4;
	}
	
    private static byte[] KDF(byte[] z) {
        byte[] ct = {0, 0, 0, 1};
        SM3Digest sm3 = new SM3Digest();
        sm3.update(z, 0, z.length);
        sm3.update(ct, 0, ct.length);
        byte[] hash = new byte[32];
        sm3.doFinal(hash, 0);
        return hash;
    }
}
