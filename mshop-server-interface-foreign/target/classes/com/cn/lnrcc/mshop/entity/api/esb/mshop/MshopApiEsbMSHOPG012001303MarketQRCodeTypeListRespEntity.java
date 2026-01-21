package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.utils.entity.BaseEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--营销二维码类别列表--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001303-营销二维码类别列表获取V1.1.xlsx
 */
public class MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 类别ID */
    private String typeId = null;

    /** 类别名称 */
    private String typeName = null;

    /** 类别类型 */
    private String typeType = null;

    /** 业务跳转ID */
    private String serviceJumpId = null;

    /** 业务跳转名称 */
    private String serviceJumpName = null;

    /** 业务类型 */
    private String serviceType = null;

    /** 动态参数 */
    private String dynamicParam = null;

    /** 类型地址 */
    private String typeAddr = null;

	/**
	 * @return 类别ID
	 */
	public String getTypeId() {
		return this.typeId;
	}

	/**
	 * @param 类别ID
	 */
	public void setTypeId(String typeId) {
		this.typeId = typeId;
	}

	/**
	 * @return 类别名称
	 */
	public String getTypeName() {
		return this.typeName;
	}

	/**
	 * @param 类别名称
	 */
	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	/**
	 * @return 类别类型
	 */
	public String getTypeType() {
		return this.typeType;
	}

	/**
	 * @param 类别类型
	 */
	public void setTypeType(String typeType) {
		this.typeType = typeType;
	}

	/**
	 * @return 业务跳转ID
	 */
	public String getServiceJumpId() {
		return this.serviceJumpId;
	}

	/**
	 * @param 业务跳转ID
	 */
	public void setServiceJumpId(String serviceJumpId) {
		this.serviceJumpId = serviceJumpId;
	}

	/**
	 * @return 业务跳转名称
	 */
	public String getServiceJumpName() {
		return this.serviceJumpName;
	}

	/**
	 * @param 业务跳转名称
	 */
	public void setServiceJumpName(String serviceJumpName) {
		this.serviceJumpName = serviceJumpName;
	}

	/**
	 * @return 业务类型
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	/**
	 * @return 动态参数
	 */
	public String getDynamicParam() {
		return this.dynamicParam;
	}

	/**
	 * @param 动态参数
	 */
	public void setDynamicParam(String dynamicParam) {
		this.dynamicParam = dynamicParam;
	}

	/**
	 * @return 类型地址
	 */
	public String getTypeAddr() {
		return this.typeAddr;
	}

	/**
	 * @param 类型地址
	 */
	public void setTypeAddr(String typeAddr) {
		this.typeAddr = typeAddr;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap = new HashMap<String, Object>();
        // 类别ID
        mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.put("typeId", this.typeId);
        // 类别名称
        mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.put("typeName", this.typeName);
        // 类别类型
        mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.put("typeType", this.typeType);
        // 业务跳转ID
        if (super.isNotEmpty(this.serviceJumpId)) {
            mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.put("serviceJumpId", this.serviceJumpId);
        }
        // 业务跳转名称
        if (super.isNotEmpty(this.serviceJumpName)) {
            mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.put("serviceJumpName", this.serviceJumpName);
        }
        // 业务类型
        if (super.isNotEmpty(this.serviceType)) {
            mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.put("serviceType", this.serviceType);
        }
        // 动态参数
        if (super.isNotEmpty(this.dynamicParam)) {
            mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.put("dynamicParam", this.dynamicParam);
        }
        // 类型地址
        if (super.isNotEmpty(this.typeAddr)) {
            mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.put("typeAddr", this.typeAddr);
        }
		return mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap) {

        // 类别ID
        this.typeId = (String) mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("typeId");
        // 类别名称
        this.typeName = (String) mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("typeName");
        // 类别类型
        this.typeType = (String) mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("typeType");
        // 业务跳转ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("serviceJumpId"))) {
            this.serviceJumpId = (String) mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("serviceJumpId");
        }

        // 业务跳转名称
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("serviceJumpName"))) {
            this.serviceJumpName = (String) mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("serviceJumpName");
        }

        // 业务类型
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("serviceType"))) {
            this.serviceType = (String) mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("serviceType");
        }

        // 动态参数
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("dynamicParam"))) {
            this.dynamicParam = (String) mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("dynamicParam");
        }

        // 类型地址
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("typeAddr"))) {
            this.typeAddr = (String) mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap.get("typeAddr");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity(MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity) {

        // 类别ID
        this.typeId = mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.getTypeId();

        // 类别名称
        this.typeName = mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.getTypeName();

        // 类别类型
        this.typeType = mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.getTypeType();

        // 业务跳转ID
        this.serviceJumpId = mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.getServiceJumpId();

        // 业务跳转名称
        this.serviceJumpName = mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.getServiceJumpName();

        // 业务类型
        this.serviceType = mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.getServiceType();

        // 动态参数
        this.dynamicParam = mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.getDynamicParam();

        // 类型地址
        this.typeAddr = mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.getTypeAddr();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.typeId)) {
            super.setMessage("该请求参数typeId为空！");
            return false;
        }
        if (super.isEmpty(this.typeName)) {
            super.setMessage("该请求参数typeName为空！");
            return false;
        }
        if (super.isEmpty(this.typeType)) {
            super.setMessage("该请求参数typeType为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.typeId) && this.typeId.length() > 1) {
            super.setMessage("该请求参数typeId:[" + this.typeId + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.typeName) && this.typeName.length() > 50) {
            super.setMessage("该请求参数typeName:[" + this.typeName + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.typeType) && this.typeType.length() > 1) {
            super.setMessage("该请求参数typeType:[" + this.typeType + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.serviceJumpId) && this.serviceJumpId.length() > 4) {
            super.setMessage("该请求参数serviceJumpId:[" + this.serviceJumpId + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.serviceJumpName) && this.serviceJumpName.length() > 50) {
            super.setMessage("该请求参数serviceJumpName:[" + this.serviceJumpName + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.serviceType) && this.serviceType.length() > 1) {
            super.setMessage("该请求参数serviceType:[" + this.serviceType + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.dynamicParam) && this.dynamicParam.length() > 500) {
            super.setMessage("该请求参数dynamicParam:[" + this.dynamicParam + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.typeAddr) && this.typeAddr.length() > 200) {
            super.setMessage("该请求参数typeAddr:[" + this.typeAddr + "]超过规定最大长度（200位）！");
            return false;
        }
		return true;
	}

}
