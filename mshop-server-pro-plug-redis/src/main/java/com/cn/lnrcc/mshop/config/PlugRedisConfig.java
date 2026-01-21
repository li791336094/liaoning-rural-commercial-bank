package com.cn.lnrcc.mshop.config;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cn.lnrcc.utils.redis.Cache;
import com.cn.lnrcc.utils.redis.RedisCache;

import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.JedisSentinelPool;

/**
 * @插件层--辽宁农信插件层Redis缓存服务群模块配置
 * @author 包洪利
 */
@Configuration
public class PlugRedisConfig {
	
	private final static Logger logger = LoggerFactory.getLogger(PlugRedisConfig.class);
	
//    /** 业务层--辽宁农信插件层Redis缓存服务群模块配置 */
//    @Autowired
//    private PlugRedisConfig plugRedisConfig;

    volatile public Cache cache = null;

    /** 插件层--辽宁农信插件层Redis缓存服务群--服务模式--1-哨兵模式 2-哨兵集群模式 */
    @Value("${plug.redis.flag}")
    private int flag;

    /** 插件层--辽宁农信插件层Redis缓存服务群--服务名称 */
    @Value("${plug.redis.master}")
    private String master;

    /** 插件层--辽宁农信插件层Redis缓存服务群--服务地址 */
    @Value("${plug.redis.nodes}")
    private String nodes;

    /** 插件层--辽宁农信插件层Redis缓存服务群--连接池最大连接数（使用负值表示没有限制） */
    @Value("${plug.redis.max-active}")
    private int maxActive;

    /** 插件层--辽宁农信插件层Redis缓存服务群--连接池中的最大空闲连接 */
    @Value("${plug.redis.max-idle}")
    private int maxIdle;

    /** 插件层--辽宁农信插件层Redis缓存服务群--连接池中的最小空闲连接 */
    @Value("${plug.redis.min-idle}")
    private int minIdle;

    /** 插件层--辽宁农信插件层Redis缓存服务群--连接池最大阻塞等待时间（使用负值表示没有限制） */
    @Value("${plug.redis.max-wait}")
    private int maxWait;

    /** 插件层--辽宁农信插件层Redis缓存服务群--连接耗尽时是否阻塞, false报异常,ture阻塞直到超时, 默认true */
    @Value("${plug.redis.blockWhenExhausted}")
    private boolean blockWhenExhausted;

    /** 插件层--辽宁农信插件层Redis缓存服务群--未设置Redis缓存时间默认三天 单位秒 */
    @Value("${plug.redis.initTimeOut}")
    private int initTimeOut;

    /** 插件层--Redis插件--密码 */
    @Value("${plug.redis.password}")
    private String password;

    /**
     * @配置哨兵工厂
     * @return
     */
    public JedisSentinelPool getJedisSentinelPool() {
    	logger.info("配置哨兵工厂开始--nodes：" + nodes);
    	String[] nodeN = nodes.split(",");
    	Set<String> setNodes = new HashSet<String>();
    	if (nodeN != null) {
    		for (String node : nodeN) {
    			setNodes.add(node);
    		}
    	}
    	JedisSentinelPool pool = null;
    	if (pool == null) {
    		synchronized(this) {
    			if (pool == null) {
    		        JedisPoolConfig poolConfig = new JedisPoolConfig();
    			    //最大空闲连接数, 默认8个
    		        poolConfig.setMaxIdle(maxIdle);
    			    //最小空闲连接数, 默认0
    		        poolConfig.setMinIdle(minIdle);
    			    //最大连接数, 默认8个
    		        poolConfig.setMaxTotal(maxActive);
    			    //获取连接时的最大等待毫秒数(如果设置为阻塞时BlockWhenExhausted),如果超时就抛异常, 小于零:阻塞不确定的时间,  默认-1
    		        poolConfig.setMaxWaitMillis(maxWait);
    			    //在空闲时检查有效性, 默认false
    		        poolConfig.setTestWhileIdle(true);
    			    //在获取连接的时候检查有效性, 默认false
    		        poolConfig.setTestOnBorrow(true);
    			    //连接耗尽时是否阻塞, false报异常,ture阻塞直到超时, 默认true
    		        poolConfig.setBlockWhenExhausted(blockWhenExhausted);
    			    //是否启用后进先出, 默认true
    		        poolConfig.setLifo(true);
    		        
    			    //逐出连接的最小空闲时间 默认1800000毫秒(30分钟)
    			    poolConfig.setMinEvictableIdleTimeMillis(1800000);
    			    //每次逐出检查时 逐出的最大数目 如果为负数就是 : 1/abs(n), 默认3
    			    poolConfig.setNumTestsPerEvictionRun(3);
    			    //对象空闲多久后逐出, 当空闲时间>该值 且 空闲连接>最大空闲数 时直接逐出,不再根据MinEvictableIdleTimeMillis判断  (默认逐出策略)   
    			    poolConfig.setSoftMinEvictableIdleTimeMillis(1800000);
    			    //逐出扫描的时间间隔(毫秒) 如果为负数,则不运行逐出线程, 默认-1
    			    poolConfig.setTimeBetweenEvictionRunsMillis(-1);
    			    if (password == null || "".equals(password)) {
        			    pool =  new JedisSentinelPool(master, setNodes, poolConfig);
    			    } else {
        			    pool =  new JedisSentinelPool(master, setNodes, poolConfig, password);
    			    }
    			}
    		}
    	}
    	logger.info("配置哨兵工厂结束");
    	return pool;
    }

