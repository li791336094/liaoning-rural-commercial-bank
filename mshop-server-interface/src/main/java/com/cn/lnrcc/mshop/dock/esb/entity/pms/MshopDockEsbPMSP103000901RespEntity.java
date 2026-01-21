package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000901ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P103000901-营销平台产品列表查询V1.9.xlsx
 */
public class MshopDockEsbPMSP103000901RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总笔数 */
    private String total_count = null;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--循环体--应答--实体 */
    private List<MshopDockEsbPMSP103000901ListRespEntity> lstMshopDockEsbPMSP103000901ListRespEntity = new ArrayList<MshopDockEsbPMSP103000901ListRespEntity>();

	/**
	 * @return 总笔数
	 */
	public String getTotal_count() {
		return this.total_count;
	}

	/**
	 * @param 总笔数
	 */
	public void setTotal_count(String total_count) {
		this.total_count = total_count;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--循环体--应答--实体
	 */
	public List<MshopDockEsbPMSP103000901ListRespEntity> getLstMshopDockEsbPMSP103000901ListRespEntity() {
		return this.lstMshopDockEsbPMSP103000901ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbPMSP103000901ListRespEntity(List<MshopDockEsbPMSP103000901ListRespEntity> lstMshopDockEsbPMSP103000901ListRespEntity) {
		this.lstMshopDockEsbPMSP103000901ListRespEntity = lstMshopDockEsbPMSP103000901ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSP103000901RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSP103000901RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSP103000901RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSP103000901RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSP103000901RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSP103000901RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSP103000901RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSP103000901RespEntityMapBody.put("AppHead", mshopDockEsbPMSP103000901RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(this.total_count)) {
            mshopDockEsbPMSP103000901RespEntityMapBody.put("total_count", this.total_count);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSP103000901ListRespEntity) && this.lstMshopDockEsbPMSP103000901ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSP103000901ListRespEntity mshopDockEsbPMSP103000901ListRespEntity : this.lstMshopDockEsbPMSP103000901ListRespEntity) {
                list.add(mshopDockEsbPMSP103000901ListRespEntity.getMshopDockEsbPMSP103000901ListRespEntityMap());
            }
             mshopDockEsbPMSP103000901RespEntityMapBody.put("list", list);
        }
        mshopDockEsbPMSP103000901RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSP103000901RespEntityMap.put("Body", mshopDockEsbPMSP103000901RespEntityMapBody);
		return mshopDockEsbPMSP103000901RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSP103000901RespEntityMap(Map<String, Object> mshopDockEsbPMSP103000901RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSP103000901RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSP103000901RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSP103000901RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSP103000901RespEntityMap.get("Body");
        if (mshopDockEsbPMSP103000901RespEntityMapHead != null
        		&& !mshopDockEsbPMSP103000901RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSP103000901RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSP103000901RespEntityMapHead);
        }
        if (mshopDockEsbPMSP103000901RespEntityMapBody == null
        		|| mshopDockEsbPMSP103000901RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSP103000901RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSP103000901RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSP103000901RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSP103000901RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSP103000901RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSP103000901RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSP103000901RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(mshopDockEsbPMSP103000901RespEntityMapBody.get("total_count"))) {
            this.total_count = (String) mshopDockEsbPMSP103000901RespEntityMapBody.get("total_count");
        }

        // 金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSP103000901RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbPMSP103000901RespEntityMapBody.get("list");
            List<MshopDockEsbPMSP103000901ListRespEntity> lstMshopDockEsbPMSP103000901ListRespEntity = new ArrayList<MshopDockEsbPMSP103000901ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSP103000901ListRespEntityMap: list) {
                MshopDockEsbPMSP103000901ListRespEntity mshopDockEsbPMSP103000901ListRespEntity = new MshopDockEsbPMSP103000901ListRespEntity();
                mshopDockEsbPMSP103000901ListRespEntity.setMshopDockEsbPMSP103000901ListRespEntityMap(lstMshopDockEsbPMSP103000901ListRespEntityMap);
                lstMshopDockEsbPMSP103000901ListRespEntity.add(mshopDockEsbPMSP103000901ListRespEntity);
            }
            this.lstMshopDockEsbPMSP103000901ListRespEntity = lstMshopDockEsbPMSP103000901ListRespEntity;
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
        if (super.isNotEmpty(this.total_count) && this.total_count.length() > 4) {
            super.setMessage("该请求参数total_count:[" + this.total_count + "]超过规定最大长度（4位）！");
            return false;
        }
		return true;
	}

}
