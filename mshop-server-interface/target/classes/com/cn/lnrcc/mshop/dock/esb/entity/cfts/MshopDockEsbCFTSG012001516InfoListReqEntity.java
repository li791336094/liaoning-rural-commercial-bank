package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--用户输入信息确认--循环容器--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001516-用户输入信息确认V1.2.xlsx
 */
public class MshopDockEsbCFTSG012001516InfoListReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 列表展示字段 */
    private String Key = null;

    /** 列表展示字段值 */
    private String Value = null;

	/**
	 * @return 列表展示字段
	 */
	public String getKey() {
		return this.Key;
	}

	/**
	 * @param 列表展示字段
	 */
	public void setKey(String Key) {
		this.Key = Key;
	}

	/**
	 * @return 列表展示字段值
	 */
	public String getValue() {
		return this.Value;
	}

	/**
	 * @param 列表展示字段值
	 */
	public void setValue(String Value) {
		this.Value = Value;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001516InfoListReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001516InfoListReqEntityMap = new HashMap<String, Object>();
        // 列表展示字段
        mshopDockEsbCFTSG012001516InfoListReqEntityMap.put("Key", this.Key);
        // 列表展示字段值
        mshopDockEsbCFTSG012001516InfoListReqEntityMap.put("Value", this.Value);
		return mshopDockEsbCFTSG012001516InfoListReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001516InfoListReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001516InfoListReqEntityMap) {

        // 列表展示字段
        this.Key = (String) mshopDockEsbCFTSG012001516InfoListReqEntityMap.get("Key");
        // 列表展示字段值
        this.Value = (String) mshopDockEsbCFTSG012001516InfoListReqEntityMap.get("Value");
	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001516InfoListReqEntity(MshopDockEsbCFTSG012001516InfoListReqEntity mshopDockEsbCFTSG012001516InfoListReqEntity) {

        // 列表展示字段
        this.Key = mshopDockEsbCFTSG012001516InfoListReqEntity.getKey();

        // 列表展示字段值
        this.Value = mshopDockEsbCFTSG012001516InfoListReqEntity.getValue();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Key)) {
            super.setMessage("该请求参数Key为空！");
            return false;
        }
        if (super.isEmpty(this.Value)) {
            super.setMessage("该请求参数Value为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Key) && this.Key.length() > 128) {
            super.setMessage("该请求参数Key:[" + this.Key + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.Value) && this.Value.length() > 128) {
            super.setMessage("该请求参数Value:[" + this.Value + "]超过规定最大长度（128位）！");
            return false;
        }
		return true;
	}

}
