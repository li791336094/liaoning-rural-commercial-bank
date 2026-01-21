package com.cn.lnrcc.mshop.main.test.cust;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

public class MshopApiTestLogFileUtil {
	
	private final static Logger logger = LoggerFactory.getLogger(MshopApiTestLogFileUtil.class);

	/**
	 * @author jiang66 2022-07-22 初版
	 */
	public static List<String> phone(String fileReadPath, String fileReadName, String encode, String biaoshifu, 
			String fileWriteName, String custOriginChannel, Map<String, Object> writeMap) throws Exception{

		//写入txt文档的每一行数据的list集合
		List<String> writeLstBrhInfo = new ArrayList<String>();
		// step1 log日志文件，一行一行
		List<String> lstBrhInfo = FileUtil.fileRead(fileReadPath + fileReadName, encode);
		if(lstBrhInfo == null || lstBrhInfo.size() == 0) {
			logger.info("读取并写入文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--文件内容为空");
			return writeLstBrhInfo;
		}
		List<String> writeLstBrhInfoErr = new ArrayList<String>();
		//循环读取cvs文件获取的数据内容list，内容从i=1开始
		if(lstBrhInfo.size() > 0) {
			//微信appid值，
			//SIT--wx33a657af85f9784a
//			String wechatAppId = "wx33a657af85f9784a";
			//生产--wxe60ac8d0cb3293c0
			String wechatAppId = "wxe60ac8d0cb3293c0";

			for(int i = 0; i < lstBrhInfo.size(); i++) {
				String readColumn = lstBrhInfo.get(i);
				int start = (readColumn.indexOf(biaoshifu) + biaoshifu.length());
				if (start > biaoshifu.length()) {
					String value = readColumn.substring(start, readColumn.length());
					Map<String, Object> dataMap = JsonUtil.jsonToMap(value);
					if (dataMap.containsKey("body")) {
						Map<String, Object> dataMap1 = (Map<String, Object>) dataMap.get("body");
						String custPhone = (String)  dataMap1.get("custPhone");
						String custTokenId = (String)  dataMap1.get("custTokenId");
						String orgNo = (String)  dataMap1.get("orgNo");
						
						logger.info("读取并写入文件--待写入内容--111111111111111111111111111111111111--columnWriteBody--：" + custTokenId + custPhone);
						if (writeMap.containsKey(custTokenId + custPhone)) {
							continue;
						}
						writeMap.put(custTokenId + custPhone, custTokenId);
						
						Map<String, Object> dataMap0 = new HashMap<String, Object>();
						// custOriginChannel-客户来源渠道 3个文件读取来源渠道不同
						dataMap0.put("custOriginChannel", custOriginChannel);
						// wechatAppId-微信APPID 固定值 
						dataMap0.put("wechatAppId", wechatAppId);
						// wechatAppId-微信APPID 固定值 
						dataMap0.put("wechatOpenId", custTokenId);
						// phone
						dataMap0.put("phone", custPhone);
						// lateOutletsOrg
						dataMap0.put("lateOutletsOrg", orgNo);
						String writeBrhInfo = JsonUtil.mapToJson(dataMap0);
						logger.info("读取并写入文件--待写入内容--222222222222222222222222222222222222--columnWriteBody--：" + writeBrhInfo);
						writeLstBrhInfo.add(writeBrhInfo);
					}
				} else {
					writeLstBrhInfoErr.add(readColumn);
				}
			}
		}
		lstBrhInfo = null;
    	// step3 将读取到的数据写入txt文件中。
    	String strPathName = "E:\\ftp\\openId\\" + fileWriteName;
    	FileUtil.fileWrite(strPathName, writeLstBrhInfoErr);
    	logger.info("读取并写入文件--任务结束");
    	return writeLstBrhInfo;
	}

