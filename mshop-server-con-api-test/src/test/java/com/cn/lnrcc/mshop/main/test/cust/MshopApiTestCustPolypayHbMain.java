package com.cn.lnrcc.mshop.main.test.cust;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cn.lnrcc.utils.Base;
import com.cn.lnrcc.utils.file.FileUtil;

public class MshopApiTestCustPolypayHbMain extends Base{

	private final static Logger logger = LoggerFactory.getLogger(MshopApiTestCustPolypayHbMain.class);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			MshopApiTestCustPolypayHbMain mshopApiTestCustPolypayHbMain = new MshopApiTestCustPolypayHbMain();
			
//			 step1 读取txt文档，获取每一行数据，读取待更新的客户信息，以RESERVE1:map保存在 custHbMap中
//			   csv文件--  CUST_NAME；CERT_NO；RESERVE1-预留1客户号；REC_UPD_USR_ID；REC_UPD_TS
			String fileReadPath = "E:\\辽宁农信资料\\lnrcc资料\\05_项目\\03_聚合支付\\88-需求\\06-客户信息合并\\prod-applet-cust\\";
			String fileReadNamePolpay= "applet-cust.csv";
			String encodePolpay= "GB2312";
			String dataPolpaySubKey = "RESERVE1";
			Map<String, Object> polpayDataList = mshopApiTestCustPolypayHbMain.fileReadPolPayMap(fileReadPath, fileReadNamePolpay, encodePolpay, dataPolpaySubKey);
//			List<Map<String, String>> polpayDataList = mshopApiTestCustPolypayHbMain.fileReadPolPay(fileReadPath, fileReadNamePolpay, encodePolpay, dataPolpaySubKey);

			// ste2 读取csv文件，获取每一行数据，判断custHbMap中 旧客户号key值是否存在，如果存在，将 证件号|姓名|新客户号 存在key的map中
			  // txt文件-- 证件类型|证件号|姓名|新客户号|旧客户号
//			String fileReadPath0 = "E:\\辽宁农信资料\\lnrcc资料\\05_项目\\03_聚合支付\\88-需求\\06-客户信息合并\\01-第一批\\";
//			String fileReadNameHb= "CUST_HB_TEST1.txt";
//			String fileReadPath0 = "E:\\辽宁农信资料\\lnrcc资料\\05_项目\\03_聚合支付\\88-需求\\06-客户信息合并\\02-第二批\\";
//			String fileReadNameHb= "CUST_HB_RESULT2.txt";
			String fileReadPath0 = "E:\\辽宁农信资料\\lnrcc资料\\05_项目\\03_聚合支付\\88-需求\\06-客户信息合并\\03-第三批\\";
			String fileReadNameHb= "CUST_HB_RESULT3.txt";
			String encodeHb = "UTF-8";
			String dataHbSubKey = "HB_RESERVE1";
			String[] hbColumnArray = mshopApiTestCustPolypayHbMain.getHbColumnArray();
			List<Map<String, String>> hbDataList = mshopApiTestCustPolypayHbMain.fileReadHb(fileReadPath0, fileReadNameHb, encodeHb, hbColumnArray, dataHbSubKey);

			// step3 获取数据集合
//			List<Map<String, String>> hbResultList = mshopApiTestCustPolypayHbMain.getHbResultList(polpayDataList, dataPolpaySubKey, hbDataList, dataHbSubKey);
			List<Map<String, String>> hbResultList = mshopApiTestCustPolypayHbMain.getHbResultListMap(polpayDataList, dataPolpaySubKey, hbDataList, dataHbSubKey);
			
			// step4 获取写入文件的list集合
			  // 获取数据表的字段名称--更新值
			List<Map<String, String>> updColumnMapList = mshopApiTestCustPolypayHbMain.getUpdColumnList();
			  // 获取数据表的字段名称--更新条件
			List<String> whereColumnList = mshopApiTestCustPolypayHbMain.getWhereColumnList();
			  // 更新数据表名称
			String tblName = "qrmdb.TBL_QUICK_PAY_CUST_SIGN";
			  // 获取写入文件的内容结合--更新sql语句
			List<String> writeLstBrhInfo = mshopApiTestCustPolypayHbMain.fileReadHbUpdResutl(tblName, updColumnMapList, whereColumnList, hbResultList);
			
