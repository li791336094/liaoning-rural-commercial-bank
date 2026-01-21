package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--预约信息删除--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002102-预约信息删除V1.0.xlsx
 */
public class MshopDockEsbBSSC022002102RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 预约码 */
    private String ReserveCode = null;

	/**
	 * @return 预约码
	 */
	public String getReserveCode() {
		return this.ReserveCode;
	}

	/**
	 * @param 预约码
	 */
	public void setReserveCode(String ReserveCode) {
		this.ReserveCode = ReserveCode;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002102RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002102RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002102RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002102RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC022002102RespEntityMapAppHead != null) {
            mshopDockEsbBSSC022002102RespEntityMapBody.put("AppHead", mshopDockEsbBSSC022002102RespEntityMapAppHead);
        }
        // 预约码
        if (super.isNotEmpty(this.ReserveCode)) {
            mshopDockEsbBSSC022002102RespEntityMapBody.put("ReserveCode", this.ReserveCode);
        }
        mshopDockEsbBSSC022002102RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002102RespEntityMap.put("Body", mshopDockEsbBSSC022002102RespEntityMapBody);
		return mshopDockEsbBSSC022002102RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002102RespEntityMap(Map<String, Object> mshopDockEsbBSSC022002102RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002102RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002102RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002102RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002102RespEntityMap.get("Body");
        if (mshopDockEsbBSSC022002102RespEntityMapHead != null
        		&& !mshopDockEsbBSSC022002102RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002102RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002102RespEntityMapHead);
        }
        if (mshopDockEsbBSSC022002102RespEntityMapBody == null
        		|| mshopDockEsbBSSC022002102RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002102RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002102RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002102RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002102RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC022002102RespEntityMapAppHead);
        }
        // 预约码
        if (super.isNotEmpty(mshopDockEsbBSSC022002102RespEntityMapBody.get("ReserveCode"))) {
            this.ReserveCode = (String) mshopDockEsbBSSC022002102RespEntityMapBody.get("ReserveCode");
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
        if (super.isNotEmpty(this.ReserveCode) && this.ReserveCode.length() > 32) {
            super.setMessage("该请求参数ReserveCode:[" + this.ReserveCode + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
