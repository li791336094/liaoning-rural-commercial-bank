package com.cn.lnrcc.mshop.dock.esb.entity.ostp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002ResultRespEntity;

/**
 * @金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--数据信息列表--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-M012001002-通用OCR识别V1.2.xlsx
 */
public class MshopDockEsbOSTPM012001002DataRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 流水号 */
    private String tradingFlowNo = null;

    /** 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果信息列表--应答--实体 */
    private MshopDockEsbOSTPM012001002ResultRespEntity mshopDockEsbOSTPM012001002ResultRespEntity = new MshopDockEsbOSTPM012001002ResultRespEntity();

	/**
	 * @return 流水号
	 */
	public String getTradingFlowNo() {
		return this.tradingFlowNo;
	}

	/**
	 * @param 流水号
	 */
	public void setTradingFlowNo(String tradingFlowNo) {
		this.tradingFlowNo = tradingFlowNo;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果信息列表--应答--实体
	 */
	public MshopDockEsbOSTPM012001002ResultRespEntity getMshopDockEsbOSTPM012001002ResultRespEntity() {
		return this.mshopDockEsbOSTPM012001002ResultRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果信息列表--应答--实体
	 */
	public void setMshopDockEsbOSTPM012001002ResultRespEntity(MshopDockEsbOSTPM012001002ResultRespEntity mshopDockEsbOSTPM012001002ResultRespEntity) {
		this.mshopDockEsbOSTPM012001002ResultRespEntity = mshopDockEsbOSTPM012001002ResultRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOSTPM012001002DataRespEntityMap() {

		Map<String, Object> mshopDockEsbOSTPM012001002DataRespEntityMap = new HashMap<String, Object>();
        // 流水号
        if (super.isNotEmpty(this.tradingFlowNo)) {
            mshopDockEsbOSTPM012001002DataRespEntityMap.put("tradingFlowNo", this.tradingFlowNo);
        }
        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果信息列表--应答--实体
        mshopDockEsbOSTPM012001002DataRespEntityMap.put("result", this.mshopDockEsbOSTPM012001002ResultRespEntity.getMshopDockEsbOSTPM012001002ResultRespEntityMap());
		return mshopDockEsbOSTPM012001002DataRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002DataRespEntityMap(Map<String, Object> mshopDockEsbOSTPM012001002DataRespEntityMap) {

        // 流水号
        if (super.isNotEmpty(mshopDockEsbOSTPM012001002DataRespEntityMap.get("tradingFlowNo"))) {
            this.tradingFlowNo = (String) mshopDockEsbOSTPM012001002DataRespEntityMap.get("tradingFlowNo");
        }

        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果信息列表--应答--实体
        MshopDockEsbOSTPM012001002ResultRespEntity mshopDockEsbOSTPM012001002ResultRespEntity = new MshopDockEsbOSTPM012001002ResultRespEntity();
        mshopDockEsbOSTPM012001002ResultRespEntity.setMshopDockEsbOSTPM012001002ResultRespEntityMap((Map<String, Object>) mshopDockEsbOSTPM012001002DataRespEntityMap.get("result"));
        this.mshopDockEsbOSTPM012001002ResultRespEntity = mshopDockEsbOSTPM012001002ResultRespEntity;
	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002DataRespEntity(MshopDockEsbOSTPM012001002DataRespEntity mshopDockEsbOSTPM012001002DataRespEntity) {

        // 流水号
        this.tradingFlowNo = mshopDockEsbOSTPM012001002DataRespEntity.getTradingFlowNo();

        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果信息列表--应答--实体
        this.mshopDockEsbOSTPM012001002ResultRespEntity = mshopDockEsbOSTPM012001002DataRespEntity.getMshopDockEsbOSTPM012001002ResultRespEntity();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.mshopDockEsbOSTPM012001002ResultRespEntity)) {
            super.setMessage("该请求参数mshopDockEsbOSTPM012001002ResultRespEntity为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.tradingFlowNo) && this.tradingFlowNo.length() > 64) {
            super.setMessage("该请求参数tradingFlowNo:[" + this.tradingFlowNo + "]超过规定最大长度（64位）！");
            return false;
        }
		return true;
	}

}
