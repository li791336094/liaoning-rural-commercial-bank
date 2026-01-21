package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cryto;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.Inet4Address;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;

public class UnionStr {

	public static int msgHeadLen = 2;

	public static String getCurrentTimeBuf() {
		SimpleDateFormat currentFullSystemDateTime = new SimpleDateFormat(
				"yyyyMMddHHmmss");

		String timeBuf = currentFullSystemDateTime.format(Calendar
				.getInstance().getTime());

		return timeBuf;
	}

	public static long getThreadid() {
		Thread current = Thread.currentThread();
		return current.getId();
	}

	public static long getCurrentTime() {
		SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmssSSS");// 锟斤拷锟斤拷锟斤拷锟节革拷式
		return Long.parseLong(df.format(new Date()));// new Date()为锟斤拷取锟斤拷前系统时锟斤拷
	}

	public static String getEndTime(int intervalTime) {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.MILLISECOND, intervalTime * 1000);// intervalTime锟斤拷锟斤拷锟斤拷锟�
		String endTime = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(cal
				.getTime());
		return endTime;

	}

	public static String bcdhex_to_aschex(byte[] bcdhex) {
		byte[] aschex = { 0, 0 };
		String res = "";
		String tmp = "";
		for (int i = 0; i < bcdhex.length; i++) {
			aschex[1] = hexLowToAsc(bcdhex[i]);
			aschex[0] = hexHighToAsc(bcdhex[i]);
			tmp = new String(aschex);
			res += tmp;
		}
		return res;
	}

	public static byte hexLowToAsc(byte xxc) {
		xxc &= 0x0f;
		if (xxc < 0x0a)
			xxc += '0';
		else
			xxc += 0x37;
		return (byte) xxc;
	}

	public static byte hexHighToAsc(int xxc) {
		xxc &= 0xf0;
		xxc = xxc >> 4;
		if (xxc < 0x0a)
			xxc += '0';
		else
			xxc += 0x37;
		return (byte) xxc;
	}

	public static byte[] aschex_to_bcdhex(String aschex) {
		byte[] aschexByte = aschex.getBytes();
		int j = 0;
		if (aschexByte.length % 2 == 0) {
			j = aschexByte.length / 2;
			byte[] resTmp = new byte[j];
			for (int i = 0; i < j; i++) {
				resTmp[i] = ascToHex(aschexByte[2 * i], aschexByte[2 * i + 1]);
			}
			return resTmp;

		} else {
			j = aschexByte.length / 2 + 1;
			byte[] resTmp = new byte[j];
			for (int i = 0; i < j - 1; i++) {
				resTmp[i] = ascToHex((byte) aschexByte[2 * i],
						(byte) aschexByte[2 * i + 1]);
			}
			resTmp[j - 1] = ascToHex((byte) aschexByte[2 * (j - 1)], (byte) 0);
			return resTmp;
		}
	}

	public static byte ascToHex(byte ch1, byte ch2) {
		byte ch;
		if (ch1 >= 'A')
			ch = (byte) ((ch1 - 0x37) << 4);
		else
			ch = (byte) ((ch1 - '0') << 4);
		if (ch2 >= 'A')
			ch |= (byte) (ch2 - 0x37);
		else
			ch |= (byte) (ch2 - '0');
		return ch;
	}

	/*
	 * 锟斤拷锟街凤拷Str1锟斤拷str2锟斤拷锟斤拷锟斤拷锟斤拷锟�
	 */
	public static String UnionXOR(String str1, String str2) {
		String tmpStr = "";
		char ch1;
		char ch2;
		int temp = 0;

		if (str1.length() > str2.length())
			temp = str2.length();
		else
			temp = str1.length();

		for (int i = 0; i < temp; i++) {
			ch1 = str1.charAt(i);
			if (ch1 >= 'A' && ch1 <= 'F')
				ch1 = (char) (ch1 - 0x40 + 0x09);
			else if (ch1 >= 'a' && ch1 <= 'f')
				ch1 = (char) (ch1 - 0x60 + 0x09);
			else
				ch1 -= 0x30;

			ch2 = str2.charAt(i);
			if (ch2 >= 'A' && ch2 <= 'F')
				ch2 = (char) (ch2 - 0x40 + 0x09);
			else if (ch2 >= 'a' && ch2 <= 'f')
				ch2 = (char) (ch2 - 0x60 + 0x09);
			else
				ch2 -= 0x30;

			ch1 = (char) (ch1 ^ ch2);

			if (ch1 > 0x09)
				ch1 = (char) (0x40 + (ch1 - 0x09));
			else
				ch1 += 0x30;
			tmpStr += ch1;
		}
		return tmpStr;
	}
