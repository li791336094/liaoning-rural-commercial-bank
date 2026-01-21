package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSS013000602JigxinxmcRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-S013000602-机构信息模糊查询V1.1.xlsx
 */
public class MshopDockEsbCBSS013000602RespEntity extends MshopDockEsbCBSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--机构信息模糊查询--应答--实体 */
    private List<MshopDockEsbCBSS013000602JigxinxmcRespEntity> lstMshopDockEsbCBSS013000602JigxinxmcRespEntity = new ArrayList<MshopDockEsbCBSS013000602JigxinxmcRespEntity>();

	/**
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--机构信息模糊查询--应答--实体
	 */
	public List<MshopDockEsbCBSS013000602JigxinxmcRespEntity> getLstMshopDockEsbCBSS013000602JigxinxmcRespEntity() {
		return this.lstMshopDockEsbCBSS013000602JigxinxmcRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--机构信息模糊查询--应答--实体
	 */
	public void setLstMshopDockEsbCBSS013000602JigxinxmcRespEntity(List<MshopDockEsbCBSS013000602JigxinxmcRespEntity> lstMshopDockEsbCBSS013000602JigxinxmcRespEntity) {
		this.lstMshopDockEsbCBSS013000602JigxinxmcRespEntity = lstMshopDockEsbCBSS013000602JigxinxmcRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSS013000602RespEntityMap() {

		Map<String, Object> mshopDockEsbCBSS013000602RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSS013000602RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSS013000602RespEntityMapAppHead = super.getMshopDockEsbCBSCommonRespEntityMap();
        if (mshopDockEsbCBSS013000602RespEntityMapAppHead != null
        		&& !mshopDockEsbCBSS013000602RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSS013000602RespEntityMapAppHead.size() > 0) {
            mshopDockEsbCBSS013000602RespEntityMapBody.put("AppHead", mshopDockEsbCBSS013000602RespEntityMapAppHead);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--机构信息模糊查询--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSS013000602JigxinxmcRespEntity) && this.lstMshopDockEsbCBSS013000602JigxinxmcRespEntity.size() > 0) {
            List<Map<String, Object>> jigxinxmc = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSS013000602JigxinxmcRespEntity mshopDockEsbCBSS013000602JigxinxmcRespEntity : this.lstMshopDockEsbCBSS013000602JigxinxmcRespEntity) {
                jigxinxmc.add(mshopDockEsbCBSS013000602JigxinxmcRespEntity.getMshopDockEsbCBSS013000602JigxinxmcRespEntityMap());
            }
             mshopDockEsbCBSS013000602RespEntityMapBody.put("jigxinxmc", jigxinxmc);
        }
        mshopDockEsbCBSS013000602RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCBSS013000602RespEntityMap.put("Body", mshopDockEsbCBSS013000602RespEntityMapBody);
		return mshopDockEsbCBSS013000602RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSS013000602RespEntityMap(Map<String, Object> mshopDockEsbCBSS013000602RespEntityMap) {

        Map<String, Object> mshopDockEsbCBSS013000602RespEntityMapHead = (Map<String, Object>) mshopDockEsbCBSS013000602RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCBSS013000602RespEntityMapBody = (Map<String, Object>) mshopDockEsbCBSS013000602RespEntityMap.get("Body");
        if (mshopDockEsbCBSS013000602RespEntityMapHead != null
        		&& !mshopDockEsbCBSS013000602RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCBSS013000602RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCBSS013000602RespEntityMapHead);
        }
        if (mshopDockEsbCBSS013000602RespEntityMapBody == null
        		|| mshopDockEsbCBSS013000602RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCBSS013000602RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCBSS013000602RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCBSS013000602RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCBSS013000602RespEntityMapAppHead != null
        		&& !mshopDockEsbCBSS013000602RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSS013000602RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbCBSCommonRespEntityMap(mshopDockEsbCBSS013000602RespEntityMapAppHead);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--机构信息模糊查询--应答--实体
        if (super.isNotEmpty(mshopDockEsbCBSS013000602RespEntityMapBody.get("jigxinxmc"))) {
            List<Map<String, Object>> jigxinxmc = (List<Map<String, Object>>) mshopDockEsbCBSS013000602RespEntityMapBody.get("jigxinxmc");
            List<MshopDockEsbCBSS013000602JigxinxmcRespEntity> lstMshopDockEsbCBSS013000602JigxinxmcRespEntity = new ArrayList<MshopDockEsbCBSS013000602JigxinxmcRespEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSS013000602JigxinxmcRespEntityMap: jigxinxmc) {
                MshopDockEsbCBSS013000602JigxinxmcRespEntity mshopDockEsbCBSS013000602JigxinxmcRespEntity = new MshopDockEsbCBSS013000602JigxinxmcRespEntity();
                mshopDockEsbCBSS013000602JigxinxmcRespEntity.setMshopDockEsbCBSS013000602JigxinxmcRespEntityMap(lstMshopDockEsbCBSS013000602JigxinxmcRespEntityMap);
                lstMshopDockEsbCBSS013000602JigxinxmcRespEntity.add(mshopDockEsbCBSS013000602JigxinxmcRespEntity);
            }
            this.lstMshopDockEsbCBSS013000602JigxinxmcRespEntity = lstMshopDockEsbCBSS013000602JigxinxmcRespEntity;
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
