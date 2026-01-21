package com.cn.lnrcc.mshop.dock.esb.entity.ostp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002AttrsRespEntity;

/**
 * @金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--识别结果对象数组--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-M012001002-通用OCR识别V1.2.xlsx
 */
public class MshopDockEsbOSTPM012001002ObjectsRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 字段名称英文描述 */
    private String key = null;

    /** ID */
    private String id = null;

    /** 字段名称 */
    private String name = null;

    /** 对象类型 */
    private String objectType = null;

    /** 字段值 */
    private String value = null;

    /** 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--字段ID--应答--实体 */
    private MshopDockEsbOSTPM012001002AttrsRespEntity mshopDockEsbOSTPM012001002AttrsRespEntity = new MshopDockEsbOSTPM012001002AttrsRespEntity();

	/**
	 * @return 字段名称英文描述
	 */
	public String getKey() {
		return this.key;
	}

	/**
	 * @param 字段名称英文描述
	 */
	public void setKey(String key) {
		this.key = key;
	}

	/**
	 * @return ID
	 */
	public String getId() {
		return this.id;
	}

	/**
	 * @param ID
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @return 字段名称
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * @param 字段名称
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return 对象类型
	 */
	public String getObjectType() {
		return this.objectType;
	}

	/**
	 * @param 对象类型
	 */
	public void setObjectType(String objectType) {
		this.objectType = objectType;
	}

	/**
	 * @return 字段值
	 */
	public String getValue() {
		return this.value;
	}

	/**
	 * @param 字段值
	 */
	public void setValue(String value) {
		this.value = value;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--字段ID--应答--实体
	 */
	public MshopDockEsbOSTPM012001002AttrsRespEntity getMshopDockEsbOSTPM012001002AttrsRespEntity() {
		return this.mshopDockEsbOSTPM012001002AttrsRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--字段ID--应答--实体
	 */
	public void setMshopDockEsbOSTPM012001002AttrsRespEntity(MshopDockEsbOSTPM012001002AttrsRespEntity mshopDockEsbOSTPM012001002AttrsRespEntity) {
		this.mshopDockEsbOSTPM012001002AttrsRespEntity = mshopDockEsbOSTPM012001002AttrsRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOSTPM012001002ObjectsRespEntityMap() {

		Map<String, Object> mshopDockEsbOSTPM012001002ObjectsRespEntityMap = new HashMap<String, Object>();
        // 字段名称英文描述
        mshopDockEsbOSTPM012001002ObjectsRespEntityMap.put("key", this.key);
        // ID
        mshopDockEsbOSTPM012001002ObjectsRespEntityMap.put("id", this.id);
        // 字段名称
        mshopDockEsbOSTPM012001002ObjectsRespEntityMap.put("name", this.name);
        // 对象类型
        mshopDockEsbOSTPM012001002ObjectsRespEntityMap.put("objectType", this.objectType);
        // 字段值
        mshopDockEsbOSTPM012001002ObjectsRespEntityMap.put("value", this.value);
        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--字段ID--应答--实体
        mshopDockEsbOSTPM012001002ObjectsRespEntityMap.put("attrs", this.mshopDockEsbOSTPM012001002AttrsRespEntity.getMshopDockEsbOSTPM012001002AttrsRespEntityMap());
		return mshopDockEsbOSTPM012001002ObjectsRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002ObjectsRespEntityMap(Map<String, Object> mshopDockEsbOSTPM012001002ObjectsRespEntityMap) {

        // 字段名称英文描述
        this.key = (String) mshopDockEsbOSTPM012001002ObjectsRespEntityMap.get("key");
        // ID
        this.id = (String) mshopDockEsbOSTPM012001002ObjectsRespEntityMap.get("id");
        // 字段名称
        this.name = (String) mshopDockEsbOSTPM012001002ObjectsRespEntityMap.get("name");
        // 对象类型
        this.objectType = (String) mshopDockEsbOSTPM012001002ObjectsRespEntityMap.get("objectType");
        // 字段值
        this.value = (String) mshopDockEsbOSTPM012001002ObjectsRespEntityMap.get("value");
        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--字段ID--应答--实体
        MshopDockEsbOSTPM012001002AttrsRespEntity mshopDockEsbOSTPM012001002AttrsRespEntity = new MshopDockEsbOSTPM012001002AttrsRespEntity();
        mshopDockEsbOSTPM012001002AttrsRespEntity.setMshopDockEsbOSTPM012001002AttrsRespEntityMap((Map<String, Object>) mshopDockEsbOSTPM012001002ObjectsRespEntityMap.get("attrs"));
        this.mshopDockEsbOSTPM012001002AttrsRespEntity = mshopDockEsbOSTPM012001002AttrsRespEntity;
	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002ObjectsRespEntity(MshopDockEsbOSTPM012001002ObjectsRespEntity mshopDockEsbOSTPM012001002ObjectsRespEntity) {

        // 字段名称英文描述
        this.key = mshopDockEsbOSTPM012001002ObjectsRespEntity.getKey();

        // ID
        this.id = mshopDockEsbOSTPM012001002ObjectsRespEntity.getId();

        // 字段名称
        this.name = mshopDockEsbOSTPM012001002ObjectsRespEntity.getName();

        // 对象类型
        this.objectType = mshopDockEsbOSTPM012001002ObjectsRespEntity.getObjectType();

        // 字段值
        this.value = mshopDockEsbOSTPM012001002ObjectsRespEntity.getValue();

        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--字段ID--应答--实体
        this.mshopDockEsbOSTPM012001002AttrsRespEntity = mshopDockEsbOSTPM012001002ObjectsRespEntity.getMshopDockEsbOSTPM012001002AttrsRespEntity();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.key)) {
            super.setMessage("该请求参数key为空！");
            return false;
        }
        if (super.isEmpty(this.id)) {
            super.setMessage("该请求参数id为空！");
            return false;
        }
        if (super.isEmpty(this.name)) {
            super.setMessage("该请求参数name为空！");
            return false;
        }
        if (super.isEmpty(this.objectType)) {
            super.setMessage("该请求参数objectType为空！");
            return false;
        }
        if (super.isEmpty(this.value)) {
            super.setMessage("该请求参数value为空！");
            return false;
        }
        if (super.isEmpty(this.mshopDockEsbOSTPM012001002AttrsRespEntity)) {
            super.setMessage("该请求参数mshopDockEsbOSTPM012001002AttrsRespEntity为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.key) && this.key.length() > 128) {
            super.setMessage("该请求参数key:[" + this.key + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.id) && this.id.length() > 128) {
            super.setMessage("该请求参数id:[" + this.id + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.name) && this.name.length() > 256) {
            super.setMessage("该请求参数name:[" + this.name + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.objectType) && this.objectType.length() > 128) {
            super.setMessage("该请求参数objectType:[" + this.objectType + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.value) && this.value.length() > 4096) {
            super.setMessage("该请求参数value:[" + this.value + "]超过规定最大长度（4096位）！");
            return false;
        }
		return true;
	}

}
