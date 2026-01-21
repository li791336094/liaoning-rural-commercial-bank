package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--远程银行营业时间查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013002101-远程银行营业时间查询V1.0.xlsx
 */
public class MshopDockEsbCFTSG013002101ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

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
	public Map<String, Object> getMshopDockEsbCFTSG013002101ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG013002101ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG013002101ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG013002101ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG013002101ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG013002101ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG013002101ReqEntityMapAppHead);
        }
        // 交易渠道
        mshopDockEsbCFTSG013002101ReqEntityMapBody.put("tranChannel", this.tranChannel);
        mshopDockEsbCFTSG013002101ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG013002101ReqEntityMap.put("Body", mshopDockEsbCFTSG013002101ReqEntityMapBody);
		return mshopDockEsbCFTSG013002101ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG013002101ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG013002101ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG013002101ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG013002101ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG013002101ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG013002101ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG013002101ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG013002101ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG013002101ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG013002101ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG013002101ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG013002101ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG013002101ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG013002101ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG013002101ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG013002101ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG013002101ReqEntityMapAppHead);
        }
        // 交易渠道
        this.tranChannel = (String) mshopDockEsbCFTSG013002101ReqEntityMapBody.get("tranChannel");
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
