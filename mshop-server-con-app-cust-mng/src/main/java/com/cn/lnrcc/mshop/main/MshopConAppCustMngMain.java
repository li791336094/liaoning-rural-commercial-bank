package com.cn.lnrcc.mshop.main;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDubbo
@ComponentScan(basePackages = {
		"com.cn.lnrcc.mshop.controller.app.cust.mng",
		"com.cn.lnrcc.mshop.interceptor",
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
public class MshopConAppCustMngMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopConAppCustMngMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-con-app-cust-mng-start");
            SpringApplication.run(MshopConAppCustMngMain.class, args);
            logger.info("启动mshop-server-con-app-cust-mng-success");
            logger.debug("启动mshop-server-con-app-cust-mng-debug");
            logger.error("启动mshop-server-con-app-cust-mng-error");
            logger.trace("启动mshop-server-con-app-cust-mng-trace");
            logger.warn("启动mshop-server-con-app-cust-mng-warn");
            logger.info("启动mshop-server-con-app-cust-mng-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-con-app-cust-mng-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-con-app-cust-mng-failure", e);
        }
    }
}
