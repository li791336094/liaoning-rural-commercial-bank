package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001515InfoListReqEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表业务字段容器--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001515-业务信息选择确认V1.3.xlsx
 */
public class MshopDockEsbCFTSG012001515BusiListReqEntity extends BaseEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 列表业务字段值 */
	private String BusiValue = null;

	/** 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表展示字段容器--请求--实体 */
	private List<MshopDockEsbCFTSG012001515InfoListReqEntity> InfoList = new ArrayList<MshopDockEsbCFTSG012001515InfoListReqEntity>();

	/**
	 * @return 列表业务字段值
	 */
	public String getBusiValue() {
		return this.BusiValue;
	}

	/**
	 * @param 列表业务字段值
	 */
	public void setBusiValue(String BusiValue) {
		this.BusiValue = BusiValue;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表展示字段容器--请求--实体
	 */
	public List<MshopDockEsbCFTSG012001515InfoListReqEntity> getInfoList() {
		return this.InfoList;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表展示字段容器--请求--实体
	 */
	public void setInfoList(List<MshopDockEsbCFTSG012001515InfoListReqEntity> infoList) {
		this.InfoList = infoList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001515BusiListReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001515BusiListReqEntityMap = new HashMap<String, Object>();
		// 列表业务字段值
		mshopDockEsbCFTSG012001515BusiListReqEntityMap.put("BusiValue", this.BusiValue);
		// 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表展示字段容器--请求--实体
		mshopDockEsbCFTSG012001515BusiListReqEntityMap.put("lstMshopDockEsbCFTSG012001515InfoListReqEntity", this.InfoList);
		List<Map<String, Object>> InfoList = new ArrayList<Map<String, Object>>();
		for (MshopDockEsbCFTSG012001515InfoListReqEntity mshopDockEsbCFTSG012001515InfoListReqEntity : this.InfoList) {
			InfoList.add(mshopDockEsbCFTSG012001515InfoListReqEntity.getMshopDockEsbCFTSG012001515InfoListReqEntityMap());
		}
		mshopDockEsbCFTSG012001515BusiListReqEntityMap.put("InfoList", InfoList);
		return mshopDockEsbCFTSG012001515BusiListReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001515BusiListReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001515BusiListReqEntityMap) {

		// 列表业务字段值
		this.BusiValue = (String) mshopDockEsbCFTSG012001515BusiListReqEntityMap.get("BusiValue");
		// 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表展示字段容器--请求--实体
		List<Map<String, Object>> InfoList = (List<Map<String, Object>>) mshopDockEsbCFTSG012001515BusiListReqEntityMap.get("InfoList");
		List<MshopDockEsbCFTSG012001515InfoListReqEntity> lstMshopDockEsbCFTSG012001515InfoListReqEntity = new ArrayList<MshopDockEsbCFTSG012001515InfoListReqEntity>();
		for (Map<String, Object> lstMshopDockEsbCFTSG012001515InfoListReqEntityMap: InfoList) {
			MshopDockEsbCFTSG012001515InfoListReqEntity mshopDockEsbCFTSG012001515InfoListReqEntity = new MshopDockEsbCFTSG012001515InfoListReqEntity();
			mshopDockEsbCFTSG012001515InfoListReqEntity.setMshopDockEsbCFTSG012001515InfoListReqEntityMap(lstMshopDockEsbCFTSG012001515InfoListReqEntityMap);
			lstMshopDockEsbCFTSG012001515InfoListReqEntity.add(mshopDockEsbCFTSG012001515InfoListReqEntity);
		}
		this.InfoList = lstMshopDockEsbCFTSG012001515InfoListReqEntity;
	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001515BusiListReqEntity(MshopDockEsbCFTSG012001515BusiListReqEntity mshopDockEsbCFTSG012001515BusiListReqEntity) {

		// 列表业务字段值
		this.BusiValue = mshopDockEsbCFTSG012001515BusiListReqEntity.getBusiValue();

		// 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表展示字段容器--请求--实体
		this.InfoList = mshopDockEsbCFTSG012001515BusiListReqEntity.getInfoList();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		if (super.isEmpty(this.BusiValue)) {
			super.setMessage("该请求参数BusiValue为空！");
			return false;
		}
		if (super.isEmpty(this.InfoList)) {
			super.setMessage("该请求参数InfoList为空！");
			return false;
		}
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		if (super.isNotEmpty(this.BusiValue) && this.BusiValue.length() > 9999) {
			super.setMessage("该请求参数BusiValue:[" + this.BusiValue + "]超过规定最大长度（9999位）！");
			return false;
		}
		return true;
	}

}
