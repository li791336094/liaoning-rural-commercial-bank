package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000301ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013000301-营销平台活动信息查询V1.4.xlsx
 */
public class MshopDockEsbPMSG013000301RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总笔数 */
    private String total_count = null;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--循环体--应答--实体 */
    private List<MshopDockEsbPMSG013000301ListRespEntity> lstMshopDockEsbPMSG013000301ListRespEntity = new ArrayList<MshopDockEsbPMSG013000301ListRespEntity>();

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
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--循环体--应答--实体
	 */
	public List<MshopDockEsbPMSG013000301ListRespEntity> getLstMshopDockEsbPMSG013000301ListRespEntity() {
		return this.lstMshopDockEsbPMSG013000301ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbPMSG013000301ListRespEntity(List<MshopDockEsbPMSG013000301ListRespEntity> lstMshopDockEsbPMSG013000301ListRespEntity) {
		this.lstMshopDockEsbPMSG013000301ListRespEntity = lstMshopDockEsbPMSG013000301ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSG013000301RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSG013000301RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000301RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000301RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSG013000301RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000301RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000301RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSG013000301RespEntityMapBody.put("AppHead", mshopDockEsbPMSG013000301RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(this.total_count)) {
            mshopDockEsbPMSG013000301RespEntityMapBody.put("total_count", this.total_count);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSG013000301ListRespEntity) && this.lstMshopDockEsbPMSG013000301ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSG013000301ListRespEntity mshopDockEsbPMSG013000301ListRespEntity : this.lstMshopDockEsbPMSG013000301ListRespEntity) {
                list.add(mshopDockEsbPMSG013000301ListRespEntity.getMshopDockEsbPMSG013000301ListRespEntityMap());
            }
             mshopDockEsbPMSG013000301RespEntityMapBody.put("list", list);
        }
        mshopDockEsbPMSG013000301RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSG013000301RespEntityMap.put("Body", mshopDockEsbPMSG013000301RespEntityMapBody);
		return mshopDockEsbPMSG013000301RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG013000301RespEntityMap(Map<String, Object> mshopDockEsbPMSG013000301RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSG013000301RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSG013000301RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSG013000301RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSG013000301RespEntityMap.get("Body");
        if (mshopDockEsbPMSG013000301RespEntityMapHead != null
        		&& !mshopDockEsbPMSG013000301RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSG013000301RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSG013000301RespEntityMapHead);
        }
        if (mshopDockEsbPMSG013000301RespEntityMapBody == null
        		|| mshopDockEsbPMSG013000301RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSG013000301RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSG013000301RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSG013000301RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSG013000301RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000301RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000301RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSG013000301RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(mshopDockEsbPMSG013000301RespEntityMapBody.get("total_count"))) {
            this.total_count = (String) mshopDockEsbPMSG013000301RespEntityMapBody.get("total_count");
        }

        // 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSG013000301RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbPMSG013000301RespEntityMapBody.get("list");
            List<MshopDockEsbPMSG013000301ListRespEntity> lstMshopDockEsbPMSG013000301ListRespEntity = new ArrayList<MshopDockEsbPMSG013000301ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSG013000301ListRespEntityMap: list) {
                MshopDockEsbPMSG013000301ListRespEntity mshopDockEsbPMSG013000301ListRespEntity = new MshopDockEsbPMSG013000301ListRespEntity();
                mshopDockEsbPMSG013000301ListRespEntity.setMshopDockEsbPMSG013000301ListRespEntityMap(lstMshopDockEsbPMSG013000301ListRespEntityMap);
                lstMshopDockEsbPMSG013000301ListRespEntity.add(mshopDockEsbPMSG013000301ListRespEntity);
            }
            this.lstMshopDockEsbPMSG013000301ListRespEntity = lstMshopDockEsbPMSG013000301ListRespEntity;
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
