package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.utils.entity.BaseEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--产品列表--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001304-指定类别产品列表获取V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001304ProductListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品信息 */
    private String productInfo = null;

    /** 动态参数 */
    private String dynamicParam = null;

	/**
	 * @return 产品信息
	 */
	public String getProductInfo() {
		return this.productInfo;
	}

	/**
	 * @param 产品信息
	 */
	public void setProductInfo(String productInfo) {
		this.productInfo = productInfo;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001304ProductListRespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001304ProductListRespEntityMap = new HashMap<String, Object>();
        // 产品信息
        mshopApiEsbMSHOPG012001304ProductListRespEntityMap.put("productInfo", this.productInfo);
        // 动态参数
        mshopApiEsbMSHOPG012001304ProductListRespEntityMap.put("dynamicParam", this.dynamicParam);
		return mshopApiEsbMSHOPG012001304ProductListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001304ProductListRespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001304ProductListRespEntityMap) {

        // 产品信息
        this.productInfo = (String) mshopApiEsbMSHOPG012001304ProductListRespEntityMap.get("productInfo");
        // 动态参数
        this.dynamicParam = (String) mshopApiEsbMSHOPG012001304ProductListRespEntityMap.get("dynamicParam");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001304ProductListRespEntity(MshopApiEsbMSHOPG012001304ProductListRespEntity mshopApiEsbMSHOPG012001304ProductListRespEntity) {

        // 产品信息
        this.productInfo = mshopApiEsbMSHOPG012001304ProductListRespEntity.getProductInfo();

        // 动态参数
        this.dynamicParam = mshopApiEsbMSHOPG012001304ProductListRespEntity.getDynamicParam();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.productInfo)) {
            super.setMessage("该请求参数productInfo为空！");
            return false;
        }
        if (super.isEmpty(this.dynamicParam)) {
            super.setMessage("该请求参数dynamicParam为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.productInfo) && this.productInfo.length() > 5000) {
            super.setMessage("该请求参数productInfo:[" + this.productInfo + "]超过规定最大长度（5000位）！");
            return false;
        }
        if (super.isNotEmpty(this.dynamicParam) && this.dynamicParam.length() > 500) {
            super.setMessage("该请求参数dynamicParam:[" + this.dynamicParam + "]超过规定最大长度（500位）！");
            return false;
        }
		return true;
	}

}
