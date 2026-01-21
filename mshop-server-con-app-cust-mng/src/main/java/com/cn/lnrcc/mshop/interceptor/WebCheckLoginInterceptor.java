package com.cn.lnrcc.mshop.interceptor;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;

import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.AppCustMngConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

/**
 * @微服务消费者校验登录服务拦截器
 */
@Component
public class WebCheckLoginInterceptor extends BaseInterceptor {

	private final static Logger logger = LoggerFactory.getLogger(WebCheckLoginInterceptor.class);

	/** 金信微金融对接客户经理小程序模块参数配置类 */
	@Autowired
	private AppCustMngConfig appCustMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
	
	/**
	 * @微服务消费者校验登录服务拦截器
	 */
	public boolean preHandle(HttpServletRequest req, HttpServletResponse resp, Object handler)
        throws Exception {
    	logger.info("微服务消费者校验登录服务拦截器业务开始");
        Map<String, Object> mpResp = new HashMap<String, Object>();

        try {

        	String token = (String) super.getHeader(req, appCustMngConfig.getToken(), String.class);
			Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_MNG_SESSION_INFO_KEY + appCustMngConfig.getToken() + token);
			if (obj == null) {
                logger.error("微服务消费者校验登录服务拦截器业务--用户未登录，请登录后重试");
                Map<String, Object> mpBody = new HashMap<String, Object>();
                mpBody.put("errorCode", "BLEC0001");
                mpBody.put("errorMsg", "用户未登录，请登录后重试");
                mpResp.put("body", mpBody);
                super.responseCommitSuccess(resp, req, mpResp);
                return false;
			}
			cacheInterface.expire(RedisKeyConst.CON_APP_CUST_MNG_SESSION_INFO_KEY + appCustMngConfig.getToken() + token, 
					appCustMngConfig.getWebLoginTimeOut());
        } catch (Exception e) {
            logger.error("微服务消费者校验登录服务拦截器业务--系统异常--" + e.getMessage(), e);
            Map<String, Object> mpBody = new HashMap<String, Object>();
            mpBody.put("errorCode", "1");
            mpBody.put("errorMsg", "系统异常");
            mpResp.put("body", mpBody);
            super.responseCommitSuccess(resp, req, mpResp);
            return false;
        }
    	logger.info("微服务消费者校验登录服务拦截器业务结束");
        return true;
    }
	
    /**
     * @请求处理之后进行调用，但是在视图被渲染之前（Controller方法调用之后）
     */
    public void postHandle(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object handler, ModelAndView modelAndView) throws Exception {
    	super.postHandle(httpServletRequest, httpServletResponse, handler);
    }
    
    /**
     * @在整个请求结束之后被调用，也就是在DispatcherServlet 渲染了对应的视图之后执行
     * @（主要是用于进行资源清理工作）
     */
    public void afterCompletion(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object handler, Exception ex) throws Exception {
    	super.afterCompletion(httpServletRequest, httpServletResponse, handler);
    }
}
