package com.cn.lnrcc.mshop.main.test.cust;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

public class MshopApiTestFileUtil{
	
	private final static Logger logger = LoggerFactory.getLogger(MshopApiTestFileUtil.class);

	/**
	 * @author jiang66 2022-07-18 初版
	 * 客户信息收集--TBL_QUICK_PAY_CUST_SIGN表
	 * @param fileReadPath 读取文件路径
	 * @param fileReadName 读取文件名称
	 * @param encode 读取文件编码格式
	 * @param fileWritePath 写入文件路径
	 * @param fileWriteName 写入文件名称
	 * @param custOriginChannel 来源渠道
	 * @param writeColumnList 读取cvs和写入txt文件的列名，读取column与写入column对应map
	 */
	public static void custSignInfoCollect(String fileReadPath, String fileReadName, String encode, String fileWritePath, String fileWriteName, String custOriginChannel, List<Map<String, String>> writeColumnList) throws Exception{
		// step1 读取 TBL_QUICK_PAY_CUST_SIGN表的数据csv文件，一行一行
		List<String> lstBrhInfo = FileUtil.fileRead(fileReadPath + fileReadName, encode);
		if(lstBrhInfo == null && lstBrhInfo.size() == 0) {
			logger.info("读取并写入文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--文件内容为空");
			return;
		}
		
		//读取cvs文件的数据的map集合
		List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();
		//标题列名行
		String readColumnHead = lstBrhInfo.get(0);
		String[] readColumnHeadArr = readColumnHead.replaceAll("\"", "").split(",|;|	");
		//循环读取cvs文件获取的数据内容list，内容从i=1开始
		if(lstBrhInfo.size() > 1) {
			//微信appid值，
			//SIT--wx33a657af85f9784a
//			String wechatAppId = "wx33a657af85f9784a";
			//生产--wxe60ac8d0cb3293c0
			String wechatAppId = "wxe60ac8d0cb3293c0";
			String[] readColumnBodyArr = null;
			for(String brhInfo : lstBrhInfo) {
				readColumnBodyArr = brhInfo.replaceAll("\"", "").split(",|;|	");
				if(readColumnBodyArr.length > 0) {
					Map<String, String> dataMap = new HashMap<String, String>();
					// custOriginChannel-客户来源渠道 3个文件读取来源渠道不同
					dataMap.put("custOriginChannel", custOriginChannel);
					// wechatAppId-微信APPID 固定值 
					dataMap.put("wechatAppId", wechatAppId);
					for(int m = 0; m < readColumnBodyArr.length && m < readColumnHeadArr.length; m++) {
						dataMap.put(readColumnHeadArr[m], readColumnBodyArr[m]);
					}
					dataList.add(dataMap);
				}
			}
		}
		
		custSignInfoWrite(fileWritePath, fileWriteName, dataList, writeColumnList);
		
    	logger.info("读取并写入文件--任务结束");
	}
	
	public static void custSignInfoWrite(String fileWritePath, String fileWriteName, List<Map<String, String>> dataList, List<Map<String, String>> writeColumnList) throws IOException {
		//写入txt文档的每一行数据的list集合
		List<String> writeLstBrhInfo = new ArrayList<String>();
		// step2 按照kafka队列的key值保存，来源渠道【固定值，待确认】
		if(dataList.size() > 0) {
			Map<String, Object> writeMap = null;
			for(Map<String, String> data: dataList) {
				writeMap = new HashMap<String, Object>();
				for(int i = 0; i < writeColumnList.size(); i++){
					String key = writeColumnList.get(i).get("writeKey");
					String value = data.get(writeColumnList.get(i).get("readKey"));
					//空值时，写入空字符串
					value = null == value ? "" : value;
					writeMap.put(key, value);
				}
				String writeBrhInfo = JsonUtil.mapToJson(writeMap);
				writeLstBrhInfo.add(writeBrhInfo);
			}
		}else {
			logger.info("读取并写入文件--待写入内容为空");
		}
		// step3 将读取到的数据写入txt文件中。
    	String strPathName = fileWritePath + fileWriteName;
    	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
	}
	
	public static void fileDistinct(String fileReadPath, String fileReadName, String encode, String fileWritePath, String fileWriteName) throws Exception{
		
		// step1 读取csv文件，一行一行
		List<String> lstBrhInfo = FileUtil.fileRead(fileReadPath + fileReadName, encode);
		if(lstBrhInfo == null && lstBrhInfo.size() == 0) {
			logger.info("去重文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--文件内容为空");
			return;
		}
		
		//读取cvs文件的数据的map集合
		List<String> columnList = new ArrayList<String>();
		//循环读取cvs文件获取的数据内容list，内容从i=1开始
		if(lstBrhInfo.size() > 0) {
			for(String brhInfo : lstBrhInfo) {
				if(columnList.indexOf(brhInfo) < 0){
					columnList.add(brhInfo);
					logger.info("去重文件--待写入brhInfo：" + brhInfo);
				}
			}
		}
		// step3 将读取到的数据写入txt文件中。
    	String strPathName = fileWritePath + fileWriteName;
    	FileUtil.fileWrite(strPathName, columnList);
    	logger.info("读取并去重写入文件--任务结束");
	}
}
