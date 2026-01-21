package com.cn.lnrcc.mshop.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;

import com.cn.lnrcc.framework.interceptor.BaseInterceptor;

@Component
public class CommonInterceptor extends BaseInterceptor {

	private final static Logger logger = LoggerFactory.getLogger(CommonInterceptor.class);
	
	/**
	 * @微服务消费者拦截器
	 */
	public boolean preHandle(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object handler)
        throws Exception {
		return super.preHandle(httpServletRequest, httpServletResponse, handler);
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
