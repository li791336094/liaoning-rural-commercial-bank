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
		"com.cn.lnrcc.mshop.controller.test",
		"com.cn.lnrcc.mshop.interceptor",
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
public class MshopConApiTestMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopConApiTestMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-con-api-test-start");
            SpringApplication.run(MshopConApiTestMain.class, args);
            logger.info("启动mshop-server-con-api-test-success");
            logger.debug("启动mshop-server-con-api-test-debug");
            logger.error("启动mshop-server-con-api-test-error");
            logger.trace("启动mshop-server-con-api-test-trace");
            logger.warn("启动mshop-server-con-api-test-warn");
            logger.info("启动mshop-server-con-api-test-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-con-api-test-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-con-api-test-failure", e);
        }
    }
}
