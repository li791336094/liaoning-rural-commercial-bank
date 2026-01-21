package com.cn.lnrcc.mshop.controller.test.cust;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.cn.lnrcc.framework.common.BaseConst;
import com.cn.lnrcc.framework.controller.BaseController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.ApiTestConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileLiveUpMngTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngTransInterface;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @Web银行管理签名服务控制类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/test/cust")
public class TestCustController extends BaseController {

	private final static Logger logger = LoggerFactory.getLogger(TestCustController.class);

    /** API接口层--金信微金融API接口层测试服务群模块配置 */
    @Autowired
    private ApiTestConfig apiTestConfig;

	/** 插件层--金信微金融插件层Kafka队列服务生产者服务接口 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;
	
	/** 金信微金融数据层手机端埋点数据事务接口 */
	@Reference(timeout = 120000)
	private MshopDbaMobileBuryptDataTransInterface mshopDbaMobileBuryptDataTransInterface;
	
	/** 金信微金融数据层手机端营销管理事务业务层 */
	@Reference(timeout = 120000)
	private MshopDbaMobileMarketMngTransInterface mshopDbaMobileMarketMngTransInterface;
	
	/** 金信微金融数据层手机端排队管理事务接口*/
	@Reference(timeout = 120000)
	private MshopDbaMobileLiveUpMngTransInterface mshopDbaMobileLiveUpMngTransInterface;
	
	/** 金信微金融数据层手机端营销管理事务业务层 */
	@Reference(timeout = 120000)
	private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;

