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
		"com.cn.lnrcc.mshop.controller.app.cust.applet",
		"com.cn.lnrcc.mshop.interceptor",
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
public class MshopConAppCustAppletMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopConAppCustAppletMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-con-app-cust-applet-start");
            SpringApplication.run(MshopConAppCustAppletMain.class, args);
            logger.info("启动mshop-server-con-app-cust-applet-success");
            logger.debug("启动mshop-server-con-app-cust-applet-debug");
            logger.error("启动mshop-server-con-app-cust-applet-error");
            logger.trace("启动mshop-server-con-app-cust-applet-trace");
            logger.warn("启动mshop-server-con-app-cust-applet-warn");
            logger.info("启动mshop-server-con-app-cust-applet-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-con-app-cust-applet-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-con-app-cust-applet-failure", e);
        }
    }
}
