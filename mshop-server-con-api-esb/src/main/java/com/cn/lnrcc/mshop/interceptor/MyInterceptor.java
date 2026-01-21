package com.cn.lnrcc.mshop.interceptor;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

@Configuration
@EnableWebMvc
@ComponentScan
public class MyInterceptor extends WebMvcConfigurerAdapter implements ApplicationContextAware {

	private final static Logger logger = LoggerFactory.getLogger(MyInterceptor.class);
	
	@Autowired
    private ApplicationContext applicationContext;
	
    @SuppressWarnings("deprecation")
	public MyInterceptor() {
        super();
    }

    @Bean
    public CommonInterceptor getCommonInterceptor() {
        return new CommonInterceptor();
    }
    
//    @Bean
//    public LoginInterceptor getLoginInterceptor() {
//        return new LoginInterceptor();
//    }
    
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

    /**
     * @注册拦截器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) { 
        // 拦截规则：除了login，其他都拦截判断
    	logger.info("注册拦截器业务开始");
    	List<String> lstAddPathPatterns = new ArrayList<String>();
    	lstAddPathPatterns.add("/**");
    	List<String> lstExcludePathPatterns = new ArrayList<String>();
//    	// 获取签名
//    	lstExcludePathPatterns.add("/web/mchnt/user/sign/getSign/");
//    	// 用户登陆
//    	lstExcludePathPatterns.add("/web/mchnt/user/auth/login/");
//    	// 用户验证
//    	lstExcludePathPatterns.add("/web/mchnt/user/auth/checkUser/");
//    	// 发送手机验证码
//    	lstExcludePathPatterns.add("/web/mchnt/user/auth/sendPhoneMessage/");
//    	// 图形验证码
//    	lstExcludePathPatterns.add("/web/mchnt/user/auth/drawVerCode/");
//    	// 忘记密码
//    	lstExcludePathPatterns.add("/web/mchnt/user/auth/forgetPassword/");
        registry.addInterceptor(getCommonInterceptor())
				.addPathPatterns(lstAddPathPatterns);
//        registry.addInterceptor(getLoginInterceptor())
//				.addPathPatterns(lstAddPathPatterns)
//				.excludePathPatterns(lstExcludePathPatterns);
        super.addInterceptors(registry);
    	logger.info("注册拦截器业务结束");
    }
}
