/**
 * add by linxj 20141019
 */
package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cryto;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.log4j.Logger;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.entity.TUnionTransInfo;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.entity.body;

public class CommWithServer {
	public List<String> hsmipList;
	public List<Integer> hsmportList;
	public byte[] bytereturnPackage;
	public int timeOut;
	
    static Logger logger = Logger.getLogger(CommWithServer.class);

	private static Object error= new Object();
	private static Object lock = new Object();

	private static Map<String, ConnectPool> connPoolMap = new HashMap<String, ConnectPool>();
	private static Map<String, String> errServerMap = new HashMap<String, String>();
	private static CommWithServer[] instance = new CommWithServer[10];
	private static Map<String, CommWithServer> commWithServerMap = new HashMap<String, CommWithServer>();

	public static synchronized CommWithServer getInstance(List<String> ipList,
			List<Integer> portList, int timeOut, int connNum) {
		int i = 0;
		for (i = 0; i < ipList.size(); i++) {
			synchronized (lock) {
				if (commWithServerMap.get(ipList.get(i)) == null) {
					instance[i] = new CommWithServer(ipList.get(i),
							portList.get(i), timeOut, connNum);
					commWithServerMap.put(ipList.get(i), instance[i]);
				}
			}
		}
		return commWithServerMap.get(ipList.get(i));
	}

	/**
	 * 
	 * @param ipList
	 * @param portList
	 * @param timeOut
	 * @param connNum
	 */
	public CommWithServer(List<String> ipList, List<Integer> portList,
			int timeOut, int connNum) {
		hsmportList = portList;
		hsmipList = ipList;
		bytereturnPackage = null;
		this.timeOut = timeOut;
		int i = 0;
		for (i = 0; i < ipList.size(); i++) {
			synchronized (lock) {
				connPoolMap.put(
						hsmipList.get(i),
						ConnectPool.getInstance(hsmipList.get(i),
								hsmportList.get(i), connNum));
			}
		}
	}

	/**
	 * CommWithServer閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓瑗熷垱鏂ゆ嫹閿熸枻鎷烽敓鎺ョ鎷�
	 * 
	 * @param ip
	 * @param port
	 * @param timeOut
	 * @param connNum
	 */
	public CommWithServer(String ip, int port, int timeOut, int connNum) {
		bytereturnPackage = null;
		this.timeOut = timeOut;
		synchronized (lock) {
			connPoolMap.put(ip, ConnectPool.getInstance(ip, port, connNum));
		}
	}

