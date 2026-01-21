package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.service;

import java.util.HashMap;
import java.util.Map;

import org.bouncycastle.util.encoders.Hex;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionTKMSForNFC;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionTKMSForNFC.Recv;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.bean.SymKey;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.bean.SymKeyJsonRes;
import com.union.utils.Checker;

public class KMSService implements KMSServiceInterface {

	private final static String TERM_ID = "";
	private final static String ORGANIZATIONT = "00";
	private final static String TEMPLATE_TYPE = "car";
	private UnionTKMSForNFC tkms = new UnionTKMSForNFC();

	public Map<String, Object> kmsGenKey(int keyType) throws KMSException {

		Recv recv = tkms.servT007(TERM_ID, ORGANIZATIONT, TEMPLATE_TYPE);
		Checker.checkArgument(recv.getResponseCode() == 0, recv.getResponseRemark());
		String termType = recv.getTermType();
		String termID = recv.getTermID();

		recv = tkms.servTA01(keyType, termID, termType);
		Checker.checkArgument(recv.getResponseCode() == 0, recv.getResponseRemark());
		String keyIndex = recv.getKeyIndex();
		@SuppressWarnings("unused")
		String keyValue = recv.getKeyValue();
		@SuppressWarnings("unused")
		String checkValue = recv.getCheckValue();
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("keyIndex", keyIndex);
		map.put("keyType", keyType);
		return map;
	}

	public byte[] kmsEncOrDec(String keyIndex, int cipherMode, int algMode, byte[] IV, byte[] data)
			throws KMSException {
		String algmode = Integer.toString(algMode, 16).toUpperCase();
		if ((algMode == AES_ECB_NoPadding || algMode == AES_ECB_NoPadding) && data.length % 16 != 0) {
			throw new KMSException("The size of data must be a multiple of 16 when algMode in [AES_ECB_NoPadding, AES_ECB_NoPadding].");
		}
		String ivHex = Hex.toHexString(IV).toUpperCase();
		Recv recv = tkms.servTA02(keyIndex, cipherMode, algmode, ivHex, data);
		return recv.getEncryptData();
	}

	public SymKeyJsonRes kmsApplyKey(int keyNumber, int keyType, int algMode, String encKeyID, String pubKeyBase64,
			int pubKeyType, int asymEncryptAlg, int symEncryptAlg, String iv) {
		String algmode = Integer.toString(algMode, 16).toUpperCase();
		Recv recv = tkms.servTA03(keyNumber, keyType, algmode, encKeyID, iv);
		SymKeyJsonRes symJsonRes = new SymKeyJsonRes();

		if (recv.getResponseCode() != 0) {
			symJsonRes.setStatus("failure");
			symJsonRes.setErrorCode(recv.getResponseCode());
			symJsonRes.setMsg(recv.getResponseRemark());
			return symJsonRes;
		}
		symJsonRes.setStatus("success");

		String keyIDs = recv.getKeyID();
		String keyValues = recv.getKeyValue();
		String checkValues = recv.getCheckValue();

		String[] keyIDArray = keyIDs.split("\\|");
		String[] keyValueArray = keyValues.split("\\|");
		String[] checkValueArray = checkValues.split("\\|");

		for (int i = 0; i < keyIDArray.length; i++) {
			SymKey key = new SymKey();
			key.setId(keyIDArray[i]);
			if (keyValueArray.length > i) {
				key.setCipherKey(keyValueArray[i]);
			}
			if (checkValueArray.length > i) {
				key.setKeyCv(checkValueArray[i]);
			}
			symJsonRes.getSymKeySet().add(key);
		}
		symJsonRes.setIv(iv);
		return symJsonRes;
	}

	public String kmsEncOrDecEhpKey(String keyIndex, int cipherMode, int algMode, byte[] IV, byte[] data)
			throws KMSException {
		String algmode = Integer.toString(algMode, 16).toUpperCase();
		Recv recv = tkms.servTA04(keyIndex, cipherMode, algmode, Hex.toHexString(IV).toUpperCase(),
				Hex.toHexString(data).toUpperCase());
		if (recv.getResponseCode() != 0) {
			throw new KMSException(recv.getResponseCode(), recv.getResponseRemark());
		}
		return recv.getEncryptID();
	}

	public byte[] kmsApplyKeyEhpKey(String keyIndexA, String keyIndexB, int cipherMode, int algMode, byte[] IV) throws KMSException {
		String algmode = Integer.toString(algMode, 16).toUpperCase();
		Recv recv = tkms.servTA05(keyIndexA+"", keyIndexB+"", cipherMode, algmode, IV);
		if (recv.getResponseCode() != 0) {
			throw new KMSException(recv.getResponseCode(), recv.getResponseRemark());
		}
		return recv.getEncryptData();
	}

	public boolean kmsRemokeEhpKey(String keyIndex) {
		Recv recv = tkms.servTA06(keyIndex);
		if (recv.getResponseCode() != 0) {
			return false;
		}
		return true;
	}

}
