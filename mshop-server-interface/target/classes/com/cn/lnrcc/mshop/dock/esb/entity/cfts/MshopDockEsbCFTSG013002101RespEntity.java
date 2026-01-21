package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--远程银行营业时间查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013002101-远程银行营业时间查询V1.0.xlsx
 */
public class MshopDockEsbCFTSG013002101RespEntity extends MshopDockEsbCFTSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 开始营业时间 */
    private String startTime = null;

    /** 结束营业时间 */
    private String endTime = null;

	/**
	 * @return 开始营业时间
	 */
	public String getStartTime() {
		return this.startTime;
	}

	/**
	 * @param 开始营业时间
	 */
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	/**
	 * @return 结束营业时间
	 */
	public String getEndTime() {
		return this.endTime;
	}

	/**
	 * @param 结束营业时间
	 */
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG013002101RespEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG013002101RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG013002101RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG013002101RespEntityMapAppHead = super.getMshopDockEsbCFTSCommonRespEntityMap();
        if (mshopDockEsbCFTSG013002101RespEntityMapAppHead != null) {
            mshopDockEsbCFTSG013002101RespEntityMapBody.put("AppHead", mshopDockEsbCFTSG013002101RespEntityMapAppHead);
        }
        // 开始营业时间
        if (super.isNotEmpty(this.startTime)) {
            mshopDockEsbCFTSG013002101RespEntityMapBody.put("startTime", this.startTime);
        }
        // 结束营业时间
        if (super.isNotEmpty(this.endTime)) {
            mshopDockEsbCFTSG013002101RespEntityMapBody.put("endTime", this.endTime);
        }
        mshopDockEsbCFTSG013002101RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG013002101RespEntityMap.put("Body", mshopDockEsbCFTSG013002101RespEntityMapBody);
		return mshopDockEsbCFTSG013002101RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG013002101RespEntityMap(Map<String, Object> mshopDockEsbCFTSG013002101RespEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG013002101RespEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG013002101RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG013002101RespEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG013002101RespEntityMap.get("Body");
        if (mshopDockEsbCFTSG013002101RespEntityMapHead != null
        		&& !mshopDockEsbCFTSG013002101RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG013002101RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG013002101RespEntityMapHead);
        }
        if (mshopDockEsbCFTSG013002101RespEntityMapBody == null
        		|| mshopDockEsbCFTSG013002101RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG013002101RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG013002101RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG013002101RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG013002101RespEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonRespEntityMap(mshopDockEsbCFTSG013002101RespEntityMapAppHead);
        }
        // 开始营业时间
        if (super.isNotEmpty(mshopDockEsbCFTSG013002101RespEntityMapBody.get("startTime"))) {
            this.startTime = (String) mshopDockEsbCFTSG013002101RespEntityMapBody.get("startTime");
        }

        // 结束营业时间
        if (super.isNotEmpty(mshopDockEsbCFTSG013002101RespEntityMapBody.get("endTime"))) {
            this.endTime = (String) mshopDockEsbCFTSG013002101RespEntityMapBody.get("endTime");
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
        if (super.isNotEmpty(this.startTime) && this.startTime.length() > 8) {
            super.setMessage("该请求参数startTime:[" + this.startTime + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.endTime) && this.endTime.length() > 8) {
            super.setMessage("该请求参数endTime:[" + this.endTime + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
