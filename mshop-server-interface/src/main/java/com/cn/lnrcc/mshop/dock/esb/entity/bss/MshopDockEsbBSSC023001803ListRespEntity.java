package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001803-机构预约限额查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001803ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 最大限额 */
    private String MaxBal = null;

    /** 最小限额 */
    private String MinBal = null;

	/**
	 * @return 最大限额
	 */
	public String getMaxBal() {
		return this.MaxBal;
	}

	/**
	 * @param 最大限额
	 */
	public void setMaxBal(String MaxBal) {
		this.MaxBal = MaxBal;
	}

	/**
	 * @return 最小限额
	 */
	public String getMinBal() {
		return this.MinBal;
	}

	/**
	 * @param 最小限额
	 */
	public void setMinBal(String MinBal) {
		this.MinBal = MinBal;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001803ListRespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001803ListRespEntityMap = new HashMap<String, Object>();
        // 最大限额
        if (super.isNotEmpty(this.MaxBal)) {
            mshopDockEsbBSSC023001803ListRespEntityMap.put("MaxBal", this.MaxBal);
        }
        // 最小限额
        if (super.isNotEmpty(this.MinBal)) {
            mshopDockEsbBSSC023001803ListRespEntityMap.put("MinBal", this.MinBal);
        }
		return mshopDockEsbBSSC023001803ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001803ListRespEntityMap(Map<String, Object> mshopDockEsbBSSC023001803ListRespEntityMap) {

        // 最大限额
        if (super.isNotEmpty(mshopDockEsbBSSC023001803ListRespEntityMap.get("MaxBal"))) {
            this.MaxBal = (String) mshopDockEsbBSSC023001803ListRespEntityMap.get("MaxBal");
        }

        // 最小限额
        if (super.isNotEmpty(mshopDockEsbBSSC023001803ListRespEntityMap.get("MinBal"))) {
            this.MinBal = (String) mshopDockEsbBSSC023001803ListRespEntityMap.get("MinBal");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001803ListRespEntity(MshopDockEsbBSSC023001803ListRespEntity mshopDockEsbBSSC023001803ListRespEntity) {

        // 最大限额
        this.MaxBal = mshopDockEsbBSSC023001803ListRespEntity.getMaxBal();

        // 最小限额
        this.MinBal = mshopDockEsbBSSC023001803ListRespEntity.getMinBal();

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
        if (super.isNotEmpty(this.MaxBal) && this.MaxBal.length() > 32) {
            super.setMessage("该请求参数MaxBal:[" + this.MaxBal + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.MinBal) && this.MinBal.length() > 32) {
            super.setMessage("该请求参数MinBal:[" + this.MinBal + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
