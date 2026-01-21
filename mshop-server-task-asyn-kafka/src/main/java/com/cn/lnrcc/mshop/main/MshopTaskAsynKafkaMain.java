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
		"com.cn.lnrcc.mshop.task.asyn.kafka",
		"com.cn.lnrcc.mshop.interceptor",
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
@EnableScheduling //开启定时任务
@EnableAsync //开启异步任务
public class MshopTaskAsynKafkaMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopTaskAsynKafkaMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-task-asyn-kafka-start");
            SpringApplication.run(MshopTaskAsynKafkaMain.class, args);
            logger.info("启动mshop-server-task-asyn-kafka-success");
            logger.debug("启动mshop-server-task-asyn-kafka-debug");
            logger.error("启动mshop-server-task-asyn-kafka-error");
            logger.trace("启动mshop-server-task-asyn-kafka-trace");
            logger.warn("启动mshop-server-task-asyn-kafka-warn");
            logger.info("启动mshop-server-task-asyn-kafka-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-task-asyn-kafka-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-task-asyn-kafka-failure", e);
        }
    }
}
