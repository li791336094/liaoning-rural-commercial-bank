/**
 * add by yaohuiyu 20141019
 */
package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cryto;

import java.util.List;

import org.apache.log4j.Logger;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.entity.TUnionTransInfo;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.entity.body;

public class UnionEsscAPI {
	private int longOrShortConn = 0; // 0:������;��0:������.
	private head h = new head();
	private List<String> ipList;
	private List<Integer> portList;
	private int timeout = 5;
	private int connNum = 30;
	
	private static Logger logger = Logger.getLogger(UnionEsscAPI.class);
	
	// add by longwx 2015-09-16 �������ڿͻ����÷�ʽ����������û���ʶ��һ��
	private String sysID;
	private String appID;

	public UnionEsscAPI(List<String> ipList, List<Integer> portList,
			int timeout, String sysID, String appID) {
		this.ipList = ipList;
		// this.ipList = ipList;
		this.portList = portList;
		this.timeout = timeout;
		
		// add by longwx 2015-09-16 �������ڿͻ����÷�ʽ����������û���ʶ��һ��
		this.sysID = sysID;
		this.appID = appID;
				
		h.setSysID(sysID);
		h.setAppID(appID);
		this.connNum = 1;
		this.setLongOrShortConn(0);
		xstreamXML.registXstream(union.class, head.class, body.class);
	}

	public UnionEsscAPI(List<String> ipList, List<Integer> portList,
			int timeout, String sysID, String appID, String tlvOrXmlflag) {
		this.ipList = ipList;
		// this.ipList = ipList;
		this.portList = portList;
		this.timeout = timeout;
		
		// add by longwx 2015-09-16 �������ڿͻ����÷�ʽ����������û���ʶ��һ��
		this.sysID = sysID;
		this.appID = appID;
				
		h.setSysID(sysID);
		h.setAppID(appID);
		this.connNum = 1;
		this.setLongOrShortConn(0);
		if ("1".equals(tlvOrXmlflag)) {
			UnionUtil.tlvOrXmlflag = 1;
		} else {
			UnionUtil.tlvOrXmlflag = 0;
		}
		xstreamXML.registXstream(union.class, head.class, body.class);
	}

	public void UnionSetMsgHeadLen(int msgHeadLen) {
		UnionStr.msgHeadLen = msgHeadLen;
	}

	public UnionEsscAPI(List<String> ipList, List<Integer> portList,
			int timeout, String sysID, String appID, int connNum) {
		this.ipList = ipList;
		// this.ipList = ipList;
		this.portList = portList;
		this.timeout = timeout;
		
		// add by longwx 2015-09-16 �������ڿͻ����÷�ʽ����������û���ʶ��һ��
		this.sysID = sysID;
		this.appID = appID;
		
		h.setSysID(sysID);
		h.setAppID(appID);
		this.setLongOrShortConn(1);
		if (connNum > 300)
			this.connNum = 300;
		else
			this.connNum = connNum;
		xstreamXML.registXstream(union.class, head.class, body.class);
	}

	public UnionEsscAPI(List<String> ipList, List<Integer> portList,
			int timeout, String sysID, String appID, int connNum,
			String tlvOrXmlflag) {
		this.ipList = ipList;
		// this.ipList = ipList;
		this.portList = portList;
		this.timeout = timeout;
		
		// add by longwx 2015-09-16 �������ڿͻ����÷�ʽ����������û���ʶ��һ��
		this.sysID = sysID;
		this.appID = appID;
		
		h.setSysID(sysID);
		h.setAppID(appID);
		this.setLongOrShortConn(1);
		if (connNum > 300)
			this.connNum = 300;
		else
			this.connNum = connNum;
		if ("1".equals(tlvOrXmlflag)) {
			UnionUtil.tlvOrXmlflag = 1;
		} else {
			UnionUtil.tlvOrXmlflag = 0;
		}
		xstreamXML.registXstream(union.class, head.class, body.class);
	}

	public int getLongOrShortConn() {
		return longOrShortConn;
	}

	public void setLongOrShortConn(int longOrShortConn) {
		this.longOrShortConn = longOrShortConn;
	}

	/**
	 * ����: E111 ���¶Գ���Կ
	 * 
	 * @param configInfo
	 * @param transInfo
	 * @param keyName
	 *            ��Կ����
	 * @param mode
	 *            ģʽ
	 * @param algorithmID
	 * 			  �㷨��ʶ
	 * @param exportListFlag
	 *            �����ʶ
	 * @param exportListLmkKey
	 *            �����ʶ
	 * @param protectKey
	 *            ������Կ
	 * @param activeDate
	 *            ��Ч����
	 * @return
	 */
	public TUnionTransInfo unionAPIServiceE111(String keyName, int mode,String algorithmID,
			int exportListFlag, int exportListLmkKey, String protectKey,
			int activeDate, int keyLen) {
		logger.debug("keyName:"+keyName+", mode:"+mode+", algorithmID:"+algorithmID+
				", exportListFlag:"+exportListFlag+", exportListLmkKey:"+exportListLmkKey+
				", protectKey:"+protectKey+", activeDate:"+activeDate+", keyLen:"+keyLen);
		TUnionTransInfo transInfo = new TUnionTransInfo();
		body b = new body();
		if (keyName == null || keyName.equals("")) {
			transInfo.setLog("keyNameΪ��");
			transInfo.setIsSuccess(0);
			transInfo.setResponseCode(UnionErrCode.errCodeParameter);
			return transInfo;
		} else {
			b.setKeyName(keyName);
		}
		if (mode <= 0) {
			mode = 1;
		}
		b.setMode(mode + "");
		
		b.setAlgorithmID(algorithmID);
		
		if (exportListFlag < 0) {
			exportListFlag = 0;
		}
		b.setExportFlag(exportListFlag + "");
		b.setExportLmkKey(exportListLmkKey + "");
		if (exportListFlag != 0 && exportListFlag != 9) {
			b.setProtectKey(protectKey);
		}
		if (activeDate <= 0) {
			b.setActiveDate(UnionUtil.nowTime());
		} else {
			b.setActiveDate(activeDate + "");
		}
		if (mode == 3) {
			b.setKeyLen(keyLen + "");
		}
		
		// add by longwx 2015-09-16 �������ڿͻ����÷�ʽ����������û���ʶ��һ��
		head h = new head();
		h.setSysID(sysID);
		h.setAppID(appID);
		h.setServiceCode("E111");
		CommWithServer commWithServer = new CommWithServer(ipList, portList,
				timeout, connNum);
		if (longOrShortConn == 0) {
			transInfo = commWithServer.UnionBitCommWithServerShortConn(h, b);
		} else {
			transInfo = commWithServer.UnionBitCommWithServerLongConn(h, b);
		}
		return transInfo;
	}
}