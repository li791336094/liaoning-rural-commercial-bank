package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001901ListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001901-预约时间查询V1.2.xlsx
 */
public class MshopDockEsbBSSC023001901RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 业务服务时段笔数 */
    private String ReserveBsNum = null;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--循环体--应答--实体 */
    private List<MshopDockEsbBSSC023001901ListRespEntity> lstMshopDockEsbBSSC023001901ListRespEntity = new ArrayList<MshopDockEsbBSSC023001901ListRespEntity>();

	/**
	 * @return 业务服务时段笔数
	 */
	public String getReserveBsNum() {
		return this.ReserveBsNum;
	}

	/**
	 * @param 业务服务时段笔数
	 */
	public void setReserveBsNum(String ReserveBsNum) {
		this.ReserveBsNum = ReserveBsNum;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--循环体--应答--实体
	 */
	public List<MshopDockEsbBSSC023001901ListRespEntity> getLstMshopDockEsbBSSC023001901ListRespEntity() {
		return this.lstMshopDockEsbBSSC023001901ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbBSSC023001901ListRespEntity(List<MshopDockEsbBSSC023001901ListRespEntity> lstMshopDockEsbBSSC023001901ListRespEntity) {
		this.lstMshopDockEsbBSSC023001901ListRespEntity = lstMshopDockEsbBSSC023001901ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001901RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001901RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001901RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001901RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC023001901RespEntityMapAppHead != null) {
            mshopDockEsbBSSC023001901RespEntityMapBody.put("AppHead", mshopDockEsbBSSC023001901RespEntityMapAppHead);
        }
        // 业务服务时段笔数
        if (super.isNotEmpty(this.ReserveBsNum)) {
            mshopDockEsbBSSC023001901RespEntityMapBody.put("ReserveBsNum", this.ReserveBsNum);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC023001901ListRespEntity) && this.lstMshopDockEsbBSSC023001901ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC023001901ListRespEntity mshopDockEsbBSSC023001901ListRespEntity : this.lstMshopDockEsbBSSC023001901ListRespEntity) {
                list.add(mshopDockEsbBSSC023001901ListRespEntity.getMshopDockEsbBSSC023001901ListRespEntityMap());
            }
             mshopDockEsbBSSC023001901RespEntityMapBody.put("list", list);
        }
        mshopDockEsbBSSC023001901RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001901RespEntityMap.put("Body", mshopDockEsbBSSC023001901RespEntityMapBody);
		return mshopDockEsbBSSC023001901RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001901RespEntityMap(Map<String, Object> mshopDockEsbBSSC023001901RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001901RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001901RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001901RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001901RespEntityMap.get("Body");
        if (mshopDockEsbBSSC023001901RespEntityMapHead != null
        		&& !mshopDockEsbBSSC023001901RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001901RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001901RespEntityMapHead);
        }
        if (mshopDockEsbBSSC023001901RespEntityMapBody == null
        		|| mshopDockEsbBSSC023001901RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001901RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001901RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001901RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001901RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC023001901RespEntityMapAppHead);
        }
        // 业务服务时段笔数
        if (super.isNotEmpty(mshopDockEsbBSSC023001901RespEntityMapBody.get("ReserveBsNum"))) {
            this.ReserveBsNum = (String) mshopDockEsbBSSC023001901RespEntityMapBody.get("ReserveBsNum");
        }

        // 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbBSSC023001901RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbBSSC023001901RespEntityMapBody.get("list");
            List<MshopDockEsbBSSC023001901ListRespEntity> lstMshopDockEsbBSSC023001901ListRespEntity = new ArrayList<MshopDockEsbBSSC023001901ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC023001901ListRespEntityMap: list) {
                MshopDockEsbBSSC023001901ListRespEntity mshopDockEsbBSSC023001901ListRespEntity = new MshopDockEsbBSSC023001901ListRespEntity();
                mshopDockEsbBSSC023001901ListRespEntity.setMshopDockEsbBSSC023001901ListRespEntityMap(lstMshopDockEsbBSSC023001901ListRespEntityMap);
                lstMshopDockEsbBSSC023001901ListRespEntity.add(mshopDockEsbBSSC023001901ListRespEntity);
            }
            this.lstMshopDockEsbBSSC023001901ListRespEntity = lstMshopDockEsbBSSC023001901ListRespEntity;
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
        if (super.isNotEmpty(this.ReserveBsNum) && this.ReserveBsNum.length() > 8) {
            super.setMessage("该请求参数ReserveBsNum:[" + this.ReserveBsNum + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
