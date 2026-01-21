package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.utils.entity.BaseEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--通用客户信息查询--客户自定义标签查询--自定义标签列表--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000440-客户自定义标签查询V1.0.xlsx
 */
public class MshopApiEsbMSHOPC013000440CustomTagListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 标签ID */
    private String tagId = null;

    /** 标签名称 */
    private String tagName = null;

    /** 标签状态 */
    private String tagStatus = null;

	/**
	 * @return 标签ID
	 */
	public String getTagId() {
		return this.tagId;
	}

	/**
	 * @param 标签ID
	 */
	public void setTagId(String tagId) {
		this.tagId = tagId;
	}

	/**
	 * @return 标签名称
	 */
	public String getTagName() {
		return this.tagName;
	}

	/**
	 * @param 标签名称
	 */
	public void setTagName(String tagName) {
		this.tagName = tagName;
	}

	/**
	 * @return 标签状态
	 */
	public String getTagStatus() {
		return this.tagStatus;
	}

	/**
	 * @param 标签状态
	 */
	public void setTagStatus(String tagStatus) {
		this.tagStatus = tagStatus;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC013000440CustomTagListRespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPC013000440CustomTagListRespEntityMap = new HashMap<String, Object>();
        // 标签ID
        mshopApiEsbMSHOPC013000440CustomTagListRespEntityMap.put("tagId", this.tagId);
        // 标签名称
        mshopApiEsbMSHOPC013000440CustomTagListRespEntityMap.put("tagName", this.tagName);
        // 标签状态
        mshopApiEsbMSHOPC013000440CustomTagListRespEntityMap.put("tagStatus", this.tagStatus);
		return mshopApiEsbMSHOPC013000440CustomTagListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC013000440CustomTagListRespEntityMap(Map<String, Object> mshopApiEsbMSHOPC013000440CustomTagListRespEntityMap) {

        // 标签ID
        this.tagId = (String) mshopApiEsbMSHOPC013000440CustomTagListRespEntityMap.get("tagId");
        // 标签名称
        this.tagName = (String) mshopApiEsbMSHOPC013000440CustomTagListRespEntityMap.get("tagName");
        // 标签状态
        this.tagStatus = (String) mshopApiEsbMSHOPC013000440CustomTagListRespEntityMap.get("tagStatus");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC013000440CustomTagListRespEntity(MshopApiEsbMSHOPC013000440CustomTagListRespEntity mshopApiEsbMSHOPC013000440CustomTagListRespEntity) {

        // 标签ID
        this.tagId = mshopApiEsbMSHOPC013000440CustomTagListRespEntity.getTagId();

        // 标签名称
        this.tagName = mshopApiEsbMSHOPC013000440CustomTagListRespEntity.getTagName();

        // 标签状态
        this.tagStatus = mshopApiEsbMSHOPC013000440CustomTagListRespEntity.getTagStatus();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.tagId)) {
            super.setMessage("该请求参数tagId为空！");
            return false;
        }
        if (super.isEmpty(this.tagName)) {
            super.setMessage("该请求参数tagName为空！");
            return false;
        }
        if (super.isEmpty(this.tagStatus)) {
            super.setMessage("该请求参数tagStatus为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.tagId) && this.tagId.length() > 100) {
            super.setMessage("该请求参数tagId:[" + this.tagId + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.tagName) && this.tagName.length() > 50) {
            super.setMessage("该请求参数tagName:[" + this.tagName + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.tagStatus) && this.tagStatus.length() > 1) {
            super.setMessage("该请求参数tagStatus:[" + this.tagStatus + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
