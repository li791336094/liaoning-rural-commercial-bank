package com.cn.lnrcc.mshop.main;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDubbo(scanBasePackages = {"com.cn.lnrcc.mshop.plug.redis"})
@ComponentScan(basePackages = {"com.cn.lnrcc.mshop.config"})
public class MshopProPlugRedisMain {

	private final static Logger logger = LoggerFactory.getLogger(MshopProPlugRedisMain.class);

	public static void main(String[] args) {
		try {
			logger.info("启动mshop-server-provider-plug-redis-start");
		    SpringApplication.run(MshopProPlugRedisMain.class, args);
			logger.info("启动mshop-server-provider-plug-redis-success");
			logger.debug("启动mshop-server-provider-plug-redis-debug");
			logger.error("启动mshop-server-provider-plug-redis-error");
			logger.trace("启动mshop-server-provider-plug-redis-trace");
			logger.warn("启动mshop-server-provider-plug-redis-warn");
			logger.info("启动mshop-server-provider-plug-redis-info");
			if (args != null && args.length > 0) {
				for (int i = 0; i < args.length; i++) {
					logger.info("启动mshop-server-provider-plug-redis-info--当前环境启动参数：" + args[i]);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.info("启动mshop-server-provider-plug-redis-failure");
		}
	}

}