			// step5 写入文件
			String fileWritePath = fileReadPath0;
			String fileWriteName = "custhb-sql-20221205.txt";
			mshopApiTestCustPolypayHbMain.fileWriteHb(fileWritePath, fileWriteName, writeLstBrhInfo);
			
		} catch (Exception e) {
			logger.error("读取并写入文件发生错误：" + e.getMessage(), e);
		}
	}
	
	/**
	 * 读取文件 获取文件内容
	 * @param filePath
	 * @param fileName
	 * @param encode
	 * @param columnList
	 * @param dataSubKey
	 * @return
	 * @throws IOException 
	 */
	private List<Map<String, String>> fileReadPolPay(String fileReadPath, String fileReadName, String encode, String dataSubKey) throws IOException {
		
		// step1 读取 csv文件，一行一行
		List<String> lstBrhInfo = FileUtil.fileRead(fileReadPath + fileReadName, encode);
		if(lstBrhInfo == null && lstBrhInfo.size() == 0) {
			logger.info("读取文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--文件内容为空");
			return null;
		}
		logger.info("读取文件--条目数：" + lstBrhInfo.size());
		//读取cvs文件的数据的map集合
		List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();
		//标题列名行
		String readColumnHead = lstBrhInfo.get(0);
		String[] readColumnHeadArr = readColumnHead.replaceAll("\"", "").split(",|;|	");
		//循环读取cvs文件获取的数据内容list，内容从i=1开始
		if(lstBrhInfo.size() > 1) {
			String[] readColumnBodyArr = null;
			for(int i = 1; i < lstBrhInfo.size(); i++) {
				String brhInfo = lstBrhInfo.get(i);
				readColumnBodyArr = brhInfo.replaceAll("\"", "").split(",|;|	");
				if(readColumnBodyArr.length > 0) {
					Map<String, String> dataMap = new HashMap<String, String>();
					for(int m = 0; m < readColumnBodyArr.length && m < readColumnHeadArr.length; m++) {
						dataMap.put(readColumnHeadArr[m], readColumnBodyArr[m]);
					}
					dataList.add(dataMap);
				}
			}
		}		
		return dataList;
	}
	
	/**
	 * 读取文件 获取文件内容
	 * @param filePath
	 * @param fileName
	 * @param encode
	 * @param columnList
	 * @param dataSubKey
	 * @return
	 * @throws IOException 
	 */
	private Map<String, Object> fileReadPolPayMap(String fileReadPath, String fileReadName, String encode, String dataSubKey) throws IOException {
		
		// step1 读取 csv文件，一行一行
		List<String> lstBrhInfo = FileUtil.fileRead(fileReadPath + fileReadName, encode);
		if(lstBrhInfo == null && lstBrhInfo.size() == 0) {
			logger.info("读取文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--文件内容为空");
			return null;
		}
		logger.info("读取文件--条目数：" + lstBrhInfo.size());
		//读取cvs文件的数据的map集合
		Map<String, Object> dataList = new HashMap<String, Object>();
		//标题列名行
		String readColumnHead = lstBrhInfo.get(0);
		String[] readColumnHeadArr = readColumnHead.replaceAll("\"", "").split(",|;|	");
		//循环读取cvs文件获取的数据内容list，内容从i=1开始
		if(lstBrhInfo.size() > 1) {
			String[] readColumnBodyArr = null;
			for(int i = 1; i < lstBrhInfo.size(); i++) {
				String brhInfo = lstBrhInfo.get(i);
				readColumnBodyArr = brhInfo.replaceAll("\"", "").split(",|;|	");
				if(readColumnBodyArr.length > 0) {
					Map<String, String> dataMap = new HashMap<String, String>();
					for(int m = 0; m < readColumnBodyArr.length && m < readColumnHeadArr.length; m++) {
						dataMap.put(readColumnHeadArr[m], readColumnBodyArr[m]);
					}
					if (dataMap.containsKey(dataSubKey)) {
//						logger.info("客户号：" + dataMap.get(dataSubKey));
						dataList.put(dataMap.get(dataSubKey), dataMap);
					}
				}
			}
		}		
		return dataList;
	}
	
	/**
	 * 获取读取txt列名
	 * txt文件中第一行即为数据，按照约定顺序
	 * @return
	 */
	public static String[] getHbColumnArray() {
		String[] columnArray = {"HB_CERT_TYPE", "HB_CERT_NO", "HB_CUST_NAME", "HB_NEW_CUST_NO", "HB_RESERVE1"};
		return columnArray;
	}
	
	/**
	 * 读取文件 获取文件内容
	 * @param fileReadPath
	 * @param fileReadName
	 * @param encode
	 * @param readColumnHeadArr
	 * @param dataSubKey
	 * @return
	 * @throws IOException
	 */
	private List<Map<String, String>> fileReadHb(String fileReadPath, String fileReadName, String encode, String[] readColumnHeadArr, String dataSubKey) throws IOException {
		// step1 读取 txt文件，一行一行
		List<String> lstBrhInfo = FileUtil.fileRead(fileReadPath + fileReadName, encode);
		if(lstBrhInfo == null && lstBrhInfo.size() == 0) {
			logger.info("读取文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--文件内容为空");
			return null;
		}
		logger.info("读取文件--条目数：" + lstBrhInfo.size());
		//读取cvs文件的数据的map集合
		List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();
		//循环读取txt文件获取的数据内容list，内容从i=0开始
		if(lstBrhInfo.size() > 0) {
			String[] readColumnBodyArr = null;
			for(String brhInfo : lstBrhInfo) {
				readColumnBodyArr = brhInfo.replaceAll("\"", "").split(",|;|\\||	");
				if(readColumnBodyArr.length > 0) {
					Map<String, String> dataMap = new HashMap<String, String>();
					for(int m = 0; m < readColumnBodyArr.length && m < readColumnHeadArr.length; m++) {
						dataMap.put(readColumnHeadArr[m], readColumnBodyArr[m]);
					}
					dataMap.put("HB_REC_UPD_USR_ID", "BATCH");
					dataMap.put("HB_REC_UPD_TS", super.getDatetime());
					dataList.add(dataMap);
				}
			}
		}
		return dataList;
	}
	
	/**
	 * 获取数据结合
	 * @param polpayDataList  原数据表中数据
	 * @param hbDataList      待更新数据
	 * @return
	 */
	private List<Map<String, String>> getHbResultList(List<Map<String, String>> polpayDataList, String dataPolpaySubKey, List<Map<String, String>> hbDataList, String dataHbSubKey) {
		List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();
		for(Map<String, String> polpayDataMap : polpayDataList) {
			String dataPolpaySubValue = polpayDataMap.get(dataPolpaySubKey);
			if(super.isNotEmpty(dataPolpaySubValue)) {
				for(Map<String, String> hbDataMap : hbDataList) {
					String dataHbSubValue = hbDataMap.get(dataHbSubKey);
					if(dataPolpaySubValue.equals(dataHbSubValue)) {
						polpayDataMap.putAll(hbDataMap);
						dataList.add(polpayDataMap);
						break;
					}
				}
			}
		}
		return dataList;
	}
	
	/**
	 * 获取数据结合
	 * @param polpayDataList  原数据表中数据
	 * @param hbDataList      待更新数据
	 * @return
	 */
	private List<Map<String, String>> getHbResultListMap(Map<String, Object> polpayDataList, String dataPolpaySubKey, List<Map<String, String>> hbDataList, String dataHbSubKey) {
		List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();
		for(Map<String, String> hbDataMap : hbDataList) {
			String dataHbSubValue = hbDataMap.get(dataHbSubKey);
			if (polpayDataList.containsKey(dataHbSubValue)) {
				logger.info("----" + dataHbSubValue);
				Map<String, String> polpayDataMap = (Map<String, String>) polpayDataList.get(dataHbSubValue);
				String dataPolpaySubValue = polpayDataMap.get(dataPolpaySubKey);
				if(dataPolpaySubValue.equals(dataHbSubValue)) {
					polpayDataMap.putAll(hbDataMap);
					dataList.add(polpayDataMap);
				}
			}
		}
		return dataList;
	}
	
	/**
	 * 获取数据表的字段名称--更新值
	 * @return
	 */
	private List<Map<String, String>> getUpdColumnList() {
		List<Map<String, String>> columnList = new ArrayList<Map<String, String>>();
		// 客户姓名
//		Map<String, String> colMap1 = new HashMap<String, String>();
//		colMap1.put("updKey", "CUST_NAME");
//		colMap1.put("updValueKey", "HB_CUST_NAME");
//		columnList.add(colMap1);
		// 证件号码
//		Map<String, String> colMap2 = new HashMap<String, String>();
//		colMap2.put("updKey", "CERT_NO");
//		colMap2.put("updValueKey", "HB_CERT_NO");
//		columnList.add(colMap2);
		// 预留1 客户号
		Map<String, String> colMap3 = new HashMap<String, String>();
		colMap3.put("updKey", "RESERVE1");
		colMap3.put("updValueKey", "HB_NEW_CUST_NO");
		columnList.add(colMap3);
		// 更新用户
		Map<String, String> colMap4 = new HashMap<String, String>();
		colMap4.put("updKey", "REC_UPD_USR_ID");
		colMap4.put("updValueKey", "HB_REC_UPD_USR_ID");
		columnList.add(colMap4);
		// 更新时间
		Map<String, String> colMap5 = new HashMap<String, String>();
		colMap5.put("updKey", "REC_UPD_TS");
		colMap5.put("updValueKey", "HB_REC_UPD_TS");
		columnList.add(colMap5);
		return columnList;
	}
	
	/**
	 * 获取数据表的字段名称--更新条件
	 * @return
	 */
	private List<String> getWhereColumnList() {
		List<String> columnList = new ArrayList<String>();
		// 商户号
		columnList.add("MCHNT_NO");
		// 预留1 客户号
		columnList.add("RESERVE1");
		return columnList;
	}
	
	/**
	 * 获取写入文件的内容结合--更新sql语句
	 * @param tblName           更新表名
	 * @param updColumnMapList  更新字段名称集合
	 * @param whereColumnList   where条件字段名称集合
	 * @param hbList            数据集合
	 * @return                  写入文件的内容集合
	 */
	private List<String> fileReadHbUpdResutl(String tblName, List<Map<String, String>> updColumnMapList, List<String> whereColumnList, List<Map<String, String>> hbList) {
		// 写入文件的内容集合
		List<String> writeLstBrhInfo = new ArrayList<String>();
		// 如果数据集合为空，无写入内容
		if(hbList.size() < 1) {
			logger.warn("hbList：为空，无需要更新的字段值");
			return writeLstBrhInfo;
		}
		// 如果更新字段名称集合，无写入内容
		if(updColumnMapList.size() < 1) {
			logger.warn("updColumnList：为空，无需要更新的字段值");
			return writeLstBrhInfo;
		}
		// 循环数据集合
		for(Map<String, String> hbMap: hbList) {
			// 每行写入的文本内容
			StringBuffer writeBrhInfo = new StringBuffer();
			// 更新语句 start 【update tblName 】
			writeBrhInfo.append("update").append(" ").append(tblName).append(" ");
			// 循环更新字段名称集合【set column1 = value1, column2 = value2】
			for(int i = 0; i < updColumnMapList.size(); i++) {
				// 数据表的字段名称
				String updColumnKey = updColumnMapList.get(i).get("updKey");
				// 将要更新的值 保存在数据集合中的key值
				String updColumnValueKey = updColumnMapList.get(i).get("updValueKey");
				// 将要更新的值 保存在数据集合中的value值 
				String updColumnValue = hbMap.get(updColumnValueKey);
				if(i == 0) {
					writeBrhInfo.append("set").append(" ").append(updColumnKey).append("='").append(updColumnValue).append("'");
				}else {
					writeBrhInfo.append(",").append(" ").append(updColumnKey).append("='").append(updColumnValue).append("'");
				}
			}
			// 【 where 1=1】 更新条件start
			writeBrhInfo.append(" where 1=1");
			// 循环 where条件字段名称集合【 and column1 = value1 and column2 = value2】
			for(int i = 0; i < whereColumnList.size(); i++) {
				String updColumnKey = whereColumnList.get(i);
				String updColumnValue = hbMap.get(updColumnKey);
				writeBrhInfo.append(" and").append(" ").append(updColumnKey).append("='").append(updColumnValue).append("'");
			}
			writeBrhInfo.append(";");
			writeLstBrhInfo.add(writeBrhInfo.toString());
		}
		return writeLstBrhInfo;
	} 
	
	/**
	 * 写入文件
	 * @param fileWritePath  写入文件路径
	 * @param fileWriteName  写入文件名称
	 * @param writeLstBrhInfo  写入文件每行内容集合
	 * @throws IOException
	 */
	private boolean fileWriteHb(String fileWritePath, String fileWriteName, List<String> writeLstBrhInfo) throws IOException {
		// step3 将读取到的数据写入txt文件中。
    	String strPathName = fileWritePath + fileWriteName;
    	logger.info("待写入数据--条目数：" + writeLstBrhInfo.size());
    	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
    	logger.info("写入文件--strPathName：" + strPathName + "完成");
    	return true;
	}
}
