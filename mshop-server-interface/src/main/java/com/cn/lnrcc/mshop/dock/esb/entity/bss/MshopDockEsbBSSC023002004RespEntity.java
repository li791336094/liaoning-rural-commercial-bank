package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002004ListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002004-渠道客户经理代叫号查询V1.1.xlsx
 */
public class MshopDockEsbBSSC023002004RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--队列信息组--应答--实体 */
    private List<MshopDockEsbBSSC023002004ListRespEntity> lstMshopDockEsbBSSC023002004ListRespEntity = new ArrayList<MshopDockEsbBSSC023002004ListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--队列信息组--应答--实体
	 */
	public List<MshopDockEsbBSSC023002004ListRespEntity> getLstMshopDockEsbBSSC023002004ListRespEntity() {
		return this.lstMshopDockEsbBSSC023002004ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--队列信息组--应答--实体
	 */
	public void setLstMshopDockEsbBSSC023002004ListRespEntity(List<MshopDockEsbBSSC023002004ListRespEntity> lstMshopDockEsbBSSC023002004ListRespEntity) {
		this.lstMshopDockEsbBSSC023002004ListRespEntity = lstMshopDockEsbBSSC023002004ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023002004RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023002004RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023002004RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023002004RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC023002004RespEntityMapAppHead != null) {
            mshopDockEsbBSSC023002004RespEntityMapBody.put("AppHead", mshopDockEsbBSSC023002004RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--队列信息组--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC023002004ListRespEntity) && this.lstMshopDockEsbBSSC023002004ListRespEntity.size() > 0) {
            List<Map<String, Object>> List = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC023002004ListRespEntity mshopDockEsbBSSC023002004ListRespEntity : this.lstMshopDockEsbBSSC023002004ListRespEntity) {
                List.add(mshopDockEsbBSSC023002004ListRespEntity.getMshopDockEsbBSSC023002004ListRespEntityMap());
            }
             mshopDockEsbBSSC023002004RespEntityMapBody.put("List", List);
        }
        mshopDockEsbBSSC023002004RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023002004RespEntityMap.put("Body", mshopDockEsbBSSC023002004RespEntityMapBody);
		return mshopDockEsbBSSC023002004RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023002004RespEntityMap(Map<String, Object> mshopDockEsbBSSC023002004RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023002004RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023002004RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023002004RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023002004RespEntityMap.get("Body");
        if (mshopDockEsbBSSC023002004RespEntityMapHead != null
        		&& !mshopDockEsbBSSC023002004RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023002004RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023002004RespEntityMapHead);
        }
        if (mshopDockEsbBSSC023002004RespEntityMapBody == null
        		|| mshopDockEsbBSSC023002004RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023002004RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023002004RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023002004RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023002004RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC023002004RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--队列信息组--应答--实体
        if (super.isNotEmpty(mshopDockEsbBSSC023002004RespEntityMapBody.get("List"))) {
            List<Map<String, Object>> List = (List<Map<String, Object>>) mshopDockEsbBSSC023002004RespEntityMapBody.get("List");
            List<MshopDockEsbBSSC023002004ListRespEntity> lstMshopDockEsbBSSC023002004ListRespEntity = new ArrayList<MshopDockEsbBSSC023002004ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC023002004ListRespEntityMap: List) {
                MshopDockEsbBSSC023002004ListRespEntity mshopDockEsbBSSC023002004ListRespEntity = new MshopDockEsbBSSC023002004ListRespEntity();
                mshopDockEsbBSSC023002004ListRespEntity.setMshopDockEsbBSSC023002004ListRespEntityMap(lstMshopDockEsbBSSC023002004ListRespEntityMap);
                lstMshopDockEsbBSSC023002004ListRespEntity.add(mshopDockEsbBSSC023002004ListRespEntity);
            }
            this.lstMshopDockEsbBSSC023002004ListRespEntity = lstMshopDockEsbBSSC023002004ListRespEntity;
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
