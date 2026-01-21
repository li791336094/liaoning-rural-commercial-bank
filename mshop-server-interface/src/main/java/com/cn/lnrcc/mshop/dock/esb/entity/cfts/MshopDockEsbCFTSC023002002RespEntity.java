package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC023002002ListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002002-可排队业务查询V1.2.xlsx
 */
public class MshopDockEsbCFTSC023002002RespEntity extends MshopDockEsbCFTSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--循环体--应答--实体 */
    private List<MshopDockEsbCFTSC023002002ListRespEntity> lstMshopDockEsbCFTSC023002002ListRespEntity = new ArrayList<MshopDockEsbCFTSC023002002ListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--循环体--应答--实体
	 */
	public List<MshopDockEsbCFTSC023002002ListRespEntity> getLstMshopDockEsbCFTSC023002002ListRespEntity() {
		return this.lstMshopDockEsbCFTSC023002002ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbCFTSC023002002ListRespEntity(List<MshopDockEsbCFTSC023002002ListRespEntity> lstMshopDockEsbCFTSC023002002ListRespEntity) {
		this.lstMshopDockEsbCFTSC023002002ListRespEntity = lstMshopDockEsbCFTSC023002002ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSC023002002RespEntityMap() {

		Map<String, Object> mshopDockEsbCFTSC023002002RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC023002002RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSC023002002RespEntityMapAppHead = super.getMshopDockEsbCFTSCommonRespEntityMap();
        if (mshopDockEsbCFTSC023002002RespEntityMapAppHead != null) {
            mshopDockEsbCFTSC023002002RespEntityMapBody.put("AppHead", mshopDockEsbCFTSC023002002RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCFTSC023002002ListRespEntity) && this.lstMshopDockEsbCFTSC023002002ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCFTSC023002002ListRespEntity mshopDockEsbCFTSC023002002ListRespEntity : this.lstMshopDockEsbCFTSC023002002ListRespEntity) {
                list.add(mshopDockEsbCFTSC023002002ListRespEntity.getMshopDockEsbCFTSC023002002ListRespEntityMap());
            }
             mshopDockEsbCFTSC023002002RespEntityMapBody.put("list", list);
        }
        mshopDockEsbCFTSC023002002RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSC023002002RespEntityMap.put("Body", mshopDockEsbCFTSC023002002RespEntityMapBody);
		return mshopDockEsbCFTSC023002002RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSC023002002RespEntityMap(Map<String, Object> mshopDockEsbCFTSC023002002RespEntityMap) {

        Map<String, Object> mshopDockEsbCFTSC023002002RespEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSC023002002RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSC023002002RespEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSC023002002RespEntityMap.get("Body");
        if (mshopDockEsbCFTSC023002002RespEntityMapHead != null
        		&& !mshopDockEsbCFTSC023002002RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSC023002002RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSC023002002RespEntityMapHead);
        }
        if (mshopDockEsbCFTSC023002002RespEntityMapBody == null
        		|| mshopDockEsbCFTSC023002002RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSC023002002RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSC023002002RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSC023002002RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSC023002002RespEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonRespEntityMap(mshopDockEsbCFTSC023002002RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbCFTSC023002002RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbCFTSC023002002RespEntityMapBody.get("list");
            List<MshopDockEsbCFTSC023002002ListRespEntity> lstMshopDockEsbCFTSC023002002ListRespEntity = new ArrayList<MshopDockEsbCFTSC023002002ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbCFTSC023002002ListRespEntityMap: list) {
                MshopDockEsbCFTSC023002002ListRespEntity mshopDockEsbCFTSC023002002ListRespEntity = new MshopDockEsbCFTSC023002002ListRespEntity();
                mshopDockEsbCFTSC023002002ListRespEntity.setMshopDockEsbCFTSC023002002ListRespEntityMap(lstMshopDockEsbCFTSC023002002ListRespEntityMap);
                lstMshopDockEsbCFTSC023002002ListRespEntity.add(mshopDockEsbCFTSC023002002ListRespEntity);
            }
            this.lstMshopDockEsbCFTSC023002002ListRespEntity = lstMshopDockEsbCFTSC023002002ListRespEntity;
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