/* 
 * modify by zhouxw 20151110
	public static String getClientIpAddr() {
		String hostIp = "";
		if (System.getProperty("os.name").toLowerCase().indexOf("windows") > -1
			|| System.getProperty("os.name").toLowerCase().indexOf("hp") > -1
			|| System.getProperty("os.name").toLowerCase().indexOf("linux") > -1) {
			try {
				hostIp = InetAddress.getLocalHost().getHostAddress();
			} catch (UnknownHostException e) {
				e.printStackTrace();
			}
			return hostIp;
		}
		try {
			Enumeration<?> e1 = (Enumeration<?>) NetworkInterface
					.getNetworkInterfaces();
			while (e1.hasMoreElements()) {
				NetworkInterface ni = (NetworkInterface) e1.nextElement();
				if (!ni.getName().equals("eth0")) {
					continue;
				} else {
					Enumeration<?> e2 = ni.getInetAddresses();
					while (e2.hasMoreElements()) {
						InetAddress ia = (InetAddress) e2.nextElement();
						if (ia instanceof Inet6Address)
							continue;
						hostIp = ia.getHostAddress();
					}
					break;
				}
			}
		} catch (SocketException e) {
			e.printStackTrace();
		}
		return hostIp;
	}
 */
	public static String getClientIpAddr() {
		String hostIp = "";
		
		try {
			Enumeration<?> e1 = (Enumeration<?>) NetworkInterface
					.getNetworkInterfaces();
			while (e1.hasMoreElements()) {
				NetworkInterface ni = (NetworkInterface) e1.nextElement();
				
				Enumeration<?> e2 = ni.getInetAddresses();
				while (e2.hasMoreElements()) {
					InetAddress ia = (InetAddress) e2.nextElement();
					if (ia != null && !ia.isSiteLocalAddress() &&!ia.isLoopbackAddress() && ia instanceof Inet4Address)
					{
						hostIp = ia.getHostAddress();
						return hostIp;
					}
				}
			}
		} catch (SocketException e) {
			e.printStackTrace();
		}
		return hostIp;
	}
// modify 20151110 end

	/**
	 * 
	 * 锟斤拷锟斤拷:锟斤拷锟斤拷hash
	 * 
	 * DateTime 2014-12-9 锟斤拷锟斤拷11:09:17
	 * 
	 * @param inStr
	 * @param hashFlag
	 *            hash锟姐法锟斤拷识
	 * @return
	 */
	public static String SHA1(String inStr, String hashFlag) {
		if (inStr == null || "".equals(inStr)) {
			return "";
		}
		MessageDigest md = null;
		String outStr = null;
		try {
			md = MessageDigest.getInstance(hashFlag); // 选锟斤拷SHA-1锟斤拷也锟斤拷锟斤拷选锟斤拷MD5
			byte[] digest = md.digest(inStr.getBytes()); // 锟斤拷锟截碉拷锟斤拷byet[]锟斤拷要转锟斤拷为String锟芥储锟饺较凤拷锟斤拷
			outStr = bcdhex_to_aschex(digest);
		} catch (NoSuchAlgorithmException nsae) {
			nsae.printStackTrace();
		}
		return outStr.toUpperCase();
	}

}
