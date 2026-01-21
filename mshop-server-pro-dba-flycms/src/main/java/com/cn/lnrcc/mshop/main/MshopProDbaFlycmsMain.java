package com.cn.lnrcc.mshop.main;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan(basePackages = "com.cn.lnrcc.mshop.mapper.flycms")
@EnableDubbo(scanBasePackages = {
        "com.cn.lnrcc.mshop.dba.flycms"})
@ComponentScan(basePackages = {
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
public class MshopProDbaFlycmsMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopProDbaFlycmsMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-pro-dba-flycms-start");
            SpringApplication.run(MshopProDbaFlycmsMain.class, args);
            logger.info("启动mshop-server-pro-dba-flycms-success");
            logger.debug("启动mshop-server-pro-dba-flycms-debug");
            logger.error("启动mshop-server-pro-dba-flycms-error");
            logger.trace("启动mshop-server-pro-dba-flycms-trace");
            logger.warn("启动mshop-server-pro-dba-flycms-warn");
            logger.info("启动mshop-server-pro-dba-flycms-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-pro-dba-flycms-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-pro-dba-flycms-failure", e);
        }
    }
}