    /**
     * @新增项目数据库信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/wechatCustInfoDefend/", method = RequestMethod.POST)
    public void wechatCustInfoDefend(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);
            boolean bl = mshopPlugKafkaProInterface.wechatCustInfoDefend(reqMap);
            Map<String, Object> respMap = new HashMap<String, Object>();
            if (bl) {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000000);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000000);
            } else {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000001);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000001);
            }
            super.responseCommitSuccess(resp, request, respMap);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }
    
    /**
	 * @author jiang66 2022-07-20 初版
	 * 调用通讯服务，将txt文档中的客户信息保存到表中
	 */
    @RequestMapping(value = "/custSignInfoDefend/", method = RequestMethod.POST)
	public void custSignInfoDefend(HttpServletRequest request, HttpServletResponse resp) throws Exception{
    	Map<String, Object> reqMap = super.requestToMap(request);
    	String fileReadPath = (String)reqMap.get("filePath");
		String fileReadName = (String)reqMap.get("fileReadName");
		String encode = "UTF-8";
		String fileWritePath = (String)reqMap.get("filePath");
		String fileWriteNamePrefix = (String)reqMap.get("fileWriteNamePrefix");
		String httpUrlIp = (String)reqMap.get("httpUrlIp");
		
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
    
    /**
	 * @author jiang66 2022-08-26 version v1.0
	 * 调用服务，将zip文档中的客户访问数据重新导入表中
	 */
    @RequestMapping(value = "/custReInsertVisitInfo/", method = RequestMethod.POST)
	public void custReInsertVisitInfo(HttpServletRequest request, HttpServletResponse resp) throws Exception{
    	
    	try {
    		logger.info("金信微金融--对接服务层--客户访问数据重新导入--服务开始");
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);
            logger.info("金信微金融--对接服务层--客户访问数据重新导入--reqMap：" + JsonUtil.mapToJson(reqMap));
            String bakDate = (String)reqMap.get("BAK_DATE");
            boolean bl = mshopDbaMobileBuryptDataTransInterface.reInsertUserVisitAmountTblInfo(bakDate);
            logger.info("金信微金融--对接服务层--客户访问数据重新导入--执行结果bl：" + bl);
            Map<String, Object> respMap = new HashMap<String, Object>();
            if (bl) {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000000);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000000);
            } else {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000001);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000001);
            }
            super.responseCommitSuccess(resp, request, respMap);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
		logger.info("金信微金融--对接服务层--客户访问数据重新导入--服务结束");
	}
    
    /**
	 * @author jiang66 2022-08-26 version v1.0
	 * 调用服务，将zip文档中的营销微信推送数据重新导入表中
	 */
    @RequestMapping(value = "/reInsertWechatPushInfo/", method = RequestMethod.POST)
	public void reInsertWechatPushInfo(HttpServletRequest request, HttpServletResponse resp) throws Exception{
    	
    	try {
    		logger.info("金信微金融--对接服务层--营销微信推送数据重新导入--服务开始");
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);
            logger.info("金信微金融--对接服务层--营销微信推送数据重新导入--reqMap：" + JsonUtil.mapToJson(reqMap));
            String bakDate = (String)reqMap.get("BAK_DATE");
            boolean bl = mshopDbaMobileMarketMngTransInterface.reInsertWechatPushTblInfo(bakDate);
            logger.info("金信微金融--对接服务层--营销微信推送数据重新导入--执行结果bl：" + bl);
            Map<String, Object> respMap = new HashMap<String, Object>();
            if (bl) {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000000);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000000);
            } else {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000001);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000001);
            }
            super.responseCommitSuccess(resp, request, respMap);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
		logger.info("金信微金融--对接服务层--营销微信推送数据重新导入--服务结束");
	}
    
    /**
	 * @author jiang66 2022-09-06 version v1.0
	 * 调用服务，将zip文档中的营销微信推送数据重新导入表中
	 */
    @RequestMapping(value = "/reInsertRtimeTakenmInfo/", method = RequestMethod.POST)
	public void reInsertRtimeTakenmInfo(HttpServletRequest request, HttpServletResponse resp) throws Exception{
    	
    	try {
    		logger.info("金信微金融--对接服务层--客户实时取号表数据重新导入--服务开始");
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);
            logger.info("金信微金融--对接服务层--客户实时取号表数据重新导入--reqMap：" + JsonUtil.mapToJson(reqMap));
            String bakDate = (String)reqMap.get("BAK_DATE");
            boolean bl = mshopDbaMobileLiveUpMngTransInterface.reInsertRtimeTakenmTblInfo(bakDate);
            logger.info("金信微金融--对接服务层--客户实时取号表数据重新导入--执行结果bl：" + bl);
            Map<String, Object> respMap = new HashMap<String, Object>();
            if (bl) {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000000);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000000);
            } else {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000001);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000001);
            }
            super.responseCommitSuccess(resp, request, respMap);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
		logger.info("金信微金融--对接服务层--客户实时取号表数据重新导入--服务结束");
	}
    
    /**
	 * @author jiang66 2022-11-02 version v1.0
	 * 调用服务，将zip文档中的用户业务量数据重新导入表中
	 */
    @RequestMapping(value = "/ReInsertCustServiceInfo/", method = RequestMethod.POST)
	public void reInsertCustServiceInfo(HttpServletRequest request, HttpServletResponse resp) throws Exception{
    	
    	try {
    		logger.info("金信微金融--对接服务层--客户业务量表数据重新导入--服务开始");
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);
            logger.info("金信微金融--对接服务层--客户业务量表数据重新导入--reqMap：" + JsonUtil.mapToJson(reqMap));
            String bakDate = (String)reqMap.get("BAK_DATE");
            boolean bl = mshopDbaMobileBuryptDataTransInterface.reInsertUserServiceAmountTblInfo(bakDate);
            logger.info("金信微金融--对接服务层--客户业务量表数据重新导入--执行结果bl：" + bl);
            Map<String, Object> respMap = new HashMap<String, Object>();
            if (bl) {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000000);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000000);
            } else {
            	respMap.put("returnCode", BaseConst.RETURN_CODE_0000000001);
            	respMap.put("returnMessage", BaseConst.RETURN_MSG_0000000001);
            }
            super.responseCommitSuccess(resp, request, respMap);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
		logger.info("金信微金融--对接服务层--客户业务量表数据重新导入--服务结束");
	}
}