	/**
	 * 鎷艰xml閿熸枻鎷烽敓鏂ゆ嫹澶撮敓鏂ゆ嫹
	 * 
	 * @param h
	 * @return
	 */
	public head createHead(head h) {
		head tmpHead = h;

		SimpleDateFormat currentFullSystemDateTime = new SimpleDateFormat(
				"yyyyMMddHHmmss");
		String timeBuf = currentFullSystemDateTime.format(Calendar
				.getInstance().getTime());
		tmpHead.setTransFlag("1");
		tmpHead.setTransTime(timeBuf);
		Thread current = Thread.currentThread();
		tmpHead.setUserInfo(timeBuf + current.getId());
		tmpHead.setClientIPAddr(UnionStr.getClientIpAddr());
		return tmpHead;
	}

	
	//閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷�
	public TUnionTransInfo UnionBitCommWithServerShortConn(head h, body b) {
		int allReqLen = 0;
		ByteArrayOutputStream bout = new ByteArrayOutputStream();
		int len = 0;
		Integer h1, h2;
		int tryTimes = 0;
		byte[] outbytes = null;

		TUnionTransInfo transInfo = new TUnionTransInfo();
		union reqUnion = new union();
		reqUnion.setBody(b);
		head reqHead = createHead(h);

		reqUnion.setHead(reqHead);
		String reqStrBuf = "";
		if (UnionUtil.tlvOrXmlflag == 1) {
			reqStrBuf = xstreamXML.setPOJOToStr(union.class, reqUnion);
		} else {
			try {
				reqStrBuf = AnalyzeTLV.setBeanToTLVStr(reqHead, b);
			} catch (Exception e2) {
				transInfo.setIsSuccess(0);
				transInfo.setResponseCode(UnionErrCode.errCodeAnalysisTLV);
				transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
						+ UnionStr.getThreadid() + "::报文转换报错\n");
				return transInfo;
			}
		}
		try {
			len = reqStrBuf.getBytes("GBK").length;
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		if (len > 65535) {
			transInfo.setIsSuccess(0);
			transInfo.setResponseCode(UnionErrCode.errCodeSendDataToLong);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::报文长度超过最大长度，65535!\n");
			return transInfo;
		}
		byte[] reqStr = new byte[2 * len];
		
		try {
			System.arraycopy(reqStrBuf.getBytes("GBK"), 0, reqStr, 0, len);
			logger.debug(reqStrBuf.getBytes("GBK"));
			
		} catch (UnsupportedEncodingException e1) {
			
			e1.printStackTrace();
			logger.error("short connect error: /n"+e1);
			
		}

		// 閿熸枻鎷风粐閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷�
		byte headBuf[] = { 0, 0 };
		// 閿熸枻鎷风粐閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷�
		h1 = new Integer(len / 256);
		h2 = new Integer(len % 256);
		headBuf[0] = h1.byteValue();
		headBuf[1] = h2.byteValue();
		logger.debug("Send: "+new String(headBuf)+new String(reqStr));
		try {
			bout.write(headBuf);
			bout.write(reqStr, 0, len);
		} catch (IOException e) {
			transInfo.setIsSuccess(0);
			transInfo.setResponseCode(UnionErrCode.errCodeSendDataForReq);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::写入文件异常\n");
			return transInfo;
		}
		allReqLen = 2 + len;
		// 閿熸枻鎷峰閿熸枻鎷稨SM閿熸枻鎷�
		SocketIO socket = new SocketIO();

		// 鍙栭敓鏂ゆ嫹閿熺煫鐨勫嚖鎷烽敓鏂ゆ嫹閿熸枻鎷�,閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓绐栴叏鎷烽敓鏂ゆ嫹閿熸枻鎷风搾顭掓嫹閿熸枻鎷锋簮閿熸枻鎷烽敓鏂ゆ嫹3
		while (tryTimes < 3) {
			int serverID = 0;
			String indexIpAddr = null;
			int indexPort = 0;
			if (hsmipList.size() > 1) {
				Random random = new Random();
				serverID = random.nextInt(20) % hsmipList.size();
				indexIpAddr = hsmipList.get(serverID);
				indexPort = hsmportList.get(serverID).intValue();
			} else {
				indexIpAddr = hsmipList.get(0);
				indexPort = hsmportList.get(0).intValue();
			}

			String errServerIpAddr = errServerMap.get("errServer_"
					+ indexIpAddr);
			String testTimeFlag = "";
			String errServerIpFlag = "errServer_" + indexIpAddr;

//			if (errServerIpAddr != null) {
//				testTimeFlag = "Time_" + errServerIpAddr;
//				if (UnionStr.getCurrentTime() < Long.parseLong(errServerMap
//						.get(testTimeFlag))) {
//					if ((errServerMap.size() / 2 == hsmipList.size())
//							|| (hsmipList.size() == 1))// 閿熸枻鎷烽敓鏂ゆ嫹涓�閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熺嫛鏁欍剨鎲嬫嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鎻亷鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熺獤顓ㄦ嫹閿燂拷
//						tryTimes++; // 閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熻剼纭锋嫹閿熶茎绛规嫹閿熸枻鎷�
//					continue;
//				}
//			}

			if (errServerIpAddr != null) {
				testTimeFlag = "Time_" + errServerIpAddr;
				// modify by leipp 20151225 閿熸枻鎷烽敓鏂ゆ嫹閿熸彮鏂ゆ嫹閿熸枻鎷蜂竴閿熸枻鎷稩P閿熸枻鎷峰潃閿熸枻鎷锋椂閿熸触锛岃鎷疯閿熸枻鎷烽敓鏂ゆ嫹
				if (UnionStr.getCurrentTime() < Long.parseLong(errServerMap.get(testTimeFlag))
						&& (hsmipList.size() > 1)) {
					if ((errServerMap.size() / 2 == hsmipList.size()))// 閿熸枻鎷烽敓鏂ゆ嫹涓�閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熺嫛鏁欍剨鎲嬫嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鎻亷鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熺獤顓ㄦ嫹閿燂拷
						tryTimes++; // 閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熻剼纭锋嫹閿熶茎绛规嫹閿熸枻鎷�
					continue;
				}
				// modify end 20151225
			}


			try {
				if (!socket.connectHSM(indexIpAddr, indexPort, timeOut)) {
					socket.allClose();
					errServerMap.put("errServer_" + indexIpAddr, indexIpAddr);
					errServerMap.put("Time_" + indexIpAddr,
							UnionStr.getEndTime(30));
					tryTimes++;
					continue;
				}
			} catch (Exception e) {
				errServerMap.put("errServer_" + indexIpAddr, indexIpAddr);
				errServerMap
						.put("Time_" + indexIpAddr, UnionStr.getEndTime(30));
				tryTimes++;
				continue;
			}
			if (errServerIpAddr != null) {
				errServerMap.remove(errServerIpFlag);
				errServerMap.remove(testTimeFlag);
			}
			break;
		}
				
		try {
			outbytes = socket.BytesHsmCmd(bout.toByteArray(), allReqLen);
			logger.debug("Recv: "+new String(outbytes));
		} finally {
			socket.allClose();
		}

		// check outbytes
		if (outbytes == null || "-5524".equals(new String(outbytes))) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::应答报文异常-5524\n");
			transInfo
					.setResponseCode(UnionErrCode.errCodeResponseDataForLength);
			return transInfo;
		}
		byte[] resBuf = new byte[outbytes.length - 2];
		System.arraycopy(outbytes, 2, resBuf, 0, outbytes.length - 2);

