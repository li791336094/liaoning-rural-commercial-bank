package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000303ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013000303-营销活动明细团购信息查询V1.3.xlsx
 */
public class MshopDockEsbPMSG013000303RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 参与总数量 */
    private String sumnum = null;

    /** 参与总金额 */
    private String sumamt = null;

    /** 当前面额 */
    private String config_denomi = null;

    /** 活动维度1 */
    private String activitypl_dimone = null;

    /** 总笔数 */
    private String total_count = null;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--循环体--应答--实体 */
    private List<MshopDockEsbPMSG013000303ListRespEntity> lstMshopDockEsbPMSG013000303ListRespEntity = new ArrayList<MshopDockEsbPMSG013000303ListRespEntity>();

	/**
	 * @return 参与总数量
	 */
	public String getSumnum() {
		return this.sumnum;
	}

	/**
	 * @param 参与总数量
	 */
	public void setSumnum(String sumnum) {
		this.sumnum = sumnum;
	}

	/**
	 * @return 参与总金额
	 */
	public String getSumamt() {
		return this.sumamt;
	}

	/**
	 * @param 参与总金额
	 */
	public void setSumamt(String sumamt) {
		this.sumamt = sumamt;
	}

	/**
	 * @return 当前面额
	 */
	public String getConfig_denomi() {
		return this.config_denomi;
	}

	/**
	 * @param 当前面额
	 */
	public void setConfig_denomi(String config_denomi) {
		this.config_denomi = config_denomi;
	}

	/**
	 * @return 活动维度1
	 */
	public String getActivitypl_dimone() {
		return this.activitypl_dimone;
	}

	/**
	 * @param 活动维度1
	 */
	public void setActivitypl_dimone(String activitypl_dimone) {
		this.activitypl_dimone = activitypl_dimone;
	}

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
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--循环体--应答--实体
	 */
	public List<MshopDockEsbPMSG013000303ListRespEntity> getLstMshopDockEsbPMSG013000303ListRespEntity() {
		return this.lstMshopDockEsbPMSG013000303ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbPMSG013000303ListRespEntity(List<MshopDockEsbPMSG013000303ListRespEntity> lstMshopDockEsbPMSG013000303ListRespEntity) {
		this.lstMshopDockEsbPMSG013000303ListRespEntity = lstMshopDockEsbPMSG013000303ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSG013000303RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSG013000303RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000303RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000303RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSG013000303RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000303RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000303RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSG013000303RespEntityMapBody.put("AppHead", mshopDockEsbPMSG013000303RespEntityMapAppHead);
        }
        // 参与总数量
        if (super.isNotEmpty(this.sumnum)) {
            mshopDockEsbPMSG013000303RespEntityMapBody.put("sumnum", this.sumnum);
        }
        // 参与总金额
        if (super.isNotEmpty(this.sumamt)) {
            mshopDockEsbPMSG013000303RespEntityMapBody.put("sumamt", this.sumamt);
        }
        // 当前面额
        if (super.isNotEmpty(this.config_denomi)) {
            mshopDockEsbPMSG013000303RespEntityMapBody.put("config_denomi", this.config_denomi);
        }
        // 活动维度1
        if (super.isNotEmpty(this.activitypl_dimone)) {
            mshopDockEsbPMSG013000303RespEntityMapBody.put("activitypl_dimone", this.activitypl_dimone);
        }
        // 总笔数
        if (super.isNotEmpty(this.total_count)) {
            mshopDockEsbPMSG013000303RespEntityMapBody.put("total_count", this.total_count);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSG013000303ListRespEntity) && this.lstMshopDockEsbPMSG013000303ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSG013000303ListRespEntity mshopDockEsbPMSG013000303ListRespEntity : this.lstMshopDockEsbPMSG013000303ListRespEntity) {
                list.add(mshopDockEsbPMSG013000303ListRespEntity.getMshopDockEsbPMSG013000303ListRespEntityMap());
            }
             mshopDockEsbPMSG013000303RespEntityMapBody.put("list", list);
        }
        mshopDockEsbPMSG013000303RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSG013000303RespEntityMap.put("Body", mshopDockEsbPMSG013000303RespEntityMapBody);
		return mshopDockEsbPMSG013000303RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG013000303RespEntityMap(Map<String, Object> mshopDockEsbPMSG013000303RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSG013000303RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSG013000303RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSG013000303RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSG013000303RespEntityMap.get("Body");
        if (mshopDockEsbPMSG013000303RespEntityMapHead != null
        		&& !mshopDockEsbPMSG013000303RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSG013000303RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSG013000303RespEntityMapHead);
        }
        if (mshopDockEsbPMSG013000303RespEntityMapBody == null
        		|| mshopDockEsbPMSG013000303RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSG013000303RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSG013000303RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSG013000303RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSG013000303RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000303RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000303RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSG013000303RespEntityMapAppHead);
        }
        // 参与总数量
        if (super.isNotEmpty(mshopDockEsbPMSG013000303RespEntityMapBody.get("sumnum"))) {
            this.sumnum = (String) mshopDockEsbPMSG013000303RespEntityMapBody.get("sumnum");
        }

        // 参与总金额
        if (super.isNotEmpty(mshopDockEsbPMSG013000303RespEntityMapBody.get("sumamt"))) {
            this.sumamt = (String) mshopDockEsbPMSG013000303RespEntityMapBody.get("sumamt");
        }

        // 当前面额
        if (super.isNotEmpty(mshopDockEsbPMSG013000303RespEntityMapBody.get("config_denomi"))) {
            this.config_denomi = (String) mshopDockEsbPMSG013000303RespEntityMapBody.get("config_denomi");
        }

        // 活动维度1
        if (super.isNotEmpty(mshopDockEsbPMSG013000303RespEntityMapBody.get("activitypl_dimone"))) {
            this.activitypl_dimone = (String) mshopDockEsbPMSG013000303RespEntityMapBody.get("activitypl_dimone");
        }

        // 总笔数
        if (super.isNotEmpty(mshopDockEsbPMSG013000303RespEntityMapBody.get("total_count"))) {
            this.total_count = (String) mshopDockEsbPMSG013000303RespEntityMapBody.get("total_count");
        }

        // 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSG013000303RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbPMSG013000303RespEntityMapBody.get("list");
            List<MshopDockEsbPMSG013000303ListRespEntity> lstMshopDockEsbPMSG013000303ListRespEntity = new ArrayList<MshopDockEsbPMSG013000303ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSG013000303ListRespEntityMap: list) {
                MshopDockEsbPMSG013000303ListRespEntity mshopDockEsbPMSG013000303ListRespEntity = new MshopDockEsbPMSG013000303ListRespEntity();
                mshopDockEsbPMSG013000303ListRespEntity.setMshopDockEsbPMSG013000303ListRespEntityMap(lstMshopDockEsbPMSG013000303ListRespEntityMap);
                lstMshopDockEsbPMSG013000303ListRespEntity.add(mshopDockEsbPMSG013000303ListRespEntity);
            }
            this.lstMshopDockEsbPMSG013000303ListRespEntity = lstMshopDockEsbPMSG013000303ListRespEntity;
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
        if (super.isNotEmpty(this.sumnum) && this.sumnum.length() > 10) {
            super.setMessage("该请求参数sumnum:[" + this.sumnum + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.sumamt) && this.sumamt.length() > 18) {
            super.setMessage("该请求参数sumamt:[" + this.sumamt + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.config_denomi) && this.config_denomi.length() > 18) {
            super.setMessage("该请求参数config_denomi:[" + this.config_denomi + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.activitypl_dimone) && this.activitypl_dimone.length() > 20) {
            super.setMessage("该请求参数activitypl_dimone:[" + this.activitypl_dimone + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.total_count) && this.total_count.length() > 12) {
            super.setMessage("该请求参数total_count:[" + this.total_count + "]超过规定最大长度（12位）！");
            return false;
        }
		return true;
	}

}
