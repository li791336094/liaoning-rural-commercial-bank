package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001012RowsRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P063001012-保险产品列表查询V1.1.xlsx
 */
public class MshopDockEsbWMPP063001012RespEntity extends MshopDockEsbWMPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总笔数 */
    private String Total_Count = null;

    /** 当前笔数 */
    private String Current_Count = null;

    /** 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体 */
    private List<MshopDockEsbWMPP063001012RowsRespEntity> lstMshopDockEsbWMPP063001012RowsRespEntity = new ArrayList<MshopDockEsbWMPP063001012RowsRespEntity>();

	/**
	 * @return 总笔数
	 */
	public String getTotal_Count() {
		return this.Total_Count;
	}

	/**
	 * @param 总笔数
	 */
	public void setTotal_Count(String Total_Count) {
		this.Total_Count = Total_Count;
	}

	/**
	 * @return 当前笔数
	 */
	public String getCurrent_Count() {
		return this.Current_Count;
	}

	/**
	 * @param 当前笔数
	 */
	public void setCurrent_Count(String Current_Count) {
		this.Current_Count = Current_Count;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
	 */
	public List<MshopDockEsbWMPP063001012RowsRespEntity> getLstMshopDockEsbWMPP063001012RowsRespEntity() {
		return this.lstMshopDockEsbWMPP063001012RowsRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbWMPP063001012RowsRespEntity(List<MshopDockEsbWMPP063001012RowsRespEntity> lstMshopDockEsbWMPP063001012RowsRespEntity) {
		this.lstMshopDockEsbWMPP063001012RowsRespEntity = lstMshopDockEsbWMPP063001012RowsRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP063001012RespEntityMap() {

		Map<String, Object> mshopDockEsbWMPP063001012RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001012RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001012RespEntityMapAppHead = super.getMshopDockEsbWMPCommonRespEntityMap();
        if (mshopDockEsbWMPP063001012RespEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001012RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001012RespEntityMapAppHead.size() > 0) {
            mshopDockEsbWMPP063001012RespEntityMapBody.put("AppHead", mshopDockEsbWMPP063001012RespEntityMapAppHead);
        }
        // 总笔数
        mshopDockEsbWMPP063001012RespEntityMapBody.put("Total_Count", this.Total_Count);
        // 当前笔数
        mshopDockEsbWMPP063001012RespEntityMapBody.put("Current_Count", this.Current_Count);
        // 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbWMPP063001012RowsRespEntity) && this.lstMshopDockEsbWMPP063001012RowsRespEntity.size() > 0) {
            List<Map<String, Object>> Rows = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbWMPP063001012RowsRespEntity mshopDockEsbWMPP063001012RowsRespEntity : this.lstMshopDockEsbWMPP063001012RowsRespEntity) {
                Rows.add(mshopDockEsbWMPP063001012RowsRespEntity.getMshopDockEsbWMPP063001012RowsRespEntityMap());
            }
             mshopDockEsbWMPP063001012RespEntityMapBody.put("Rows", Rows);
        }
        mshopDockEsbWMPP063001012RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMPP063001012RespEntityMap.put("Body", mshopDockEsbWMPP063001012RespEntityMapBody);
		return mshopDockEsbWMPP063001012RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001012RespEntityMap(Map<String, Object> mshopDockEsbWMPP063001012RespEntityMap) {

        Map<String, Object> mshopDockEsbWMPP063001012RespEntityMapHead = (Map<String, Object>) mshopDockEsbWMPP063001012RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMPP063001012RespEntityMapBody = (Map<String, Object>) mshopDockEsbWMPP063001012RespEntityMap.get("Body");
        if (mshopDockEsbWMPP063001012RespEntityMapHead != null
        		&& !mshopDockEsbWMPP063001012RespEntityMapHead.isEmpty()
        		&& mshopDockEsbWMPP063001012RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMPP063001012RespEntityMapHead);
        }
        if (mshopDockEsbWMPP063001012RespEntityMapBody == null
        		|| mshopDockEsbWMPP063001012RespEntityMapBody.isEmpty()
        		|| mshopDockEsbWMPP063001012RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMPP063001012RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMPP063001012RespEntityMapBody.get("AppHead");
        if (mshopDockEsbWMPP063001012RespEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001012RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001012RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMPCommonRespEntityMap(mshopDockEsbWMPP063001012RespEntityMapAppHead);
        }
        // 总笔数
        this.Total_Count = (String) mshopDockEsbWMPP063001012RespEntityMapBody.get("Total_Count");
        // 当前笔数
        this.Current_Count = (String) mshopDockEsbWMPP063001012RespEntityMapBody.get("Current_Count");
        // 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RespEntityMapBody.get("Rows"))) {
            List<Map<String, Object>> Rows = (List<Map<String, Object>>) mshopDockEsbWMPP063001012RespEntityMapBody.get("Rows");
            List<MshopDockEsbWMPP063001012RowsRespEntity> lstMshopDockEsbWMPP063001012RowsRespEntity = new ArrayList<MshopDockEsbWMPP063001012RowsRespEntity>();
            for (Map<String, Object> lstMshopDockEsbWMPP063001012RowsRespEntityMap: Rows) {
                MshopDockEsbWMPP063001012RowsRespEntity mshopDockEsbWMPP063001012RowsRespEntity = new MshopDockEsbWMPP063001012RowsRespEntity();
                mshopDockEsbWMPP063001012RowsRespEntity.setMshopDockEsbWMPP063001012RowsRespEntityMap(lstMshopDockEsbWMPP063001012RowsRespEntityMap);
                lstMshopDockEsbWMPP063001012RowsRespEntity.add(mshopDockEsbWMPP063001012RowsRespEntity);
            }
            this.lstMshopDockEsbWMPP063001012RowsRespEntity = lstMshopDockEsbWMPP063001012RowsRespEntity;
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Total_Count)) {
            super.setMessage("该请求参数Total_Count为空！");
            return false;
        }
        if (super.isEmpty(this.Current_Count)) {
            super.setMessage("该请求参数Current_Count为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Total_Count) && this.Total_Count.length() > 8) {
            super.setMessage("该请求参数Total_Count:[" + this.Total_Count + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Current_Count) && this.Current_Count.length() > 8) {
            super.setMessage("该请求参数Current_Count:[" + this.Current_Count + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