	/**
	 * @author jiang66 2022-07-22 初版
	 */
	public static List<String> openId(String fileReadPath, String fileReadName, String encode, String custTokenId, 
			int length, String fileWriteName, String custOriginChannel, Map<String, Object> writeMap) throws Exception{

		//写入txt文档的每一行数据的list集合
		List<String> writeLstBrhInfo = new ArrayList<String>();
		// step1 log日志文件，一行一行
		List<String> lstBrhInfo = FileUtil.fileRead(fileReadPath + fileReadName, encode);
		if(lstBrhInfo == null || lstBrhInfo.size() == 0) {
			logger.info("读取并写入文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--文件内容为空");
			return writeLstBrhInfo;
		}
		List<String> writeLstBrhInfoErr = new ArrayList<String>();
		//循环读取cvs文件获取的数据内容list，内容从i=1开始
		if(lstBrhInfo.size() > 0) {
			//微信appid值，
			//SIT--wx33a657af85f9784a
//			String wechatAppId = "wx33a657af85f9784a";
			//生产--wxe60ac8d0cb3293c0
			String wechatAppId = "wxe60ac8d0cb3293c0";

			for(int i = 0; i < lstBrhInfo.size(); i++) {
				String readColumn = lstBrhInfo.get(i);
				int start = (readColumn.indexOf(custTokenId) + custTokenId.length() + 3);
				int end = start + length;
				if (readColumn.length() >= end) {
					String openId = readColumn.substring(start, end);

					logger.info("读取并写入文件--待写入内容--111111111111111111111111111111111111--columnWriteBody--：" + openId);
					if (writeMap.containsKey(openId)) {
						continue;
					}
					writeMap.put(openId, openId);
					
					Map<String, Object> dataMap = new HashMap<String, Object>();
					// custOriginChannel-客户来源渠道 3个文件读取来源渠道不同
					dataMap.put("custOriginChannel", custOriginChannel);
					// wechatAppId-微信APPID 固定值 
					dataMap.put("wechatAppId", wechatAppId);
					// wechatAppId-微信APPID 固定值 
					dataMap.put("wechatOpenId", openId);
					String writeBrhInfo = JsonUtil.mapToJson(dataMap);
					logger.info("读取并写入文件--待写入内容--222222222222222222222222222222222222--columnWriteBody--：" + openId);
					writeLstBrhInfo.add(writeBrhInfo);
				} else {
					writeLstBrhInfoErr.add(readColumn);
				}
			}
		}
		lstBrhInfo = null;
    	// step3 将读取到的数据写入txt文件中。
    	String strPathName = "E:\\ftp\\openId\\" + fileWriteName;
    	FileUtil.fileWrite(strPathName, writeLstBrhInfoErr);
    	logger.info("读取并写入文件--任务结束");
    	return writeLstBrhInfo;
	}

	/**
	 * @author jiang66 2022-07-22 初版
	 */
	public static void custSignInfoCollect(String fileReadPath, String fileReadName, String encode, String fileWritePath, String fileWriteName, String custOriginChannel, List<Map<String, String>> writeColumnList, String subStr) throws Exception{
		// step1 log日志文件，一行一行
		List<String> lstBrhInfo = FileUtil.fileRead(fileReadPath + fileReadName, encode);
		if(lstBrhInfo == null && lstBrhInfo.size() == 0) {
			logger.info("读取并写入文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--文件内容为空");
			return;
		}
		//写入txt文档的每一行数据的list集合
		List<String> writeLstBrhInfo = new ArrayList<String>();
		//读取cvs文件的数据的map集合
		List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();
		//循环读取cvs文件获取的数据内容list，内容从i=1开始
		if(lstBrhInfo.size() > 0) {
			//微信appid值，
			//SIT--wx33a657af85f9784a
//			String wechatAppId = "wx33a657af85f9784a";
			//生产--wxe60ac8d0cb3293c0
			String wechatAppId = "wxe60ac8d0cb3293c0";
			for(int i = 0; i < lstBrhInfo.size(); i++) {
				String readColumn = lstBrhInfo.get(i);
				String readColumnBody = readColumn.substring(readColumn.indexOf(subStr) + subStr.length());
				
				Map<String, Object> columnMap = JsonUtil.jsonToMap(readColumnBody);
				
				Map<String, String> dataMap = new HashMap<String, String>();
				
				Map<String, String> bodyMap = (Map)columnMap.get("body");
				dataMap.putAll(bodyMap);
				
				// custOriginChannel-客户来源渠道 3个文件读取来源渠道不同
				dataMap.put("custOriginChannel", custOriginChannel);
				// wechatAppId-微信APPID 固定值 
				dataMap.put("wechatAppId", wechatAppId);
				
				logger.info("读取并写入文件--dataMap--：" + dataMap.toString());
				dataList.add(dataMap);
			}
		}
		// step2 按照kafka队列的key值保存，来源渠道【固定值，待确认】
		if(dataList.size() > 0) {
			for(Map<String, String> data: dataList) {
				Map<String, Object> writeMap = new HashMap<String, Object>();
				for(int i = 0; i < writeColumnList.size(); i++){
					String key = writeColumnList.get(i).get("writeKey");
					String value = data.get(writeColumnList.get(i).get("readKey"));
					//空值时，写入空字符串
					value = null == value ? "" : value;
					writeMap.put(key, value);
				}
				String writeBrhInfo = JsonUtil.mapToJson(writeMap);
				logger.info("读取并写入文件--待写入内容--columnWriteBody--：" + writeBrhInfo);
				writeLstBrhInfo.add(writeBrhInfo);
			}
		}else {
			logger.info("读取并写入文件--待写入内容为空");
		}
    	// step3 将读取到的数据写入txt文件中。
    	String strPathName = fileWritePath + fileWriteName;
    	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
    	logger.info("读取并写入文件--任务结束");
	}
}
