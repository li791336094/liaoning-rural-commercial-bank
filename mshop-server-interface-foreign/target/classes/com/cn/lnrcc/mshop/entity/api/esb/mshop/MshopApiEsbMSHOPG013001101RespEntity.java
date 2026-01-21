package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG013001101MarketClueListRespEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013001101-营销线索列表查询V1.1.xlsx
 */
public class MshopApiEsbMSHOPG013001101RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总条数 */
    private String totalCount = null;

    /** 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--营销线索列表--应答--实体 */
    private List<MshopApiEsbMSHOPG013001101MarketClueListRespEntity> lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity = new ArrayList<MshopApiEsbMSHOPG013001101MarketClueListRespEntity>();

	/**
	 * @return 总条数
	 */
	public String getTotalCount() {
		return this.totalCount;
	}

	/**
	 * @param 总条数
	 */
	public void setTotalCount(String totalCount) {
		this.totalCount = totalCount;
	}

	/**
	 * @return 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--营销线索列表--应答--实体
	 */
	public List<MshopApiEsbMSHOPG013001101MarketClueListRespEntity> getLstMshopApiEsbMSHOPG013001101MarketClueListRespEntity() {
		return this.lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity;
	}

	/**
	 * @param 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--营销线索列表--应答--实体
	 */
	public void setLstMshopApiEsbMSHOPG013001101MarketClueListRespEntity(List<MshopApiEsbMSHOPG013001101MarketClueListRespEntity> lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity) {
		this.lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity = lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG013001101RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG013001101RespEntity(Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG013001101RespEntityMap(mshopApiEsbMSHOPG013001101RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG013001101RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG013001101RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG013001101RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001101RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG013001101RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG013001101RespEntityMapAppHead);
        }
        // 总条数
        if (super.isNotEmpty(this.totalCount)) {
            mshopApiEsbMSHOPG013001101RespEntityMapBody.put("totalCount", this.totalCount);
        }
        // 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--营销线索列表--应答--实体
        if (super.isNotEmpty(this.lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity) && this.lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity.size() > 0) {
            List<Map<String, Object>> marketClueList = new ArrayList<Map<String, Object>>();
            for (MshopApiEsbMSHOPG013001101MarketClueListRespEntity mshopApiEsbMSHOPG013001101MarketClueListRespEntity : this.lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity) {
                marketClueList.add(mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getMshopApiEsbMSHOPG013001101MarketClueListRespEntityMap());
            }
             mshopApiEsbMSHOPG013001101RespEntityMapBody.put("marketClueList", marketClueList);
        }
        mshopApiEsbMSHOPG013001101RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG013001101RespEntityMap.put("Body", mshopApiEsbMSHOPG013001101RespEntityMapBody);
		return mshopApiEsbMSHOPG013001101RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG013001101RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG013001101RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001101RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG013001101RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG013001101RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG013001101RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG013001101RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001101RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG013001101RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG013001101RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG013001101RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG013001101RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG013001101RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG013001101RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG013001101RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001101RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG013001101RespEntityMapAppHead);
        }
        // 总条数
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101RespEntityMapBody.get("totalCount"))) {
            this.totalCount = (String) mshopApiEsbMSHOPG013001101RespEntityMapBody.get("totalCount");
        }

        // 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--营销线索列表--应答--实体
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101RespEntityMapBody.get("marketClueList"))) {
            List<Map<String, Object>> marketClueList = (List<Map<String, Object>>) mshopApiEsbMSHOPG013001101RespEntityMapBody.get("marketClueList");
            List<MshopApiEsbMSHOPG013001101MarketClueListRespEntity> lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity = new ArrayList<MshopApiEsbMSHOPG013001101MarketClueListRespEntity>();
            for (Map<String, Object> lstMshopApiEsbMSHOPG013001101MarketClueListRespEntityMap: marketClueList) {
                MshopApiEsbMSHOPG013001101MarketClueListRespEntity mshopApiEsbMSHOPG013001101MarketClueListRespEntity = new MshopApiEsbMSHOPG013001101MarketClueListRespEntity();
                mshopApiEsbMSHOPG013001101MarketClueListRespEntity.setMshopApiEsbMSHOPG013001101MarketClueListRespEntityMap(lstMshopApiEsbMSHOPG013001101MarketClueListRespEntityMap);
                lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity.add(mshopApiEsbMSHOPG013001101MarketClueListRespEntity);
            }
            this.lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity = lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity;
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001101RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG013001101RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG013001101RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG013001101RespEntityMapBody.get(super.getRespMsg()));
        // 总条数
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101RespEntityMapBody.get("totalCount"))) {
            this.totalCount = (String) mshopApiEsbMSHOPG013001101RespEntityMapBody.get("totalCount");
        }

        // 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--营销线索列表--应答--实体
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101RespEntityMapBody.get("marketClueList"))) {
            List<Map<String, Object>> marketClueList = (List<Map<String, Object>>) mshopApiEsbMSHOPG013001101RespEntityMapBody.get("marketClueList");
            List<MshopApiEsbMSHOPG013001101MarketClueListRespEntity> lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity = new ArrayList<MshopApiEsbMSHOPG013001101MarketClueListRespEntity>();
            for (Map<String, Object> lstMshopApiEsbMSHOPG013001101MarketClueListRespEntityMap: marketClueList) {
                MshopApiEsbMSHOPG013001101MarketClueListRespEntity mshopApiEsbMSHOPG013001101MarketClueListRespEntity = new MshopApiEsbMSHOPG013001101MarketClueListRespEntity();
                mshopApiEsbMSHOPG013001101MarketClueListRespEntity.setMshopApiEsbMSHOPG013001101MarketClueListRespEntityMap(lstMshopApiEsbMSHOPG013001101MarketClueListRespEntityMap);
                lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity.add(mshopApiEsbMSHOPG013001101MarketClueListRespEntity);
            }
            this.lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity = lstMshopApiEsbMSHOPG013001101MarketClueListRespEntity;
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
        if (super.isNotEmpty(this.totalCount) && this.totalCount.length() > 10) {
            super.setMessage("该请求参数totalCount:[" + this.totalCount + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
