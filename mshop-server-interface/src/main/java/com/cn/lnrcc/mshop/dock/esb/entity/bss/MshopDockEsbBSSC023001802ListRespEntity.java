package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001802-机构可预约时段查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001802ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 可预约时段 */
    private String ReserveDate = null;

	/**
	 * @return 可预约时段
	 */
	public String getReserveDate() {
		return this.ReserveDate;
	}

	/**
	 * @param 可预约时段
	 */
	public void setReserveDate(String ReserveDate) {
		this.ReserveDate = ReserveDate;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001802ListRespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001802ListRespEntityMap = new HashMap<String, Object>();
        // 可预约时段
        if (super.isNotEmpty(this.ReserveDate)) {
            mshopDockEsbBSSC023001802ListRespEntityMap.put("ReserveDate", this.ReserveDate);
        }
		return mshopDockEsbBSSC023001802ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001802ListRespEntityMap(Map<String, Object> mshopDockEsbBSSC023001802ListRespEntityMap) {

        // 可预约时段
        if (super.isNotEmpty(mshopDockEsbBSSC023001802ListRespEntityMap.get("ReserveDate"))) {
            this.ReserveDate = (String) mshopDockEsbBSSC023001802ListRespEntityMap.get("ReserveDate");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001802ListRespEntity(MshopDockEsbBSSC023001802ListRespEntity mshopDockEsbBSSC023001802ListRespEntity) {

        // 可预约时段
        this.ReserveDate = mshopDockEsbBSSC023001802ListRespEntity.getReserveDate();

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
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 50) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（50位）！");
            return false;
        }
		return true;
	}

}
