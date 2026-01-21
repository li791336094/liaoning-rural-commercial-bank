package com.cn.lnrcc.mshop.main.test.cust;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cn.lnrcc.mshop.common.CommonsConst;

public class MshopApiTestCustMain{

	private final static Logger logger = LoggerFactory.getLogger(MshopApiTestCustMain.class);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//客户信息收集--TBL_QUICK_PAY_CUST_SIGN表
		try {
			String fileReadPath = "C:\\Users\\66\\Desktop\\LNNX\\";
			String fileReadName = "TBL_QUICK_PAY_CUST_SIGN-20220721.csv";
			String encode = "GB2312";
			String fileWritePath = "C:\\Users\\66\\Desktop\\LNNX\\";
			String fileWriteName = "tbl_quick_pay_cust_sign-20220725.txt";
			List<Map<String, String>> writeColumnList = getCustSignColumnList();
			//custOriginChannel-客户来源渠道 固定值 IPS-2001
			String custOriginChannel = "IPS-" + CommonsConst.CUST_ORIGIN_CHANNEL_2001;
			logger.info("读取并写入文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--读取文件编码类型：" + encode + "--写入文件路径：" + fileWritePath + "--写入文件名称：" + fileWriteName);
			MshopApiTestFileUtil.custSignInfoCollect(fileReadPath, fileReadName, encode, fileWritePath, fileWriteName, custOriginChannel, writeColumnList);
		} catch (Exception e) {
			logger.error("读取并写入文件发生错误：" + e.getMessage());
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
		writeColumnMap3.put("readKey", "CUST_TOKEN_ID");
		writeColumnMap3.put("writeKey", "wechatOpenId");
		writeColumnList.add(writeColumnMap3);
		// userSname-用户姓名
		Map<String, String> writeColumnMap7 = new HashMap<String, String>();
		writeColumnMap7.put("readKey", "CUST_NAME");
		writeColumnMap7.put("writeKey", "userSname");
		writeColumnList.add(writeColumnMap7);
		// phone-手机号
		Map<String, String> writeColumnMap8 = new HashMap<String, String>();
		writeColumnMap8.put("readKey", "PHONE");
		writeColumnMap8.put("writeKey", "phone");
		writeColumnList.add(writeColumnMap8);
		// pidNo-身份证号
		Map<String, String> writeColumnMap9 = new HashMap<String, String>();
		writeColumnMap9.put("readKey", "CERT_NO");
		writeColumnMap9.put("writeKey", "pidNo");
		writeColumnList.add(writeColumnMap9);
		return writeColumnList;
	}
}
