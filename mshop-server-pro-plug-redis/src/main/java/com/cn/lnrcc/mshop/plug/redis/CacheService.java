package com.cn.lnrcc.mshop.plug.redis;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.config.PlugRedisConfig;
import com.cn.lnrcc.framework.service.BaseService;

@Service(interfaceClass = CacheInterface.class, timeout = 30000)
@Component
public class CacheService extends BaseService implements CacheInterface {
	
	private final static Logger logger = LoggerFactory.getLogger(CacheService.class);

    /** 业务层--辽宁农信插件层Redis缓存服务群模块配置 */
    @Autowired
    private PlugRedisConfig plugRedisConfig;
	/**
	 * @获取序列号
	 * @param key
	 * @return
	 */
	public String getSeq(String key) {
		try {
			if (!super.getDate().equals(this.get("seq:check:" + key))) {
				this.del("seq:info:" + key);
				this.set("seq:check:" + key, super.getDate(), 90000);
			}
			long i = this.incr("seq:info:" + key, 90000);
			return String.valueOf(i);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("获取序列号失败-" + e.getMessage(), e, e);
			return null;
		}
	}

	/**
	 * @校验请求重复-请求标识保留3天，交易日期为昨天、今天、明天
	 * @param nonceStr
	 * @return true:存在 false:不存在
	 */
	public boolean checkToken(String nonceStr) {
		try {
			if (super.isEmpty(nonceStr) && nonceStr.length() < 22) {
				logger.info("校验请求重复--随机字符串格式不正确！");
				return true;
			}
			String format = "yyyyMMdd";
			String yyyyMMdd = nonceStr.substring(0, 8);
			// 检验日期是否在允许范围内（昨天、今天、明天）
			if (super.compareDateD(yyyyMMdd, format)) {
				logger.info("校验请求重复--随机字符串中日期格式不正确！");
				return true;
			}
			Object checkToken = this.get(nonceStr);
			if (checkToken == null || "".equals(checkToken)) {
				this.set(nonceStr, nonceStr, 3600 * 72);
				return false;
			} else {
				logger.info("校验请求重复--请求重复！");
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("校验请求重复-" + e.getMessage());
			return true;
		}
	}
	
    /**
     * @键(key) --开始--TODO-------------------------------------------------------------------------------------------------
     * @Redis hash 是一个 string 类型的 field 和 value 的映射表，hash 特别适合用于存储对象。 
     * @Redis 中每个 hash 可以存储 2^32 - 1 键值对（40多亿）。 
     */
    /**
     * @键(key)
     * @Redis DEL 命令用于删除已存在的键。不存在的 key 会被忽略。 
     * @被删除 key 的数量。
     */
	public long del(String key) {
		logger.info("通过KEY删除数据业务");
		try {
			return plugRedisConfig.getCache().del(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过KEY删除数据业务" + e.getMessage());
			return 0;
		}
	}
	
    /**
     * @键(key)
     * @Redis DEL 命令用于删除已存在的键。不存在的 key 会被忽略。 
     * @被删除 key 的数量。
     */
	public long del(String... keys) {
		logger.info("通过KEYS删数据业务");
		try {
			return plugRedisConfig.getCache().del(keys);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过KEYS删数数据业务" + e.getMessage());
			return 0;
		}
	}
	
    /**
     * @键(key)
     * @Redis lock 设定同步锁 
     * @锁状态 true-锁成功 false-锁失败
     */
	public boolean lock(String key) {
		logger.info("通过KEY设定同步锁业务");
		try {
			return plugRedisConfig.getCache().lock(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过KEY设定同步锁业务" + e.getMessage());
			return false;
		}
	}
	
    /**
     * @键(key)
     * @Redis unlock 解除同步锁功能。 
     * @锁状态 true-解除成功 false-解除失败
     */
	public boolean unlock(String key) {
		logger.info("通过KEY解除同步锁业务");
		try {
			return plugRedisConfig.getCache().unlock(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过KEY解除同步锁业务" + e.getMessage());
			return false;
		}
	}
	
    /**
     * @键(key)
     * @Redis EXISTS 命令用于检查给定 key 是否存在。
     * @若 key 存在返回 1 ，否则返回 0 。 
     * @return true-存在 false-不存在
     */
	public boolean exists(String key) {
		logger.info("通过KEY检查数据是否存在业务");
		try {
			return plugRedisConfig.getCache().exists(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过KEY检查数据是否存在业务" + e.getMessage());
			return false;
		}
	}
	
    /**
     * @键(key)
     * @Redis Expireat 命令用于以 UNIX 时间戳(unix timestamp)格式设置 key 的过期时间。key 过期后将不再可用。 
     * @设置成功返回 1 。 当 key 不存在或者不能为 key 设置过期时间时(比如在低于 2.1.3 版本的 Redis 中你尝试更新 key 的过期时间)返回 0 。
     * @param key 
     * @param seconds  秒
     * @return 0-失败 1-成功
     */
	public long expire(String key, int seconds) {
		logger.info("设值KEY过期时间-秒业务");
		try {
			return plugRedisConfig.getCache().expire(key, seconds);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("设值KEY过期时间-秒业务" + e.getMessage());
			return 0;
		}
	}
	
    /**
     * @键(key)
     * @Redis PEXPIRE 命令和 EXPIRE 命令的作用类似，但是它以毫秒为单位设置 key 的生存时间，而不像 EXPIRE 命令那样，以秒为单位。 
     * @设置成功，返回 1 key 不存在或设置失败，返回 0 
     * @param key 
     * @param milliseconds  毫秒
     * @return 0-失败 1-成功
     */
	public long pexpire(String key, long milliseconds) {
		logger.info("设值KEY过期时间-毫秒业务");
		try {
			return plugRedisConfig.getCache().pexpire(key, milliseconds);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("设值KEY过期时间-毫秒业务" + e.getMessage());
			return 0;
		}
	}
	
    /**
     * @键(key)
     * @Redis Keys 命令用于查找所有符合给定模式 pattern 的 key 。
     * @符合给定模式的 key 列表 (Array)。
     * @KEYS runoob*  KEYS *
     * @param pattern 
     */
	public Set<String> keys(String pattern) {
		logger.info("查找所有符合给定模式pattern的key业务");
		try {
			return plugRedisConfig.getCache().keys(pattern);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("查找所有符合给定模式pattern的key业务" + e.getMessage());
			return null;
		}
	}
	
    /**
     * @键(key)
     * @Redis PERSIST 命令用于移除给定 key 的过期时间，使得 key 永不过期。
     * @当过期时间移除成功时，返回 1 。 如果 key 不存在或 key 没有设置过期时间，返回 0 。 
     * @param key 
     * @return 0-失败 1-成功
     */
	public long persist(String key) {
		logger.info("移除给定key的过期时间业务");
		try {
			return plugRedisConfig.getCache().persist(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("移除给定key的过期时间业务" + e.getMessage());
			return 0;
		}
	}
	
    /**
     * @键(key)
     * @Redis Pttl 命令以毫秒为单位返回 key 的剩余过期时间。
     * @当 key 不存在时，返回 -2 。 当 key 存在但没有设置剩余生存时间时，返回 -1 。 否则，以毫秒为单位，返回 key 的剩余生存时间。
     * @param key 
     * @return -2-key不存在 -1-有设置剩余生存时间  剩余生存时间-毫秒为单位
     */
	public long pttl(String key) {
		logger.info("以毫秒为单位返回key的剩余过期时间业务");
		try {
			return plugRedisConfig.getCache().pttl(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("以毫秒为单位返回key的剩余过期时间业务" + e.getMessage());
			return 0;
		}
	}
	
    /**
     * @键(key)
     * @Redis TTL 命令以秒为单位返回 key 的剩余过期时间。 
     * @当 key 不存在时，返回 -2 。 当 key 存在但没有设置剩余生存时间时，返回 -1 。 否则，以秒为单位，返回 key 的剩余生存时间。
     * @param key 
     * @return -2-key不存在 -1-有设置剩余生存时间  剩余生存时间-毫秒为单位
     */
	public long ttl(String key) {
		logger.info("以秒为单位返回key的剩余过期时间业务");
		try {
			return plugRedisConfig.getCache().ttl(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("以秒为单位返回key的剩余过期时间业务" + e.getMessage());
			return 0;
		}
	}
	
    /**
     * @键(key)
     * @Redis Rename 命令用于修改 key 的名称 。
     * @改名成功时提示 OK ，失败时候返回一个错误。 
     * @当 OLD_KEY_NAME 和 NEW_KEY_NAME 相同，或者 OLD_KEY_NAME 不存在时，返回一个错误。 
     * @当 NEW_KEY_NAME 已经存在时， RENAME 命令将覆盖旧值。 
     * @param oldkey 修改前
     * @param newkey 修改后
     * @return OK-成功 具体错误-失败
     */
	public String rename(String oldkey, String newkey) {
		logger.info("命令用于修改key的名称业务");
		try {
			return plugRedisConfig.getCache().rename(oldkey, newkey);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("命令用于修改key的名称业务" + e.getMessage());
			return null;
		}
	}
	
    /**
     * @键(key)
     * @Redis Renamenx 命令用于在新的 key 不存在时修改 key 的名称 。
     * @修改成功时，返回 1 。 如果 NEW_KEY_NAME 已经存在，返回 0 。 
     * @param oldkey 修改前
     * @param newkey 修改后
     * @return 1-成功 0-失败
     */
	public long renamenx(String oldkey, String newkey) {
		logger.info("命令用于修改key的名称业务");
		try {
			return plugRedisConfig.getCache().renamenx(oldkey, newkey);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("命令用于修改key的名称业务" + e.getMessage());
			return 0;
		}
	}
	
    /**
     * @键(key)
     * @Redis Type 命令用于返回 key 所储存的值的类型。
     * @返回 key 的数据类型，数据类型有：  none (key不存在)  string (字符串) list (列表) set (集合) zset (有序集) hash (哈希表)
     * @return 
     */
	public String type(String key) {
		logger.info("返回key所储存的值的类型业务");
		try {
			return plugRedisConfig.getCache().type(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("返回key所储存的值的类型业务" + e.getMessage());
			return null;
		}
	}
    /**
     * @键(key) --结束--TODO-------------------------------------------------------------------------------------------------
     */

    /**
     * @字符串(String) --开始--TODO-------------------------------------------------------------------------------------------------
     * @Redis 字符串数据类型的相关命令用于管理 redis 字符串值，基本语法如下：在以上实例中我们使用了 SET 和 GET 命令，键为 runoobkey。
     */
    /**
     * @return 
     * @字符串(String)
     * @Redis SET 命令用于设置给定 key 的值。如果 key 已经存储其他值， SET 就覆写旧值，且无视类型。
     * @SET 在设置操作成功完成时，才返回 OK
     */
	public void set(String key, Object object) {
		logger.info("设置给定key的值业务");
		try {
			plugRedisConfig.getCache().set(key, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("设置给定key的值业务" + e.getMessage());
		}
	}

    /**
     * @字符串(String)
     * @Redis SET 命令用于设置给定 key 的值。如果 key 已经存储其他值， SET 就覆写旧值，且无视类型。
     * @SET 在设置操作成功完成时，才返回 OK
     * @param timeAlive 秒
     */
	public void set(String key, Object object, int timeAlive) {
		logger.info("设置给定key的值-过期时间业务");
		try {
			plugRedisConfig.getCache().set(key, object, timeAlive);;
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("设置给定key的值-过期时间业务" + e.getMessage());
		}
	}

    /**
     * @字符串(String)
     * @Redis Get 命令用于获取指定 key 的值。如果 key 不存在，返回 nil 。如果key 储存的值不是字符串类型，返回一个错误。
     * @返回 key 的值，如果 key 不存在时，返回 nil。 如果 key 不是字符串类型，那么返回一个错误。
     */
	public Object get(String key) {
		logger.info("用于获取指定key的值业务");
		try {
			return plugRedisConfig.getCache().get(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于获取指定key的值业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @字符串(String)
     * @Redis Get 命令用于获取指定 keys 的值。如果 key 不存在，返回 nil 。如果key 储存的值不是字符串类型，返回一个错误。
     * @返回 key 的值，如果 key 不存在时，返回 nil。 如果 key 不是字符串类型，那么返回一个错误。
     */
	public Object[] get(String[] keys) {
		logger.info("用于获取指定keys的值业务");
		try {
			return plugRedisConfig.getCache().get(keys);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于获取指定keys的值业务" + e.getMessage());
			return null;
		}
	}
	
    /**
     * @字符串(String)
     * @Redis Getset 命令用于设置指定 key 的值，并返回 key 的旧值。
     * @返回给定 key 的旧值。 当 key 没有旧值时，即 key 不存在时，返回 nil 。
     * @当 key 存在但不是字符串类型时，返回一个错误。
     */
	public Object getSet(String key, Object object) {
		logger.info("用于设置指定key的值，并返回key的旧值业务");
		try {
			return plugRedisConfig.getCache().getSet(key, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于设置指定key的值，并返回key的旧值业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @字符串(String)
     * @Redis Getset 命令用于设置指定 key 的值，并返回 key 的旧值。
     * @返回给定 key 的旧值。 当 key 没有旧值时，即 key 不存在时，返回 nil 。
     * @当 key 存在但不是字符串类型时，返回一个错误。
     * @param timeAlive 秒
     */
	public Object getSet(String key, Object object, int timeAlive) {
		logger.info("用于设置指定key的值，并返回key的旧值-过期时间业务");
		try {
			return plugRedisConfig.getCache().getSet(key, object, timeAlive);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于设置指定key的值，并返回key的旧值-过期时间业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @字符串(String)
     * @Redis Mget 命令返回所有(一个或多个)给定 key 的值。 如果给定的 key 里面，有某个 key 不存在，那么这个 key 返回特殊值 nil 。
     * @一个包含所有给定 key 的值的列表。
     */
	public List<Object> mget(String... keys) {
		logger.info("返回所有(一个或多个)给定key的值业务");
		try {
			return plugRedisConfig.getCache().mget(keys);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("返回所有(一个或多个)给定key的值业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @字符串(String)
     * @Redis Setex 命令为指定的 key 设置值及其过期时间。如果 key 已经存在， SETEX 命令将会替换旧的值。
     * @设置成功时返回 OK 。
     * @param timeAlive 秒
     */
	public String setex(String key, Object object, int timeAlive) {
		logger.info("指定的key设置值及其过期时间业务");
		try {
			return plugRedisConfig.getCache().setex(key, object, timeAlive);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("指定的key设置值及其过期时间业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @字符串(String)
     * @Redis Setnx（SET if Not eXists） 命令在指定的 key 不存在时，为 key 设置指定的值。
     * @设置成功，返回 1 。 设置失败，返回 0 。
     * @return 1-成功 0-失败
     */
	public long setnx(String key, Object object) {
		logger.info("指定的key不存在时，为key设置指定的值业务");
		try {
			return plugRedisConfig.getCache().setnx(key, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("指定的key不存在时，为key设置指定的值业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Setnx（SET if Not eXists） 命令在指定的 key 不存在时，为 key 设置指定的值。
     * @设置成功，返回 1 。 设置失败，返回 0 。
     * @param timeAlive 秒
     * @return 1-成功 0-失败
     */
	public long setnx(String key, Object object, int timeAlive) {
		logger.info("指定的key不存在时，为key设置指定的值业务");
		try {
			return plugRedisConfig.getCache().setnx(key, object, timeAlive);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("指定的key不存在时，为key设置指定的值业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Strlen 命令用于获取指定 key 所储存的字符串值的长度。当 key 储存的不是字符串值时，返回一个错误。
     * @字符串值的长度。 当 key 不存在时，返回 0。
     */
	public long strlen(String key) {
		logger.info("获取指定key所储存的字符串值的长度业务");
		try {
			return plugRedisConfig.getCache().strlen(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("获取指定key所储存的字符串值的长度业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Psetex 命令以毫秒为单位设置 key 的生存时间。
     * @设置成功时返回 OK 。
     * @param timeAlive 毫秒
     */
	public String psetex(String key, Object object, long timeAlive) {
		logger.info("以毫秒为单位设置key的生存时间业务");
		try {
			return plugRedisConfig.getCache().psetex(key, object, timeAlive);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("以毫秒为单位设置key的生存时间业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @字符串(String)
     * @Redis Incr 命令将 key 中储存的数字值增一。
     * @如果 key 不存在，那么 key 的值会先被初始化为 0 ，然后再执行 INCR 操作。
     * @如果值包含错误的类型，或字符串类型的值不能表示为数字，那么返回一个错误。
     * @本操作的值限制在 64 位(bit)有符号数字表示之内。 
     * @执行 INCR 命令之后 key 的值。 
     */
	public long incr(String key) {
		logger.info("将key中储存的数字值增一业务");
		try {
			return plugRedisConfig.getCache().incr(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将key中储存的数字值增一业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Incr 命令将 key 中储存的数字值增一。
     * @如果 key 不存在，那么 key 的值会先被初始化为 0 ，然后再执行 INCR 操作。
     * @如果值包含错误的类型，或字符串类型的值不能表示为数字，那么返回一个错误。
     * @本操作的值限制在 64 位(bit)有符号数字表示之内。 
     * @执行 INCR 命令之后 key 的值。 
     * @param timeAlive 秒
     */
	public long incr(String key, int timeAlive) {
		logger.info("将key中储存的数字值增一业务");
		try {
			return plugRedisConfig.getCache().incr(key, timeAlive);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将key中储存的数字值增一业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Incrby 命令将 key 中储存的数字加上指定的增量值。
     * @如果 key 不存在，那么 key 的值会先被初始化为 0 ，然后再执行 INCRBY 命令。
     * @如果值包含错误的类型，或字符串类型的值不能表示为数字，那么返回一个错误。
     * @本操作的值限制在 64 位(bit)有符号数字表示之内。 
     * @加上指定的增量值之后， key 的值。
     */
	public long incrBy(String key, long increment) {
		logger.info("将key中储存的数字加上指定的增量值业务");
		try {
			return plugRedisConfig.getCache().incrBy(key, increment);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将key中储存的数字加上指定的增量值业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Incrbyfloat 命令为 key 中所储存的值加上指定的浮点数增量值。
     * @如果 key 不存在，那么 INCRBYFLOAT 会先将 key 的值设为 0 ，再执行加法操作。
     * @执行命令之后 key 的值。
     */
	public double incrByFloat(String key, double increment) {
		logger.info("为key中所储存的值加上指定的浮点数增量值业务");
		try {
			return plugRedisConfig.getCache().incrByFloat(key, increment);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("为key中所储存的值加上指定的浮点数增量值业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Decr 命令将 key 中储存的数字值减一。
     * @如果 key 不存在，那么 key 的值会先被初始化为 0 ，然后再执行 DECR 操作。
     * @如果值包含错误的类型，或字符串类型的值不能表示为数字，那么返回一个错误。
     * @本操作的值限制在 64 位(bit)有符号数字表示之内。 
     * @执行 DECR 命令之后 key 的值。 
     */
	public long decr(String key) {
		logger.info("将key中储存的数字值减一业务");
		try {
			return plugRedisConfig.getCache().decr(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将key中储存的数字值减一业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Decrby 命令将 key 所储存的值减去指定的减量值。
     * @如果 key 不存在，那么 key 的值会先被初始化为 0 ，然后再执行 DECRBY 操作。
     * @如果值包含错误的类型，或字符串类型的值不能表示为数字，那么返回一个错误。
     * @本操作的值限制在 64 位(bit)有符号数字表示之内。 
     * @减去指定减量值之后， key 的值。
     */
	public long decrBy(String key, long increment) {
		logger.info("将key所储存的值减去指定的减量值业务");
		try {
			return plugRedisConfig.getCache().decrBy(key, increment);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将key所储存的值减去指定的减量值业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Append 命令用于为指定的 key 追加值。
     * @如果 key 已经存在并且是一个字符串， APPEND 命令将 value 追加到 key 原来的值的末尾。
     * @如果 key 不存在， APPEND 就简单地将给定 key 设为 value ，就像执行 SET key value 一样。
     * @追加指定值之后， key 中字符串的长度。
     */
	public long append(String key, Object object) {
		logger.info("用于为指定的key追加值业务");
		try {
			return plugRedisConfig.getCache().append(key, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于为指定的key追加值业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @字符串(String)
     * @Redis Append 命令用于为指定的 key 追加值。
     * @如果 key 已经存在并且是一个字符串， APPEND 命令将 value 追加到 key 原来的值的末尾。
     * @如果 key 不存在， APPEND 就简单地将给定 key 设为 value ，就像执行 SET key value 一样。
     * @追加指定值之后， key 中字符串的长度。
     * @param timeAlive 秒
     */
	public long append(String key, Object object, int timeAlive) {
		logger.info("用于为指定的key追加值-过期时间业务");
		try {
			return plugRedisConfig.getCache().append(key, object, timeAlive);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于为指定的key追加值-过期时间业务" + e.getMessage());
			return 0;
		}
	}
    /**
     * @字符串(String) --结束--TODO-------------------------------------------------------------------------------------------------
     */

    /**
     * @哈希(Hash) --开始--TODO-------------------------------------------------------------------------------------------------
     * @Redis hash 是一个 string 类型的 field 和 value 的映射表，hash 特别适合用于存储对象。 
     * @Redis 中每个 hash 可以存储 2^32 - 1 键值对（40多亿）。 
     */
    /**
     * @Redis Hdel 命令用于删除哈希表 key 中的一个或多个指定字段，不存在的字段将被忽略。
     */
	public long hdel(String key, String... field) {
		logger.info("用于删除哈希表key中的一个或多个指定字段业务");
		try {
			return plugRedisConfig.getCache().hdel(key, field);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于删除哈希表key中的一个或多个指定字段业务" + e.getMessage());
			return 0;
		}
	}
	
    /**
     * @哈希(Hash)
     * @Redis Hexists 命令用于查看哈希表的指定字段是否存在。
     * @如果哈希表含有给定字段，返回 1 。 如果哈希表不含有给定字段，或 key 不存在，返回 0 。 
     * @return true-存在 false-不存在
     */
	public boolean hexists(String key, String field) {
		logger.info("用于查看哈希表的指定字段是否存在业务");
		try {
			return plugRedisConfig.getCache().hexists(key, field);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于查看哈希表的指定字段是否存在业务" + e.getMessage());
			return false;
		}
	}

    /**
     * @哈希(Hash)
     * @Redis Hget 命令用于返回哈希表中指定字段的值。
     * @param key
     * @param field
     * @return
     */
	public Object hget(String key, String field) {
		logger.info("用于返回哈希表中指定字段的值业务");
		try {
			return plugRedisConfig.getCache().hget(key, field);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于返回哈希表中指定字段的值业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @哈希(Hash)-返回原值
     * @Redis Hget 命令用于返回哈希表中指定字段的值。
     * @param key
     * @param field
     * @return
     */
	public Object hgetOri(String key, String field) {
		logger.info("用于返回哈希表中指定字段的值-返回原值业务");
		try {
			return plugRedisConfig.getCache().hgetOri(key, field);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于返回哈希表中指定字段的值-返回原值业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @哈希(Hash)
     * @通过key获取所有的field和value Map<String, String>
     * @Redis Hgetall 命令用于返回哈希表中，所有的字段和值。
     * @在返回值里，紧跟每个字段名(field name)之后是字段的值(value)，所以返回值的长度是哈希表大小的两倍。
     * @以列表形式返回哈希表的字段及字段值。 若 key 不存在，返回空列表。 
     */
    public Map<String, Object> hgetall(String key) {
		logger.info("通过key获取所有的field和value Map<String, String>业务");
		try {
			return plugRedisConfig.getCache().hgetall(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key获取所有的field和value Map<String, String>业务" + e.getMessage());
			return null;
		}
    }

    /**
     * @哈希(Hash)
     * @通过key返回所有的field
     * @Redis Hkeys 命令用于获取哈希表中的所有域（field）。
     * @包含哈希表中所有域（field）列表。 当 key 不存在时，返回一个空列表。
     */
    public Set<String> hkeys(String key) {
		logger.info("通过key返回所有的field业务");
		try {
			return plugRedisConfig.getCache().hkeys(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key返回所有的field业务" + e.getMessage());
			return null;
		}
    }

    /**
     * @哈希(Hash)
     * @Redis Hlen 命令用于获取哈希表中字段的数量。
     * @哈希表中字段的数量。 当 key 不存在时，返回 0 。 
     */
    public long hlen(String key) {
		logger.info("用于获取哈希表中字段的数量业务");
		try {
			return plugRedisConfig.getCache().hlen(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于获取哈希表中字段的数量业务" + e.getMessage());
			return 0;
		}
    }

    /**
     * @哈希(Hash)
     * @Redis Hmget 命令用于返回哈希表中，一个或多个给定字段的值。
     * @如果指定的字段不存在于哈希表，那么返回一个 nil 值。
     * @一个包含多个给定字段关联值的表，表值的排列顺序和指定字段的请求顺序一样。 
     */
    public List<Object> hmget(String key, String... fields) {
		logger.info("用于返回哈希表中，一个或多个给定字段的值业务");
		try {
			return plugRedisConfig.getCache().hmget(key, fields);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于返回哈希表中，一个或多个给定字段的值业务" + e.getMessage());
			return null;
		}
    }

    /**
     * @哈希(Hash)
     * @设值key 类型map
     * @Redis Hmset 命令用于同时将多个 field-value (字段-值)对设置到哈希表中。
     * @此命令会覆盖哈希表中已存在的字段。
     * @如果哈希表不存在，会创建一个空哈希表，并执行 HMSET 操作。
     * @param key
     * @param hash Map<String, String>
     */
    public String hmset(String key, Map<String, Object> hash) {
		logger.info("用于同时将多个field-value(字段-值)对设置到哈希表中业务");
		try {
			return plugRedisConfig.getCache().hmset(key, hash);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于同时将多个field-value(字段-值)对设置到哈希表中业务" + e.getMessage());
			return null;
		}
    }

    /**
     * @哈希(Hash)
     * @设值key 类型map
     * @Redis Hmset 命令用于同时将多个 field-value (字段-值)对设置到哈希表中。
     * @此命令会覆盖哈希表中已存在的字段。
     * @如果哈希表不存在，会创建一个空哈希表，并执行 HMSET 操作。
     * @param key
     * @param hash Map<String, String>
     * @param timeAlive 超时时间为秒
     */
    public String hmset(String key, Map<String, Object> hash, int timeAlive) {
		logger.info("用于同时将多个field-value(字段-值)对设置到哈希表中-过期时间业务");
		try {
			return plugRedisConfig.getCache().hmset(key, hash, timeAlive);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于同时将多个field-value(字段-值)对设置到哈希表中-过期时间业务" + e.getMessage());
			return null;
		}
    }

    /**
     * @哈希(Hash)
     * @通过key给field设置指定的值,如果key不存在,则先创建
     * @Redis Hset 命令用于为哈希表中的字段赋值 。
     * @如果哈希表不存在，一个新的哈希表被创建并进行 HSET 操作。
     * @如果字段已经存在于哈希表中，旧值将被覆盖。
     * @如果字段是哈希表中的一个新建字段，并且值设置成功，返回 1 。 如果哈希表中域字段已经存在且旧值已被新值覆盖，返回 0 。
     * @param key
     * @param field
     * @param value
     */
	public void hset(String key, String field, Object object) {
		logger.info("通过key给field设置指定的值业务");
		try {
			plugRedisConfig.getCache().hset(key, field, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key给field设置指定的值业务" + e.getMessage());
		}
	}

    /**
     * @哈希(Hash)-原值
     * @通过key给field设置指定的值,如果key不存在,则先创建
     * @Redis Hset 命令用于为哈希表中的字段赋值 。
     * @如果哈希表不存在，一个新的哈希表被创建并进行 HSET 操作。
     * @如果字段已经存在于哈希表中，旧值将被覆盖。
     * @如果字段是哈希表中的一个新建字段，并且值设置成功，返回 1 。 如果哈希表中域字段已经存在且旧值已被新值覆盖，返回 0 。
     * @param key
     * @param field
     * @param value
     */
	public void hsetOri(String key, String field, Object object) {
		logger.info("通过key给field设置指定的值-原值业务");
		try {
			plugRedisConfig.getCache().hsetOri(key, field, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key给field设置指定的值-原值业务" + e.getMessage());
		}
	}

    /**
     * @哈希(Hash)
     * @通过key给field设置指定的值,如果key不存在,则先创建
     * @Redis Hset 命令用于为哈希表中的字段赋值 。
     * @如果哈希表不存在，一个新的哈希表被创建并进行 HSET 操作。
     * @如果字段已经存在于哈希表中，旧值将被覆盖。
     * @如果字段是哈希表中的一个新建字段，并且值设置成功，返回 1 。 如果哈希表中域字段已经存在且旧值已被新值覆盖，返回 0 。
     * @param key
     * @param field
     * @param value
     * @param timeAlive 超时时间为秒
     */
	public void hset(String key, String field, Object object, int timeAlive) {
		logger.info("通过key给field设置指定的值-过期时间业务");
		try {
			plugRedisConfig.getCache().hset(key, field, object, timeAlive);;
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key给field设置指定的值-过期时间业务" + e.getMessage());
		}
	}

    /**
     * @哈希(Hash)-原值
     * @通过key给field设置指定的值,如果key不存在,则先创建
     * @Redis Hset 命令用于为哈希表中的字段赋值 。
     * @如果哈希表不存在，一个新的哈希表被创建并进行 HSET 操作。
     * @如果字段已经存在于哈希表中，旧值将被覆盖。
     * @如果字段是哈希表中的一个新建字段，并且值设置成功，返回 1 。 如果哈希表中域字段已经存在且旧值已被新值覆盖，返回 0 。
     * @param key
     * @param field
     * @param value
     * @param timeAlive 超时时间为秒
     */
	public void hsetOri(String key, String field, Object object, int timeAlive) {
		logger.info("通过key给field设置指定的值-原值-过期时间业务");
		try {
			plugRedisConfig.getCache().hsetOri(key, field, object, timeAlive);;
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key给field设置指定的值-原值-过期时间业务" + e.getMessage());
		}
	}

    /**
     * @哈希(Hash)
     * @通过key返回所有和key有关的value
     * @Redis Hvals 命令返回哈希表所有域(field)的值。
     * @一个包含哈希表中所有域(field)值的列表。 当 key 不存在时，返回一个空表。
     */
    public List<Object> hvals(String key) {
		logger.info("通过key返回所有和key有关的value业务");
		try {
			return plugRedisConfig.getCache().hvals(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key返回所有和key有关的value业务" + e.getMessage());
			return null;
		}
    }
    /**
     * @哈希(Hash) --结束--TODO-------------------------------------------------------------------------------------------------
     */

    /**
     * @列表(List) --开始--TODO-------------------------------------------------------------------------------------------------
     * @Redis列表是简单的字符串列表，按照插入顺序排序。你可以添加一个元素到列表的头部（左边）或者尾部（右边） 
     * @一个列表最多可以包含 2^32 - 1 个元素 (4294967295, 每个列表超过40亿个元素)。
     */
    /**
     * @列表(List)
     * @通过key获取list中指定下标位置的value
     * @param key
     * @param index 正数-从前开始取值 负数-从尾开始取值 (-1 表示列表的最后一个元素， -2 表示列表的倒数第二个元素)
     * @return 如果没有返回null
     */
    public Object lindex(String key, long index) {
		logger.info("通过key获取list中指定下标位置的value业务");
		try {
			return plugRedisConfig.getCache().lindex(key, index);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key获取list中指定下标位置的value业务" + e.getMessage());
			return null;
		}
    }
    
    /**
     * @列表(List)
     * @Redis Llen 命令用于返回列表的长度。 如果列表 key 不存在，则 key 被解释为一个空列表，返回 0 。 如果 key 不是列表类型，返回一个错误。
     * @param key
     */
    public long llen(String key) {
		logger.info("用于返回列表的长度业务");
		try {
			return plugRedisConfig.getCache().llen(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于返回列表的长度业务" + e.getMessage());
			return 0;
		}
    }

    /**
     * @列表(List)
     * @通过key从list的头部删除一个value,并返回该value
     * @Redis Lpop 命令用于移除并返回列表的第一个元素。 
     * @param key
     * @return
     */
	public synchronized Object lpop(String key) {
		logger.info("通过key从list的头部删除一个value业务");
		try {
			return plugRedisConfig.getCache().lpop(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key从list的头部删除一个value业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @列表(List)
     * @通过key向list头部添加字符串
     * @Redis Lpush 命令将一个或多个值插入到列表头部。 如果 key 不存在，一个空列表会被创建并执行 LPUSH 操作。 当 key 存在但不是列表类型时，返回一个错误。
     * @param key
     * @param strs 可以是一个string 也可以是string数组
     * @return 返回list的value个数
     */
    public long lpush(String key, Object... object) {
		logger.info("将一个或多个值插入到列表头部业务");
		try {
			return plugRedisConfig.getCache().lpush(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将一个或多个值插入到列表头部业务" + e.getMessage());
			return 0;
		}
    }
    
    /**
     * @列表(List)
     * @通过key获取list指定下标位置的value
     * @如果start 为 0 end 为 -1 则返回全部的list中的value
     * @Redis Lrange 返回列表中指定区间内的元素，区间以偏移量 START 和 END 指定。 
     * @其中 0 表示列表的第一个元素， 1 表示列表的第二个元素，以此类推。 
     * @你也可以使用负数下标，以 -1 表示列表的最后一个元素， -2 表示列表的倒数第二个元素，以此类推。 
     * @param key
     * @param start 开始位置
     * @param end 偏移量
     * @return
     */
    public List<Object> lrange(String key, long start, long end) {
		logger.info("通过key获取list指定下标位置的value业务");
		try {
			return plugRedisConfig.getCache().lrange(key, start, end);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key获取list指定下标位置的value业务" + e.getMessage());
			return null;
		}
    }

    /**
     * @列表(List)
     * @Redis Lrem 根据参数 COUNT 的值，移除列表中与参数 VALUE 相等的元素。
     * @Redis COUNT 的值可以是以下几种：
     * @count > 0 : 从表头开始向表尾搜索，移除与 VALUE 相等的元素，数量为 COUNT 。
     * @count < 0 : 从表尾开始向表头搜索，移除与 VALUE 相等的元素，数量为 COUNT 的绝对值。
     * @count = 0 : 移除表中所有与 VALUE 相等的值。
     * @param key
     * @param count
     * @param object
     */
    public long lrem(String key, long count, Object object) {
		logger.info("移除列表中与参数 VALUE 相等的元素业务");
		try {
			return plugRedisConfig.getCache().lrem(key, count, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("移除列表中与参数 VALUE 相等的元素业务" + e.getMessage());
			return 0;
		}
    }
    
    /**
     * @列表(List)
     * @Redis Lset 通过索引来设置元素的值。 -修改指定索引的值
     * @当索引参数超出范围，或对一个空列表进行 LSET 时，返回一个错误。 
     * @param key
     * @param index 从0开始
     * @param value
     * @return 成功返回OK
     */
    public String lset(String key, long index, Object object) {
		logger.info("通过索引来设置元素的值业务");
		try {
			return plugRedisConfig.getCache().lset(key, index, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过索引来设置元素的值业务" + e.getMessage());
			return null;
		}
    }
    
    /**
     * @列表(List)
     * @Redis Lset 通过索引来设置元素的值。 -修改指定索引的值
     * @当索引参数超出范围，或对一个空列表进行 LSET 时，返回一个错误。 
     * @通过key设置list指定下标位置的value
     * @如果下标超过list里面value的个数则报错
     * @param key
     * @param index 从0开始
     * @param value
     * @param timeAlive 超时时间为秒
     * @return 成功返回OK
     */
    public String lset(String key, long index, Object object, int timeAlive) {
		logger.info("通过索引来设置元素的值-过期日期业务");
		try {
			return plugRedisConfig.getCache().lset(key, index, object, timeAlive);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过索引来设置元素的值-过期日期业务" + e.getMessage());
			return null;
		}
    }
    
    /**
     * @列表(List)
     * @通过key保留list中从strat下标开始到end下标结束的value值
     * @Redis Ltrim 对一个列表进行修剪(trim)，就是说，让列表只保留指定区间内的元素，不在指定区间之内的元素都将被删除。 
     * @下标 0 表示列表的第一个元素，以 1 表示列表的第二个元素，以此类推。 你也可以使用负数下标，以 -1 表示列表的最后一个元素， -2 表示列表的倒数第二个元素，以此类推。
     * @param key
     * @param start
     * @param end
     * @return 成功返回OK
     */
    public String ltrim(String key, long start, long end) {
		logger.info("通过key保留list中从strat下标开始到end下标结束的value值业务");
		try {
			return plugRedisConfig.getCache().ltrim(key, start, end);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key保留list中从strat下标开始到end下标结束的value值业务" + e.getMessage());
			return null;
		}
    }

    /**
     * @列表(List)
     * @通过key从list尾部删除一个value,并返回该元素
     * @Redis Rpop 命令用于移除列表的最后一个元素，返回值为移除的元素。
     * @param key
     * @return
     */
	public Object rpop(String key) {
		logger.info("通过key从list尾部删除一个value,并返回该元素业务");
		try {
			return plugRedisConfig.getCache().rpop(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key从list尾部删除一个value,并返回该元素业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @列表(List)
     * @通过key向list尾部添加字符串
     * @Redis Rpush 命令用于将一个或多个值插入到列表的尾部(最右边)。
     * @如果列表不存在，一个空列表会被创建并执行 RPUSH 操作。 当列表存在但不是列表类型时，返回一个错误。
     * @param key
     * @param strs 可以是一个Object 也可以是Object数组
     * @return 返回list的value个数
     */
	public long rpush(String key, Object... object) {
		logger.info("通过key向list尾部添加字符串业务");
		try {
			return plugRedisConfig.getCache().rpush(key, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key向list尾部添加字符串业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @列表(List)
     * @通过key向list尾部添加字符串
     * @Redis Rpush 命令用于将一个或多个值插入到列表的尾部(最右边)。
     * @如果列表不存在，一个空列表会被创建并执行 RPUSH 操作。 当列表存在但不是列表类型时，返回一个错误。
     * @param key
     * @param timeAlive 超时时间为秒
     * @param strs 可以是一个Object 也可以是Object数组
     * @return 返回list的value个数
     */
	public long rpush(String key, int timeAlive, Object... object) {
		logger.info("通过key向list尾部添加字符串-过期日期业务");
		try {
			return plugRedisConfig.getCache().rpush(key, timeAlive, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("通过key向list尾部添加字符串-过期日期业务" + e.getMessage());
			return 0;
		}
	}
    /**
     * @列表(List) --结束--TODO-------------------------------------------------------------------------------------------------
     */

    /**
     * @集合(Set) --开始--TODO-------------------------------------------------------------------------------------------------
     * @Redis 的 Set 是 String 类型的无序集合。集合成员是唯一的，这就意味着集合中不能出现重复的数据。 
     * @Redis 中集合是通过哈希表实现的，所以添加，删除，查找的复杂度都是 O(1)。
     * @集合中最大的成员数为 232 - 1 (4294967295, 每个集合可存储40多亿个成员)。
     */
    /**
     * @集合(Set)
     * @Redis Sadd 命令将一个或多个成员元素加入到集合中，已经存在于集合的成员元素将被忽略。
     * @假如集合 key 不存在，则创建一个只包含添加的元素作成员的集合。
     * @当集合 key 不是集合类型时，返回一个错误。
     * @被添加到集合中的新元素的数量，不包括被忽略的元素。
     * @param key
     * @param object 可以是一个Object 也可以是Object数组
     * @return 返回set的value个数
     */
	public long sadd(String key, Object... object) {
		logger.info("将一个或多个成员元素加入到集合业务");
		try {
			return plugRedisConfig.getCache().sadd(key, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将一个或多个成员元素加入到集合业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @集合(Set)
     * @Redis Sadd 命令将一个或多个成员元素加入到集合中，已经存在于集合的成员元素将被忽略。
     * @假如集合 key 不存在，则创建一个只包含添加的元素作成员的集合。
     * @当集合 key 不是集合类型时，返回一个错误。
     * @被添加到集合中的新元素的数量，不包括被忽略的元素。
     * @param key
     * @param timeAlive 超时时间为秒
     * @param strs 可以是一个Object 也可以是Object数组
     * @return 返回set的value个数
     */
	public long sadd(String key, int timeAlive, Object... object) {
		logger.info("将一个或多个成员元素加入到集合-过期日期业务");
		try {
			return plugRedisConfig.getCache().sadd(key, timeAlive, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将一个或多个成员元素加入到集合-过期日期业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @集合(Set)
     * @Redis Scard 命令返回集合中元素的数量。
     * @集合的数量。 当集合 key 不存在时，返回 0 。
     * @param key
     * @return 返回set的value个数
     */
	public long scard(String key) {
		logger.info("返回集合中元素的数量业务");
		try {
			return plugRedisConfig.getCache().scard(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("返回集合中元素的数量业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @集合(Set)
     * @Redis Sdiff 命令返回给定集合之间的差集。不存在的集合 key 将视为空集。
     * @差集的结果来自前面的 FIRST_KEY ,而不是后面的 OTHER_KEY1，也不是整个 FIRST_KEY OTHER_KEY1..OTHER_KEYN 的差集。
     * @包含差集成员的列表。 
     * @param key
     * @return 返回set的value个数
     */
	public Set<Object> sdiff(String... keys) {
		logger.info("返回给定集合之间的差集业务");
		try {
			return plugRedisConfig.getCache().sdiff(keys);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("返回给定集合之间的差集业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @集合(Set)
     * @Redis Sdiffstore 命令将给定集合之间的差集存储在指定的集合中。如果指定的集合 key 已存在，则会被覆盖。
     * @结果集中的元素数量。 
     * @param key
     * @param keys
     */
	public long sdiffstore(String key, String... keys) {
		logger.info("将给定集合之间的差集存储在指定的集合业务");
		try {
			return plugRedisConfig.getCache().sdiffstore(key, keys);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将给定集合之间的差集存储在指定的集合业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @集合(Set)
     * @Redis Sinter 命令返回给定所有给定集合的交集。 不存在的集合 key 被视为空集。 当给定集合当中有一个空集时，结果也为空集(根据集合运算定律)。
     * @交集成员的列表。
     * @param key
     * @return 返回set的value个数
     */
	public Set<Object> sinter(String... keys) {
		logger.info("返回给定所有给定集合的交集业务");
		try {
			return plugRedisConfig.getCache().sinter(keys);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("返回给定所有给定集合的交集业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @集合(Set)
     * @Redis Sinterstore 命令将给定集合之间的交集存储在指定的集合中。如果指定的集合已经存在，则将其覆盖。
     * @返回存储交集的集合的元素数量。
     * @param key
     * @param keys
     */
	public long sinterstore(String key, String... keys) {
		logger.info("将给定集合之间的交集存储在指定的集合业务");
		try {
			return plugRedisConfig.getCache().sinterstore(key, keys);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将给定集合之间的交集存储在指定的集合业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @集合(Set)
     * @Redis Sismember 命令判断成员元素是否是集合的成员。
     * @如果成员元素是集合的成员，返回 1 。 如果成员元素不是集合的成员，或 key 不存在，返回 0 。
     * @param key
     * @param object
     * @return true-存在 false-不存在
     */
	public boolean sismember(String key, Object object) {
		logger.info("命令判断成员元素是否是集合的成员业务");
		try {
			return plugRedisConfig.getCache().sismember(key, object);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("命令判断成员元素是否是集合的成员业务" + e.getMessage());
			return false;
		}
	}

    /**
     * @集合(Set)
     * @Redis Spop 命令用于移除集合中的指定 key 的一个或多个随机元素，移除后会返回移除的元素。
     * @该命令类似 Srandmember 命令，但 SPOP 将随机元素从集合中移除并返回，而 Srandmember 则仅仅返回随机元素，而不对集合进行任何改动。
     * @被移除的随机元素。 当集合不存在或是空集时，返回 nil 。 
     * @param key
     */
	public Object spop(String key) {
		logger.info("用于移除集合中的指定 key 的一个或多个随机元素，移除后会返回移除的元素业务");
		try {
			return plugRedisConfig.getCache().spop(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于移除集合中的指定 key 的一个或多个随机元素，移除后会返回移除的元素业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @集合(Set)
     * @Redis Srandmember 命令用于返回集合中的一个随机元素。
     * @从 Redis 2.6 版本开始， Srandmember 命令接受可选的 count 参数：
     * @如果 count 为正数，且小于集合基数，那么命令返回一个包含 count 个元素的数组，数组中的元素各不相同。如果 count 大于等于集合基数，那么返回整个集合。 
     * @如果 count 为负数，那么命令返回一个数组，数组中的元素可能会重复出现多次，而数组的长度为 count 的绝对值。 
     * @该操作和 SPOP 相似，但 SPOP 将随机元素从集合中移除并返回，而 Srandmember 则仅仅返回随机元素，而不对集合进行任何改动。
     * @只提供集合 key 参数时，返回一个元素；如果集合为空，返回 nil 。 如果提供了 count 参数，那么返回一个数组；如果集合为空，返回空数组。
     * @param key
     */
	public Object srandmember(String key) {
		logger.info("用于返回集合中的一个随机元素业务");
		try {
			return plugRedisConfig.getCache().srandmember(key);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于返回集合中的一个随机元素业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @集合(Set)
     * @Redis Srem 命令用于移除集合中的一个或多个成员元素，不存在的成员元素会被忽略。
     * @当 key 不是集合类型，返回一个错误。
     * @被成功移除的元素的数量，不包括被忽略的元素。
     * @param key
     * @param members
     */
	public long srem(String key, String... members) {
		logger.info("用于移除集合中的一个或多个成员元素业务");
		try {
			return plugRedisConfig.getCache().srem(key, members);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于移除集合中的一个或多个成员元素业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @集合(Set)
     * @Redis Sunion 命令返回给定集合的并集。不存在的集合 key 被视为空集。 
     * @并集成员的列表。
     * @param key
     */
	public Set<Object> sunion(String... keys) {
		logger.info("返回给定集合的并集业务");
		try {
			return plugRedisConfig.getCache().sunion(keys);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("返回给定集合的并集业务" + e.getMessage());
			return null;
		}
	}

    /**
     * @集合(Set)
     * @Redis Sunionstore 命令将给定集合的并集存储在指定的集合 destination 中。如果 destination 已经存在，则将其覆盖。 
     * @结果集中的元素数量。 
     * @param key
     * @param members
     */
	public long sunionstore(String key, String... members) {
		logger.info("将给定集合的并集存储在指定的集合业务");
		try {
			return plugRedisConfig.getCache().sunionstore(key, members);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("将给定集合的并集存储在指定的集合业务" + e.getMessage());
			return 0;
		}
	}

    /**
     * @集合(Set)
     * @Redis Sunion 命令返回给定集合的并集。不存在的集合 key 被视为空集。 
     * @并集成员的列表。
     * @param key
     * @param cursor 游标
     * @param pattern 匹配的模式  "h*"
     * @param count 返回的集合数
     */
	public List<Object> sscan(String key, int cursor, String pattern, int count) {
		logger.info("返回给定集合的并集业务");
		try {
			return plugRedisConfig.getCache().sscan(key, cursor, pattern, count);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("返回给定集合的并集业务" + e.getMessage());
			return null;
		}
	}
    /**
     * @集合(Set) --结束--TODO-------------------------------------------------------------------------------------------------
     */

    /**
     * @Redis 服务器 --开始--TODO-------------------------------------------------------------------------------------------------
     */
	/**
	 * @Redis 服务器
	 * @Redis Flushdb 命令用于清空当前数据库中的所有 key。
	 */
	public void flushDB() {
		logger.info("用于清空当前数据库中的所有 key业务");
		try {
			plugRedisConfig.getCache().flushDB();
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于清空当前数据库中的所有 key业务" + e.getMessage());
		}
	}

	/**
	 * @Redis 服务器
	 * @Redis Flushall 命令用于清空整个 Redis服务器的数据(删除所有数据库的所有 key )。
	 */
	public void flushAll() {
		logger.info("用于清空整个 Redis服务器的数据业务");
		try {
			plugRedisConfig.getCache().flushAll();
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("用于清空整个 Redis服务器的数据业务" + e.getMessage());
		}
	}

	/**
	 * @Redis 服务器
	 * @Redis Info 命令以一种易于理解和阅读的格式，返回关于 Redis 服务器的各种信息和统计数值。
	 * @通过给定可选的参数 section ，可以让命令只返回某一部分的信息：
	 * @server : 一般 Redis 服务器信息，包含以下域：
	 * @  redis_version : Redis 服务器版本
	 * @  redis_git_sha1 : Git SHA1
	 * @  redis_git_dirty : Git dirty flag
	 * @  os : Redis 服务器的宿主操作系统
	 * @  arch_bits : 架构（32 或 64 位）
	 * @  multiplexing_api : Redis 所使用的事件处理机制
	 * @  gcc_version : 编译 Redis 时所使用的 GCC 版本
	 * @  process_id : 服务器进程的 PID
	 * @  run_id : Redis 服务器的随机标识符（用于 Sentinel 和集群）
	 * @  tcp_port : TCP/IP 监听端口
	 * @  uptime_in_seconds : 自 Redis 服务器启动以来，经过的秒数
	 * @  uptime_in_days : 自 Redis 服务器启动以来，经过的天数
	 * @  lru_clock : 以分钟为单位进行自增的时钟，用于 LRU 管理
	 * @clients : 已连接客户端信息，包含以下域：
	 * @  connected_clients : 已连接客户端的数量（不包括通过从属服务器连接的客户端）
	 * @  client_longest_output_list : 当前连接的客户端当中，最长的输出列表
	 * @  client_longest_input_buf : 当前连接的客户端当中，最大输入缓存
	 * @  blocked_clients : 正在等待阻塞命令（BLPOP、BRPOP、BRPOPLPUSH）的客户端的数量
	 * @memory : 内存信息，包含以下域：
	 * @  used_memory : 由 Redis 分配器分配的内存总量，以字节（byte）为单位
	 * @  used_memory_human : 以人类可读的格式返回 Redis 分配的内存总量
	 * @  used_memory_rss : 从操作系统的角度，返回 Redis 已分配的内存总量（俗称常驻集大小）。这个值和 top 、 ps 等命令的输出一致。
	 * @  used_memory_peak : Redis 的内存消耗峰值（以字节为单位）
	 * @  used_memory_peak_human : 以人类可读的格式返回 Redis 的内存消耗峰值
	 * @  used_memory_lua : Lua 引擎所使用的内存大小（以字节为单位）
	 * @  mem_fragmentation_ratio : used_memory_rss 和 used_memory 之间的比率
	 * @  mem_allocator : 在编译时指定的， Redis 所使用的内存分配器。可以是 libc 、 jemalloc 或者 tcmalloc 。
	 * @ 在理想情况下， used_memory_rss 的值应该只比 used_memory 稍微高一点儿。
	 * @ 当 rss > used ，且两者的值相差较大时，表示存在（内部或外部的）内存碎片。
	 * @ 内存碎片的比率可以通过 mem_fragmentation_ratio 的值看出。
	 * @ 当 used > rss 时，表示 Redis 的部分内存被操作系统换出到交换空间了，在这种情况下，操作可能会产生明显的延迟。 
	 * @ 当 Redis 释放内存时，分配器可能会，也可能不会，将内存返还给操作系统。
	 * @ 如果 Redis 释放了内存，却没有将内存返还给操作系统，那么 used_memory 的值可能和操作系统显示的 Redis 内存占用并不一致。
	 * @ 查看 used_memory_peak 的值可以验证这种情况是否发生。 
	 * @persistence : RDB 和 AOF 的相关信息
	 * @stats : 一般统计信息
	 * @replication : 主/从复制信息
	 * @cpu : CPU 计算量统计信息
	 * @commandstats : Redis 命令统计信息
	 * @cluster : Redis 集群信息
	 * @keyspace : 数据库相关的统计信息
	 */
	public String info(String section) {
		logger.info("返回关于 Redis 服务器的各种信息和统计数值业务");
		try {
			return plugRedisConfig.getCache().info(section);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("返回关于 Redis 服务器的各种信息和统计数值业务" + e.getMessage());
			return null;
		}
	}
    /**
     * @Redis 服务器 --结束--TODO-------------------------------------------------------------------------------------------------
     */
}
