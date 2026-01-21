package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--排队人数查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002001-排队人数查询V1.1.xlsx
 */
public class MshopDockEsbCFTSC023002001RespEntity extends MshopDockEsbCFTSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 排队人数 */
    private String waitingNum = null;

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
	public Map<String, Object> getMshopDockEsbCFTSC023002001RespEntityMap() {

		Map<String, Object> mshopDockEsbCFTSC023002001RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC023002001RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC023002001RespEntityMapAppHead = super.getMshopDockEsbCFTSCommonRespEntityMap();
        if (mshopDockEsbCFTSC023002001RespEntityMapAppHead != null) {
            mshopDockEsbCFTSC023002001RespEntityMapBody.put("AppHead", mshopDockEsbCFTSC023002001RespEntityMapAppHead);
        }
        // 排队人数
        if (super.isNotEmpty(this.waitingNum)) {
            mshopDockEsbCFTSC023002001RespEntityMapBody.put("waitingNum", this.waitingNum);
        }
        mshopDockEsbCFTSC023002001RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSC023002001RespEntityMap.put("Body", mshopDockEsbCFTSC023002001RespEntityMapBody);
		return mshopDockEsbCFTSC023002001RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC023002001RespEntityMap(Map<String, Object> mshopDockEsbCFTSC023002001RespEntityMap) {

        Map<String, Object> mshopDockEsbCFTSC023002001RespEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSC023002001RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSC023002001RespEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSC023002001RespEntityMap.get("Body");
        if (mshopDockEsbCFTSC023002001RespEntityMapHead != null
        		&& !mshopDockEsbCFTSC023002001RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSC023002001RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSC023002001RespEntityMapHead);
        }
        if (mshopDockEsbCFTSC023002001RespEntityMapBody == null
        		|| mshopDockEsbCFTSC023002001RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSC023002001RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSC023002001RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSC023002001RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSC023002001RespEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonRespEntityMap(mshopDockEsbCFTSC023002001RespEntityMapAppHead);
        }
        // 排队人数
        if (super.isNotEmpty(mshopDockEsbCFTSC023002001RespEntityMapBody.get("waitingNum"))) {
            this.waitingNum = (String) mshopDockEsbCFTSC023002001RespEntityMapBody.get("waitingNum");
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
        if (super.isNotEmpty(this.waitingNum) && this.waitingNum.length() > 4) {
            super.setMessage("该请求参数waitingNum:[" + this.waitingNum + "]超过规定最大长度（4位）！");
            return false;
        }
		return true;
	}

}
