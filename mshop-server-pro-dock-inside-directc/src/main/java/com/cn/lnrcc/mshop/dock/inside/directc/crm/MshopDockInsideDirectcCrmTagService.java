package com.cn.lnrcc.mshop.dock.inside.directc.crm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--内部直连--crm--查询--服务类
 * @author 包洪利
 * @ jiang66 2022-08-29 初版更新  根据客户手机号或者证件号查询客户标签接口  querycustlabel
 */
@Service(interfaceClass = MshopDockInsideDirectcCrmTagInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcCrmTagService extends MshopDockInsideDirectcCrmCommonService implements MshopDockInsideDirectcCrmTagInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcCrmTagService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * @author 牟林
     * @调用crm--客户自定义标签查询
     * @param mpParam 金信微金融--对接服务层--内部直连--crm--客户签约查询--请求--实体
     *                {nonceStr:随机字符串；pageNo：页号；pageSize:页件数；custId：客户Id}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     * @throws Exception
     */
    public Map<String, Object> custCustomTagQuery(Map<String, Object> mpParam) throws Exception {
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--业务开始");
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // 客户经理柜员号
        String custMngTellerNo = (String) mpParam.get("custMngTellerNo");
        // 页号
        String pageNo = (String) mpParam.get("pageNo");
        // 页件数
        String pageSize = (String) mpParam.get("pageSize");
        // 客户id
        String custId = (String) mpParam.get("custId");

		Map<String, Object> mpHeader = super.getHeadInfo(custMngTellerNo);

		String paramInfo = "page=" + pageNo + "&size=" + pageSize;
        Map<String, Object> mpCondition = new HashMap<String, Object>();
        mpCondition.put("labelName", "");
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--列表查询--请求--实体--请求");
        String respCrmListQuery = LnrccHttpUtil.sendHttpGet(super.getUrlAndParam(dockInsideDirectcConfig.getHttpCrmUrl() + dockInsideDirectcConfig.getHttpCrmListQuery(),
        		paramInfo, super.getCondition(mpCondition)), 
        		dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpTimeOut(), mpHeader);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--列表查询--应答--实体--应答报文:" + respCrmListQuery);
        if (super.isEmpty(respCrmListQuery)) {
        	logger.error("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--列表查询--返回为空");
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
            return mpResp;
        }
        Map<String, Object> mpCrmListQuery = JsonUtil.jsonToMap(respCrmListQuery);
        // 请求码，0成功，其余失败
//        double codeCrmListQuery = (Double) mpCrmListQuery.get("code");
        String codeCrmListQuery = (String) mpCrmListQuery.get("code");
//        if (codeCrmListQuery != 0) {
        if ("0".equals(codeCrmListQuery)) {
        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--列表查询--返回状态异常");
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
            return mpResp;
        }
        
        List<Map<String, Object>> lstCrmListQueryData = (List<Map<String, Object>>) mpCrmListQuery.get("data");
        if (lstCrmListQueryData == null || lstCrmListQueryData.size() == 0) {
        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--列表查询--自定义标签列表为空");
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
            return mpResp;
        }
        
        mpCondition = new HashMap<String, Object>();
        mpCondition.put("custId", custId);
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--自定义标签列表查询--请求--实体--请求");
        String respCrmCustomTagListQuery = LnrccHttpUtil.sendHttpGet(super.getUrlAndParam(dockInsideDirectcConfig.getHttpCrmUrl() + dockInsideDirectcConfig.getHttpCrmCustomTagListQuery(),
        			paramInfo, super.getCondition(mpCondition)),
        		dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpTimeOut(), mpHeader);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--自定义标签列表查询--应答--实体--应答报文:" + respCrmCustomTagListQuery);

        Map<String, Object> mpTagId = new HashMap<String, Object>();
        if (super.isEmpty(respCrmCustomTagListQuery)) {
        	logger.error("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--自定义标签列表查询--返回为空");
        } else {
	        Map<String, Object> mpCrmCustomTagListQuery = JsonUtil.jsonToMap(respCrmCustomTagListQuery);
	        // 请求码，0成功，其余失败
//	        double codeCrmCustomTagListQuery = (Double) mpCrmCustomTagListQuery.get("code");
			String codeCrmCustomTagListQuery = (String) mpCrmCustomTagListQuery.get("code");
//	        if (codeCrmCustomTagListQuery == 0) {
	        if ("0".equals(codeCrmCustomTagListQuery)) {
	            List<Map<String, Object>> lstCrmCustomTagListQueryData = (List<Map<String, Object>>) mpCrmCustomTagListQuery.get("data");
	            // 对全量标签进行标定
	            for (Map<String, Object> custTagMap2 : lstCrmCustomTagListQueryData) {
	            	mpTagId.put((String) custTagMap2.get("labelId"), "");
	            }
	        } else {
	        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--自定义标签列表查询--客户没有自定义标签");
	        }
        }

        // 标签列表
        List<Map<String, Object>> customTagList = new ArrayList<Map<String, Object>>();
		for (Map<String, Object> custTagMap1 : lstCrmListQueryData) {
        	Map<String, Object> mpProduct = new HashMap<String, Object>();
			mpProduct.put("tagId", (String) custTagMap1.get("id"));
			mpProduct.put("tagName", (String) custTagMap1.get("labelName"));
			// 判断是否选中 1-已选  2-未选
			if (mpTagId.containsKey((String)custTagMap1.get("id"))) {
				mpProduct.put("tagStatus", "1");
			} else {
				mpProduct.put("tagStatus", "0");
			}
			customTagList.add(mpProduct);
		}
        
        // 返回自定义标签总数
        mpResp.put("customTagTotalCount", String.valueOf(customTagList.size()));
        // 返回标签列表
        mpResp.put("customTagList", customTagList);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签查询--业务结束");
        return mpResp;
    }
    
    /**
     * @调用crm--客户自定义标签修改
     * @param mpParam 金信微金融--对接服务层--内部直连--crm--客户签约查询--请求--实体
     *                {nonceStr:随机字符串；custId：客户Id；tagIdGroup：标签Id组}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     * @throws Exception
     */
    public Map<String, Object> custCustomTagModify(Map<String, Object> mpParam) throws Exception {
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改--业务开始");
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // 客户经理柜员号
        String custMngTellerNo = (String) mpParam.get("custMngTellerNo");
        // 页号
        String pageNo = (String) mpParam.get("pageNo");
        // 页件数
        String pageSize = (String) mpParam.get("pageSize");
        // 客户id
        String custId = (String) mpParam.get("custId");
        // 标签ID组
        String tagIdGroup = (String) mpParam.get("tagIdGroup");

		Map<String, Object> mpHeader = super.getHeadInfo(custMngTellerNo);
		String paramInfo = "page=" + pageNo + "&size=" + pageSize;
        Map<String, Object> mpCondition = new HashMap<String, Object>();
        mpCondition.put("custId", custId);
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改--自定义标签列表查询--请求--实体--请求");
        String respCrmCustomTagListQuery = LnrccHttpUtil.sendHttpGet(super.getUrlAndParam(dockInsideDirectcConfig.getHttpCrmUrl() + dockInsideDirectcConfig.getHttpCrmCustomTagListQuery(),
        			paramInfo, super.getCondition(mpCondition)),
        		dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpTimeOut(), mpHeader);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改--自定义标签列表查询--应答--实体--应答报文:" + respCrmCustomTagListQuery);
        if (super.isEmpty(respCrmCustomTagListQuery)) {
        	logger.error("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改--自定义标签列表查询--返回为空");
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
            return mpResp;
        }
        Map<String, Object> mpCrmCustomTagListQuery = JsonUtil.jsonToMap(respCrmCustomTagListQuery);
        Map<String, Object> mpCustTagId = new HashMap<String, Object>();
        // 请求码，0成功，其余失败
//        double codeCrmCustomTagListQuery = (Double) mpCrmCustomTagListQuery.get("code");
		String codeCrmCustomTagListQuery = (String) mpCrmCustomTagListQuery.get("code");
        List<Map<String, Object>> lstCrmCustomTagListQueryData = null;
//        if (codeCrmCustomTagListQuery == 0) {
        if ("0".equals(codeCrmCustomTagListQuery)) {
            lstCrmCustomTagListQueryData = (List<Map<String, Object>>) mpCrmCustomTagListQuery.get("data");
            // 对全量标签进行标定
            for (Map<String, Object> custTagMap : lstCrmCustomTagListQueryData) {
            	mpCustTagId.put((String) custTagMap.get("labelId"), "");
            }
        } else {
        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改--自定义标签列表查询--客户没有自定义标签");
        }
        int delTotal = 0;
        int delS = 0;
        int delF = 0;
        int addTotal = 0;
        int addS = 0;
        int addF = 0;
        if (super.isEmpty(tagIdGroup)) {
        	if (lstCrmCustomTagListQueryData != null && lstCrmCustomTagListQueryData.size() > 0) {
	            //step2.2 对标签删除
	            for (Map<String, Object> custTagMap : lstCrmCustomTagListQueryData) {
			        delTotal = delTotal + 1;
			        String delReqJson = (String) custTagMap.get("id");
			    	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--请求--实体--请求报文:" + delReqJson);
			    	String respCrmDelCustTag = LnrccHttpUtil.sendHttp(dockInsideDirectcConfig.getHttpCrmUrl() + dockInsideDirectcConfig.getHttpCrmDelCustTag(), 
			    			delReqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpTimeOut(), null, mpHeader);
			        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--应答--实体--应答内容:" + respCrmDelCustTag);
			        if (super.isEmpty(respCrmDelCustTag)) {
			        	delF = delF + 1;
			        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--返回为空-删除失败");
			        	continue;
			        }
			        Map<String, Object> mpCrmDelCustTag = JsonUtil.jsonToMap(respCrmDelCustTag);
			        // 请求码，0成功，其余失败
//			        double codeCrmDelCustTag = (Double) mpCrmDelCustTag.get("code");
					String codeCrmDelCustTag = (String) mpCrmDelCustTag.get("code");
//			        if (codeCrmDelCustTag == 0) {
			        if ("0".equals(codeCrmDelCustTag)) {
			        	delS = delS + 1;
			        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--成功");
			        } else {
			        	delF = delF + 1;
			        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--失败");
			        }
	            }
        	}

        } else {
            Map<String, Object> mpCurrentTagId = new HashMap<String, Object>();
	        String[] tagIdGroupN = (String[]) JsonUtil.jsonToObject(tagIdGroup, String[].class);
	        for (String tagId : tagIdGroupN) {
				if (!mpCustTagId.containsKey(tagId)) {
					addTotal = addTotal + 1;
					mpCondition.put("labelId", tagId);
			        String instReqJson = JsonUtil.mapToJson(mpCondition);
					logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---给客户绑定标签--请求--实体--请求报文:" + instReqJson);
			        String respCrmCustBindFixTag = LnrccHttpUtil.sendHttp(dockInsideDirectcConfig.getHttpCrmUrl() + dockInsideDirectcConfig.getHttpCrmCustBindFixTag(), 
			        		instReqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpTimeOut(), null, mpHeader);
					logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---给客户绑定标签--应答--实体--应答内容: " + respCrmCustBindFixTag);
					mpCondition.remove("labelId");
			        if (super.isEmpty(respCrmCustBindFixTag)) {
			        	addF = addF + 1;
			        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---给客户绑定标签--返回为空-新增失败");
			        	continue;
			        }
			        Map<String, Object> mpCrmCustBindFixTag = JsonUtil.jsonToMap(respCrmCustBindFixTag);
			        // 请求码，0成功，其余失败
//			        double codeCrmCustBindFixTag = (Double) mpCrmCustBindFixTag.get("code");
					String codeCrmCustBindFixTag = (String) mpCrmCustBindFixTag.get("code");
//			        if (codeCrmCustBindFixTag == 0) {
			        if ("0".equals(codeCrmCustBindFixTag)) {
			        	addS = addS + 1;
			        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---给客户绑定标签--成功");
			        } else {
			        	addF = addF + 1;
			        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---给客户绑定标签--失败");
			        }
				}
				mpCurrentTagId.put(tagId, "");
	        }
        	if (lstCrmCustomTagListQueryData != null && lstCrmCustomTagListQueryData.size() > 0) {
		        for (Map<String, Object> custTagMap : lstCrmCustomTagListQueryData) {
		        	String tagId = (String) custTagMap.get("labelId");
		        	if (!mpCurrentTagId.containsKey(tagId)) {
				        delTotal = delTotal + 1;
				        String delReqJson = (String) custTagMap.get("id");
				    	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--请求--实体--请求报文:" + delReqJson);
				    	String respCrmDelCustTag = LnrccHttpUtil.sendHttp(dockInsideDirectcConfig.getHttpCrmUrl() + dockInsideDirectcConfig.getHttpCrmDelCustTag(), 
				    			delReqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpTimeOut(), null, mpHeader);
				        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--应答--实体--应答内容:" + respCrmDelCustTag);
				        if (super.isEmpty(respCrmDelCustTag)) {
				        	delF = delF + 1;
				        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--返回为空-删除失败");
				        	continue;
				        }
				        Map<String, Object> mpCrmDelCustTag = JsonUtil.jsonToMap(respCrmDelCustTag);
				        // 请求码，0成功，其余失败
//				        double codeCrmDelCustTag = (Double) mpCrmDelCustTag.get("code");
						String codeCrmDelCustTag = (String) mpCrmDelCustTag.get("code");
//				        if (codeCrmDelCustTag == 0) {
				        if ("0".equals(codeCrmDelCustTag)) {
				        	delS = delS + 1;
				        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--成功");
				        } else {
				        	delF = delF + 1;
				        	logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---删除标签--失败");
				        }
		        	}
		        }
        	}
        }
        StringBuilder sbErrorMsg = new StringBuilder();
        if (addTotal != 0) {
        	sbErrorMsg.append("客户增加标签总数为:" + addTotal);
        	if (addS != 0) {
            	sbErrorMsg.append("，其中增加成功数为:" + addS);
        	}
        	if (addS != 0) {
            	sbErrorMsg.append("，增加失败数为:" + addF);
        	}
	        if (delTotal != 0) {
	        	sbErrorMsg.append(";客户删除标签总数为:" + delTotal);
	        	if (delS != 0) {
	            	sbErrorMsg.append("，其中删除成功数为:" + delS);
	        	}
	        	if (delF != 0) {
	            	sbErrorMsg.append("，删除失败数为:" + delF);
	        	}
	        }
        } else {
	        if (delTotal != 0) {
	        	sbErrorMsg.append("客户删除标签总数为:" + delTotal);
	        	if (delS != 0) {
	            	sbErrorMsg.append("，其中删除成功数为:" + delS);
	        	}
	        	if (delF != 0) {
	            	sbErrorMsg.append("，删除失败数为:" + delF);
	        	}
	        }
        }
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm系统--客户自定义标签修改---业务结束");
        return mpResp;
    }
    
}


