package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002002-可排队业务查询V1.2.xlsx
 */
public class MshopDockEsbCFTSC023002002ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 交易渠道 */
    private String tranChannel = null;

	/**
	 * @return 交易渠道
	 */
	public String getTranChannel() {
		return this.tranChannel;
	}

	/**
	 * @param 交易渠道
	 */
	public void setTranChannel(String tranChannel) {
		this.tranChannel = tranChannel;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSC023002002ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSC023002002ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC023002002ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC023002002ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSC023002002ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSC023002002ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSC023002002ReqEntityMapAppHead);
        }
        // 交易渠道
        mshopDockEsbCFTSC023002002ReqEntityMapBody.put("tranChannel", this.tranChannel);
        mshopDockEsbCFTSC023002002ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSC023002002ReqEntityMap.put("Body", mshopDockEsbCFTSC023002002ReqEntityMapBody);
		return mshopDockEsbCFTSC023002002ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC023002002ReqEntityMap(Map<String, Object> mshopDockEsbCFTSC023002002ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSC023002002ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSC023002002ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSC023002002ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSC023002002ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSC023002002ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSC023002002ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSC023002002ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSC023002002ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSC023002002ReqEntityMapBody == null
        		|| mshopDockEsbCFTSC023002002ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSC023002002ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSC023002002ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSC023002002ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSC023002002ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSC023002002ReqEntityMapAppHead);
        }
        // 交易渠道
        this.tranChannel = (String) mshopDockEsbCFTSC023002002ReqEntityMapBody.get("tranChannel");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.tranChannel)) {
            super.setMessage("该请求参数tranChannel为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.tranChannel) && this.tranChannel.length() > 8) {
            super.setMessage("该请求参数tranChannel:[" + this.tranChannel + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
