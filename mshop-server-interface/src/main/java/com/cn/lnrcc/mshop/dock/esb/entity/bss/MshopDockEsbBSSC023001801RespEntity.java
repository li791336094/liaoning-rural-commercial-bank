package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001801ListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001801-机构信息查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001801RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--循环体--应答--实体 */
    private List<MshopDockEsbBSSC023001801ListRespEntity> lstMshopDockEsbBSSC023001801ListRespEntity = new ArrayList<MshopDockEsbBSSC023001801ListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--循环体--应答--实体
	 */
	public List<MshopDockEsbBSSC023001801ListRespEntity> getLstMshopDockEsbBSSC023001801ListRespEntity() {
		return this.lstMshopDockEsbBSSC023001801ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbBSSC023001801ListRespEntity(List<MshopDockEsbBSSC023001801ListRespEntity> lstMshopDockEsbBSSC023001801ListRespEntity) {
		this.lstMshopDockEsbBSSC023001801ListRespEntity = lstMshopDockEsbBSSC023001801ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001801RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001801RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001801RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001801RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC023001801RespEntityMapAppHead != null) {
            mshopDockEsbBSSC023001801RespEntityMapBody.put("AppHead", mshopDockEsbBSSC023001801RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC023001801ListRespEntity) && this.lstMshopDockEsbBSSC023001801ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC023001801ListRespEntity mshopDockEsbBSSC023001801ListRespEntity : this.lstMshopDockEsbBSSC023001801ListRespEntity) {
                list.add(mshopDockEsbBSSC023001801ListRespEntity.getMshopDockEsbBSSC023001801ListRespEntityMap());
            }
             mshopDockEsbBSSC023001801RespEntityMapBody.put("list", list);
        }
        mshopDockEsbBSSC023001801RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001801RespEntityMap.put("Body", mshopDockEsbBSSC023001801RespEntityMapBody);
		return mshopDockEsbBSSC023001801RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001801RespEntityMap(Map<String, Object> mshopDockEsbBSSC023001801RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001801RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001801RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001801RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001801RespEntityMap.get("Body");
        if (mshopDockEsbBSSC023001801RespEntityMapHead != null
        		&& !mshopDockEsbBSSC023001801RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001801RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001801RespEntityMapHead);
        }
        if (mshopDockEsbBSSC023001801RespEntityMapBody == null
        		|| mshopDockEsbBSSC023001801RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001801RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001801RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001801RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001801RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC023001801RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbBSSC023001801RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbBSSC023001801RespEntityMapBody.get("list");
            List<MshopDockEsbBSSC023001801ListRespEntity> lstMshopDockEsbBSSC023001801ListRespEntity = new ArrayList<MshopDockEsbBSSC023001801ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC023001801ListRespEntityMap: list) {
                MshopDockEsbBSSC023001801ListRespEntity mshopDockEsbBSSC023001801ListRespEntity = new MshopDockEsbBSSC023001801ListRespEntity();
                mshopDockEsbBSSC023001801ListRespEntity.setMshopDockEsbBSSC023001801ListRespEntityMap(lstMshopDockEsbBSSC023001801ListRespEntityMap);
                lstMshopDockEsbBSSC023001801ListRespEntity.add(mshopDockEsbBSSC023001801ListRespEntity);
            }
            this.lstMshopDockEsbBSSC023001801ListRespEntity = lstMshopDockEsbBSSC023001801ListRespEntity;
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
