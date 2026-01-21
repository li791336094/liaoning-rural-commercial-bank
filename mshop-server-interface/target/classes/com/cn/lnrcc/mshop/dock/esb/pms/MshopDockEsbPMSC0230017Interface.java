package com.cn.lnrcc.mshop.dock.esb.pms;

import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001701ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001701RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001702ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001702RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001703ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001703RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001704ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001704RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001705ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001705RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001706ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001706RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbPMSC0230017Interface {

//    /** 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbPMSC0230017Interface mshopDockEsbPMSC0230017Interface;

    /**
     * @调用客户活动收益历史查询
     * @param mshopDockEsbPMSC023001701ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--请求--实体
     * @return MshopDockEsbPMSC023001701RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001701RespEntity call01ToS10080(MshopDockEsbPMSC023001701ReqEntity mshopDockEsbPMSC023001701ReqEntity) throws Exception;

    /**
     * @调用客户参与活动查询
     * @param mshopDockEsbPMSC023001702ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--请求--实体
     * @return MshopDockEsbPMSC023001702RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001702RespEntity call02ToS10070(MshopDockEsbPMSC023001702ReqEntity mshopDockEsbPMSC023001702ReqEntity) throws Exception;

    /**
     * @调用客户持有权益查询
     * @param mshopDockEsbPMSC023001703ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--请求--实体
     * @return MshopDockEsbPMSC023001703RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001703RespEntity call03ToS10060(MshopDockEsbPMSC023001703ReqEntity mshopDockEsbPMSC023001703ReqEntity) throws Exception;

    /**
     * @调用客户持仓明细查询
     * @param mshopDockEsbPMSC023001704ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓明细查询--请求--实体
     * @return MshopDockEsbPMSC023001704RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓明细查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001704RespEntity call04ToS10050(MshopDockEsbPMSC023001704ReqEntity mshopDockEsbPMSC023001704ReqEntity) throws Exception;

    /**
     * @调用客户可持有权益查询
     * @param mshopDockEsbPMSC023001705ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--请求--实体
     * @return MshopDockEsbPMSC023001705RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001705RespEntity call05ToS10090(MshopDockEsbPMSC023001705ReqEntity mshopDockEsbPMSC023001705ReqEntity) throws Exception;

    /**
     * @调用客户持仓查询(列表)
     * @param mshopDockEsbPMSC023001706ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--请求--实体
     * @return MshopDockEsbPMSC023001706RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001706RespEntity call06ToS10051(MshopDockEsbPMSC023001706ReqEntity mshopDockEsbPMSC023001706ReqEntity) throws Exception;

}
