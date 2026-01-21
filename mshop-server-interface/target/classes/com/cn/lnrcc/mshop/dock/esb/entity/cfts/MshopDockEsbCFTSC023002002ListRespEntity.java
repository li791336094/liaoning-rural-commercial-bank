package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002002-可排队业务查询V1.2.xlsx
 */
public class MshopDockEsbCFTSC023002002ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 交易码 */
    private String tranCode = null;

    /** 交易名称 */
    private String tranName = null;

    /** 备注信息 */
    private String remark = null;

	/**
	 * @return 交易码
	 */
	public String getTranCode() {
		return this.tranCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	/**
	 * @return 交易名称
	 */
	public String getTranName() {
		return this.tranName;
	}

	/**
	 * @param 交易名称
	 */
	public void setTranName(String tranName) {
		this.tranName = tranName;
	}

	/**
	 * @return 备注信息
	 */
	public String getRemark() {
		return this.remark;
	}

	/**
	 * @param 备注信息
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSC023002002ListRespEntityMap() {

		Map<String, Object> mshopDockEsbCFTSC023002002ListRespEntityMap = new HashMap<String, Object>();
        // 交易码
        if (super.isNotEmpty(this.tranCode)) {
            mshopDockEsbCFTSC023002002ListRespEntityMap.put("tranCode", this.tranCode);
        }
        // 交易名称
        if (super.isNotEmpty(this.tranName)) {
            mshopDockEsbCFTSC023002002ListRespEntityMap.put("tranName", this.tranName);
        }
        // 备注信息
        if (super.isNotEmpty(this.remark)) {
            mshopDockEsbCFTSC023002002ListRespEntityMap.put("remark", this.remark);
        }
		return mshopDockEsbCFTSC023002002ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC023002002ListRespEntityMap(Map<String, Object> mshopDockEsbCFTSC023002002ListRespEntityMap) {

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSC023002002ListRespEntityMap.get("tranCode"))) {
            this.tranCode = (String) mshopDockEsbCFTSC023002002ListRespEntityMap.get("tranCode");
        }

        // 交易名称
        if (super.isNotEmpty(mshopDockEsbCFTSC023002002ListRespEntityMap.get("tranName"))) {
            this.tranName = (String) mshopDockEsbCFTSC023002002ListRespEntityMap.get("tranName");
        }

        // 备注信息
        if (super.isNotEmpty(mshopDockEsbCFTSC023002002ListRespEntityMap.get("remark"))) {
            this.remark = (String) mshopDockEsbCFTSC023002002ListRespEntityMap.get("remark");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC023002002ListRespEntity(MshopDockEsbCFTSC023002002ListRespEntity mshopDockEsbCFTSC023002002ListRespEntity) {

        // 交易码
        this.tranCode = mshopDockEsbCFTSC023002002ListRespEntity.getTranCode();

        // 交易名称
        this.tranName = mshopDockEsbCFTSC023002002ListRespEntity.getTranName();

        // 备注信息
        this.remark = mshopDockEsbCFTSC023002002ListRespEntity.getRemark();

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
        if (super.isNotEmpty(this.tranCode) && this.tranCode.length() > 10) {
            super.setMessage("该请求参数tranCode:[" + this.tranCode + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.tranName) && this.tranName.length() > 50) {
            super.setMessage("该请求参数tranName:[" + this.tranName + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.remark) && this.remark.length() > 128) {
            super.setMessage("该请求参数remark:[" + this.remark + "]超过规定最大长度（128位）！");
            return false;
        }
		return true;
	}

}
