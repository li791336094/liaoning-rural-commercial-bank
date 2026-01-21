package com.cn.lnrcc.mshop.interceptor;

import java.io.PrintWriter;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import com.cn.lnrcc.framework.common.BaseConst;
import com.cn.lnrcc.utils.Base;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.union.pay.SDKUtil;
import com.cn.lnrcc.utils.xml.XmlUtil;

public class BaseInterceptor extends Base implements HandlerInterceptor {
	
	private final static Logger logger = LoggerFactory.getLogger(BaseInterceptor.class);

    /** 请求参数头-json */
    private final String CONTENT_TYPE_JSON = "application/json";
    /** 请求参数头-xml */
    private final String CONTENT_TYPE_XML = "application/xml";
    private final String CONTENT_TYPE_XML_2 = "text/xml";
    /** 请求参数头-key-value */
    private final String CONTENT_TYPE_KEY_VALUE = "application/key-value";
    private final String CONTENT_TYPE_KEY_VALUE_2 = "application/x-www-form-urlencoded";
    /** 请求参编码-UTF-8 */
    private final String CHARACTER_ENCODING_UTF8 = "UTF-8";
	private String returnCode = "returnCode";
	private String returnMessage = "returnMessage";
    
	/**
	 * @微服务消费者拦截器业务请求前
	 * @在业务处理器处理请求之前被调用。
	 * @预处理，可以进行编码、安全控制、权限校验等处理；
	 */
	public boolean preHandle(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object handler)
        throws Exception {
        MDC.put("traceid", super.getLogNo32());
    	logger.debug("消费者拦截器业务请求前开始");
    	// 获取请求接口
		HandlerMethod handlerMethod = (HandlerMethod) handler;
		String classId = handlerMethod.getBeanType().getSimpleName();
		String methodId = handlerMethod.getMethod().getName();
        MDC.put("classId", classId);
        MDC.put("methodId", methodId);
    	logger.info("业务请求URL:" + httpServletRequest.getRequestURL() + "--classId:" + classId + "--methodId:" + methodId);
    	logger.debug("消费者拦截器业务请求前结束");
        return true;
    }

	/**
	 * @微服务消费者拦截器业务请求后
	 * @在业务处理器处理请求执行完成后，生成视图之前执行。
	 * @后处理（调用了Service并返回ModelAndView，但未进行页面渲染），有机会修改ModelAndView （这个博主就基本不怎么用了）；
	 */
	public boolean postHandle(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object handler)
        throws Exception {
    	logger.debug("消费者拦截器业务请求后开始");
    	logger.debug("消费者拦截器业务请求后结束");
        return true;
    }

	/**
	 * @微服务消费者拦截器完全处理完请求后
	 * @在DispatcherServlet完全处理完请求后被调用，可用于清理资源等。
	 * @返回处理（已经渲染了页面）；
	 */
	public boolean afterCompletion(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object handler)
        throws Exception {
    	logger.debug("消费者拦截器完全处理完请求后开始");
    	logger.debug("消费者拦截器完全处理完请求后结束");
        return true;
    }
    
	/**
	 * @获取Header信息
	 * @param request 请求报文
	 * @param headerName 名称
	 * @param clazz 指定返回类型
	 * @throws Exception
	 */
    protected Object getHeader(HttpServletRequest request, String headerName, Class<?> clazz) throws Exception {
        String signInfo = request.getHeader(headerName);
    	logger.debug("获取Header信息--key:" + headerName + "--value:" + signInfo);
    	// 解析请求签名信息
    	return JsonUtil.jsonToObject(signInfo, clazz);
    }
    
    /**
     * @解析请求参数
     * @param request
     * @return
     * @throws Exception
     */
	protected Map<String, Object> requestToMap(HttpServletRequest request) throws Exception {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        String contentType = request.getContentType();
        String encoding = request.getCharacterEncoding();
        if (super.isEmpty(contentType) || super.isEmpty(encoding)) {
        	logger.info("URL:" + request.getRequestURI() + "，请求报文头格式" + contentType + "不正确！" + "，请求编码格式" + encoding + "不正确！");
        } else if (contentType.toLowerCase().indexOf(CONTENT_TYPE_JSON) > -1) {
        	resultMap = requestToJsonToMap(request);
        } else if (contentType.toLowerCase().indexOf(CONTENT_TYPE_XML) > -1 
        		|| contentType.toLowerCase().indexOf(CONTENT_TYPE_XML_2) > -1) {
        	resultMap = requestToXmlToMap(request);
        } else if (contentType.toLowerCase().indexOf(CONTENT_TYPE_KEY_VALUE) > -1
        		|| contentType.toLowerCase().indexOf(CONTENT_TYPE_KEY_VALUE_2) > -1) {
        	resultMap = requestToKeyValueToMap(request);
        } else {
        	logger.info("URL:" + request.getRequestURI() + "，请求报文头格式" + contentType + "不正确！" + "，请求编码格式" + encoding + "不正确！");
        }
        return resultMap;
	}

