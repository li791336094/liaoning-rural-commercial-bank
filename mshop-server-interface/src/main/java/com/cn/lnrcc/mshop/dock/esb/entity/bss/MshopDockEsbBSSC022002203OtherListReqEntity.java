package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002203-对公客户辅助信息预约预填V1.8.xlsx
 */
public class MshopDockEsbBSSC022002203OtherListReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 其他证件类型 */
    private String otherIdentType = null;

    /** 其他证件号码 */
    private String otherIdentNo = null;

	/**
	 * @return 其他证件类型
	 */
	public String getOtherIdentType() {
		return this.otherIdentType;
	}

	/**
	 * @param 其他证件类型
	 */
	public void setOtherIdentType(String otherIdentType) {
		this.otherIdentType = otherIdentType;
	}

	/**
	 * @return 其他证件号码
	 */
	public String getOtherIdentNo() {
		return this.otherIdentNo;
	}

	/**
	 * @param 其他证件号码
	 */
	public void setOtherIdentNo(String otherIdentNo) {
		this.otherIdentNo = otherIdentNo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002203OtherListReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002203OtherListReqEntityMap = new HashMap<String, Object>();
        // 其他证件类型
        if (super.isNotEmpty(this.otherIdentType)) {
            mshopDockEsbBSSC022002203OtherListReqEntityMap.put("otherIdentType", this.otherIdentType);
        }
        // 其他证件号码
        if (super.isNotEmpty(this.otherIdentNo)) {
            mshopDockEsbBSSC022002203OtherListReqEntityMap.put("otherIdentNo", this.otherIdentNo);
        }
		return mshopDockEsbBSSC022002203OtherListReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203OtherListReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002203OtherListReqEntityMap) {

        // 其他证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203OtherListReqEntityMap.get("otherIdentType"))) {
            this.otherIdentType = (String) mshopDockEsbBSSC022002203OtherListReqEntityMap.get("otherIdentType");
        }

        // 其他证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC022002203OtherListReqEntityMap.get("otherIdentNo"))) {
            this.otherIdentNo = (String) mshopDockEsbBSSC022002203OtherListReqEntityMap.get("otherIdentNo");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203OtherListReqEntity(MshopDockEsbBSSC022002203OtherListReqEntity mshopDockEsbBSSC022002203OtherListReqEntity) {

        // 其他证件类型
        this.otherIdentType = mshopDockEsbBSSC022002203OtherListReqEntity.getOtherIdentType();

        // 其他证件号码
        this.otherIdentNo = mshopDockEsbBSSC022002203OtherListReqEntity.getOtherIdentNo();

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
        if (super.isNotEmpty(this.otherIdentType) && this.otherIdentType.length() > 10) {
            super.setMessage("该请求参数otherIdentType:[" + this.otherIdentType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.otherIdentNo) && this.otherIdentNo.length() > 80) {
            super.setMessage("该请求参数otherIdentNo:[" + this.otherIdentNo + "]超过规定最大长度（80位）！");
            return false;
        }
		return true;
	}

}
