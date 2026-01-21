package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--申请排队--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002301-申请排队V1.6.xlsx
 */
public class MshopDockEsbCFTSC022002301RespEntity extends MshopDockEsbCFTSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 队列日期 */
    private String queueDate = null;

    /** 队列号 */
    private String queueNum = null;

    /** 队列标志 */
    private String queueFlag = null;

    /** 排队人数 */
    private String waitingNum = null;

	/**
	 * @return 队列日期
	 */
	public String getQueueDate() {
		return this.queueDate;
	}

	/**
	 * @param 队列日期
	 */
	public void setQueueDate(String queueDate) {
		this.queueDate = queueDate;
	}

	/**
	 * @return 队列号
	 */
	public String getQueueNum() {
		return this.queueNum;
	}

	/**
	 * @param 队列号
	 */
	public void setQueueNum(String queueNum) {
		this.queueNum = queueNum;
	}

	/**
	 * @return 队列标志
	 */
	public String getQueueFlag() {
		return this.queueFlag;
	}

	/**
	 * @param 队列标志
	 */
	public void setQueueFlag(String queueFlag) {
		this.queueFlag = queueFlag;
	}

	/**
	 * @return 排队人数
	 */
	public String getWaitingNum() {
		return this.waitingNum;
	}

	/**
	 * @param 排队人数
	 */
	public void setWaitingNum(String waitingNum) {
		this.waitingNum = waitingNum;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSC022002301RespEntityMap() {

		Map<String, Object> mshopDockEsbCFTSC022002301RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC022002301RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC022002301RespEntityMapAppHead = super.getMshopDockEsbCFTSCommonRespEntityMap();
        if (mshopDockEsbCFTSC022002301RespEntityMapAppHead != null) {
            mshopDockEsbCFTSC022002301RespEntityMapBody.put("AppHead", mshopDockEsbCFTSC022002301RespEntityMapAppHead);
        }
        // 队列日期
        if (super.isNotEmpty(this.queueDate)) {
            mshopDockEsbCFTSC022002301RespEntityMapBody.put("queueDate", this.queueDate);
        }
        // 队列号
        if (super.isNotEmpty(this.queueNum)) {
            mshopDockEsbCFTSC022002301RespEntityMapBody.put("queueNum", this.queueNum);
        }
        // 队列标志
        if (super.isNotEmpty(this.queueFlag)) {
            mshopDockEsbCFTSC022002301RespEntityMapBody.put("queueFlag", this.queueFlag);
        }
        // 排队人数
        if (super.isNotEmpty(this.waitingNum)) {
            mshopDockEsbCFTSC022002301RespEntityMapBody.put("waitingNum", this.waitingNum);
        }
        mshopDockEsbCFTSC022002301RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSC022002301RespEntityMap.put("Body", mshopDockEsbCFTSC022002301RespEntityMapBody);
		return mshopDockEsbCFTSC022002301RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC022002301RespEntityMap(Map<String, Object> mshopDockEsbCFTSC022002301RespEntityMap) {

        Map<String, Object> mshopDockEsbCFTSC022002301RespEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSC022002301RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSC022002301RespEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSC022002301RespEntityMap.get("Body");
        if (mshopDockEsbCFTSC022002301RespEntityMapHead != null
        		&& !mshopDockEsbCFTSC022002301RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSC022002301RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSC022002301RespEntityMapHead);
        }
        if (mshopDockEsbCFTSC022002301RespEntityMapBody == null
        		|| mshopDockEsbCFTSC022002301RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSC022002301RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSC022002301RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSC022002301RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSC022002301RespEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonRespEntityMap(mshopDockEsbCFTSC022002301RespEntityMapAppHead);
        }
        // 队列日期
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301RespEntityMapBody.get("queueDate"))) {
            this.queueDate = (String) mshopDockEsbCFTSC022002301RespEntityMapBody.get("queueDate");
        }

        // 队列号
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301RespEntityMapBody.get("queueNum"))) {
            this.queueNum = (String) mshopDockEsbCFTSC022002301RespEntityMapBody.get("queueNum");
        }

        // 队列标志
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301RespEntityMapBody.get("queueFlag"))) {
            this.queueFlag = (String) mshopDockEsbCFTSC022002301RespEntityMapBody.get("queueFlag");
        }

        // 排队人数
        if (super.isNotEmpty(mshopDockEsbCFTSC022002301RespEntityMapBody.get("waitingNum"))) {
            this.waitingNum = (String) mshopDockEsbCFTSC022002301RespEntityMapBody.get("waitingNum");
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
        if (super.isNotEmpty(this.queueDate) && this.queueDate.length() > 8) {
            super.setMessage("该请求参数queueDate:[" + this.queueDate + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.queueNum) && this.queueNum.length() > 16) {
            super.setMessage("该请求参数queueNum:[" + this.queueNum + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.queueFlag) && this.queueFlag.length() > 1) {
            super.setMessage("该请求参数queueFlag:[" + this.queueFlag + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.waitingNum) && this.waitingNum.length() > 4) {
            super.setMessage("该请求参数waitingNum:[" + this.waitingNum + "]超过规定最大长度（4位）！");
            return false;
        }
		return true;
	}

}
