/*
 * 这个文件主要是设置北京CA时间戳服务器，同时包含一写调用北京CA时间戳服务的初始化方法
 */

package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.timestamp;

 import cn.org.bjca.client.exceptions.ApplicationNotFoundException;
 import cn.org.bjca.client.exceptions.InitException;
 import cn.org.bjca.client.exceptions.ParameterInvalidException;
 import cn.org.bjca.client.exceptions.ParameterOutRangeException;
 import cn.org.bjca.client.exceptions.ParameterTooLongException;
 import cn.org.bjca.client.exceptions.SVSConnectException;
 import cn.org.bjca.client.exceptions.UnkownException;
 import cn.org.bjca.client.security.SecurityEngineDeal;
 
 public class CAUtil
 {
   private static SecurityEngineDeal dsvsSed = null;
   private static SecurityEngineDeal tssSed = null;
   private static SecurityEngineDeal tssSM2Sed = null;
   
   //根据时间安装地址修改配置文件的路径才可以调用时间戳服务器
   private static String  profilePath = "C:/BJCAROOT";
 
   public static SecurityEngineDeal getTssSed()
   {
     if (tssSed == null) {
       SecurityEngineDeal.setProfilePath(profilePath);
       try {
         tssSed = SecurityEngineDeal.getInstance("TSSDefault");
       } catch (SVSConnectException e) {
         e.printStackTrace();
       } catch (ApplicationNotFoundException e) {
         e.printStackTrace();
       } catch (InitException e) {
         e.printStackTrace();
       }
     }
     return tssSed;
   }
   
   public static SecurityEngineDeal getSM2TssSed()
   {
     if (tssSM2Sed == null) {
       SecurityEngineDeal.setProfilePath(profilePath);
       try {
    	 tssSM2Sed = SecurityEngineDeal.getInstance("TSSSM2");
       } catch (SVSConnectException e) {
         e.printStackTrace();
       } catch (ApplicationNotFoundException e) {
         e.printStackTrace();
       } catch (InitException e) {
         e.printStackTrace();
       }
     }
     return tssSM2Sed;
   }
 

   public static String createStandardTSRequest(byte[] bytes)
   {
     tssSed = getTssSed();
     String tsResp = null;
     try
     {
		String tsReq = tssSed.createStandardTSRequest(bytes, true);
		System.out.println("验证时间戳功能：创建国际标准时间戳请求成功");
		tsResp = tssSed.createStandardTS(tsReq);
		System.out.println("验证时间戳功能：创建国际标准时间戳响应成功");
		System.out.println("============rsa standard timeStamp tsResp================");
		System.out.println(tsResp);
		/*int verifyRes = tssSed.verifyStandardTS(tsResp, bytes);
		System.out.println("验证时间戳功能：验证时间戳响应成功");
		System.out.println(tssSed.getStandardTSInfo(tsResp, 1));   // 时间
		System.out.println(tssSed.getStandardTSInfo(tsResp, 2));   // 摘要
		System.out.println(tssSed.getStandardTSInfo(tsResp, 3));   // 证书
		System.out.println(tssSed.getStandardTSInfo(tsResp, 4));   // 证书序列号
		System.out.println(tssSed.getStandardTSInfo(tsResp, 5));   // 摘要算法
		*/
     } catch (SVSConnectException e) {
       e.printStackTrace();
     } catch (ParameterTooLongException e) {
       e.printStackTrace();
     } catch (ParameterInvalidException e) {
       e.printStackTrace();
     } catch (Exception e) {
       e.printStackTrace();
     }

     return tsResp;
   }
   
   public static String createTSRequest(byte[] bytes)
   {
     tssSed = getTssSed();
     String tsResp = null;
     try
     {
		String tsReq = tssSed.createTSRequest(bytes, true);
		System.out.println("验证时间戳功能：创建国际时间戳请求成功");
		tsResp = tssSed.createTS(tsReq);
		System.out.println("验证时间戳功能：创建国际时间戳响应成功");
		System.out.println("============rsa timeStamp tsResp================");
		System.out.println(tsResp);
		/*int verifyRes = tssSed.verifyStandardTS(tsResp, bytes);
		System.out.println("验证时间戳功能：验证时间戳响应成功");
		System.out.println(tssSed.getStandardTSInfo(tsResp, 1));   // 时间
		System.out.println(tssSed.getStandardTSInfo(tsResp, 2));   // 摘要
		System.out.println(tssSed.getStandardTSInfo(tsResp, 3));   // 证书
		System.out.println(tssSed.getStandardTSInfo(tsResp, 4));   // 证书序列号
		System.out.println(tssSed.getStandardTSInfo(tsResp, 5));   // 摘要算法
		*/
     } catch (SVSConnectException e) {
       e.printStackTrace();
     } catch (ParameterTooLongException e) {
       e.printStackTrace();
     } catch (ParameterInvalidException e) {
       e.printStackTrace();
     } catch (Exception e) {
       e.printStackTrace();
     }

     return tsResp;
   }
   
   public static String createSM2StandardTSRequest(byte[] bytes)
   {
	 tssSM2Sed = getSM2TssSed();
     String tsResp = null;
     try
     {
		String tsReq = tssSM2Sed.createStandardTSRequest(bytes, true);
		System.out.println("验证时间戳功能：创建国密标准时间戳请求成功");
		tsResp = tssSM2Sed.createStandardTS(tsReq);
		System.out.println("验证时间戳功能：创建国密标准时间戳响应成功");
		System.out.println("============sm2 standard timeStamp tsResp================");
		System.out.println(tsResp);
		/*int verifyRes = tssSed.verifyStandardTS(tsResp, bytes);
		System.out.println("验证时间戳功能：验证时间戳响应成功");
		System.out.println(tssSed.getStandardTSInfo(tsResp, 1));   // 时间
		System.out.println(tssSed.getStandardTSInfo(tsResp, 2));   // 摘要
		System.out.println(tssSed.getStandardTSInfo(tsResp, 3));   // 证书
		System.out.println(tssSed.getStandardTSInfo(tsResp, 4));   // 证书序列号
		System.out.println(tssSed.getStandardTSInfo(tsResp, 5));   // 摘要算法
		*/
     } catch (SVSConnectException e) {
       e.printStackTrace();
     } catch (ParameterTooLongException e) {
       e.printStackTrace();
     } catch (ParameterInvalidException e) {
       e.printStackTrace();
     } catch (Exception e) {
       e.printStackTrace();
     }

     return tsResp;
   }
   
   public static String createSM2TSRequest(byte[] bytes)
   {
	 tssSM2Sed = getSM2TssSed();
     String tsResp = null;
     try
     {
		String tsReq = tssSM2Sed.createTSRequest(bytes, true);
		System.out.println("验证时间戳功能：创建国密时间戳请求成功");
		tsResp = tssSM2Sed.createTS(tsReq);
		System.out.println("验证时间戳功能：创建国密时间戳响应成功");
		System.out.println("============sm2 timeStamp tsResp================");
		System.out.println(tsResp);
		/*int verifyRes = tssSed.verifyStandardTS(tsResp, bytes);
		System.out.println("验证时间戳功能：验证时间戳响应成功");
		System.out.println(tssSed.getStandardTSInfo(tsResp, 1));   // 时间
		System.out.println(tssSed.getStandardTSInfo(tsResp, 2));   // 摘要
		System.out.println(tssSed.getStandardTSInfo(tsResp, 3));   // 证书
		System.out.println(tssSed.getStandardTSInfo(tsResp, 4));   // 证书序列号
		System.out.println(tssSed.getStandardTSInfo(tsResp, 5));   // 摘要算法
		*/
     } catch (SVSConnectException e) {
       e.printStackTrace();
     } catch (ParameterTooLongException e) {
       e.printStackTrace();
     } catch (ParameterInvalidException e) {
       e.printStackTrace();
     } catch (Exception e) {
       e.printStackTrace();
     }

     return tsResp;
   }

}

