package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203OtherListReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203MainPersonListReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203InvestPersonListReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203ControlPersonListReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203SuperBranchListReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203RelationListReqEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002203-对公客户辅助信息预约预填V1.8.xlsx
 */
public class MshopDockEsbBSSC022002203ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String ReserveBrno = null;

    /** 预约ID */
    private String ReserveBsID = null;

    /** 预约日期 */
    private String ReserveDate = null;

    /** 预约开始时间 */
    private String ReserveStartTime = null;

    /** 预约结束时间 */
    private String ReserveEndTime = null;

    /** 是否短信通知客户 */
    private String IsSmsNotifyFlag = null;

    /** 户名 */
    private String accountName = null;

    /** 客户号 */
    private String customId = null;

    /** 手机号码 */
    private String phoneNum = null;

    /** 账号 */
    private String accountNum = null;

    /** 存续状态 */
    private String survivalStatus = null;

    /** 成立日期 */
    private String foundDate = null;

    /** 经济类型 */
    private String economicType = null;

    /** 财务部门联系电话 */
    private String financePhone = null;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体 */
    private List<MshopDockEsbBSSC022002203OtherListReqEntity> lstMshopDockEsbBSSC022002203OtherListReqEntity = new ArrayList<MshopDockEsbBSSC022002203OtherListReqEntity>();

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体 */
    private List<MshopDockEsbBSSC022002203MainPersonListReqEntity> lstMshopDockEsbBSSC022002203MainPersonListReqEntity = new ArrayList<MshopDockEsbBSSC022002203MainPersonListReqEntity>();

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体 */
    private List<MshopDockEsbBSSC022002203InvestPersonListReqEntity> lstMshopDockEsbBSSC022002203InvestPersonListReqEntity = new ArrayList<MshopDockEsbBSSC022002203InvestPersonListReqEntity>();

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体 */
    private List<MshopDockEsbBSSC022002203ControlPersonListReqEntity> lstMshopDockEsbBSSC022002203ControlPersonListReqEntity = new ArrayList<MshopDockEsbBSSC022002203ControlPersonListReqEntity>();

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体 */
    private List<MshopDockEsbBSSC022002203SuperBranchListReqEntity> lstMshopDockEsbBSSC022002203SuperBranchListReqEntity = new ArrayList<MshopDockEsbBSSC022002203SuperBranchListReqEntity>();

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体 */
    private List<MshopDockEsbBSSC022002203RelationListReqEntity> lstMshopDockEsbBSSC022002203RelationListReqEntity = new ArrayList<MshopDockEsbBSSC022002203RelationListReqEntity>();

	/**
	 * @return 机构号
	 */
	public String getReserveBrno() {
		return this.ReserveBrno;
	}

	/**
	 * @param 机构号
	 */
	public void setReserveBrno(String ReserveBrno) {
		this.ReserveBrno = ReserveBrno;
	}

	/**
	 * @return 预约ID
	 */
	public String getReserveBsID() {
		return this.ReserveBsID;
	}

	/**
	 * @param 预约ID
	 */
	public void setReserveBsID(String ReserveBsID) {
		this.ReserveBsID = ReserveBsID;
	}

	/**
	 * @return 预约日期
	 */
	public String getReserveDate() {
		return this.ReserveDate;
	}

	/**
	 * @param 预约日期
	 */
	public void setReserveDate(String ReserveDate) {
		this.ReserveDate = ReserveDate;
	}

	/**
	 * @return 预约开始时间
	 */
	public String getReserveStartTime() {
		return this.ReserveStartTime;
	}

	/**
	 * @param 预约开始时间
	 */
	public void setReserveStartTime(String ReserveStartTime) {
		this.ReserveStartTime = ReserveStartTime;
	}

	/**
	 * @return 预约结束时间
	 */
	public String getReserveEndTime() {
		return this.ReserveEndTime;
	}

	/**
	 * @param 预约结束时间
	 */
	public void setReserveEndTime(String ReserveEndTime) {
		this.ReserveEndTime = ReserveEndTime;
	}

	/**
	 * @return 是否短信通知客户
	 */
	public String getIsSmsNotifyFlag() {
		return this.IsSmsNotifyFlag;
	}

	/**
	 * @param 是否短信通知客户
	 */
	public void setIsSmsNotifyFlag(String IsSmsNotifyFlag) {
		this.IsSmsNotifyFlag = IsSmsNotifyFlag;
	}

	/**
	 * @return 户名
	 */
	public String getAccountName() {
		return this.accountName;
	}

	/**
	 * @param 户名
	 */
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	/**
	 * @return 客户号
	 */
	public String getCustomId() {
		return this.customId;
	}

	/**
	 * @param 客户号
	 */
	public void setCustomId(String customId) {
		this.customId = customId;
	}

	/**
	 * @return 手机号码
	 */
	public String getPhoneNum() {
		return this.phoneNum;
	}

	/**
	 * @param 手机号码
	 */
	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}

	/**
	 * @return 账号
	 */
	public String getAccountNum() {
		return this.accountNum;
	}

	/**
	 * @param 账号
	 */
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}

	/**
	 * @return 存续状态
	 */
	public String getSurvivalStatus() {
		return this.survivalStatus;
	}

	/**
	 * @param 存续状态
	 */
	public void setSurvivalStatus(String survivalStatus) {
		this.survivalStatus = survivalStatus;
	}

	/**
	 * @return 成立日期
	 */
	public String getFoundDate() {
		return this.foundDate;
	}

	/**
	 * @param 成立日期
	 */
	public void setFoundDate(String foundDate) {
		this.foundDate = foundDate;
	}

	/**
	 * @return 经济类型
	 */
	public String getEconomicType() {
		return this.economicType;
	}

	/**
	 * @param 经济类型
	 */
	public void setEconomicType(String economicType) {
		this.economicType = economicType;
	}

	/**
	 * @return 财务部门联系电话
	 */
	public String getFinancePhone() {
		return this.financePhone;
	}

	/**
	 * @param 财务部门联系电话
	 */
	public void setFinancePhone(String financePhone) {
		this.financePhone = financePhone;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public List<MshopDockEsbBSSC022002203OtherListReqEntity> getLstMshopDockEsbBSSC022002203OtherListReqEntity() {
		return this.lstMshopDockEsbBSSC022002203OtherListReqEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public void setLstMshopDockEsbBSSC022002203OtherListReqEntity(List<MshopDockEsbBSSC022002203OtherListReqEntity> lstMshopDockEsbBSSC022002203OtherListReqEntity) {
		this.lstMshopDockEsbBSSC022002203OtherListReqEntity = lstMshopDockEsbBSSC022002203OtherListReqEntity;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public List<MshopDockEsbBSSC022002203MainPersonListReqEntity> getLstMshopDockEsbBSSC022002203MainPersonListReqEntity() {
		return this.lstMshopDockEsbBSSC022002203MainPersonListReqEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public void setLstMshopDockEsbBSSC022002203MainPersonListReqEntity(List<MshopDockEsbBSSC022002203MainPersonListReqEntity> lstMshopDockEsbBSSC022002203MainPersonListReqEntity) {
		this.lstMshopDockEsbBSSC022002203MainPersonListReqEntity = lstMshopDockEsbBSSC022002203MainPersonListReqEntity;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public List<MshopDockEsbBSSC022002203InvestPersonListReqEntity> getLstMshopDockEsbBSSC022002203InvestPersonListReqEntity() {
		return this.lstMshopDockEsbBSSC022002203InvestPersonListReqEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public void setLstMshopDockEsbBSSC022002203InvestPersonListReqEntity(List<MshopDockEsbBSSC022002203InvestPersonListReqEntity> lstMshopDockEsbBSSC022002203InvestPersonListReqEntity) {
		this.lstMshopDockEsbBSSC022002203InvestPersonListReqEntity = lstMshopDockEsbBSSC022002203InvestPersonListReqEntity;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public List<MshopDockEsbBSSC022002203ControlPersonListReqEntity> getLstMshopDockEsbBSSC022002203ControlPersonListReqEntity() {
		return this.lstMshopDockEsbBSSC022002203ControlPersonListReqEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public void setLstMshopDockEsbBSSC022002203ControlPersonListReqEntity(List<MshopDockEsbBSSC022002203ControlPersonListReqEntity> lstMshopDockEsbBSSC022002203ControlPersonListReqEntity) {
		this.lstMshopDockEsbBSSC022002203ControlPersonListReqEntity = lstMshopDockEsbBSSC022002203ControlPersonListReqEntity;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public List<MshopDockEsbBSSC022002203SuperBranchListReqEntity> getLstMshopDockEsbBSSC022002203SuperBranchListReqEntity() {
		return this.lstMshopDockEsbBSSC022002203SuperBranchListReqEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public void setLstMshopDockEsbBSSC022002203SuperBranchListReqEntity(List<MshopDockEsbBSSC022002203SuperBranchListReqEntity> lstMshopDockEsbBSSC022002203SuperBranchListReqEntity) {
		this.lstMshopDockEsbBSSC022002203SuperBranchListReqEntity = lstMshopDockEsbBSSC022002203SuperBranchListReqEntity;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public List<MshopDockEsbBSSC022002203RelationListReqEntity> getLstMshopDockEsbBSSC022002203RelationListReqEntity() {
		return this.lstMshopDockEsbBSSC022002203RelationListReqEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
	 */
	public void setLstMshopDockEsbBSSC022002203RelationListReqEntity(List<MshopDockEsbBSSC022002203RelationListReqEntity> lstMshopDockEsbBSSC022002203RelationListReqEntity) {
		this.lstMshopDockEsbBSSC022002203RelationListReqEntity = lstMshopDockEsbBSSC022002203RelationListReqEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002203ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002203ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002203ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002203ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC022002203ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC022002203ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC022002203ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbBSSC022002203ReqEntityMapBody.put("ReserveBrno", this.ReserveBrno);
        // 预约ID
        mshopDockEsbBSSC022002203ReqEntityMapBody.put("ReserveBsID", this.ReserveBsID);
        // 预约日期
        mshopDockEsbBSSC022002203ReqEntityMapBody.put("ReserveDate", this.ReserveDate);
        // 预约开始时间
        mshopDockEsbBSSC022002203ReqEntityMapBody.put("ReserveStartTime", this.ReserveStartTime);
        // 预约结束时间
        mshopDockEsbBSSC022002203ReqEntityMapBody.put("ReserveEndTime", this.ReserveEndTime);
        // 是否短信通知客户
        mshopDockEsbBSSC022002203ReqEntityMapBody.put("IsSmsNotifyFlag", this.IsSmsNotifyFlag);
        // 户名
        if (super.isNotEmpty(this.accountName)) {
            mshopDockEsbBSSC022002203ReqEntityMapBody.put("accountName", this.accountName);
        }
        // 客户号
        if (super.isNotEmpty(this.customId)) {
            mshopDockEsbBSSC022002203ReqEntityMapBody.put("customId", this.customId);
        }
        // 手机号码
        mshopDockEsbBSSC022002203ReqEntityMapBody.put("phoneNum", this.phoneNum);
        // 账号
        if (super.isNotEmpty(this.accountNum)) {
            mshopDockEsbBSSC022002203ReqEntityMapBody.put("accountNum", this.accountNum);
        }
        // 存续状态
        if (super.isNotEmpty(this.survivalStatus)) {
            mshopDockEsbBSSC022002203ReqEntityMapBody.put("survivalStatus", this.survivalStatus);
        }
        // 成立日期
        if (super.isNotEmpty(this.foundDate)) {
            mshopDockEsbBSSC022002203ReqEntityMapBody.put("foundDate", this.foundDate);
        }
        // 经济类型
        if (super.isNotEmpty(this.economicType)) {
            mshopDockEsbBSSC022002203ReqEntityMapBody.put("economicType", this.economicType);
        }
        // 财务部门联系电话
        if (super.isNotEmpty(this.financePhone)) {
            mshopDockEsbBSSC022002203ReqEntityMapBody.put("financePhone", this.financePhone);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC022002203OtherListReqEntity) && this.lstMshopDockEsbBSSC022002203OtherListReqEntity.size() > 0) {
            List<Map<String, Object>> otherList = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC022002203OtherListReqEntity mshopDockEsbBSSC022002203OtherListReqEntity : this.lstMshopDockEsbBSSC022002203OtherListReqEntity) {
                otherList.add(mshopDockEsbBSSC022002203OtherListReqEntity.getMshopDockEsbBSSC022002203OtherListReqEntityMap());
            }
             mshopDockEsbBSSC022002203ReqEntityMapBody.put("otherList", otherList);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC022002203MainPersonListReqEntity) && this.lstMshopDockEsbBSSC022002203MainPersonListReqEntity.size() > 0) {
            List<Map<String, Object>> mainPersonList = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC022002203MainPersonListReqEntity mshopDockEsbBSSC022002203MainPersonListReqEntity : this.lstMshopDockEsbBSSC022002203MainPersonListReqEntity) {
                mainPersonList.add(mshopDockEsbBSSC022002203MainPersonListReqEntity.getMshopDockEsbBSSC022002203MainPersonListReqEntityMap());
            }
             mshopDockEsbBSSC022002203ReqEntityMapBody.put("mainPersonList", mainPersonList);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC022002203InvestPersonListReqEntity) && this.lstMshopDockEsbBSSC022002203InvestPersonListReqEntity.size() > 0) {
            List<Map<String, Object>> investPersonList = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC022002203InvestPersonListReqEntity mshopDockEsbBSSC022002203InvestPersonListReqEntity : this.lstMshopDockEsbBSSC022002203InvestPersonListReqEntity) {
                investPersonList.add(mshopDockEsbBSSC022002203InvestPersonListReqEntity.getMshopDockEsbBSSC022002203InvestPersonListReqEntityMap());
            }
             mshopDockEsbBSSC022002203ReqEntityMapBody.put("investPersonList", investPersonList);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC022002203ControlPersonListReqEntity) && this.lstMshopDockEsbBSSC022002203ControlPersonListReqEntity.size() > 0) {
            List<Map<String, Object>> controlPersonList = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC022002203ControlPersonListReqEntity mshopDockEsbBSSC022002203ControlPersonListReqEntity : this.lstMshopDockEsbBSSC022002203ControlPersonListReqEntity) {
                controlPersonList.add(mshopDockEsbBSSC022002203ControlPersonListReqEntity.getMshopDockEsbBSSC022002203ControlPersonListReqEntityMap());
            }
             mshopDockEsbBSSC022002203ReqEntityMapBody.put("controlPersonList", controlPersonList);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC022002203SuperBranchListReqEntity) && this.lstMshopDockEsbBSSC022002203SuperBranchListReqEntity.size() > 0) {
            List<Map<String, Object>> superBranchList = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC022002203SuperBranchListReqEntity mshopDockEsbBSSC022002203SuperBranchListReqEntity : this.lstMshopDockEsbBSSC022002203SuperBranchListReqEntity) {
                superBranchList.add(mshopDockEsbBSSC022002203SuperBranchListReqEntity.getMshopDockEsbBSSC022002203SuperBranchListReqEntityMap());
            }
             mshopDockEsbBSSC022002203ReqEntityMapBody.put("superBranchList", superBranchList);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC022002203RelationListReqEntity) && this.lstMshopDockEsbBSSC022002203RelationListReqEntity.size() > 0) {
            List<Map<String, Object>> relationList = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC022002203RelationListReqEntity mshopDockEsbBSSC022002203RelationListReqEntity : this.lstMshopDockEsbBSSC022002203RelationListReqEntity) {
                relationList.add(mshopDockEsbBSSC022002203RelationListReqEntity.getMshopDockEsbBSSC022002203RelationListReqEntityMap());
            }
             mshopDockEsbBSSC022002203ReqEntityMapBody.put("relationList", relationList);
        }
        mshopDockEsbBSSC022002203ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002203ReqEntityMap.put("Body", mshopDockEsbBSSC022002203ReqEntityMapBody);
		return mshopDockEsbBSSC022002203ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203ReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002203ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002203ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002203ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002203ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002203ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC022002203ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC022002203ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002203ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002203ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC022002203ReqEntityMapBody == null
        		|| mshopDockEsbBSSC022002203ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002203ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002203ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002203ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002203ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC022002203ReqEntityMapAppHead);
        }
        // 机构号
        this.ReserveBrno = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("ReserveBrno");
        // 预约ID
        this.ReserveBsID = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("ReserveBsID");
        // 预约日期
        this.ReserveDate = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("ReserveDate");
        // 预约开始时间
        this.ReserveStartTime = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("ReserveStartTime");
        // 预约结束时间
        this.ReserveEndTime = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("ReserveEndTime");
        // 是否短信通知客户
        this.IsSmsNotifyFlag = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("IsSmsNotifyFlag");
        // 户名
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("accountName"))) {
            this.accountName = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("accountName");
        }

        // 客户号
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("customId"))) {
            this.customId = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("customId");
        }

        // 手机号码
        this.phoneNum = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("phoneNum");
        // 账号
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("accountNum"))) {
            this.accountNum = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("accountNum");
        }

        // 存续状态
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("survivalStatus"))) {
            this.survivalStatus = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("survivalStatus");
        }

        // 成立日期
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("foundDate"))) {
            this.foundDate = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("foundDate");
        }

        // 经济类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("economicType"))) {
            this.economicType = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("economicType");
        }

        // 财务部门联系电话
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("financePhone"))) {
            this.financePhone = (String) mshopDockEsbBSSC022002203ReqEntityMapBody.get("financePhone");
        }

        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("otherList"))) {
            List<Map<String, Object>> otherList = (List<Map<String, Object>>) mshopDockEsbBSSC022002203ReqEntityMapBody.get("otherList");
            List<MshopDockEsbBSSC022002203OtherListReqEntity> lstMshopDockEsbBSSC022002203OtherListReqEntity = new ArrayList<MshopDockEsbBSSC022002203OtherListReqEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC022002203OtherListReqEntityMap: otherList) {
                MshopDockEsbBSSC022002203OtherListReqEntity mshopDockEsbBSSC022002203OtherListReqEntity = new MshopDockEsbBSSC022002203OtherListReqEntity();
                mshopDockEsbBSSC022002203OtherListReqEntity.setMshopDockEsbBSSC022002203OtherListReqEntityMap(lstMshopDockEsbBSSC022002203OtherListReqEntityMap);
                lstMshopDockEsbBSSC022002203OtherListReqEntity.add(mshopDockEsbBSSC022002203OtherListReqEntity);
            }
            this.lstMshopDockEsbBSSC022002203OtherListReqEntity = lstMshopDockEsbBSSC022002203OtherListReqEntity;
        }

        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("mainPersonList"))) {
            List<Map<String, Object>> mainPersonList = (List<Map<String, Object>>) mshopDockEsbBSSC022002203ReqEntityMapBody.get("mainPersonList");
            List<MshopDockEsbBSSC022002203MainPersonListReqEntity> lstMshopDockEsbBSSC022002203MainPersonListReqEntity = new ArrayList<MshopDockEsbBSSC022002203MainPersonListReqEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC022002203MainPersonListReqEntityMap: mainPersonList) {
                MshopDockEsbBSSC022002203MainPersonListReqEntity mshopDockEsbBSSC022002203MainPersonListReqEntity = new MshopDockEsbBSSC022002203MainPersonListReqEntity();
                mshopDockEsbBSSC022002203MainPersonListReqEntity.setMshopDockEsbBSSC022002203MainPersonListReqEntityMap(lstMshopDockEsbBSSC022002203MainPersonListReqEntityMap);
                lstMshopDockEsbBSSC022002203MainPersonListReqEntity.add(mshopDockEsbBSSC022002203MainPersonListReqEntity);
            }
            this.lstMshopDockEsbBSSC022002203MainPersonListReqEntity = lstMshopDockEsbBSSC022002203MainPersonListReqEntity;
        }

        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("investPersonList"))) {
            List<Map<String, Object>> investPersonList = (List<Map<String, Object>>) mshopDockEsbBSSC022002203ReqEntityMapBody.get("investPersonList");
            List<MshopDockEsbBSSC022002203InvestPersonListReqEntity> lstMshopDockEsbBSSC022002203InvestPersonListReqEntity = new ArrayList<MshopDockEsbBSSC022002203InvestPersonListReqEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC022002203InvestPersonListReqEntityMap: investPersonList) {
                MshopDockEsbBSSC022002203InvestPersonListReqEntity mshopDockEsbBSSC022002203InvestPersonListReqEntity = new MshopDockEsbBSSC022002203InvestPersonListReqEntity();
                mshopDockEsbBSSC022002203InvestPersonListReqEntity.setMshopDockEsbBSSC022002203InvestPersonListReqEntityMap(lstMshopDockEsbBSSC022002203InvestPersonListReqEntityMap);
                lstMshopDockEsbBSSC022002203InvestPersonListReqEntity.add(mshopDockEsbBSSC022002203InvestPersonListReqEntity);
            }
            this.lstMshopDockEsbBSSC022002203InvestPersonListReqEntity = lstMshopDockEsbBSSC022002203InvestPersonListReqEntity;
        }

        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("controlPersonList"))) {
            List<Map<String, Object>> controlPersonList = (List<Map<String, Object>>) mshopDockEsbBSSC022002203ReqEntityMapBody.get("controlPersonList");
            List<MshopDockEsbBSSC022002203ControlPersonListReqEntity> lstMshopDockEsbBSSC022002203ControlPersonListReqEntity = new ArrayList<MshopDockEsbBSSC022002203ControlPersonListReqEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC022002203ControlPersonListReqEntityMap: controlPersonList) {
                MshopDockEsbBSSC022002203ControlPersonListReqEntity mshopDockEsbBSSC022002203ControlPersonListReqEntity = new MshopDockEsbBSSC022002203ControlPersonListReqEntity();
                mshopDockEsbBSSC022002203ControlPersonListReqEntity.setMshopDockEsbBSSC022002203ControlPersonListReqEntityMap(lstMshopDockEsbBSSC022002203ControlPersonListReqEntityMap);
                lstMshopDockEsbBSSC022002203ControlPersonListReqEntity.add(mshopDockEsbBSSC022002203ControlPersonListReqEntity);
            }
            this.lstMshopDockEsbBSSC022002203ControlPersonListReqEntity = lstMshopDockEsbBSSC022002203ControlPersonListReqEntity;
        }

        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("superBranchList"))) {
            List<Map<String, Object>> superBranchList = (List<Map<String, Object>>) mshopDockEsbBSSC022002203ReqEntityMapBody.get("superBranchList");
            List<MshopDockEsbBSSC022002203SuperBranchListReqEntity> lstMshopDockEsbBSSC022002203SuperBranchListReqEntity = new ArrayList<MshopDockEsbBSSC022002203SuperBranchListReqEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC022002203SuperBranchListReqEntityMap: superBranchList) {
                MshopDockEsbBSSC022002203SuperBranchListReqEntity mshopDockEsbBSSC022002203SuperBranchListReqEntity = new MshopDockEsbBSSC022002203SuperBranchListReqEntity();
                mshopDockEsbBSSC022002203SuperBranchListReqEntity.setMshopDockEsbBSSC022002203SuperBranchListReqEntityMap(lstMshopDockEsbBSSC022002203SuperBranchListReqEntityMap);
                lstMshopDockEsbBSSC022002203SuperBranchListReqEntity.add(mshopDockEsbBSSC022002203SuperBranchListReqEntity);
            }
            this.lstMshopDockEsbBSSC022002203SuperBranchListReqEntity = lstMshopDockEsbBSSC022002203SuperBranchListReqEntity;
        }

        // 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ReqEntityMapBody.get("relationList"))) {
            List<Map<String, Object>> relationList = (List<Map<String, Object>>) mshopDockEsbBSSC022002203ReqEntityMapBody.get("relationList");
            List<MshopDockEsbBSSC022002203RelationListReqEntity> lstMshopDockEsbBSSC022002203RelationListReqEntity = new ArrayList<MshopDockEsbBSSC022002203RelationListReqEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC022002203RelationListReqEntityMap: relationList) {
                MshopDockEsbBSSC022002203RelationListReqEntity mshopDockEsbBSSC022002203RelationListReqEntity = new MshopDockEsbBSSC022002203RelationListReqEntity();
                mshopDockEsbBSSC022002203RelationListReqEntity.setMshopDockEsbBSSC022002203RelationListReqEntityMap(lstMshopDockEsbBSSC022002203RelationListReqEntityMap);
                lstMshopDockEsbBSSC022002203RelationListReqEntity.add(mshopDockEsbBSSC022002203RelationListReqEntity);
            }
            this.lstMshopDockEsbBSSC022002203RelationListReqEntity = lstMshopDockEsbBSSC022002203RelationListReqEntity;
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.ReserveBrno)) {
            super.setMessage("该请求参数ReserveBrno为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveBsID)) {
            super.setMessage("该请求参数ReserveBsID为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveDate)) {
            super.setMessage("该请求参数ReserveDate为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveStartTime)) {
            super.setMessage("该请求参数ReserveStartTime为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveEndTime)) {
            super.setMessage("该请求参数ReserveEndTime为空！");
            return false;
        }
        if (super.isEmpty(this.IsSmsNotifyFlag)) {
            super.setMessage("该请求参数IsSmsNotifyFlag为空！");
            return false;
        }
        if (super.isEmpty(this.phoneNum)) {
            super.setMessage("该请求参数phoneNum为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.ReserveBrno) && this.ReserveBrno.length() > 10) {
            super.setMessage("该请求参数ReserveBrno:[" + this.ReserveBrno + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveBsID) && this.ReserveBsID.length() > 16) {
            super.setMessage("该请求参数ReserveBsID:[" + this.ReserveBsID + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 16) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveStartTime) && this.ReserveStartTime.length() > 32) {
            super.setMessage("该请求参数ReserveStartTime:[" + this.ReserveStartTime + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveEndTime) && this.ReserveEndTime.length() > 32) {
            super.setMessage("该请求参数ReserveEndTime:[" + this.ReserveEndTime + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IsSmsNotifyFlag) && this.IsSmsNotifyFlag.length() > 4) {
            super.setMessage("该请求参数IsSmsNotifyFlag:[" + this.IsSmsNotifyFlag + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.accountName) && this.accountName.length() > 80) {
            super.setMessage("该请求参数accountName:[" + this.accountName + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.customId) && this.customId.length() > 20) {
            super.setMessage("该请求参数customId:[" + this.customId + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.phoneNum) && this.phoneNum.length() > 15) {
            super.setMessage("该请求参数phoneNum:[" + this.phoneNum + "]超过规定最大长度（15位）！");
            return false;
        }
        if (super.isNotEmpty(this.accountNum) && this.accountNum.length() > 30) {
            super.setMessage("该请求参数accountNum:[" + this.accountNum + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.survivalStatus) && this.survivalStatus.length() > 4) {
            super.setMessage("该请求参数survivalStatus:[" + this.survivalStatus + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.foundDate) && this.foundDate.length() > 20) {
            super.setMessage("该请求参数foundDate:[" + this.foundDate + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.economicType) && this.economicType.length() > 10) {
            super.setMessage("该请求参数economicType:[" + this.economicType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.financePhone) && this.financePhone.length() > 20) {
            super.setMessage("该请求参数financePhone:[" + this.financePhone + "]超过规定最大长度（20位）！");
            return false;
        }
		return true;
	}

}
