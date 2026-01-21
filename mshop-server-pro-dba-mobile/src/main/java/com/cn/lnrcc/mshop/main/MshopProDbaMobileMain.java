package com.cn.lnrcc.mshop.main;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan(basePackages = "com.cn.lnrcc.mshop.mapper")
@EnableDubbo(scanBasePackages = {
        "com.cn.lnrcc.mshop.dba"})
@ComponentScan(basePackages = {
		"com.cn.lnrcc.mshop",
		"com.cn.lnrcc.mshop"})
public class MshopProDbaMobileMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopProDbaMobileMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-pro-dba-mobile-start");
            SpringApplication.run(MshopProDbaMobileMain.class, args);
            logger.info("启动mshop-server-pro-dba-mobile-success");
            logger.debug("启动mshop-server-pro-dba-mobile-debug");
            logger.error("启动mshop-server-pro-dba-mobile-error");
            logger.trace("启动mshop-server-pro-dba-mobile-trace");
            logger.warn("启动mshop-server-pro-dba-mobile-warn");
            logger.info("启动mshop-server-pro-dba-mobile-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-pro-dba-mobile-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-pro-dba-mobile-failure", e);
        }
    }
}