    /**
     * @解析请求参数--Header
     * @报文体为文件流水，需要将其他参数设置到headerInfo中，在headerType设置报文格式，headerEncoding设置编码格式
     * @param request
     * @return
     * @throws Exception
     */
	@SuppressWarnings("unchecked")
	protected Map<String, Object> requestToMapHeader(HttpServletRequest request) throws Exception {
        Map<String, Object> resultMap = new HashMap<String, Object>();
		String contentType = request.getHeader("headerType");
		String encoding = request.getHeader("headerEncoding");
		String headerInfo = request.getHeader("headerInfo");
		logger.info("URL:" + request.getRequestURI() + "--请求报文头格式:" + contentType + "--请求编码格式:" + encoding + "--报文内容:" + headerInfo);
        if (contentType.toLowerCase().indexOf(CONTENT_TYPE_JSON) > -1) {
        	resultMap = (Map<String, Object>) JsonUtil.jsonToObject(headerInfo, Map.class);
        } else if (contentType.toLowerCase().indexOf(CONTENT_TYPE_XML) > -1 
        		|| contentType.toLowerCase().indexOf(CONTENT_TYPE_XML_2) > -1) {
        	resultMap = (Map<String, Object>) XmlUtil.xmlToMap(headerInfo, encoding);
        } else if (contentType.toLowerCase().indexOf(CONTENT_TYPE_KEY_VALUE) > -1
        		|| contentType.toLowerCase().indexOf(CONTENT_TYPE_KEY_VALUE_2) > -1) {
        	resultMap = SDKUtil.parseQString(headerInfo);
        } else {
        	resultMap = (Map<String, Object>) JsonUtil.jsonToObject(headerInfo, Map.class);
        }
        return resultMap;
	}
	
	/**
     * @返回操作-返回成功信息
     * @param response
     * @param request
     * @param content
     */
	protected void responseCommitSuccess(HttpServletResponse response, HttpServletRequest request, Map<String, Object> resultMap) {
    	this.setResponseHeader(response, request);
        this.writeResponse(response, resultMap);
    }
	
	/**
     * @返回操作-返回失败信息
     * @param response
     * @param request
     */
	protected void responseCommitErrorSession(HttpServletResponse response, HttpServletRequest request) {
    	this.setResponseHeader(response, request);
        Map<String, Object> resultMap = new HashMap<String, Object>();
        resultMap.put(returnCode, BaseConst.RETURN_CODE_1000000004);
        resultMap.put(returnMessage, BaseConst.RETURN_MSG_1000000017);
		this.writeResponse(response, resultMap);
    }
	
	/**
     * @返回操作-返回失败信息
     * @param response
     * @param request
     */
	protected void responseCommitError(HttpServletResponse response, HttpServletRequest request, String msg) {
    	this.setResponseHeader(response, request);
        Map<String, Object> resultMap = new HashMap<String, Object>();
        resultMap.put(returnCode, BaseConst.RETURN_CODE_1);
        resultMap.put(returnMessage, msg);
		this.writeResponse(response, resultMap);
    }
	
	/**
     * @返回操作-返回失败信息
     * @param response
     * @param request
     */
	protected void responseCommitErrorSign(HttpServletResponse response, HttpServletRequest request, String msg) {
    	this.setResponseHeader(response, request);
        Map<String, Object> resultMap = new HashMap<String, Object>();
        resultMap.put(returnCode, BaseConst.RETURN_CODE_3);
        resultMap.put(returnMessage, msg);
		this.writeResponse(response, resultMap);
    }
	
	/**
     * @返回操作-返回失败信息
     * @param response
     * @param request
     */
	protected void responseCommitErrorSession(HttpServletResponse response, HttpServletRequest request, String msg) {
    	this.setResponseHeader(response, request);
        Map<String, Object> resultMap = new HashMap<String, Object>();
        resultMap.put(returnCode, BaseConst.RETURN_CODE_4);
        resultMap.put(returnMessage, msg);
		this.writeResponse(response, resultMap);
    }
    
