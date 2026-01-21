package com.cn.lnrcc.utils.common;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;

public class CommonUtil {

	/**
	 * 获取32位随机字符串
	 * yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
	 * @return
	 */
	public static String getNonceStr32() {
		StringBuilder sbMchntOrderNo = new StringBuilder();
		sbMchntOrderNo.append(formatDate("yyyyMMddHHmmssSSSSSS"));
		sbMchntOrderNo.append("05");
		sbMchntOrderNo.append(getNonceStr0_Z(10));
		return sbMchntOrderNo.toString();
	}
	/**
	 * 获取32位随机字符串
	 * @param timeout 2位数字、标识超时时间，单位：分钟（1分钟：01）
	 * yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
	 * @return
	 */
	public static String getNonceStr32(String timeout) {
		StringBuilder sbMchntOrderNo = new StringBuilder();
		sbMchntOrderNo.append(formatDate("yyyyMMddHHmmssSSSSSS"));
		sbMchntOrderNo.append(timeout);
		sbMchntOrderNo.append(getNonceStr0_Z(10));
		return sbMchntOrderNo.toString();
	}
	
	private static String formatDate(String string) {
		String value = null;
		try {
			SimpleDateFormat dateTime14Fmt = new SimpleDateFormat(string);
			value = dateTime14Fmt.format(new Date());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return value;
	}
	private static String getNonceStr0_9(int length) {
		long a = (long) (Math.random()*Math.pow(10, length));
		String val = String.valueOf(a);
		for (int i = val.length(); i < length; i++) {
			val = "0" + val;
		}
		return val;
	}
	private static String getNonceStr0_Z(int length) {
		String val = "";
		String a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 0; i < length; i++) { 
            int rand = (int) (Math.random() * a.length()); 
            val = val + String.valueOf(a.charAt(rand)); 
        } 
		return val;
	}

    /**
     * 获取本地IP地址
     * 
     * @throws SocketException
     */
    public static String getLocalIP() throws Exception {
        if (isWindowsOS()) {
            return InetAddress.getLocalHost().getHostAddress();
        } else {
            return getLinuxLocalIp();
        }
    }

    /**
     * 判断操作系统是否是Windows
     * 
     * @return
     */
    private static boolean isWindowsOS() {
        boolean isWindowsOS = false;
        String osName = System.getProperty("os.name");
        if (osName.toLowerCase().indexOf("windows") > -1) {
            isWindowsOS = true;
        }
        return isWindowsOS;
    }

    /**
     * 获取本地Host名称
     */
    public static String getLocalHostName() throws Exception {
        return "admin-app";
    }

    /**
     * 获取Linux下的IP地址
     * 
     * @return IP地址
     * @throws Exception
     */
    private static String getLinuxLocalIp() throws Exception {
        String ip = "";
        try {
            for (Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces(); en.hasMoreElements();) {
                NetworkInterface intf = en.nextElement();
                String name = intf.getName();
                if (!name.contains("docker") && !name.contains("lo")) {
                    for (Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses(); enumIpAddr.hasMoreElements();) {
                        InetAddress inetAddress = enumIpAddr.nextElement();
                        if (!inetAddress.isLoopbackAddress()) {
                            String ipaddress = inetAddress.getHostAddress().toString();
                            if (!ipaddress.contains("::") && !ipaddress.contains("0:0:") && !ipaddress.contains("fe80")) {
                                ip = ipaddress;
                            }
                        }
                    }
                }
            }
        } catch (Exception ex) {
            ip = "127.0.0.1";
            ex.printStackTrace();
        }
        return ip;
    }
}
