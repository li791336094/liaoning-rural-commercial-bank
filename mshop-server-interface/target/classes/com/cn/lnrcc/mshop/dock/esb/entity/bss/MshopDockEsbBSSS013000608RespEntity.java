package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSS013000608ListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-S013000608-机构经纬度信息查询V1.3.xlsx
 */
public class MshopDockEsbBSSS013000608RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--机构信息组--应答--实体 */
    private List<MshopDockEsbBSSS013000608ListRespEntity> lstMshopDockEsbBSSS013000608ListRespEntity = new ArrayList<MshopDockEsbBSSS013000608ListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--机构信息组--应答--实体
	 */
	public List<MshopDockEsbBSSS013000608ListRespEntity> getLstMshopDockEsbBSSS013000608ListRespEntity() {
		return this.lstMshopDockEsbBSSS013000608ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--机构信息组--应答--实体
	 */
	public void setLstMshopDockEsbBSSS013000608ListRespEntity(List<MshopDockEsbBSSS013000608ListRespEntity> lstMshopDockEsbBSSS013000608ListRespEntity) {
		this.lstMshopDockEsbBSSS013000608ListRespEntity = lstMshopDockEsbBSSS013000608ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSS013000608RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSS013000608RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSS013000608RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSS013000608RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSS013000608RespEntityMapAppHead != null) {
            mshopDockEsbBSSS013000608RespEntityMapBody.put("AppHead", mshopDockEsbBSSS013000608RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--机构信息组--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSS013000608ListRespEntity) && this.lstMshopDockEsbBSSS013000608ListRespEntity.size() > 0) {
            List<Map<String, Object>> List = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSS013000608ListRespEntity mshopDockEsbBSSS013000608ListRespEntity : this.lstMshopDockEsbBSSS013000608ListRespEntity) {
                List.add(mshopDockEsbBSSS013000608ListRespEntity.getMshopDockEsbBSSS013000608ListRespEntityMap());
            }
             mshopDockEsbBSSS013000608RespEntityMapBody.put("List", List);
        }
        mshopDockEsbBSSS013000608RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSS013000608RespEntityMap.put("Body", mshopDockEsbBSSS013000608RespEntityMapBody);
		return mshopDockEsbBSSS013000608RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSS013000608RespEntityMap(Map<String, Object> mshopDockEsbBSSS013000608RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSS013000608RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSS013000608RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSS013000608RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSS013000608RespEntityMap.get("Body");
        if (mshopDockEsbBSSS013000608RespEntityMapHead != null
        		&& !mshopDockEsbBSSS013000608RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSS013000608RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSS013000608RespEntityMapHead);
        }
        if (mshopDockEsbBSSS013000608RespEntityMapBody == null
        		|| mshopDockEsbBSSS013000608RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSS013000608RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSS013000608RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSS013000608RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSS013000608RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSS013000608RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--机构信息组--应答--实体
        if (super.isNotEmpty(mshopDockEsbBSSS013000608RespEntityMapBody.get("List"))) {
            List<Map<String, Object>> List = (List<Map<String, Object>>) mshopDockEsbBSSS013000608RespEntityMapBody.get("List");
            List<MshopDockEsbBSSS013000608ListRespEntity> lstMshopDockEsbBSSS013000608ListRespEntity = new ArrayList<MshopDockEsbBSSS013000608ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSS013000608ListRespEntityMap: List) {
                MshopDockEsbBSSS013000608ListRespEntity mshopDockEsbBSSS013000608ListRespEntity = new MshopDockEsbBSSS013000608ListRespEntity();
                mshopDockEsbBSSS013000608ListRespEntity.setMshopDockEsbBSSS013000608ListRespEntityMap(lstMshopDockEsbBSSS013000608ListRespEntityMap);
                lstMshopDockEsbBSSS013000608ListRespEntity.add(mshopDockEsbBSSS013000608ListRespEntity);
            }
            this.lstMshopDockEsbBSSS013000608ListRespEntity = lstMshopDockEsbBSSS013000608ListRespEntity;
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
