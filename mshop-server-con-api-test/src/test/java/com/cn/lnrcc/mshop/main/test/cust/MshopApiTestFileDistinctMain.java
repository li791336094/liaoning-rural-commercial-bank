package com.cn.lnrcc.mshop.main.test.cust;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MshopApiTestFileDistinctMain {

	private final static Logger logger = LoggerFactory.getLogger(MshopApiTestFileDistinctMain.class);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//csv文件去重
		String fileReadPath = "C:\\Users\\66\\Desktop\\LNNX\\";
		String fileReadName = "es-data.csv";
		String encode = "UTF-8";
		String fileWritePath = "C:\\Users\\66\\Desktop\\LNNX\\";
		String fileWriteName = "es-data-distinct.txt";
		try {
			MshopApiTestFileUtil.fileDistinct(fileReadPath, fileReadName, encode, fileWritePath, fileWriteName);
		} catch (Exception e) {
			logger.error("读取并写入文件发生错误：" + e.getMessage());
		}
	}

}
