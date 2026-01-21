package com.cn.lnrcc.mshop.main;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDubbo(scanBasePackages = {
        "com.cn.lnrcc.mshop.plug.kafka.oushu"})
@ComponentScan(basePackages = {
		"com.cn.lnrcc.mshop.config",
		"com.cn.lnrcc.mshop.filter"})
public class MshopProPlugKafkaOushuMain {

    private final static Logger logger = LoggerFactory.getLogger(MshopProPlugKafkaOushuMain.class);

    public static void main(String[] args) {
        try {
            logger.info("启动mshop-server-pro-plug-kafka-oushu-start");
            SpringApplication.run(MshopProPlugKafkaOushuMain.class, args);
            logger.info("启动mshop-server-pro-plug-kafka-oushu-success");
            logger.debug("启动mshop-server-pro-plug-kafka-oushu-debug");
            logger.error("启动mshop-server-pro-plug-kafka-oushu-error");
            logger.trace("启动mshop-server-pro-plug-kafka-oushu-trace");
            logger.warn("启动mshop-server-pro-plug-kafka-oushu-warn");
            logger.info("启动mshop-server-pro-plug-kafka-oushu-info");
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    logger.info("启动mshop-server-pro-plug-kafka-oushu-info--当前环境启动参数：" + args[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("启动mshop-server-pro-plug-kafka-oushu-failure", e);
        }
    }
}
