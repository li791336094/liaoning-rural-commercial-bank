package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--个人填单登记--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002201-个人填单登记V1.0.xlsx
 */
public class MshopDockEsbBSSC022002201ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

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

    /** 客户姓名 */
    private String CustName = null;

    /** 证件类型 */
    private String IDType = null;

    /** 证件号码 */
    private String IDCode = null;

    /** 省 */
    private String Provience = null;

    /** 市 */
    private String City = null;

    /** 县 */
    private String Town = null;

    /** 常住地址 */
    private String Addr = null;

    /** 手机号 */
    private String ReserveTelNo = null;

    /** 税收居民标识 */
    private String Flag = null;

    /** 职业 */
    private String Profession = null;

    /** 年收入 */
    private String AnIncome = null;

    /** 产品列表 */
    private String ProduceList = null;

    /** 是否预约排队 */
    private String QueueFlag = null;

    /** 产品代码 */
    private String ProduceCode = null;

    /** 预约金额 */
    private String jine = null;

    /** 业务类型 */
    private String BSNAME = null;

    /** 是否短信通知客户标志 */
    private String IsSmsNotifyFlag = new String("0");

    /** 预约渠道 */
    private String ReserveChannel = null;

    /** 通知种类 */
    private String CallType = null;

    /** 存期 */
    private String SaveTerm = null;

    /** 每期金额 */
    private String TerminallyBal = null;

    /** 自动转存 */
    private String SelfMotionSave = null;

    /** 转存方式 */
    private String MotionSaveWay = null;

    /** 收息账号 */
    private String Acctno1 = null;

    /** 支取方式 */
    private String BMSZQFS = null;

    /** 通兑标志 */
    private String InteFlg = null;

    /** 存入金额 */
    private String SaveBal = null;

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
	 * @return 客户姓名
	 */
	public String getCustName() {
		return this.CustName;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCustName(String CustName) {
		this.CustName = CustName;
	}

	/**
	 * @return 证件类型
	 */
	public String getIDType() {
		return this.IDType;
	}

	/**
	 * @param 证件类型
	 */
	public void setIDType(String IDType) {
		this.IDType = IDType;
	}

	/**
	 * @return 证件号码
	 */
	public String getIDCode() {
		return this.IDCode;
	}

	/**
	 * @param 证件号码
	 */
	public void setIDCode(String IDCode) {
		this.IDCode = IDCode;
	}

	/**
	 * @return 省
	 */
	public String getProvience() {
		return this.Provience;
	}

	/**
	 * @param 省
	 */
	public void setProvience(String Provience) {
		this.Provience = Provience;
	}

	/**
	 * @return 市
	 */
	public String getCity() {
		return this.City;
	}

	/**
	 * @param 市
	 */
	public void setCity(String City) {
		this.City = City;
	}

	/**
	 * @return 县
	 */
	public String getTown() {
		return this.Town;
	}

	/**
	 * @param 县
	 */
	public void setTown(String Town) {
		this.Town = Town;
	}

	/**
	 * @return 常住地址
	 */
	public String getAddr() {
		return this.Addr;
	}

	/**
	 * @param 常住地址
	 */
	public void setAddr(String Addr) {
		this.Addr = Addr;
	}

	/**
	 * @return 手机号
	 */
	public String getReserveTelNo() {
		return this.ReserveTelNo;
	}

	/**
	 * @param 手机号
	 */
	public void setReserveTelNo(String ReserveTelNo) {
		this.ReserveTelNo = ReserveTelNo;
	}

	/**
	 * @return 税收居民标识
	 */
	public String getFlag() {
		return this.Flag;
	}

	/**
	 * @param 税收居民标识
	 */
	public void setFlag(String Flag) {
		this.Flag = Flag;
	}

	/**
	 * @return 职业
	 */
	public String getProfession() {
		return this.Profession;
	}

	/**
	 * @param 职业
	 */
	public void setProfession(String Profession) {
		this.Profession = Profession;
	}

	/**
	 * @return 年收入
	 */
	public String getAnIncome() {
		return this.AnIncome;
	}

	/**
	 * @param 年收入
	 */
	public void setAnIncome(String AnIncome) {
		this.AnIncome = AnIncome;
	}

	/**
	 * @return 产品列表
	 */
	public String getProduceList() {
		return this.ProduceList;
	}

	/**
	 * @param 产品列表
	 */
	public void setProduceList(String ProduceList) {
		this.ProduceList = ProduceList;
	}

	/**
	 * @return 是否预约排队
	 */
	public String getQueueFlag() {
		return this.QueueFlag;
	}

	/**
	 * @param 是否预约排队
	 */
	public void setQueueFlag(String QueueFlag) {
		this.QueueFlag = QueueFlag;
	}

	/**
	 * @return 产品代码
	 */
	public String getProduceCode() {
		return this.ProduceCode;
	}

	/**
	 * @param 产品代码
	 */
	public void setProduceCode(String ProduceCode) {
		this.ProduceCode = ProduceCode;
	}

	/**
	 * @return 预约金额
	 */
	public String getJine() {
		return this.jine;
	}

	/**
	 * @param 预约金额
	 */
	public void setJine(String jine) {
		this.jine = jine;
	}

	/**
	 * @return 业务类型
	 */
	public String getBSNAME() {
		return this.BSNAME;
	}

	/**
	 * @param 业务类型
	 */
	public void setBSNAME(String BSNAME) {
		this.BSNAME = BSNAME;
	}

	/**
	 * @return 是否短信通知客户标志
	 */
	public String getIsSmsNotifyFlag() {
		return this.IsSmsNotifyFlag;
	}

	/**
	 * @param 是否短信通知客户标志
	 */
	public void setIsSmsNotifyFlag(String IsSmsNotifyFlag) {
		this.IsSmsNotifyFlag = IsSmsNotifyFlag;
	}

	/**
	 * @return 预约渠道
	 */
	public String getReserveChannel() {
		return this.ReserveChannel;
	}

	/**
	 * @param 预约渠道
	 */
	public void setReserveChannel(String ReserveChannel) {
		this.ReserveChannel = ReserveChannel;
	}

	/**
	 * @return 通知种类
	 */
	public String getCallType() {
		return this.CallType;
	}

	/**
	 * @param 通知种类
	 */
	public void setCallType(String CallType) {
		this.CallType = CallType;
	}

	/**
	 * @return 存期
	 */
	public String getSaveTerm() {
		return this.SaveTerm;
	}

	/**
	 * @param 存期
	 */
	public void setSaveTerm(String SaveTerm) {
		this.SaveTerm = SaveTerm;
	}

	/**
	 * @return 每期金额
	 */
	public String getTerminallyBal() {
		return this.TerminallyBal;
	}

	/**
	 * @param 每期金额
	 */
	public void setTerminallyBal(String TerminallyBal) {
		this.TerminallyBal = TerminallyBal;
	}

	/**
	 * @return 自动转存
	 */
	public String getSelfMotionSave() {
		return this.SelfMotionSave;
	}

	/**
	 * @param 自动转存
	 */
	public void setSelfMotionSave(String SelfMotionSave) {
		this.SelfMotionSave = SelfMotionSave;
	}

	/**
	 * @return 转存方式
	 */
	public String getMotionSaveWay() {
		return this.MotionSaveWay;
	}

	/**
	 * @param 转存方式
	 */
	public void setMotionSaveWay(String MotionSaveWay) {
		this.MotionSaveWay = MotionSaveWay;
	}

	/**
	 * @return 收息账号
	 */
	public String getAcctno1() {
		return this.Acctno1;
	}

	/**
	 * @param 收息账号
	 */
	public void setAcctno1(String Acctno1) {
		this.Acctno1 = Acctno1;
	}

	/**
	 * @return 支取方式
	 */
	public String getBMSZQFS() {
		return this.BMSZQFS;
	}

	/**
	 * @param 支取方式
	 */
	public void setBMSZQFS(String BMSZQFS) {
		this.BMSZQFS = BMSZQFS;
	}

	/**
	 * @return 通兑标志
	 */
	public String getInteFlg() {
		return this.InteFlg;
	}

	/**
	 * @param 通兑标志
	 */
	public void setInteFlg(String InteFlg) {
		this.InteFlg = InteFlg;
	}

	/**
	 * @return 存入金额
	 */
	public String getSaveBal() {
		return this.SaveBal;
	}

	/**
	 * @param 存入金额
	 */
	public void setSaveBal(String SaveBal) {
		this.SaveBal = SaveBal;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002201ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002201ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002201ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002201ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC022002201ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC022002201ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("ReserveBrno", this.ReserveBrno);
        // 预约ID
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("ReserveBsID", this.ReserveBsID);
        // 预约日期
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("ReserveDate", this.ReserveDate);
        // 预约开始时间
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("ReserveStartTime", this.ReserveStartTime);
        // 预约结束时间
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("ReserveEndTime", this.ReserveEndTime);
        // 客户姓名
        if (super.isNotEmpty(this.CustName)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("CustName", this.CustName);
        }
        // 证件类型
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("IDType", this.IDType);
        // 证件号码
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("IDCode", this.IDCode);
        // 省
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("Provience", this.Provience);
        // 市
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("City", this.City);
        // 县
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("Town", this.Town);
        // 常住地址
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("Addr", this.Addr);
        // 手机号
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("ReserveTelNo", this.ReserveTelNo);
        // 税收居民标识
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("Flag", this.Flag);
        // 职业
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("Profession", this.Profession);
        // 年收入
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("AnIncome", this.AnIncome);
        // 产品列表
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("ProduceList", this.ProduceList);
        // 是否预约排队
        mshopDockEsbBSSC022002201ReqEntityMapBody.put("QueueFlag", this.QueueFlag);
        // 产品代码
        if (super.isNotEmpty(this.ProduceCode)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("ProduceCode", this.ProduceCode);
        }
        // 预约金额
        if (super.isNotEmpty(this.jine)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("jine", this.jine);
        }
        // 业务类型
        if (super.isNotEmpty(this.BSNAME)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("BSNAME", this.BSNAME);
        }
        // 是否短信通知客户标志
        if (super.isNotEmpty(this.IsSmsNotifyFlag)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("IsSmsNotifyFlag", this.IsSmsNotifyFlag);
        }
        // 预约渠道
        if (super.isNotEmpty(this.ReserveChannel)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("ReserveChannel", this.ReserveChannel);
        }
        // 通知种类
        if (super.isNotEmpty(this.CallType)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("CallType", this.CallType);
        }
        // 存期
        if (super.isNotEmpty(this.SaveTerm)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("SaveTerm", this.SaveTerm);
        }
        // 每期金额
        if (super.isNotEmpty(this.TerminallyBal)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("TerminallyBal", this.TerminallyBal);
        }
        // 自动转存
        if (super.isNotEmpty(this.SelfMotionSave)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("SelfMotionSave", this.SelfMotionSave);
        }
        // 转存方式
        if (super.isNotEmpty(this.MotionSaveWay)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("MotionSaveWay", this.MotionSaveWay);
        }
        // 收息账号
        if (super.isNotEmpty(this.Acctno1)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("Acctno1", this.Acctno1);
        }
        // 支取方式
        if (super.isNotEmpty(this.BMSZQFS)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("BMSZQFS", this.BMSZQFS);
        }
        // 通兑标志
        if (super.isNotEmpty(this.InteFlg)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("InteFlg", this.InteFlg);
        }
        // 存入金额
        if (super.isNotEmpty(this.SaveBal)) {
            mshopDockEsbBSSC022002201ReqEntityMapBody.put("SaveBal", this.SaveBal);
        }
        mshopDockEsbBSSC022002201ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002201ReqEntityMap.put("Body", mshopDockEsbBSSC022002201ReqEntityMapBody);
		return mshopDockEsbBSSC022002201ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002201ReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002201ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002201ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002201ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002201ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002201ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC022002201ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC022002201ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002201ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002201ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC022002201ReqEntityMapBody == null
        		|| mshopDockEsbBSSC022002201ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002201ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002201ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002201ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002201ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC022002201ReqEntityMapAppHead);
        }
        // 机构号
        this.ReserveBrno = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("ReserveBrno");
        // 预约ID
        this.ReserveBsID = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("ReserveBsID");
        // 预约日期
        this.ReserveDate = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("ReserveDate");
        // 预约开始时间
        this.ReserveStartTime = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("ReserveStartTime");
        // 预约结束时间
        this.ReserveEndTime = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("ReserveEndTime");
        // 客户姓名
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("CustName"))) {
            this.CustName = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("CustName");
        }

        // 证件类型
        this.IDType = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("IDType");
        // 证件号码
        this.IDCode = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("IDCode");
        // 省
        this.Provience = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("Provience");
        // 市
        this.City = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("City");
        // 县
        this.Town = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("Town");
        // 常住地址
        this.Addr = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("Addr");
        // 手机号
        this.ReserveTelNo = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("ReserveTelNo");
        // 税收居民标识
        this.Flag = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("Flag");
        // 职业
        this.Profession = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("Profession");
        // 年收入
        this.AnIncome = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("AnIncome");
        // 产品列表
        this.ProduceList = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("ProduceList");
        // 是否预约排队
        this.QueueFlag = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("QueueFlag");
        // 产品代码
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("ProduceCode"))) {
            this.ProduceCode = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("ProduceCode");
        }

        // 预约金额
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("jine"))) {
            this.jine = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("jine");
        }

        // 业务类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("BSNAME"))) {
            this.BSNAME = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("BSNAME");
        }

        // 是否短信通知客户标志
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("IsSmsNotifyFlag"))) {
            this.IsSmsNotifyFlag = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("IsSmsNotifyFlag");
        }

        // 预约渠道
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("ReserveChannel"))) {
            this.ReserveChannel = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("ReserveChannel");
        }

        // 通知种类
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("CallType"))) {
            this.CallType = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("CallType");
        }

        // 存期
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("SaveTerm"))) {
            this.SaveTerm = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("SaveTerm");
        }

        // 每期金额
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("TerminallyBal"))) {
            this.TerminallyBal = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("TerminallyBal");
        }

        // 自动转存
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("SelfMotionSave"))) {
            this.SelfMotionSave = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("SelfMotionSave");
        }

        // 转存方式
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("MotionSaveWay"))) {
            this.MotionSaveWay = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("MotionSaveWay");
        }

        // 收息账号
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("Acctno1"))) {
            this.Acctno1 = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("Acctno1");
        }

        // 支取方式
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("BMSZQFS"))) {
            this.BMSZQFS = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("BMSZQFS");
        }

        // 通兑标志
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("InteFlg"))) {
            this.InteFlg = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("InteFlg");
        }

        // 存入金额
        if (super.isNotEmpty(mshopDockEsbBSSC022002201ReqEntityMapBody.get("SaveBal"))) {
            this.SaveBal = (String) mshopDockEsbBSSC022002201ReqEntityMapBody.get("SaveBal");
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
        if (super.isEmpty(this.IDType)) {
            super.setMessage("该请求参数IDType为空！");
            return false;
        }
        if (super.isEmpty(this.IDCode)) {
            super.setMessage("该请求参数IDCode为空！");
            return false;
        }
        if (super.isEmpty(this.Provience)) {
            super.setMessage("该请求参数Provience为空！");
            return false;
        }
        if (super.isEmpty(this.City)) {
            super.setMessage("该请求参数City为空！");
            return false;
        }
        if (super.isEmpty(this.Town)) {
            super.setMessage("该请求参数Town为空！");
            return false;
        }
        if (super.isEmpty(this.Addr)) {
            super.setMessage("该请求参数Addr为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveTelNo)) {
            super.setMessage("该请求参数ReserveTelNo为空！");
            return false;
        }
        if (super.isEmpty(this.Flag)) {
            super.setMessage("该请求参数Flag为空！");
            return false;
        }
        if (super.isEmpty(this.Profession)) {
            super.setMessage("该请求参数Profession为空！");
            return false;
        }
        if (super.isEmpty(this.AnIncome)) {
            super.setMessage("该请求参数AnIncome为空！");
            return false;
        }
        if (super.isEmpty(this.ProduceList)) {
            super.setMessage("该请求参数ProduceList为空！");
            return false;
        }
        if (super.isEmpty(this.QueueFlag)) {
            super.setMessage("该请求参数QueueFlag为空！");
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
        if (super.isNotEmpty(this.CustName) && this.CustName.length() > 32) {
            super.setMessage("该请求参数CustName:[" + this.CustName + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IDType) && this.IDType.length() > 32) {
            super.setMessage("该请求参数IDType:[" + this.IDType + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IDCode) && this.IDCode.length() > 32) {
            super.setMessage("该请求参数IDCode:[" + this.IDCode + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Provience) && this.Provience.length() > 32) {
            super.setMessage("该请求参数Provience:[" + this.Provience + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.City) && this.City.length() > 32) {
            super.setMessage("该请求参数City:[" + this.City + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Town) && this.Town.length() > 32) {
            super.setMessage("该请求参数Town:[" + this.Town + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Addr) && this.Addr.length() > 256) {
            super.setMessage("该请求参数Addr:[" + this.Addr + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveTelNo) && this.ReserveTelNo.length() > 32) {
            super.setMessage("该请求参数ReserveTelNo:[" + this.ReserveTelNo + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Flag) && this.Flag.length() > 8) {
            super.setMessage("该请求参数Flag:[" + this.Flag + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Profession) && this.Profession.length() > 256) {
            super.setMessage("该请求参数Profession:[" + this.Profession + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.AnIncome) && this.AnIncome.length() > 16) {
            super.setMessage("该请求参数AnIncome:[" + this.AnIncome + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ProduceList) && this.ProduceList.length() > 32) {
            super.setMessage("该请求参数ProduceList:[" + this.ProduceList + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.QueueFlag) && this.QueueFlag.length() > 32) {
            super.setMessage("该请求参数QueueFlag:[" + this.QueueFlag + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ProduceCode) && this.ProduceCode.length() > 32) {
            super.setMessage("该请求参数ProduceCode:[" + this.ProduceCode + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.jine) && this.jine.length() > 32) {
            super.setMessage("该请求参数jine:[" + this.jine + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.BSNAME) && this.BSNAME.length() > 32) {
            super.setMessage("该请求参数BSNAME:[" + this.BSNAME + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IsSmsNotifyFlag) && this.IsSmsNotifyFlag.length() > 32) {
            super.setMessage("该请求参数IsSmsNotifyFlag:[" + this.IsSmsNotifyFlag + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveChannel) && this.ReserveChannel.length() > 32) {
            super.setMessage("该请求参数ReserveChannel:[" + this.ReserveChannel + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.CallType) && this.CallType.length() > 32) {
            super.setMessage("该请求参数CallType:[" + this.CallType + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.SaveTerm) && this.SaveTerm.length() > 32) {
            super.setMessage("该请求参数SaveTerm:[" + this.SaveTerm + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.TerminallyBal) && this.TerminallyBal.length() > 32) {
            super.setMessage("该请求参数TerminallyBal:[" + this.TerminallyBal + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.SelfMotionSave) && this.SelfMotionSave.length() > 32) {
            super.setMessage("该请求参数SelfMotionSave:[" + this.SelfMotionSave + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.MotionSaveWay) && this.MotionSaveWay.length() > 32) {
            super.setMessage("该请求参数MotionSaveWay:[" + this.MotionSaveWay + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Acctno1) && this.Acctno1.length() > 32) {
            super.setMessage("该请求参数Acctno1:[" + this.Acctno1 + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.BMSZQFS) && this.BMSZQFS.length() > 32) {
            super.setMessage("该请求参数BMSZQFS:[" + this.BMSZQFS + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.InteFlg) && this.InteFlg.length() > 32) {
            super.setMessage("该请求参数InteFlg:[" + this.InteFlg + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.SaveBal) && this.SaveBal.length() > 32) {
            super.setMessage("该请求参数SaveBal:[" + this.SaveBal + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
