package com.cn.lnrcc.mshop.dock.esb.entity.ostp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002ObjectsRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002FlagsRespEntity;

/**
 * @金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果信息列表--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-M012001002-通用OCR识别V1.2.xlsx
 */
public class MshopDockEsbOSTPM012001002ResultRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果对象数组--应答--实体 */
    private List<MshopDockEsbOSTPM012001002ObjectsRespEntity> lstMshopDockEsbOSTPM012001002ObjectsRespEntity = new ArrayList<MshopDockEsbOSTPM012001002ObjectsRespEntity>();

    /** 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--信息结构列表--应答--实体 */
    private MshopDockEsbOSTPM012001002FlagsRespEntity mshopDockEsbOSTPM012001002FlagsRespEntity = new MshopDockEsbOSTPM012001002FlagsRespEntity();

	/**
	 * @return 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果对象数组--应答--实体
	 */
	public List<MshopDockEsbOSTPM012001002ObjectsRespEntity> getLstMshopDockEsbOSTPM012001002ObjectsRespEntity() {
		return this.lstMshopDockEsbOSTPM012001002ObjectsRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果对象数组--应答--实体
	 */
	public void setLstMshopDockEsbOSTPM012001002ObjectsRespEntity(List<MshopDockEsbOSTPM012001002ObjectsRespEntity> lstMshopDockEsbOSTPM012001002ObjectsRespEntity) {
		this.lstMshopDockEsbOSTPM012001002ObjectsRespEntity = lstMshopDockEsbOSTPM012001002ObjectsRespEntity;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--信息结构列表--应答--实体
	 */
	public MshopDockEsbOSTPM012001002FlagsRespEntity getMshopDockEsbOSTPM012001002FlagsRespEntity() {
		return this.mshopDockEsbOSTPM012001002FlagsRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--信息结构列表--应答--实体
	 */
	public void setMshopDockEsbOSTPM012001002FlagsRespEntity(MshopDockEsbOSTPM012001002FlagsRespEntity mshopDockEsbOSTPM012001002FlagsRespEntity) {
		this.mshopDockEsbOSTPM012001002FlagsRespEntity = mshopDockEsbOSTPM012001002FlagsRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOSTPM012001002ResultRespEntityMap() {

		Map<String, Object> mshopDockEsbOSTPM012001002ResultRespEntityMap = new HashMap<String, Object>();
        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果对象数组--应答--实体
        mshopDockEsbOSTPM012001002ResultRespEntityMap.put("lstMshopDockEsbOSTPM012001002ObjectsRespEntity", this.lstMshopDockEsbOSTPM012001002ObjectsRespEntity);
        List<Map<String, Object>> objects = new ArrayList<Map<String, Object>>();
        for (MshopDockEsbOSTPM012001002ObjectsRespEntity mshopDockEsbOSTPM012001002ObjectsRespEntity : this.lstMshopDockEsbOSTPM012001002ObjectsRespEntity) {
            objects.add(mshopDockEsbOSTPM012001002ObjectsRespEntity.getMshopDockEsbOSTPM012001002ObjectsRespEntityMap());
        }
        mshopDockEsbOSTPM012001002ResultRespEntityMap.put("objects", objects);
        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--信息结构列表--应答--实体
        mshopDockEsbOSTPM012001002ResultRespEntityMap.put("flags", this.mshopDockEsbOSTPM012001002FlagsRespEntity.getMshopDockEsbOSTPM012001002FlagsRespEntityMap());
		return mshopDockEsbOSTPM012001002ResultRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002ResultRespEntityMap(Map<String, Object> mshopDockEsbOSTPM012001002ResultRespEntityMap) {

        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果对象数组--应答--实体
        List<Map<String, Object>> objects = (List<Map<String, Object>>) mshopDockEsbOSTPM012001002ResultRespEntityMap.get("objects");
        List<MshopDockEsbOSTPM012001002ObjectsRespEntity> lstMshopDockEsbOSTPM012001002ObjectsRespEntity = new ArrayList<MshopDockEsbOSTPM012001002ObjectsRespEntity>();
        for (Map<String, Object> lstMshopDockEsbOSTPM012001002ObjectsRespEntityMap: objects) {
            MshopDockEsbOSTPM012001002ObjectsRespEntity mshopDockEsbOSTPM012001002ObjectsRespEntity = new MshopDockEsbOSTPM012001002ObjectsRespEntity();
            mshopDockEsbOSTPM012001002ObjectsRespEntity.setMshopDockEsbOSTPM012001002ObjectsRespEntityMap(lstMshopDockEsbOSTPM012001002ObjectsRespEntityMap);
            lstMshopDockEsbOSTPM012001002ObjectsRespEntity.add(mshopDockEsbOSTPM012001002ObjectsRespEntity);
        }
        this.lstMshopDockEsbOSTPM012001002ObjectsRespEntity = lstMshopDockEsbOSTPM012001002ObjectsRespEntity;
        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--信息结构列表--应答--实体
        MshopDockEsbOSTPM012001002FlagsRespEntity mshopDockEsbOSTPM012001002FlagsRespEntity = new MshopDockEsbOSTPM012001002FlagsRespEntity();
        mshopDockEsbOSTPM012001002FlagsRespEntity.setMshopDockEsbOSTPM012001002FlagsRespEntityMap((Map<String, Object>) mshopDockEsbOSTPM012001002ResultRespEntityMap.get("flags"));
        this.mshopDockEsbOSTPM012001002FlagsRespEntity = mshopDockEsbOSTPM012001002FlagsRespEntity;
	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002ResultRespEntity(MshopDockEsbOSTPM012001002ResultRespEntity mshopDockEsbOSTPM012001002ResultRespEntity) {

        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果对象数组--应答--实体
        this.lstMshopDockEsbOSTPM012001002ObjectsRespEntity = mshopDockEsbOSTPM012001002ResultRespEntity.getLstMshopDockEsbOSTPM012001002ObjectsRespEntity();

        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--信息结构列表--应答--实体
        this.mshopDockEsbOSTPM012001002FlagsRespEntity = mshopDockEsbOSTPM012001002ResultRespEntity.getMshopDockEsbOSTPM012001002FlagsRespEntity();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.lstMshopDockEsbOSTPM012001002ObjectsRespEntity)) {
            super.setMessage("该请求参数lstMshopDockEsbOSTPM012001002ObjectsRespEntity为空！");
            return false;
        }
        if (super.isEmpty(this.mshopDockEsbOSTPM012001002FlagsRespEntity)) {
            super.setMessage("该请求参数mshopDockEsbOSTPM012001002FlagsRespEntity为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		return true;
	}

}
