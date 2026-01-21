package com.cn.lnrcc.mshop.main;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableDubbo
@ComponentScan(basePackages = {
//		"com.cn.lnrcc.mshop.main",
		"com.cn.lnrcc.mshop.task",
		"com.cn.lnrcc.mshop.interceptor",
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
@EnableScheduling //开启定时任务
@EnableAsync //开启异步任务
public class MshopTaskAsynMngMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopTaskAsynMngMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-task-asyn-mng-start");
            SpringApplication.run(MshopTaskAsynMngMain.class, args);
            logger.info("启动mshop-server-task-asyn-mng-success");
            logger.debug("启动mshop-server-task-asyn-mng-debug");
            logger.error("启动mshop-server-task-asyn-mng-error");
            logger.trace("启动mshop-server-task-asyn-mng-trace");
            logger.warn("启动mshop-server-task-asyn-mng-warn");
            logger.info("启动mshop-server-task-asyn-mng-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-task-asyn-mng-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-task-asyn-mng-failure", e);
        }
    }
}
