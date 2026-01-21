package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.service;

import java.util.Map;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.bean.SymKeyJsonRes;

public interface KMSServiceInterface {

	/*密钥类型*/
	public static final int  tDES_TR = 0x01;
	public static final int  tDES_DL = 0x02;
	public static final int  AES128 = 0x03;
	public static final int  AES256 = 0x04;

	/*加解密*/
	public static final int  CipherMode_Encrypt = 0x01;
	public static final int  CipherMode_Decrypt = 0x02;

	/*加解密算法模式*/
	//3DES 
	//3倍长
	public static final int  tDES_TR_ECB_NoPadding = 0xA1;
	public static final int  tDES_TR_CBC_NoPadding = 0xA2;
	public static final int  tDES_TR_ECB_Pkcs5Padding = 0xA3;
	public static final int  tDES_TR_CBC_Pkcs5Padding = 0xA4;
	//双倍长
	public static final int  tDES_DL_ECB_NoPadding = 0xA5;
	public static final int  tDES_DL_CBC_NoPadding = 0xA6;
	public static final int  tDES_DL_ECB_Pkcs5Padding = 0xA7;
	public static final int  tDES_DL_CBC_Pkcs5Padding = 0xA8;


	//AES
	public static final int  AES_ECB_NoPadding = 0xB1;
	public static final int  AES_CBC_NoPadding = 0xB2;
	public static final int  AES_ECB_Pkcs5Padding = 0xB3;
	public static final int  AES_CBC_Pkcs5Padding = 0xB4;

	//非对称
	public static final int  RSA = 0xC1;
	public static final int  SM2 = 0xC2;

	public Map kmsGenKey(int keyType) throws KMSException;

	public byte[] kmsEncOrDec(String keyIndex, int cipherMode, int algMode, byte[] IV, byte[] data) throws KMSException;

	public SymKeyJsonRes kmsApplyKey(int keyNumber, int keyType, int encryptMode, String encKeyID, String pubKeyBase64,
			int pubKeyType, int asymEncryptAlg, int symEncryptAlg, String iv);

	public String kmsEncOrDecEhpKey(String keyIndex, int cipherMode, int algMode, byte[] IV, byte[] data) throws KMSException;

	public byte[] kmsApplyKeyEhpKey(String keyIndexA, String keyIndexB, int cipherMode, int algMode, byte[] IV) throws KMSException;

	public boolean kmsRemokeEhpKey(String keyIndex);
}
