package com.cn.lnrcc.mshop.main.test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cn.lnrcc.framework.common.BaseConst;
import com.cn.lnrcc.utils.Base;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

public class MshopApiTestMain extends Base{

	private final static Logger logger = LoggerFactory.getLogger(MshopApiTestMain.class);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			// 调用通讯服务，将txt文档中的客户信息保存到表中
			MshopApiTestMain mshopApiTestMain = new MshopApiTestMain();
//			String fileReadPath = "C:\\Users\\66\\Desktop\\LNNX\\";
//			String fileReadName = "paiduiquhao-data.txt";
//			String encode = "UTF-8";
//			String fileWritePath = "C:\\Users\\66\\Desktop\\LNNX\\";
//			String fileWriteNamePrefix = "paiduiquhao-data_";
			//C:\\Users\\66\\Desktop\\LNNX\\ paiduiquhao-data-2022075.txt paiduiquhao-data_
			String fileReadPath = args[0];
			String fileReadName = args[1];
			String encode = "UTF-8";
			String fileWritePath = args[0];
			String fileWriteNamePrefix = args[2];
			String httpUrlIp = args[3];
			mshopApiTestMain.custSignInfoDefend(fileReadPath, fileReadName, encode, fileWritePath, fileWriteNamePrefix, httpUrlIp);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("调用通讯服务，将txt文档中的客户信息保存到表中，发生错误：" + e.getMessage());
		}
	}

	/**
	 * @author jiang66 2022-07-20 初版
	 * 调用通讯服务，将txt文档中的客户信息保存到表中
	 */
	public void custSignInfoDefend(String fileReadPath, String fileReadName, String encode, String fileWritePath, String fileWriteNamePrefix, String httpUrlIp) throws Exception{
		
		//step1 读取txt文件，获取
		List<String> lstBrhInfo = FileUtil.fileRead(fileReadPath + fileReadName, encode);
		//响应不成功的信息记录
		List<String> lstWriteError = new ArrayList<String>();
		if(lstBrhInfo == null && lstBrhInfo.size() == 0) {
			logger.info("读取文件--读取文件路径：" + fileReadPath + "--读取文件名称：" + fileReadName + "--文件内容为空");
			return;
		}
		String httpUrl = "http://" + httpUrlIp + ":12300/test/cust/wechatCustInfoDefend/";
		String httpEncode = "UTF-8";
		String messageFormat = "application/json";
		int timeOut = 60;
		
		logger.info("金信微金融--对接服务层--微信客户信息收集--服务开始");
		//step2 循环读取的list文件，发送客户信息维护接口
		for(String brhInfo : lstBrhInfo) {
			logger.info("金信微金融--对接服务层--微信客户信息收集--请求--实体--请求报文:" + brhInfo);
	        String respJson = LnrccHttpUtil.sendHttpEsb(httpUrl, brhInfo, httpEncode, messageFormat, timeOut);
	        logger.info("金信微金融--对接服务层--微信客户信息收集--应答--实体--应答报文:" + respJson);
	        // 如果应答不成功，将当前数据保存，写入到errortxt中
	        if(null == respJson || "".equals(respJson)) {
	        	lstWriteError.add(brhInfo);
	        }else {
	        	Map<String, Object> respMap = JsonUtil.jsonToMap(respJson);
	        	String returnCode = (String) respMap.get("returnCode");
	        	if(!BaseConst.RETURN_CODE_0000000000.equals(returnCode)){
	        		lstWriteError.add(brhInfo);
	        	}
	        }
		}
		
		//step3 发送不成功的写入错误信息中
		if(lstWriteError.size() > 0) {
			String fileWriteErrorName = fileWriteNamePrefix + super.getDatetime() + "_error.txt";
			FileUtil.fileWrite(fileWritePath + fileWriteErrorName, lstWriteError);
			logger.info("金信微金融--对接服务层--微信客户信息收集--发送不成功信息记录完成");
		}
		
		//step4 当次执行的ok文件
		String fileOkName = fileWriteNamePrefix + super.getDatetime() + "_ok.txt";
		FileUtil.fileCreate(fileWritePath, fileWritePath + fileOkName);
		logger.info("金信微金融--对接服务层--微信客户信息收集--服务结束");
	}
}
