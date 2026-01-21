package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cryto;

import java.util.ArrayList;
import java.util.List;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.entity.TUnionTransInfo;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.entity.body;

public class UnionAPIService {
	private static List<String> ipList = new ArrayList<String>();
	private static List<Integer> portList = new ArrayList<Integer>();
	public UnionAPIService(String jmIp, int jmPort) {
		ipList.add(0, jmIp);
		portList.add(0, jmPort);
		UnionEsscAPI shortApi = new UnionEsscAPI(ipList, portList, 5, "CARDSYSTEM", "KGXT",
		300, "1");
	}

	/**
	 * ����:����E140����PIN
	 * 
	 * @param plainPin
	 *            ����PIN
	 * @param accNo
	 *            �˺�
	 * @param mode
	 *            ģʽ   �̶�ֵmode=1
	 * @param format
	 *            ��ʽ
	 * @param keyName
	 *            ZPK��Կ����   �̶�ֵ  HCE001.zpk
	 * @return
	 */
	public TUnionTransInfo unionAPIServiceE140(String plainPin, String accNo,
			int mode, String format, String keyName) {
		TUnionTransInfo transInfo = new TUnionTransInfo();
		body b = new body();
		if (plainPin == null || plainPin.equals("")) {
			transInfo.setLog("plainPinΪ��");
			transInfo.setIsSuccess(0);
			transInfo.setResponseCode(UnionErrCode.errCodeParameter);
			return transInfo;
		} else {
			b.setPlainPin(plainPin);
		}
		if (UnionUtil.isNum(accNo)) {
			b.setAccNo(accNo);
		} else {
			transInfo.setLog("accNo��ȫ��������");
			transInfo.setIsSuccess(0);
			transInfo.setResponseCode(UnionErrCode.errCodeParameter);
			return transInfo;
		}
		b.setMode(mode + "");
		if (mode == 2) {
			b.setFormat(format);
			if (keyName == null || keyName.equals("")) {
				transInfo.setLog("keyNameΪ��");
				transInfo.setIsSuccess(0);
				transInfo.setResponseCode(UnionErrCode.errCodeParameter);
				return transInfo;
			} else {
				b.setKeyName(keyName);
			}
		}
		
		head h = new head();
		h.setSysID("CARDSYSTEM");
		h.setAppID("KGXT");
	
		h.setServiceCode("E140");
		int timeout = 7;
		int connNum = 1;
		CommWithServer commWithServer = new CommWithServer(ipList, portList,
				timeout, connNum);
		transInfo = commWithServer.UnionBitCommWithServerShortConn(h, b);
		return transInfo;
	}

	/**
	 * ����:����E140����PIN
	 * 
	 * @param plainPin
	 *            ����PIN
	 * @param accNo
	 *            �˺�
	 * @param mode
	 *            ģʽ   �̶�ֵmode=1
	 * @param format
	 *            ��ʽ
	 * @param keyName
	 *            ZPK��Կ����   �̶�ֵ  HCE001.zpk
	 * @param sysId
	 * @param appId
	 * @return
	 */
	public TUnionTransInfo unionAPIServiceE140(String plainPin, String accNo,
			int mode, String format, String keyName, String sysId, String appId) {
		TUnionTransInfo transInfo = new TUnionTransInfo();
		body b = new body();
		if (plainPin == null || plainPin.equals("")) {
			transInfo.setLog("plainPinΪ��");
			transInfo.setIsSuccess(0);
			transInfo.setResponseCode(UnionErrCode.errCodeParameter);
			return transInfo;
		} else {
			b.setPlainPin(plainPin);
		}
		if (UnionUtil.isNum(accNo)) {
			b.setAccNo(accNo);
		} else {
			transInfo.setLog("accNo��ȫ��������");
			transInfo.setIsSuccess(0);
			transInfo.setResponseCode(UnionErrCode.errCodeParameter);
			return transInfo;
		}
		b.setMode(mode + "");
		if (mode == 2) {
			b.setFormat(format);
			if (keyName == null || keyName.equals("")) {
				transInfo.setLog("keyNameΪ��");
				transInfo.setIsSuccess(0);
				transInfo.setResponseCode(UnionErrCode.errCodeParameter);
				return transInfo;
			} else {
				b.setKeyName(keyName);
			}
		}
		
		head h = new head();
		h.setSysID(sysId);
		h.setAppID(appId);
	
		h.setServiceCode("E140");
		int timeout = 7;
		int connNum = 1;
		CommWithServer commWithServer = new CommWithServer(ipList, portList,
				timeout, connNum);
		transInfo = commWithServer.UnionBitCommWithServerShortConn(h, b);
		return transInfo;
	}
}
