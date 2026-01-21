package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000116ContmentListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000116-通过联系方式查询客户V1.2.xlsx
 */
public class MshopDockEsbECIFC013000116RespEntity extends MshopDockEsbECIFCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--循环体--应答--实体 */
    private List<MshopDockEsbECIFC013000116ContmentListRespEntity> lstMshopDockEsbECIFC013000116ContmentListRespEntity = new ArrayList<MshopDockEsbECIFC013000116ContmentListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--循环体--应答--实体
	 */
	public List<MshopDockEsbECIFC013000116ContmentListRespEntity> getLstMshopDockEsbECIFC013000116ContmentListRespEntity() {
		return this.lstMshopDockEsbECIFC013000116ContmentListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--循环体--应答--实体
	 */
	public void setLstMshopDockEsbECIFC013000116ContmentListRespEntity(List<MshopDockEsbECIFC013000116ContmentListRespEntity> lstMshopDockEsbECIFC013000116ContmentListRespEntity) {
		this.lstMshopDockEsbECIFC013000116ContmentListRespEntity = lstMshopDockEsbECIFC013000116ContmentListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC013000116RespEntityMap() {

		Map<String, Object> mshopDockEsbECIFC013000116RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000116RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000116RespEntityMapAppHead = super.getMshopDockEsbECIFCommonRespEntityMap();
        if (mshopDockEsbECIFC013000116RespEntityMapAppHead != null) {
            mshopDockEsbECIFC013000116RespEntityMapBody.put("AppHead", mshopDockEsbECIFC013000116RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbECIFC013000116ContmentListRespEntity) && this.lstMshopDockEsbECIFC013000116ContmentListRespEntity.size() > 0) {
            List<Map<String, Object>> ContmentList = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbECIFC013000116ContmentListRespEntity mshopDockEsbECIFC013000116ContmentListRespEntity : this.lstMshopDockEsbECIFC013000116ContmentListRespEntity) {
                ContmentList.add(mshopDockEsbECIFC013000116ContmentListRespEntity.getMshopDockEsbECIFC013000116ContmentListRespEntityMap());
            }
             mshopDockEsbECIFC013000116RespEntityMapBody.put("ContmentList", ContmentList);
        }
        mshopDockEsbECIFC013000116RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbECIFC013000116RespEntityMap.put("Body", mshopDockEsbECIFC013000116RespEntityMapBody);
		return mshopDockEsbECIFC013000116RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000116RespEntityMap(Map<String, Object> mshopDockEsbECIFC013000116RespEntityMap) {

        Map<String, Object> mshopDockEsbECIFC013000116RespEntityMapHead = (Map<String, Object>) mshopDockEsbECIFC013000116RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbECIFC013000116RespEntityMapBody = (Map<String, Object>) mshopDockEsbECIFC013000116RespEntityMap.get("Body");
        if (mshopDockEsbECIFC013000116RespEntityMapHead != null
        		&& !mshopDockEsbECIFC013000116RespEntityMapHead.isEmpty()
        		&& mshopDockEsbECIFC013000116RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbECIFC013000116RespEntityMapHead);
        }
        if (mshopDockEsbECIFC013000116RespEntityMapBody == null
        		|| mshopDockEsbECIFC013000116RespEntityMapBody.isEmpty()
        		|| mshopDockEsbECIFC013000116RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbECIFC013000116RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbECIFC013000116RespEntityMapBody.get("AppHead");
        if (mshopDockEsbECIFC013000116RespEntityMapAppHead != null) {
            super.setMshopDockEsbECIFCommonRespEntityMap(mshopDockEsbECIFC013000116RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbECIFC013000116RespEntityMapBody.get("ContmentList"))) {
            List<Map<String, Object>> ContmentList = (List<Map<String, Object>>) mshopDockEsbECIFC013000116RespEntityMapBody.get("ContmentList");
            List<MshopDockEsbECIFC013000116ContmentListRespEntity> lstMshopDockEsbECIFC013000116ContmentListRespEntity = new ArrayList<MshopDockEsbECIFC013000116ContmentListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbECIFC013000116ContmentListRespEntityMap: ContmentList) {
                MshopDockEsbECIFC013000116ContmentListRespEntity mshopDockEsbECIFC013000116ContmentListRespEntity = new MshopDockEsbECIFC013000116ContmentListRespEntity();
                mshopDockEsbECIFC013000116ContmentListRespEntity.setMshopDockEsbECIFC013000116ContmentListRespEntityMap(lstMshopDockEsbECIFC013000116ContmentListRespEntityMap);
                lstMshopDockEsbECIFC013000116ContmentListRespEntity.add(mshopDockEsbECIFC013000116ContmentListRespEntity);
            }
            this.lstMshopDockEsbECIFC013000116ContmentListRespEntity = lstMshopDockEsbECIFC013000116ContmentListRespEntity;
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
