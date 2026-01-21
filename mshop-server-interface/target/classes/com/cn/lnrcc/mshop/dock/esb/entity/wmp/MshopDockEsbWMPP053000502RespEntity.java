package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502Prod_InfosRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000502-贵金属产品列表查询V2.1.xlsx
 */
public class MshopDockEsbWMPP053000502RespEntity extends MshopDockEsbWMPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总笔数 */
    private String Total_Count = null;

    /** 当前笔数 */
    private String Current_Count = null;

    /** 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--循环体--应答--实体 */
    private List<MshopDockEsbWMPP053000502Prod_InfosRespEntity> lstMshopDockEsbWMPP053000502Prod_InfosRespEntity = new ArrayList<MshopDockEsbWMPP053000502Prod_InfosRespEntity>();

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
	 * @return 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--循环体--应答--实体
	 */
	public List<MshopDockEsbWMPP053000502Prod_InfosRespEntity> getLstMshopDockEsbWMPP053000502Prod_InfosRespEntity() {
		return this.lstMshopDockEsbWMPP053000502Prod_InfosRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbWMPP053000502Prod_InfosRespEntity(List<MshopDockEsbWMPP053000502Prod_InfosRespEntity> lstMshopDockEsbWMPP053000502Prod_InfosRespEntity) {
		this.lstMshopDockEsbWMPP053000502Prod_InfosRespEntity = lstMshopDockEsbWMPP053000502Prod_InfosRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP053000502RespEntityMap() {

		Map<String, Object> mshopDockEsbWMPP053000502RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP053000502RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP053000502RespEntityMapAppHead = super.getMshopDockEsbWMPCommonRespEntityMap();
        if (mshopDockEsbWMPP053000502RespEntityMapAppHead != null
        		&& !mshopDockEsbWMPP053000502RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP053000502RespEntityMapAppHead.size() > 0) {
            mshopDockEsbWMPP053000502RespEntityMapBody.put("AppHead", mshopDockEsbWMPP053000502RespEntityMapAppHead);
        }
        // 总笔数
        mshopDockEsbWMPP053000502RespEntityMapBody.put("Total_Count", this.Total_Count);
        // 当前笔数
        mshopDockEsbWMPP053000502RespEntityMapBody.put("Current_Count", this.Current_Count);
        // 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbWMPP053000502Prod_InfosRespEntity) && this.lstMshopDockEsbWMPP053000502Prod_InfosRespEntity.size() > 0) {
            List<Map<String, Object>> Prod_Infos = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbWMPP053000502Prod_InfosRespEntity mshopDockEsbWMPP053000502Prod_InfosRespEntity : this.lstMshopDockEsbWMPP053000502Prod_InfosRespEntity) {
                Prod_Infos.add(mshopDockEsbWMPP053000502Prod_InfosRespEntity.getMshopDockEsbWMPP053000502Prod_InfosRespEntityMap());
            }
             mshopDockEsbWMPP053000502RespEntityMapBody.put("Prod_Infos", Prod_Infos);
        }
        mshopDockEsbWMPP053000502RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMPP053000502RespEntityMap.put("Body", mshopDockEsbWMPP053000502RespEntityMapBody);
		return mshopDockEsbWMPP053000502RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP053000502RespEntityMap(Map<String, Object> mshopDockEsbWMPP053000502RespEntityMap) {

        Map<String, Object> mshopDockEsbWMPP053000502RespEntityMapHead = (Map<String, Object>) mshopDockEsbWMPP053000502RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMPP053000502RespEntityMapBody = (Map<String, Object>) mshopDockEsbWMPP053000502RespEntityMap.get("Body");
        if (mshopDockEsbWMPP053000502RespEntityMapHead != null
        		&& !mshopDockEsbWMPP053000502RespEntityMapHead.isEmpty()
        		&& mshopDockEsbWMPP053000502RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMPP053000502RespEntityMapHead);
        }
        if (mshopDockEsbWMPP053000502RespEntityMapBody == null
        		|| mshopDockEsbWMPP053000502RespEntityMapBody.isEmpty()
        		|| mshopDockEsbWMPP053000502RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMPP053000502RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMPP053000502RespEntityMapBody.get("AppHead");
        if (mshopDockEsbWMPP053000502RespEntityMapAppHead != null
        		&& !mshopDockEsbWMPP053000502RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP053000502RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMPCommonRespEntityMap(mshopDockEsbWMPP053000502RespEntityMapAppHead);
        }
        // 总笔数
        this.Total_Count = (String) mshopDockEsbWMPP053000502RespEntityMapBody.get("Total_Count");
        // 当前笔数
        this.Current_Count = (String) mshopDockEsbWMPP053000502RespEntityMapBody.get("Current_Count");
        // 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbWMPP053000502RespEntityMapBody.get("Prod_Infos"))) {
            List<Map<String, Object>> Prod_Infos = (List<Map<String, Object>>) mshopDockEsbWMPP053000502RespEntityMapBody.get("Prod_Infos");
            List<MshopDockEsbWMPP053000502Prod_InfosRespEntity> lstMshopDockEsbWMPP053000502Prod_InfosRespEntity = new ArrayList<MshopDockEsbWMPP053000502Prod_InfosRespEntity>();
            for (Map<String, Object> lstMshopDockEsbWMPP053000502Prod_InfosRespEntityMap: Prod_Infos) {
                MshopDockEsbWMPP053000502Prod_InfosRespEntity mshopDockEsbWMPP053000502Prod_InfosRespEntity = new MshopDockEsbWMPP053000502Prod_InfosRespEntity();
                mshopDockEsbWMPP053000502Prod_InfosRespEntity.setMshopDockEsbWMPP053000502Prod_InfosRespEntityMap(lstMshopDockEsbWMPP053000502Prod_InfosRespEntityMap);
                lstMshopDockEsbWMPP053000502Prod_InfosRespEntity.add(mshopDockEsbWMPP053000502Prod_InfosRespEntity);
            }
            this.lstMshopDockEsbWMPP053000502Prod_InfosRespEntity = lstMshopDockEsbWMPP053000502Prod_InfosRespEntity;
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
