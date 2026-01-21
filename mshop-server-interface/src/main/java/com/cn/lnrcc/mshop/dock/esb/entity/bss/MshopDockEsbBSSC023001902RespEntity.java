package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001902ListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001902-预约信息查询V1.1.xlsx
 */
public class MshopDockEsbBSSC023001902RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--循环体--应答--实体 */
    private List<MshopDockEsbBSSC023001902ListRespEntity> lstMshopDockEsbBSSC023001902ListRespEntity = new ArrayList<MshopDockEsbBSSC023001902ListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--循环体--应答--实体
	 */
	public List<MshopDockEsbBSSC023001902ListRespEntity> getLstMshopDockEsbBSSC023001902ListRespEntity() {
		return this.lstMshopDockEsbBSSC023001902ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbBSSC023001902ListRespEntity(List<MshopDockEsbBSSC023001902ListRespEntity> lstMshopDockEsbBSSC023001902ListRespEntity) {
		this.lstMshopDockEsbBSSC023001902ListRespEntity = lstMshopDockEsbBSSC023001902ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001902RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001902RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001902RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001902RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC023001902RespEntityMapAppHead != null) {
            mshopDockEsbBSSC023001902RespEntityMapBody.put("AppHead", mshopDockEsbBSSC023001902RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC023001902ListRespEntity) && this.lstMshopDockEsbBSSC023001902ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC023001902ListRespEntity mshopDockEsbBSSC023001902ListRespEntity : this.lstMshopDockEsbBSSC023001902ListRespEntity) {
                list.add(mshopDockEsbBSSC023001902ListRespEntity.getMshopDockEsbBSSC023001902ListRespEntityMap());
            }
             mshopDockEsbBSSC023001902RespEntityMapBody.put("list", list);
        }
        mshopDockEsbBSSC023001902RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001902RespEntityMap.put("Body", mshopDockEsbBSSC023001902RespEntityMapBody);
		return mshopDockEsbBSSC023001902RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001902RespEntityMap(Map<String, Object> mshopDockEsbBSSC023001902RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001902RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001902RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001902RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001902RespEntityMap.get("Body");
        if (mshopDockEsbBSSC023001902RespEntityMapHead != null
        		&& !mshopDockEsbBSSC023001902RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001902RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001902RespEntityMapHead);
        }
        if (mshopDockEsbBSSC023001902RespEntityMapBody == null
        		|| mshopDockEsbBSSC023001902RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001902RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001902RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001902RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001902RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC023001902RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbBSSC023001902RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbBSSC023001902RespEntityMapBody.get("list");
            List<MshopDockEsbBSSC023001902ListRespEntity> lstMshopDockEsbBSSC023001902ListRespEntity = new ArrayList<MshopDockEsbBSSC023001902ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC023001902ListRespEntityMap: list) {
                MshopDockEsbBSSC023001902ListRespEntity mshopDockEsbBSSC023001902ListRespEntity = new MshopDockEsbBSSC023001902ListRespEntity();
                mshopDockEsbBSSC023001902ListRespEntity.setMshopDockEsbBSSC023001902ListRespEntityMap(lstMshopDockEsbBSSC023001902ListRespEntityMap);
                lstMshopDockEsbBSSC023001902ListRespEntity.add(mshopDockEsbBSSC023001902ListRespEntity);
            }
            this.lstMshopDockEsbBSSC023001902ListRespEntity = lstMshopDockEsbBSSC023001902ListRespEntity;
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
