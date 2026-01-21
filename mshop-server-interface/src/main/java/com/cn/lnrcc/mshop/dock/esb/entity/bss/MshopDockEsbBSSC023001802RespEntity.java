package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001802ListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001802-机构可预约时段查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001802RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--循环体--应答--实体 */
    private List<MshopDockEsbBSSC023001802ListRespEntity> lstMshopDockEsbBSSC023001802ListRespEntity = new ArrayList<MshopDockEsbBSSC023001802ListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--循环体--应答--实体
	 */
	public List<MshopDockEsbBSSC023001802ListRespEntity> getLstMshopDockEsbBSSC023001802ListRespEntity() {
		return this.lstMshopDockEsbBSSC023001802ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbBSSC023001802ListRespEntity(List<MshopDockEsbBSSC023001802ListRespEntity> lstMshopDockEsbBSSC023001802ListRespEntity) {
		this.lstMshopDockEsbBSSC023001802ListRespEntity = lstMshopDockEsbBSSC023001802ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001802RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001802RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001802RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001802RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC023001802RespEntityMapAppHead != null) {
            mshopDockEsbBSSC023001802RespEntityMapBody.put("AppHead", mshopDockEsbBSSC023001802RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC023001802ListRespEntity) && this.lstMshopDockEsbBSSC023001802ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC023001802ListRespEntity mshopDockEsbBSSC023001802ListRespEntity : this.lstMshopDockEsbBSSC023001802ListRespEntity) {
                list.add(mshopDockEsbBSSC023001802ListRespEntity.getMshopDockEsbBSSC023001802ListRespEntityMap());
            }
             mshopDockEsbBSSC023001802RespEntityMapBody.put("list", list);
        }
        mshopDockEsbBSSC023001802RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001802RespEntityMap.put("Body", mshopDockEsbBSSC023001802RespEntityMapBody);
		return mshopDockEsbBSSC023001802RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001802RespEntityMap(Map<String, Object> mshopDockEsbBSSC023001802RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001802RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001802RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001802RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001802RespEntityMap.get("Body");
        if (mshopDockEsbBSSC023001802RespEntityMapHead != null
        		&& !mshopDockEsbBSSC023001802RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001802RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001802RespEntityMapHead);
        }
        if (mshopDockEsbBSSC023001802RespEntityMapBody == null
        		|| mshopDockEsbBSSC023001802RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001802RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001802RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001802RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001802RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC023001802RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbBSSC023001802RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbBSSC023001802RespEntityMapBody.get("list");
            List<MshopDockEsbBSSC023001802ListRespEntity> lstMshopDockEsbBSSC023001802ListRespEntity = new ArrayList<MshopDockEsbBSSC023001802ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC023001802ListRespEntityMap: list) {
                MshopDockEsbBSSC023001802ListRespEntity mshopDockEsbBSSC023001802ListRespEntity = new MshopDockEsbBSSC023001802ListRespEntity();
                mshopDockEsbBSSC023001802ListRespEntity.setMshopDockEsbBSSC023001802ListRespEntityMap(lstMshopDockEsbBSSC023001802ListRespEntityMap);
                lstMshopDockEsbBSSC023001802ListRespEntity.add(mshopDockEsbBSSC023001802ListRespEntity);
            }
            this.lstMshopDockEsbBSSC023001802ListRespEntity = lstMshopDockEsbBSSC023001802ListRespEntity;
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
