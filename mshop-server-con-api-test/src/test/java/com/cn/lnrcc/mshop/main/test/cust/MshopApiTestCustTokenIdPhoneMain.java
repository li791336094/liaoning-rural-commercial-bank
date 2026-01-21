package com.cn.lnrcc.mshop.main.test.cust;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.utils.file.FileUtil;

public class MshopApiTestCustTokenIdPhoneMain{

	private final static Logger logger = LoggerFactory.getLogger(MshopApiTestCustTokenIdPhoneMain.class);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//客户信息收集--custOpenId.log
		try {
			Map<String, Object> writeMap = new HashMap<String, Object>();
			List<String> writeLstBrhInfo = new ArrayList<String>();
			//custOriginChannel-客户来源渠道 固定值 IPS-1001
			String custOriginChannel = "MSHOP-" + CommonsConst.CUST_ORIGIN_CHANNEL_1002;
//			writeLstBrhInfo.addAll(MshopApiTestLogFileUtil.phone("E:\\辽宁农信资料\\lnrcc资料\\05_项目\\07_金信微金融\\00-需求\\04-客户数据\\取号数据\\", "quhao73-1.log", "UTF-8", "请求Json报文:", 
//					"quhao73-1-20220815-err.txt", custOriginChannel, writeMap));
//			writeLstBrhInfo.addAll(MshopApiTestLogFileUtil.phone("E:\\辽宁农信资料\\lnrcc资料\\05_项目\\07_金信微金融\\00-需求\\04-客户数据\\取号数据\\", "quhao74-1.log", "UTF-8", "请求Json报文:", 
//					"quhao74-1-20220815-err.txt", custOriginChannel, writeMap));
			writeLstBrhInfo.addAll(MshopApiTestLogFileUtil.phone("E:\\辽宁农信资料\\lnrcc资料\\05_项目\\07_金信微金融\\00-需求\\04-客户数据\\取号数据\\", "quhao73-2.log", "UTF-8", "请求Json报文:", 
					"quhao73-2-20220818-err.txt", custOriginChannel, writeMap));
			writeLstBrhInfo.addAll(MshopApiTestLogFileUtil.phone("E:\\辽宁农信资料\\lnrcc资料\\05_项目\\07_金信微金融\\00-需求\\04-客户数据\\取号数据\\", "quhao74-2.log", "UTF-8", "请求Json报文:", 
					"quhao74-2-20220818-err.txt", custOriginChannel, writeMap));

	    	// step3 将读取到的数据写入txt文件中。
	    	String strPathName = "E:\\辽宁农信资料\\lnrcc资料\\05_项目\\07_金信微金融\\00-需求\\04-客户数据\\取号数据\\" + "quhao-20220818.txt";
	    	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
		} catch (Exception e) {
			logger.error("读取并写入文件发生错误：" + e.getMessage(), e);
		}
	}
	
	/**
	 * @author jiang66 2022-07-18 初版
	 * 获取读取cvs和写入txt文件的列名
	 * @return
	 */
	public static List<Map<String, String>> getCustSignColumnList() {
		List<Map<String, String>> writeColumnList = new ArrayList<Map<String,String>>();
		// custOriginChannel-客户来源渠道 固定值
		Map<String, String> writeColumnMap1 = new HashMap<String, String>();
		writeColumnMap1.put("readKey", "custOriginChannel");
		writeColumnMap1.put("writeKey", "custOriginChannel");
		writeColumnList.add(writeColumnMap1);
		// wechatAppId-微信APPID 固定值
		Map<String, String> writeColumnMap2 = new HashMap<String, String>();
		writeColumnMap2.put("readKey", "wechatAppId");
		writeColumnMap2.put("writeKey", "wechatAppId");
		writeColumnList.add(writeColumnMap2);
		// wechatOpenId-微信OPENID
		Map<String, String> writeColumnMap3 = new HashMap<String, String>();
		writeColumnMap3.put("readKey", "custTokenId");
		writeColumnMap3.put("writeKey", "wechatOpenId");
		writeColumnList.add(writeColumnMap3);
		return writeColumnList;
	}
}
