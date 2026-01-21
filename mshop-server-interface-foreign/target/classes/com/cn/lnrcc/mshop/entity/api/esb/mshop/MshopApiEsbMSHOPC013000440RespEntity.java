package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPC013000440CustomTagListRespEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--通用客户信息查询--客户自定义标签查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000440-客户自定义标签查询V1.0.xlsx
 */
public class MshopApiEsbMSHOPC013000440RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 自定义标签总数 */
    private String customTagTotalCount = null;

    /** 金信微金融--API接口层--ESB代理--金融微店--通用客户信息查询--客户自定义标签查询--自定义标签列表--应答--实体 */
    private List<MshopApiEsbMSHOPC013000440CustomTagListRespEntity> lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity = new ArrayList<MshopApiEsbMSHOPC013000440CustomTagListRespEntity>();

	/**
	 * @return 自定义标签总数
	 */
	public String getCustomTagTotalCount() {
		return this.customTagTotalCount;
	}

	/**
	 * @param 自定义标签总数
	 */
	public void setCustomTagTotalCount(String customTagTotalCount) {
		this.customTagTotalCount = customTagTotalCount;
	}

	/**
	 * @return 金信微金融--API接口层--ESB代理--金融微店--通用客户信息查询--客户自定义标签查询--自定义标签列表--应答--实体
	 */
	public List<MshopApiEsbMSHOPC013000440CustomTagListRespEntity> getLstMshopApiEsbMSHOPC013000440CustomTagListRespEntity() {
		return this.lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity;
	}

	/**
	 * @param 金信微金融--API接口层--ESB代理--金融微店--通用客户信息查询--客户自定义标签查询--自定义标签列表--应答--实体
	 */
	public void setLstMshopApiEsbMSHOPC013000440CustomTagListRespEntity(List<MshopApiEsbMSHOPC013000440CustomTagListRespEntity> lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity) {
		this.lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity = lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPC013000440RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPC013000440RespEntity(Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPC013000440RespEntityMap(mshopApiEsbMSHOPC013000440RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC013000440RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPC013000440RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC013000440RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC013000440RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPC013000440RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPC013000440RespEntityMapAppHead);
        }
        // 自定义标签总数
        mshopApiEsbMSHOPC013000440RespEntityMapBody.put("customTagTotalCount", this.customTagTotalCount);
        // 金信微金融--API接口层--ESB代理--金融微店--通用客户信息查询--客户自定义标签查询--自定义标签列表--应答--实体
        if (super.isNotEmpty(this.lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity) && this.lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity.size() > 0) {
            List<Map<String, Object>> customTagList = new ArrayList<Map<String, Object>>();
            for (MshopApiEsbMSHOPC013000440CustomTagListRespEntity mshopApiEsbMSHOPC013000440CustomTagListRespEntity : this.lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity) {
                customTagList.add(mshopApiEsbMSHOPC013000440CustomTagListRespEntity.getMshopApiEsbMSHOPC013000440CustomTagListRespEntityMap());
            }
             mshopApiEsbMSHOPC013000440RespEntityMapBody.put("customTagList", customTagList);
        }
        mshopApiEsbMSHOPC013000440RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPC013000440RespEntityMap.put("Body", mshopApiEsbMSHOPC013000440RespEntityMapBody);
		return mshopApiEsbMSHOPC013000440RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC013000440RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPC013000440RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC013000440RespEntityMap(Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPC013000440RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPC013000440RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPC013000440RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPC013000440RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPC013000440RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPC013000440RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPC013000440RespEntityMapBody == null
        		|| mshopApiEsbMSHOPC013000440RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPC013000440RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPC013000440RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPC013000440RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC013000440RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC013000440RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPC013000440RespEntityMapAppHead);
        }
        // 自定义标签总数
        this.customTagTotalCount = (String) mshopApiEsbMSHOPC013000440RespEntityMapBody.get("customTagTotalCount");
        // 金信微金融--API接口层--ESB代理--金融微店--通用客户信息查询--客户自定义标签查询--自定义标签列表--应答--实体
        if (super.isNotEmpty(mshopApiEsbMSHOPC013000440RespEntityMapBody.get("customTagList"))) {
            List<Map<String, Object>> customTagList = (List<Map<String, Object>>) mshopApiEsbMSHOPC013000440RespEntityMapBody.get("customTagList");
            List<MshopApiEsbMSHOPC013000440CustomTagListRespEntity> lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity = new ArrayList<MshopApiEsbMSHOPC013000440CustomTagListRespEntity>();
            for (Map<String, Object> lstMshopApiEsbMSHOPC013000440CustomTagListRespEntityMap: customTagList) {
                MshopApiEsbMSHOPC013000440CustomTagListRespEntity mshopApiEsbMSHOPC013000440CustomTagListRespEntity = new MshopApiEsbMSHOPC013000440CustomTagListRespEntity();
                mshopApiEsbMSHOPC013000440CustomTagListRespEntity.setMshopApiEsbMSHOPC013000440CustomTagListRespEntityMap(lstMshopApiEsbMSHOPC013000440CustomTagListRespEntityMap);
                lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity.add(mshopApiEsbMSHOPC013000440CustomTagListRespEntity);
            }
            this.lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity = lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity;
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC013000440RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPC013000440RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPC013000440RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPC013000440RespEntityMapBody.get(super.getRespMsg()));
        // 自定义标签总数
        this.customTagTotalCount = (String) mshopApiEsbMSHOPC013000440RespEntityMapBody.get("customTagTotalCount");
        // 金信微金融--API接口层--ESB代理--金融微店--通用客户信息查询--客户自定义标签查询--自定义标签列表--应答--实体
        if (super.isNotEmpty(mshopApiEsbMSHOPC013000440RespEntityMapBody.get("customTagList"))) {
            List<Map<String, Object>> customTagList = (List<Map<String, Object>>) mshopApiEsbMSHOPC013000440RespEntityMapBody.get("customTagList");
            List<MshopApiEsbMSHOPC013000440CustomTagListRespEntity> lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity = new ArrayList<MshopApiEsbMSHOPC013000440CustomTagListRespEntity>();
            for (Map<String, Object> lstMshopApiEsbMSHOPC013000440CustomTagListRespEntityMap: customTagList) {
                MshopApiEsbMSHOPC013000440CustomTagListRespEntity mshopApiEsbMSHOPC013000440CustomTagListRespEntity = new MshopApiEsbMSHOPC013000440CustomTagListRespEntity();
                mshopApiEsbMSHOPC013000440CustomTagListRespEntity.setMshopApiEsbMSHOPC013000440CustomTagListRespEntityMap(lstMshopApiEsbMSHOPC013000440CustomTagListRespEntityMap);
                lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity.add(mshopApiEsbMSHOPC013000440CustomTagListRespEntity);
            }
            this.lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity = lstMshopApiEsbMSHOPC013000440CustomTagListRespEntity;
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.customTagTotalCount)) {
            super.setMessage("该请求参数customTagTotalCount为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.customTagTotalCount) && this.customTagTotalCount.length() > 10) {
            super.setMessage("该请求参数customTagTotalCount:[" + this.customTagTotalCount + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
