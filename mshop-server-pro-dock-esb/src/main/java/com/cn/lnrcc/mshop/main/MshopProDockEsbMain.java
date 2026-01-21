package com.cn.lnrcc.mshop.main;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDubbo(scanBasePackages = {
        "com.cn.lnrcc.mshop.dock.esb.*"})
@ComponentScan(basePackages = {
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
public class MshopProDockEsbMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopProDockEsbMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-pro-dock-esb-start");
            SpringApplication.run(MshopProDockEsbMain.class, args);
            logger.info("启动mshop-server-pro-dock-esb-success");
            logger.debug("启动mshop-server-pro-dock-esb-debug");
            logger.error("启动mshop-server-pro-dock-esb-error");
            logger.trace("启动mshop-server-pro-dock-esb-trace");
            logger.warn("启动mshop-server-pro-dock-esb-warn");
            logger.info("启动mshop-server-pro-dock-esb-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-pro-dock-esb-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-pro-dock-esb-failure", e);
        }
    }
}