    /**
     * 配置哨兵集群工厂
     * @return
     */
    public Map<Integer, JedisSentinelPool> getJedisSentinelPoolCol() {
    	logger.info("配置哨兵集群工厂开始--nodes：" + nodes);
    	Map<Integer, JedisSentinelPool> mpJedisSentinelPool = new HashMap<Integer, JedisSentinelPool>();
    	String[] nodeCol = nodes.split("_");
    	if (nodeCol != null) {
    		Integer i = 0;
    		for (String nodeCol0 : nodeCol) {
    			if (nodeCol0 == null || "".equals(nodeCol0)) {
    				continue;
    			}
            	String[] nodeN = nodeCol0.split(",");
            	Set<String> setNodes = new HashSet<String>();
            	if (nodeN != null) {
            		for (String node : nodeN) {
            			setNodes.add(node);
            		}
            	}
            	JedisSentinelPool pool = null;
            	if (pool == null) {
            		synchronized(this) {
            			if (pool == null) {
            		        JedisPoolConfig poolConfig = new JedisPoolConfig();
            			    //最大空闲连接数, 默认8个
            		        poolConfig.setMaxIdle(maxIdle);
            			    //最小空闲连接数, 默认0
            		        poolConfig.setMinIdle(minIdle);
            			    //最大连接数, 默认8个
            		        poolConfig.setMaxTotal(maxActive);
            			    //获取连接时的最大等待毫秒数(如果设置为阻塞时BlockWhenExhausted),如果超时就抛异常, 小于零:阻塞不确定的时间,  默认-1
            		        poolConfig.setMaxWaitMillis(maxWait);
            			    //在空闲时检查有效性, 默认false
            		        poolConfig.setTestWhileIdle(true);
            			    //在获取连接的时候检查有效性, 默认false
            		        poolConfig.setTestOnBorrow(true);
            			    //连接耗尽时是否阻塞, false报异常,ture阻塞直到超时, 默认true
            		        poolConfig.setBlockWhenExhausted(blockWhenExhausted);
            			    //是否启用后进先出, 默认true
            		        poolConfig.setLifo(true);
            		        
            			    //逐出连接的最小空闲时间 默认1800000毫秒(30分钟)
            			    poolConfig.setMinEvictableIdleTimeMillis(1800000);
            			    //每次逐出检查时 逐出的最大数目 如果为负数就是 : 1/abs(n), 默认3
            			    poolConfig.setNumTestsPerEvictionRun(3);
            			    //对象空闲多久后逐出, 当空闲时间>该值 且 空闲连接>最大空闲数 时直接逐出,不再根据MinEvictableIdleTimeMillis判断  (默认逐出策略)   
            			    poolConfig.setSoftMinEvictableIdleTimeMillis(1800000);
            			    //逐出扫描的时间间隔(毫秒) 如果为负数,则不运行逐出线程, 默认-1
            			    poolConfig.setTimeBetweenEvictionRunsMillis(-1);
            			    if (password == null || "".equals(password)) {
                			    pool =  new JedisSentinelPool(master, setNodes, poolConfig);
            			    } else {
                			    pool =  new JedisSentinelPool(master, setNodes, poolConfig, password);
            			    }
            			}
            		}
            	}
            	if (pool != null) {
            		mpJedisSentinelPool.put(i, pool);
            		i = i + 1;
            	}
        	}
    	}
    	logger.info("配置哨兵集群工厂结束");
    	return mpJedisSentinelPool;
    }

    /** 
     * 初始化Redis缓存
     * @return
     */
    public RedisCache getRedisCache() {
    	logger.info("初始化Redis缓存开始");
        RedisCache redisCache = new RedisCache();
        // 1-哨兵模式 2-哨兵集群模式
        if (flag == 2) {
            redisCache.setSentinelPoolCol(this.getJedisSentinelPoolCol());
        } else {
            redisCache.setSentinelPool(this.getJedisSentinelPool());
        }
        redisCache.setInitTimeOut(initTimeOut);
    	logger.info("初始化Redis缓存结束");
        return redisCache;
    }

    @Bean
    public void getInstance() {
		logger.info("启动InitRedis-start");
        try {
            if (cache != null) {
            } else {
                // 创建实例之前可能会有一些准备性的耗时工作
                Thread.sleep(300);
                if (cache == null) {// 二次检查
                	cache = this.getRedisCache();
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
		logger.info("启动InitRedis-end");
    }

	public Cache getCache() {
		return this.cache;
	}

	public void setCache(Cache cache) {
		this.cache = cache;
	}
    
}
