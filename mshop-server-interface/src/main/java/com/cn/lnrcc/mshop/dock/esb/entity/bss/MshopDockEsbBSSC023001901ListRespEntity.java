package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001901-预约时间查询V1.2.xlsx
 */
public class MshopDockEsbBSSC023001901ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 预约起始时间 */
    private String ReserveStartTime = null;

    /** 预约结束时间 */
    private String ReserveEndTime = null;

    /** 服务时段内已预约人数 */
    private String ReserveNum = null;

    /** 时段内预约最大人数 */
    private String ReserveMaxNum = null;

	/**
	 * @return 预约起始时间
	 */
	public String getReserveStartTime() {
		return this.ReserveStartTime;
	}

	/**
	 * @param 预约起始时间
	 */
	public void setReserveStartTime(String ReserveStartTime) {
		this.ReserveStartTime = ReserveStartTime;
	}

	/**
	 * @return 预约结束时间
	 */
	public String getReserveEndTime() {
		return this.ReserveEndTime;
	}

	/**
	 * @param 预约结束时间
	 */
	public void setReserveEndTime(String ReserveEndTime) {
		this.ReserveEndTime = ReserveEndTime;
	}

	/**
	 * @return 服务时段内已预约人数
	 */
	public String getReserveNum() {
		return this.ReserveNum;
	}

	/**
	 * @param 服务时段内已预约人数
	 */
	public void setReserveNum(String ReserveNum) {
		this.ReserveNum = ReserveNum;
	}

	/**
	 * @return 时段内预约最大人数
	 */
	public String getReserveMaxNum() {
		return this.ReserveMaxNum;
	}

	/**
	 * @param 时段内预约最大人数
	 */
	public void setReserveMaxNum(String ReserveMaxNum) {
		this.ReserveMaxNum = ReserveMaxNum;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001901ListRespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001901ListRespEntityMap = new HashMap<String, Object>();
        // 预约起始时间
        if (super.isNotEmpty(this.ReserveStartTime)) {
            mshopDockEsbBSSC023001901ListRespEntityMap.put("ReserveStartTime", this.ReserveStartTime);
        }
        // 预约结束时间
        if (super.isNotEmpty(this.ReserveEndTime)) {
            mshopDockEsbBSSC023001901ListRespEntityMap.put("ReserveEndTime", this.ReserveEndTime);
        }
        // 服务时段内已预约人数
        if (super.isNotEmpty(this.ReserveNum)) {
            mshopDockEsbBSSC023001901ListRespEntityMap.put("ReserveNum", this.ReserveNum);
        }
        // 时段内预约最大人数
        if (super.isNotEmpty(this.ReserveMaxNum)) {
            mshopDockEsbBSSC023001901ListRespEntityMap.put("ReserveMaxNum", this.ReserveMaxNum);
        }
		return mshopDockEsbBSSC023001901ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001901ListRespEntityMap(Map<String, Object> mshopDockEsbBSSC023001901ListRespEntityMap) {

        // 预约起始时间
        if (super.isNotEmpty(mshopDockEsbBSSC023001901ListRespEntityMap.get("ReserveStartTime"))) {
            this.ReserveStartTime = (String) mshopDockEsbBSSC023001901ListRespEntityMap.get("ReserveStartTime");
        }

        // 预约结束时间
        if (super.isNotEmpty(mshopDockEsbBSSC023001901ListRespEntityMap.get("ReserveEndTime"))) {
            this.ReserveEndTime = (String) mshopDockEsbBSSC023001901ListRespEntityMap.get("ReserveEndTime");
        }

        // 服务时段内已预约人数
        if (super.isNotEmpty(mshopDockEsbBSSC023001901ListRespEntityMap.get("ReserveNum"))) {
            this.ReserveNum = (String) mshopDockEsbBSSC023001901ListRespEntityMap.get("ReserveNum");
        }

        // 时段内预约最大人数
        if (super.isNotEmpty(mshopDockEsbBSSC023001901ListRespEntityMap.get("ReserveMaxNum"))) {
            this.ReserveMaxNum = (String) mshopDockEsbBSSC023001901ListRespEntityMap.get("ReserveMaxNum");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001901ListRespEntity(MshopDockEsbBSSC023001901ListRespEntity mshopDockEsbBSSC023001901ListRespEntity) {

        // 预约起始时间
        this.ReserveStartTime = mshopDockEsbBSSC023001901ListRespEntity.getReserveStartTime();

        // 预约结束时间
        this.ReserveEndTime = mshopDockEsbBSSC023001901ListRespEntity.getReserveEndTime();

        // 服务时段内已预约人数
        this.ReserveNum = mshopDockEsbBSSC023001901ListRespEntity.getReserveNum();

        // 时段内预约最大人数
        this.ReserveMaxNum = mshopDockEsbBSSC023001901ListRespEntity.getReserveMaxNum();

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
        if (super.isNotEmpty(this.ReserveStartTime) && this.ReserveStartTime.length() > 32) {
            super.setMessage("该请求参数ReserveStartTime:[" + this.ReserveStartTime + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveEndTime) && this.ReserveEndTime.length() > 32) {
            super.setMessage("该请求参数ReserveEndTime:[" + this.ReserveEndTime + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveNum) && this.ReserveNum.length() > 32) {
            super.setMessage("该请求参数ReserveNum:[" + this.ReserveNum + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveMaxNum) && this.ReserveMaxNum.length() > 32) {
            super.setMessage("该请求参数ReserveMaxNum:[" + this.ReserveMaxNum + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
