package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001401Trans_Info_ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P063001401-产品交易统计信息查询V1.0.xlsx
 */
public class MshopDockEsbWMPP063001401RespEntity extends MshopDockEsbWMPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总笔数 */
    private String Total_Count = null;

    /** 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--产品交易信息--应答--实体 */
    private List<MshopDockEsbWMPP063001401Trans_Info_ListRespEntity> lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity = new ArrayList<MshopDockEsbWMPP063001401Trans_Info_ListRespEntity>();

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
	 * @return 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--产品交易信息--应答--实体
	 */
	public List<MshopDockEsbWMPP063001401Trans_Info_ListRespEntity> getLstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity() {
		return this.lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--产品交易信息--应答--实体
	 */
	public void setLstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity(List<MshopDockEsbWMPP063001401Trans_Info_ListRespEntity> lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity) {
		this.lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity = lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP063001401RespEntityMap() {

		Map<String, Object> mshopDockEsbWMPP063001401RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001401RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001401RespEntityMapAppHead = super.getMshopDockEsbWMPCommonRespEntityMap();
        if (mshopDockEsbWMPP063001401RespEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001401RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001401RespEntityMapAppHead.size() > 0) {
            mshopDockEsbWMPP063001401RespEntityMapBody.put("AppHead", mshopDockEsbWMPP063001401RespEntityMapAppHead);
        }
        // 总笔数
        mshopDockEsbWMPP063001401RespEntityMapBody.put("Total_Count", this.Total_Count);
        // 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--产品交易信息--应答--实体
        mshopDockEsbWMPP063001401RespEntityMapBody.put("lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity", this.lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity);
        List<Map<String, Object>> Trans_Info_List = new ArrayList<Map<String, Object>>();
        for (MshopDockEsbWMPP063001401Trans_Info_ListRespEntity mshopDockEsbWMPP063001401Trans_Info_ListRespEntity : this.lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity) {
            Trans_Info_List.add(mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getMshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap());
        }
        mshopDockEsbWMPP063001401RespEntityMapBody.put("Trans_Info_List", Trans_Info_List);
        mshopDockEsbWMPP063001401RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMPP063001401RespEntityMap.put("Body", mshopDockEsbWMPP063001401RespEntityMapBody);
		return mshopDockEsbWMPP063001401RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001401RespEntityMap(Map<String, Object> mshopDockEsbWMPP063001401RespEntityMap) {

        Map<String, Object> mshopDockEsbWMPP063001401RespEntityMapHead = (Map<String, Object>) mshopDockEsbWMPP063001401RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMPP063001401RespEntityMapBody = (Map<String, Object>) mshopDockEsbWMPP063001401RespEntityMap.get("Body");
        if (mshopDockEsbWMPP063001401RespEntityMapHead != null
        		&& !mshopDockEsbWMPP063001401RespEntityMapHead.isEmpty()
        		&& mshopDockEsbWMPP063001401RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMPP063001401RespEntityMapHead);
        }
        if (mshopDockEsbWMPP063001401RespEntityMapBody == null
        		|| mshopDockEsbWMPP063001401RespEntityMapBody.isEmpty()
        		|| mshopDockEsbWMPP063001401RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMPP063001401RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMPP063001401RespEntityMapBody.get("AppHead");
        if (mshopDockEsbWMPP063001401RespEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001401RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001401RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMPCommonRespEntityMap(mshopDockEsbWMPP063001401RespEntityMapAppHead);
        }
        // 总笔数
        this.Total_Count = (String) mshopDockEsbWMPP063001401RespEntityMapBody.get("Total_Count");
        // 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--产品交易信息--应答--实体
        List<Map<String, Object>> Trans_Info_List = (List<Map<String, Object>>) mshopDockEsbWMPP063001401RespEntityMapBody.get("Trans_Info_List");
        List<MshopDockEsbWMPP063001401Trans_Info_ListRespEntity> lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity = new ArrayList<MshopDockEsbWMPP063001401Trans_Info_ListRespEntity>();
        for (Map<String, Object> lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap: Trans_Info_List) {
            MshopDockEsbWMPP063001401Trans_Info_ListRespEntity mshopDockEsbWMPP063001401Trans_Info_ListRespEntity = new MshopDockEsbWMPP063001401Trans_Info_ListRespEntity();
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.setMshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap(lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap);
            lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.add(mshopDockEsbWMPP063001401Trans_Info_ListRespEntity);
        }
        this.lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity = lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity;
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
        if (super.isEmpty(this.lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity)) {
            super.setMessage("该请求参数lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Total_Count) && this.Total_Count.length() > 4) {
            super.setMessage("该请求参数Total_Count:[" + this.Total_Count + "]超过规定最大长度（4位）！");
            return false;
        }
		return true;
	}

}