		union resUnion = null;
		if (UnionUtil.tlvOrXmlflag == 1) {
			 try {
			 resUnion = xstreamXML.getPOJOFromStr(union.class, new String(
			 resBuf,"GBK"));
			 } catch (UnsupportedEncodingException e) {
			 e.printStackTrace();
			 }
		} else {
			try {
				resUnion = AnalyzeTLV.getBeanToTLVStr(resBuf);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		if (resUnion == null) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::应答报文异常-resUnion\n");
			transInfo.setResponseCode(UnionErrCode.errCodeResponseDataForError);
			return transInfo;
		}

		// 閿熸枻鎷疯瘑閿熸枻鎷�
		transInfo.setResponseCode(new Integer(resUnion.getHead()
				.getResponseCode()));
		transInfo.setResponseRemark(resUnion.getHead().getResponseRemark());
		if (!resUnion.getHead().getResponseCode().equals("000000")) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::应答报文返回失败"
					+ resUnion.getHead().getResponseCode() + "\n");
			return transInfo;
		}

		// 閿熸枻鎷峰簲閿熸枻鎷疯瘑
		if (!"0".equals(resUnion.getHead().getTransFlag())) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::应答报文TransFlag!=0!\n");
			return transInfo;
		}

		// 閿熺煫浼欐嫹鍞竴閿熸枻鎷疯瘑
		if (!reqHead.getUserInfo().equals(resUnion.getHead().getUserInfo())) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::请求与应答的UserInfo不一致\n");
			return transInfo;
		}
		// 閿熸枻鎷烽敓闃舵垚鐧告嫹閿熸枻鎷疯瘑
		transInfo.setIsSuccess(1);

		// 閿熸枻鎷烽敓鏂ゆ嫹浣块敓鏂ゆ嫹鏃堕敓鏂ゆ嫹
		transInfo.setUseTime(new Integer(resUnion.getHead().getUseTime()));

		// 閿熸枻鎷烽敓鎴鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹
		transInfo.setReturnBody(resUnion.getBody());

		return transInfo;
	}

	
	
	//閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷�
	int longTry=0;
	@SuppressWarnings("finally")
	public TUnionTransInfo UnionBitCommWithServerLongConn(head h, body b) {
		int allReqLen = 0;
		ByteArrayOutputStream bout = new ByteArrayOutputStream();
		int len = 0;
		Integer h1, h2;
		int tryTimes = 0;
		byte[] outbytes = null;
		// 閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏁欘偓鎷烽敓鏂ゆ嫹閿熺禉yte[] reqStr = new byte[4096]; by huangk
		SocketIO socket = null;
		TUnionTransInfo transInfo = new TUnionTransInfo();
		union reqUnion = new union();
		reqUnion.setBody(b);
		head reqHead = createHead(h);

		reqUnion.setHead(reqHead);
		String reqStrBuf = "";
		if (UnionUtil.tlvOrXmlflag == 1) {
			reqStrBuf = xstreamXML.setPOJOToStr(union.class, reqUnion);
		} else {
			try {
				reqStrBuf = AnalyzeTLV.setBeanToTLVStr(reqHead, b);
			} catch (Exception e2) {
				transInfo.setIsSuccess(0);
				transInfo.setResponseCode(UnionErrCode.errCodeAnalysisTLV);
				transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
						+ UnionStr.getThreadid() + "::閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鐙¤揪鎷烽敓绲婰V閿熸枻鎷烽敓渚ョ鎷烽敓鏂ゆ嫹\n");
				return transInfo;
			}
		}
		
		// debug
		//System.out.println("Send: " + reqStrBuf);
		logger.debug("Send: " + reqStrBuf);
		try {
			len = reqStrBuf.getBytes("GBK").length;
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		if (len > 65535) {
			transInfo.setIsSuccess(0);
			transInfo.setResponseCode(UnionErrCode.errCodeSendDataToLong);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::閿熸枻鎷烽敓閰电殑鎲嬫嫹閿熶茎绛规嫹閿熼ズ杈炬嫹閿熸枻鎷�65535!\n");
			return transInfo;
		}
		byte[] reqStr = new byte[2 * len];
		try {
			System.arraycopy(reqStrBuf.getBytes("GBK"), 0, reqStr, 0, len);
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		// 閿熸枻鎷风粐閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷�
		byte headBuf[] = { 0, 0 };

		// 閿熸枻鎷风粐閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷�
		h1 = new Integer(len / 256);
		h2 = new Integer(len % 256);
		headBuf[0] = h1.byteValue();
		headBuf[1] = h2.byteValue();

		try {
			bout.write(headBuf);
			bout.write(reqStr, 0, len);
		} catch (IOException e) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷锋椂閿熸枻鎷烽敓鏂ゆ嫹!\n");
			transInfo.setResponseCode(UnionErrCode.errCodeSendDataForError);
			return transInfo;
		}
		allReqLen = 2 + len;
		// 閿熸枻鎷峰閿熸枻鎷稨SM閿熸枻鎷�

		while (tryTimes < 3) {
			int serverID = 0;
			String indexIpAddr = null;
			int indexPort = 0;
			if (hsmipList.size() > 1) {
				Random random = new Random();
				serverID = random.nextInt(20) % hsmipList.size();
				indexIpAddr = hsmipList.get(serverID);
				indexPort = hsmportList.get(serverID).intValue();
			} else {
				indexIpAddr = hsmipList.get(0);
				indexPort = hsmportList.get(0).intValue();
			}

			String errServerIpAddr = errServerMap.get("errServer_"
					+ indexIpAddr);
			
			String testTimeFlag = "";
			if (errServerIpAddr != null) {
				testTimeFlag = "Time_" + errServerIpAddr;
				// modify by leipp 20151225 閿熸枻鎷烽敓鏂ゆ嫹閿熸彮鏂ゆ嫹閿熸枻鎷蜂竴閿熸枻鎷稩P閿熸枻鎷峰潃閿熸枻鎷锋椂閿熸触锛岃鎷疯閿熸枻鎷烽敓鏂ゆ嫹
				if (UnionStr.getCurrentTime() < Long.parseLong(errServerMap.get(testTimeFlag)) 
						&& (hsmipList.size() > 1)) {
					if ((errServerMap.size() / 2 == hsmipList.size()))// 閿熸枻鎷烽敓鏂ゆ嫹涓�閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熺嫛鏁欍剨鎲嬫嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鎻亷鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熺獤顓ㄦ嫹閿燂拷
						tryTimes++; // 閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹閿熻剼纭锋嫹閿熶茎绛规嫹閿熸枻鎷�(add by huangk閿熸枻鎷烽敓鏂ゆ嫹閿熺粨瀵奸敓鏂ゆ嫹API鍋滄)
					continue;
				}
			}
			try {
				socket = connPoolMap.get(indexIpAddr).getConnect();
				if (socket == null) {
					errServerMap.put("errServer_" + indexIpAddr, indexIpAddr);
					errServerMap.put("Time_" + indexIpAddr,
							UnionStr.getEndTime(30));
				}
				if (socket.IsConnected() == false) {
					if (!socket.connectHSM(indexIpAddr, indexPort, timeOut)) {
						socket.allClose();
						errServerMap.put("errServer_" + indexIpAddr,
								indexIpAddr);
						errServerMap.put("Time_" + indexIpAddr,
								UnionStr.getEndTime(30));
					}
				}
				outbytes = socket.BytesHsmCmd(bout.toByteArray(), allReqLen);
				
				// debug
				//System.out.println("Recv: " + new String(outbytes));
				logger.debug("Recv: " + new String(outbytes));
				if (outbytes == null || outbytes.length < 12) {
					connPoolMap.get(indexIpAddr).removeConnect(socket);
					socket.allClose();
					socket = new SocketIO();
					if (!socket.connectHSM(indexIpAddr, indexPort, timeOut)) {
						// socket.allClose();
						errServerMap.put("errServer_" + indexIpAddr,
								indexIpAddr);
						errServerMap.put("Time_" + indexIpAddr,
								UnionStr.getEndTime(30));
					}
					outbytes = socket
							.BytesHsmCmd(bout.toByteArray(), allReqLen);
				}

			} catch (Exception e) {
				socket.allClose();
				errServerMap.put("errServer_" + indexIpAddr, indexIpAddr);
				errServerMap
						.put("Time_" + indexIpAddr, UnionStr.getEndTime(30));
			} finally {
				if (((outbytes == null) || (outbytes.length < 12))
						&& (tryTimes < 3)) {
					socket.allClose();
					connPoolMap.get(indexIpAddr).putConnect(socket);
					tryTimes++;
					continue;
				}
				if (tryTimes >= 3)
					socket.allClose();

				if (errServerIpAddr != null) {
					// 閿熺潾鏀癸綇鎷�2014-11-19 10:32:25 huangk
					errServerMap.remove("errServer_" + indexIpAddr);
					errServerMap.remove(testTimeFlag);
				}
				connPoolMap.get(indexIpAddr).putConnect(socket);
				break;
			}
		}
		// check
		if (outbytes == null || "-5524".equals(new String(outbytes))) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::閿熸枻鎷烽敓鎺ュ嚖鎷烽敓鏂ゆ嫹閿熸枻鎷峰け閿熸枻鎷�!\n");
			transInfo
					.setResponseCode(UnionErrCode.errCodeResponseDataForLength);
			return transInfo;
		}
		byte[] resBuf = new byte[outbytes.length - 2];
		System.arraycopy(outbytes, 2, resBuf, 0, outbytes.length - 2);
		union resUnion = null;
		if (UnionUtil.tlvOrXmlflag == 1) {
			 try {
			 resUnion = xstreamXML.getPOJOFromStr(union.class, new String(
			 resBuf,"GBK"));
			 } catch (UnsupportedEncodingException e) {
			 e.printStackTrace();
			 }
		} else {
			try {
				resUnion = AnalyzeTLV.getBeanToTLVStr(resBuf);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (resUnion == null) {
			transInfo.setIsSuccess(0);
			transInfo.setResponseCode(UnionErrCode.errCodeAnalysisXML);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷疯悂閿熸枻鎷烽敓鏂ゆ嫹閿熺蛋ml閿熶茎纭锋嫹閿熸枻鎷烽敓鏂ゆ嫹!");
			return transInfo;
		}
		// 閿熸枻鎷疯瘑閿熸枻鎷�
		transInfo.setResponseCode(new Integer(resUnion.getHead()
				.getResponseCode()));
		transInfo.setResponseRemark(resUnion.getHead().getResponseRemark());
		if (!resUnion.getHead().getResponseCode().equals("000000")) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷蜂负"
					+ resUnion.getHead().getResponseCode() + "\n");
			return transInfo;
		}

		// 閿熸枻鎷峰簲閿熸枻鎷疯瘑
		if (!"0".equals(resUnion.getHead().getTransFlag())) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::閿熸枻鎷峰簲閿熸枻鎷疯瘑閿熸枻鎷蜂负0!\n");
			return transInfo;
		}

		// 閿熺煫浼欐嫹鍞竴閿熸枻鎷疯瘑
		if (!reqHead.getUserInfo().equals(resUnion.getHead().getUserInfo())) {
			transInfo.setIsSuccess(0);
			transInfo.setLog(UnionStr.getCurrentTimeBuf() + " "
					+ UnionStr.getThreadid() + "::閿熺煫浼欐嫹閿熸枻鎷疯瘑閿熸枻鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹搴旈敓鏂ゆ嫹涓�閿熸枻鎷�!\n");
			if(socket!=null){
		       socket.allClose();
			}
		 if(longTry<1){
			 longTry++;
			 this.UnionBitCommWithServerLongConn(h,b);
		 }
			
			return transInfo;
		}
		// 閿熸枻鎷烽敓闃舵垚鐧告嫹閿熸枻鎷疯瘑
		transInfo.setIsSuccess(1);

		// 閿熸枻鎷烽敓鏂ゆ嫹浣块敓鏂ゆ嫹鏃堕敓鏂ゆ嫹
		transInfo.setUseTime(new Integer(resUnion.getHead().getUseTime()));

		// 閿熸枻鎷烽敓鎴鎷烽敓鏂ゆ嫹閿熸枻鎷烽敓鏂ゆ嫹
		transInfo.setReturnBody(resUnion.getBody());
		return transInfo;
	}
}
