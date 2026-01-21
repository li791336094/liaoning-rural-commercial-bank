package com.cn.lnrcc.mshop.common;

public class KafkaQueueConst {

    /** 主题组外部消费 */
    public static final String THEME_GROUP_OUTSIDE_CON_KEY = "group.id.outside";
    /** 主题组内部消费 */
    public static final String THEME_GROUP_INSIDE_CON_KEY = "group.id.inside";
    /** 主题队列实时取号通知消息 */
    public static final String THEME_QUEUE_RTIME_TAKENM_NOTICE_NEWS_KEY = "queue.rtimetakenm.notice.news";
    /** 主题队列电视APP消息推送 */
    public static final String THEME_QUEUE_TV_APP_NEWS_PUSH_KEY = "queue.tv.app.news.push";
    /** 主题队列客户微信消息推送 */
    public static final String THEME_QUEUE_CUST_WECHAT_NEWS_PUSH_KEY = "queue.cust.wechat.news.push";
    /** 主题队列客户微信银行推送 */
    public static final String THEME_QUEUE_CUST_WECHAT_BANK_PUSH_KEY = "queue.cust.wechat.bank.push";
    /** 主题队列客户短信消息推送 */
    public static final String THEME_QUEUE_CUST_MSG_NEWS_PUSH_KEY = "queue.cust.msg.news.push";
    /** 主题队列微信客户信息维护 */
    public static final String THEME_QUEUE_WECHAT_CUST_INFO_DEFEND_KEY = "queue.wechat.cust.info.defend";
    /** 主题队列上送埋点数据 */
    public static final String THEME_QUEUE_DELIVER_BURYPT_DATA_KEY = "queue.deliver.burypt.data.defend";
    /** 主题队列收集营销数据 */
    public static final String THEME_QUEUE_COLLECT_MARKET_DATA_KEY = "queue.collect.market.data";
    /** 主题队列营销线索推送 */
    public static final String THEME_QUEUE_MARKET_CLUE_PUSH_KEY = "queue.market.clue.push";
    /** 主题队列实时金信微金融交易上送 */
    public static final String THEME_QUEUE_RT_MSHOP_TRANS_ACCESS_KEY = "rt.mshop.trans.access";

    /** 主题组名称外部消费 */
    public static final String THEME_GROUP_OUTSIDE_CON_NAME = "外部消费";
    /** 主题组名称内部消费 */
    public static final String THEME_GROUP_INSIDE_CON_NAME = "内部消费";
    /** 主题名称实时取号通知消息 */
    public static final String THEME_QUEUE_RTIME_TAKENM_NOTICE_NEWS_NAME = "实时取号通知消息";
    /** 主题名称电视APP消息推送 */
    public static final String THEME_QUEUE_TV_APP_NEWS_PUSH_NAME = "电视APP消息推送";
    /** 主题名称客户微信消息推送 */
    public static final String THEME_QUEUE_CUST_WECHAT_NEWS_PUSH_NAME = "客户微信消息推送";
    /** 主题名称客户微信银行推送 */
    public static final String THEME_QUEUE_CUST_WECHAT_BANK_PUSH_NAME = "客户微信银行推送";
    /** 主题名称客户短信消息推送 */
    public static final String THEME_QUEUE_CUST_MSG_NEWS_PUSH_NAME = "客户短信消息推送";
    /** 主题名称微信客户信息维护 */
    public static final String THEME_QUEUE_WECHAT_CUST_INFO_DEFEND_NAME = "微信客户信息维护";
    /** 主题名称上送埋点数据 */
    public static final String THEME_QUEUE_DELIVER_BURYPT_DATA_NAME = "上送埋点数据";
    /** 主题名称收集营销数据 */
    public static final String THEME_QUEUE_COLLECT_MARKET_DATA_NAME = "收集营销数据";
    /** 主题名称营销线索推送 */
    public static final String THEME_QUEUE_MARKET_CLUE_PUSH_NAME = "营销线索推送";
    /** 主题名称实时金信微金融交易上送 */
    public static final String THEME_QUEUE_RT_MSHOP_TRANS_ACCESS_NAME = "实时金信微金融交易上送";
}