    protected void setReturn(String returnCode, String returnMessage) {
    	this.returnCode = returnCode;
    	this.returnMessage = returnMessage;
    }

    /**
     * @设置响应参数报文头-默认json，utf-8
     * @param response
     * @param request
     */
	private void setResponseHeader(HttpServletResponse response, HttpServletRequest request) {
        String contentType = request.getContentType();
        if (super.isEmpty(contentType)) {
        	response.setContentType(CONTENT_TYPE_JSON);
        } else {
        	response.setContentType(request.getContentType());
        }
        String characterEncoding = request.getCharacterEncoding();
        if (super.isEmpty(characterEncoding)) {
        	response.setContentType(CHARACTER_ENCODING_UTF8);
        } else {
        	response.setCharacterEncoding(request.getCharacterEncoding());
        }
    }
    
    /**
     * @写入Response返回响应报文
     * @param response 返回
     * @param tokenId 请求唯一标识
     * @param content 响应报文
     */
    private void writeResponse(HttpServletResponse response, Map<String, Object> obj) {
        PrintWriter out = null;
        try {
        	String content = "";
            String contentType = response.getContentType();
            if (contentType.toLowerCase().indexOf(CONTENT_TYPE_JSON) > -1) {
            	content = JsonUtil.mapToJson(obj);
            } else if (contentType.toLowerCase().indexOf(CONTENT_TYPE_XML) > -1
            		|| contentType.toLowerCase().indexOf(CONTENT_TYPE_XML_2) > -1) {
            	content = XmlUtil.mapToXml(obj, response.getCharacterEncoding());
            } else if (contentType.toLowerCase().indexOf(CONTENT_TYPE_KEY_VALUE) > -1
            		|| contentType.toLowerCase().indexOf(CONTENT_TYPE_KEY_VALUE_2) > -1) {
            	content = SDKUtil.getRequestURLEncodeParamString(obj, response.getCharacterEncoding());
            }
            logger.info("响应报文:" + content);
            out = response.getWriter();
            out.write(content);
        } catch (Exception e) {
        	logger.error(e.getMessage(), e);
        	e.printStackTrace();
        } finally {
            if (out != null) {
                out.flush();
                out.close();
            }
            logger.info("响应报文成功");
        }
    }

	/**
	 * @解析请求参数-JSON请求
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private Map<String, Object> requestToJsonToMap(HttpServletRequest request) throws Exception {
        Map<String, Object> resultMap = new HashMap<String, Object>();
    	String json = super.insToStr(request.getInputStream(), request.getCharacterEncoding());
    	if (super.isNotEmpty(json)) {
        	resultMap = (Map<String, Object>) JsonUtil.jsonToObject(json, Map.class);
    	}
        logger.info("URL:" + request.getRequestURI() + "，请求Json报文:" + json);
        return resultMap;
	}

	/**
	 * @解析请求参数-XML请求
	 * @param request
	 * @return
	 * @throws Exception
	 */
	private Map<String, Object> requestToXmlToMap(HttpServletRequest request) throws Exception {
        Map<String, Object> resultMap = new HashMap<String, Object>();
    	String xml = super.insToStr(request.getInputStream(), request.getCharacterEncoding());
    	if (super.isNotEmpty(xml)) {
        	resultMap = (Map<String, Object>) XmlUtil.xmlToMap(xml, request.getCharacterEncoding());
    	}
        logger.info("URL:" + request.getRequestURI() + "，请求Xml报文:" + xml);
        return resultMap;
	}

	/**
	 * @解析请求参数-KeyValue请求
	 * @param request
	 * @return
	 * @throws Exception
	 */
	private Map<String, Object> requestToKeyValueToMap(HttpServletRequest request) throws Exception {
        Map<String, Object> resultMap = new HashMap<String, Object>();
		Enumeration<?> temp = request.getParameterNames();
		if (null != temp) {
			while (temp.hasMoreElements()) {
				String en = (String) temp.nextElement();
				String value = request.getParameter(en);
				resultMap.put(en, value);
				// 在报文上送时，如果字段的值为空，则不上送<下面的处理为在获取所有参数数据时，判断若值为空，则删除这个字段>
				if (resultMap.get(en) == null || "".equals(resultMap.get(en))) {
					// System.out.println("======为空的字段名===="+en);
					resultMap.remove(en);
				}
			}
	        logger.info("URL:" + request.getRequestURI() + "，请求KeyValue报文:" + temp.toString());
		}
        return resultMap;
	}
}
