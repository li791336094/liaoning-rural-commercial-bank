package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001803ListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001803-机构预约限额查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001803RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--循环体--应答--实体 */
    private List<MshopDockEsbBSSC023001803ListRespEntity> lstMshopDockEsbBSSC023001803ListRespEntity = new ArrayList<MshopDockEsbBSSC023001803ListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--循环体--应答--实体
	 */
	public List<MshopDockEsbBSSC023001803ListRespEntity> getLstMshopDockEsbBSSC023001803ListRespEntity() {
		return this.lstMshopDockEsbBSSC023001803ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbBSSC023001803ListRespEntity(List<MshopDockEsbBSSC023001803ListRespEntity> lstMshopDockEsbBSSC023001803ListRespEntity) {
		this.lstMshopDockEsbBSSC023001803ListRespEntity = lstMshopDockEsbBSSC023001803ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001803RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001803RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001803RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001803RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC023001803RespEntityMapAppHead != null) {
            mshopDockEsbBSSC023001803RespEntityMapBody.put("AppHead", mshopDockEsbBSSC023001803RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC023001803ListRespEntity) && this.lstMshopDockEsbBSSC023001803ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC023001803ListRespEntity mshopDockEsbBSSC023001803ListRespEntity : this.lstMshopDockEsbBSSC023001803ListRespEntity) {
                list.add(mshopDockEsbBSSC023001803ListRespEntity.getMshopDockEsbBSSC023001803ListRespEntityMap());
            }
             mshopDockEsbBSSC023001803RespEntityMapBody.put("list", list);
        }
        mshopDockEsbBSSC023001803RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001803RespEntityMap.put("Body", mshopDockEsbBSSC023001803RespEntityMapBody);
		return mshopDockEsbBSSC023001803RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001803RespEntityMap(Map<String, Object> mshopDockEsbBSSC023001803RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001803RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001803RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001803RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001803RespEntityMap.get("Body");
        if (mshopDockEsbBSSC023001803RespEntityMapHead != null
        		&& !mshopDockEsbBSSC023001803RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001803RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001803RespEntityMapHead);
        }
        if (mshopDockEsbBSSC023001803RespEntityMapBody == null
        		|| mshopDockEsbBSSC023001803RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001803RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001803RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001803RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001803RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC023001803RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbBSSC023001803RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbBSSC023001803RespEntityMapBody.get("list");
            List<MshopDockEsbBSSC023001803ListRespEntity> lstMshopDockEsbBSSC023001803ListRespEntity = new ArrayList<MshopDockEsbBSSC023001803ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC023001803ListRespEntityMap: list) {
                MshopDockEsbBSSC023001803ListRespEntity mshopDockEsbBSSC023001803ListRespEntity = new MshopDockEsbBSSC023001803ListRespEntity();
                mshopDockEsbBSSC023001803ListRespEntity.setMshopDockEsbBSSC023001803ListRespEntityMap(lstMshopDockEsbBSSC023001803ListRespEntityMap);
                lstMshopDockEsbBSSC023001803ListRespEntity.add(mshopDockEsbBSSC023001803ListRespEntity);
            }
            this.lstMshopDockEsbBSSC023001803ListRespEntity = lstMshopDockEsbBSSC023001803ListRespEntity;
        }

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
		return true;
	}

}
