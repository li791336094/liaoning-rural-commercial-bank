package com.cn.lnrcc.mshop.main.test.cust;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cn.lnrcc.mshop.common.CommonsConst;

public class MshopApiTestEsDataMain{

	private final static Logger logger = LoggerFactory.getLogger(MshopApiTestEsDataMain.class);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//客户信息收集--TBL_QUICK_PAY_CUST_SIGN表
		try {
			String fileReadPath = "C:\\Users\\66\\Desktop\\LNNX\\";
			String fileReadName = "es-data-distinct.txt";
			String encode = "UTF-8";
			String fileWritePath = "C:\\Users\\66\\Desktop\\LNNX\\";
			String fileWriteName = "es-data-20220725.txt";
			List<Map<String, String>> writeColumnList = getCustSignColumnList();
			//custOriginChannel-客户来源渠道 固定值 MSHOP-1005
			String custOriginChannel = "MSHOP-1005";
			logger.info("读取并写入文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--读取文件编码类型：" + encode + "--写入文件路径：" + fileWritePath + "--写入文件名称：" + fileWriteName);
			MshopApiTestFileUtil.custSignInfoCollect(fileReadPath, fileReadName, encode, fileWritePath, fileWriteName, custOriginChannel, writeColumnList);
		} catch (Exception e) {
			logger.error("读取并写入文件发生错误：" + e.getMessage());
		}
	}
	
	/**
	 * @author jiang66 2022-07-21 初版
	 * 获取读取cvs和写入txt文件的列名
	 * readKey 读取csv文件中字段名称
	 * writeKey 写入txt文件中字段名称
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
		writeColumnMap3.put("readKey", "wx_open_id");
		writeColumnMap3.put("writeKey", "wechatOpenId");
		writeColumnList.add(writeColumnMap3);
		// userSname-用户姓名
		Map<String, String> writeColumnMap7 = new HashMap<String, String>();
		writeColumnMap7.put("readKey", "wx_user_name");
		writeColumnMap7.put("writeKey", "userSname");
		writeColumnList.add(writeColumnMap7);
		return writeColumnList;
	}
}
