package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--取消排队--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002302-取消排队V1.3.xlsx
 */
public class MshopDockEsbCFTSC022002302RespEntity extends MshopDockEsbCFTSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 返回信息 */
    private String backResult = null;

	/**
	 * @return 返回信息
	 */
	public String getBackResult() {
		return this.backResult;
	}

	/**
	 * @param 返回信息
	 */
	public void setBackResult(String backResult) {
		this.backResult = backResult;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSC022002302RespEntityMap() {

		Map<String, Object> mshopDockEsbCFTSC022002302RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC022002302RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC022002302RespEntityMapAppHead = super.getMshopDockEsbCFTSCommonRespEntityMap();
        if (mshopDockEsbCFTSC022002302RespEntityMapAppHead != null) {
            mshopDockEsbCFTSC022002302RespEntityMapBody.put("AppHead", mshopDockEsbCFTSC022002302RespEntityMapAppHead);
        }
        // 返回信息
        if (super.isNotEmpty(this.backResult)) {
            mshopDockEsbCFTSC022002302RespEntityMapBody.put("backResult", this.backResult);
        }
        mshopDockEsbCFTSC022002302RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSC022002302RespEntityMap.put("Body", mshopDockEsbCFTSC022002302RespEntityMapBody);
		return mshopDockEsbCFTSC022002302RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC022002302RespEntityMap(Map<String, Object> mshopDockEsbCFTSC022002302RespEntityMap) {

        Map<String, Object> mshopDockEsbCFTSC022002302RespEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSC022002302RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSC022002302RespEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSC022002302RespEntityMap.get("Body");
        if (mshopDockEsbCFTSC022002302RespEntityMapHead != null
        		&& !mshopDockEsbCFTSC022002302RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSC022002302RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSC022002302RespEntityMapHead);
        }
        if (mshopDockEsbCFTSC022002302RespEntityMapBody == null
        		|| mshopDockEsbCFTSC022002302RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSC022002302RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSC022002302RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSC022002302RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSC022002302RespEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonRespEntityMap(mshopDockEsbCFTSC022002302RespEntityMapAppHead);
        }
        // 返回信息
        if (super.isNotEmpty(mshopDockEsbCFTSC022002302RespEntityMapBody.get("backResult"))) {
            this.backResult = (String) mshopDockEsbCFTSC022002302RespEntityMapBody.get("backResult");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.backResult) && this.backResult.length() > 8) {
            super.setMessage("该请求参数backResult:[" + this.backResult + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
