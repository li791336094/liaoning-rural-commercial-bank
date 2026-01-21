package com.cn.lnrcc.mshop.main;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDubbo(scanBasePackages = {
        "com.cn.lnrcc.mshop.plug.kafka"})
@ComponentScan(basePackages = {
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
public class MshopProPlugKafkaMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopProPlugKafkaMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-pro-plug-kafka-start");
            SpringApplication.run(MshopProPlugKafkaMain.class, args);
            logger.info("启动mshop-server-pro-plug-kafka-success");
            logger.debug("启动mshop-server-pro-plug-kafka-debug");
            logger.error("启动mshop-server-pro-plug-kafka-error");
            logger.trace("启动mshop-server-pro-plug-kafka-trace");
            logger.warn("启动mshop-server-pro-plug-kafka-warn");
            logger.info("启动mshop-server-pro-plug-kafka-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-pro-plug-kafka-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-pro-plug-kafka-failure", e);
        }
    }
}
