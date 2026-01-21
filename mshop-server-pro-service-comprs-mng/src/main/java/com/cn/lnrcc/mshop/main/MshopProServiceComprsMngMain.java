package com.cn.lnrcc.mshop.main;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDubbo(scanBasePackages = {
        "com.cn.lnrcc.mshop.service.comprs.mng"})
@ComponentScan(basePackages = {
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
public class MshopProServiceComprsMngMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopProServiceComprsMngMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-pro-service-comprs-mng-start");
            SpringApplication.run(MshopProServiceComprsMngMain.class, args);
            logger.info("启动mshop-server-pro-service-comprs-mng-success");
            logger.debug("启动mshop-server-pro-service-comprs-mng-debug");
            logger.error("启动mshop-server-pro-service-comprs-mng-error");
            logger.trace("启动mshop-server-pro-service-comprs-mng-trace");
            logger.warn("启动mshop-server-pro-service-comprs-mng-warn");
            logger.info("启动mshop-server-pro-service-comprs-mng-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-pro-service-comprs-mng-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-pro-service-comprs-mng-failure", e);
        }
    }
}
