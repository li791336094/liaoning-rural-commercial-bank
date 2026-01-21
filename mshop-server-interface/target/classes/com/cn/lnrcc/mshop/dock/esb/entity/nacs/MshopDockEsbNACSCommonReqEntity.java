package com.cn.lnrcc.mshop.dock.esb.entity.nacs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统系统报文头--通用--请求--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbNACSCommonReqEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 报文代码 */
    private String MESSAGECODE = null;

    /** 服务代码 */
    private String SERVICE_CODE = null;

    /** 报文类型 */
    private String MESSAGETYPE = null;

    /** 线程号 */
    private String THREAD_NO = null;

    /** 交易模式 */
    private String TRAN_MODE = null;

    /** 授权柜员标识 */
    private String AuthTeller = null;

    /** 用户语言 */
    private String USER_LANG = null;

    /** 分支行标识 */
    private String Brc = null;

    /** 柜员标识 */
    private String Teller = null;

    /** 源节点编号 */
    private String SOURCE_BRANCH_NO = null;

    /** 目标节点编号 */
    private String DEST_BRANCH_NO = null;

    /** 模块标识 */
    private String MODULE_ID = null;

    /** 往来标识 */
    private String DIRECTION = null;

    /** 支付渠道标识 */
    private String FORMAT = null;

    /** 上翻/下翻标志 */
    private String PGUP_OR_PGDN = null;

    /** 本页记录总数 */
    private String TOTAL_NUM = null;

    /** 当前记录号 */
    private String CURRENT_NUM = null;

    /** 汇总标志 */
    private String TOTAL_FLAG = new String("E");

    /** 账户类型 */
    private String ACCT_TYPE = null;

    /** 设备类型 */
    private String devicemd = null;

    /** 设备语言 */
    private String devicelg = null;

    /** IP地址 */
    private String ipdizhii = null;

    /** MAC地址 */
    private String macdizhi = null;

    /** 设备号 */
    private String deviceha = null;

    /** GPS位置 */
    private String exsdloca = null;

    /** SIM卡号码 */
    private String devicenu = null;

    /** SIM卡数量 */
    private String devicesm = null;

	/**
	 * @return 报文代码
	 */
	public String getMESSAGECODE() {
		return this.MESSAGECODE;
	}

	/**
	 * @param 报文代码
	 */
	public void setMESSAGECODE(String MESSAGECODE) {
		this.MESSAGECODE = MESSAGECODE;
	}

	/**
	 * @return 服务代码
	 */
	public String getSERVICE_CODE() {
		return this.SERVICE_CODE;
	}

	/**
	 * @param 服务代码
	 */
	public void setSERVICE_CODE(String SERVICE_CODE) {
		this.SERVICE_CODE = SERVICE_CODE;
	}

	/**
	 * @return 报文类型
	 */
	public String getMESSAGETYPE() {
		return this.MESSAGETYPE;
	}

	/**
	 * @param 报文类型
	 */
	public void setMESSAGETYPE(String MESSAGETYPE) {
		this.MESSAGETYPE = MESSAGETYPE;
	}

	/**
	 * @return 线程号
	 */
	public String getTHREAD_NO() {
		return this.THREAD_NO;
	}

	/**
	 * @param 线程号
	 */
	public void setTHREAD_NO(String THREAD_NO) {
		this.THREAD_NO = THREAD_NO;
	}

	/**
	 * @return 交易模式
	 */
	public String getTRAN_MODE() {
		return this.TRAN_MODE;
	}

	/**
	 * @param 交易模式
	 */
	public void setTRAN_MODE(String TRAN_MODE) {
		this.TRAN_MODE = TRAN_MODE;
	}

	/**
	 * @return 授权柜员标识
	 */
	public String getAuthTeller() {
		return this.AuthTeller;
	}

	/**
	 * @param 授权柜员标识
	 */
	public void setAuthTeller(String AuthTeller) {
		this.AuthTeller = AuthTeller;
	}

	/**
	 * @return 用户语言
	 */
	public String getUSER_LANG() {
		return this.USER_LANG;
	}

	/**
	 * @param 用户语言
	 */
	public void setUSER_LANG(String USER_LANG) {
		this.USER_LANG = USER_LANG;
	}

	/**
	 * @return 分支行标识
	 */
	public String getBrc() {
		return this.Brc;
	}

	/**
	 * @param 分支行标识
	 */
	public void setBrc(String Brc) {
		this.Brc = Brc;
	}

	/**
	 * @return 柜员标识
	 */
	public String getTeller() {
		return this.Teller;
	}

	/**
	 * @param 柜员标识
	 */
	public void setTeller(String Teller) {
		this.Teller = Teller;
	}

	/**
	 * @return 源节点编号
	 */
	public String getSOURCE_BRANCH_NO() {
		return this.SOURCE_BRANCH_NO;
	}

	/**
	 * @param 源节点编号
	 */
	public void setSOURCE_BRANCH_NO(String SOURCE_BRANCH_NO) {
		this.SOURCE_BRANCH_NO = SOURCE_BRANCH_NO;
	}

	/**
	 * @return 目标节点编号
	 */
	public String getDEST_BRANCH_NO() {
		return this.DEST_BRANCH_NO;
	}

	/**
	 * @param 目标节点编号
	 */
	public void setDEST_BRANCH_NO(String DEST_BRANCH_NO) {
		this.DEST_BRANCH_NO = DEST_BRANCH_NO;
	}

	/**
	 * @return 模块标识
	 */
	public String getMODULE_ID() {
		return this.MODULE_ID;
	}

	/**
	 * @param 模块标识
	 */
	public void setMODULE_ID(String MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	/**
	 * @return 往来标识
	 */
	public String getDIRECTION() {
		return this.DIRECTION;
	}

	/**
	 * @param 往来标识
	 */
	public void setDIRECTION(String DIRECTION) {
		this.DIRECTION = DIRECTION;
	}

	/**
	 * @return 支付渠道标识
	 */
	public String getFORMAT() {
		return this.FORMAT;
	}

	/**
	 * @param 支付渠道标识
	 */
	public void setFORMAT(String FORMAT) {
		this.FORMAT = FORMAT;
	}

	/**
	 * @return 上翻/下翻标志
	 */
	public String getPGUP_OR_PGDN() {
		return this.PGUP_OR_PGDN;
	}

	/**
	 * @param 上翻/下翻标志
	 */
	public void setPGUP_OR_PGDN(String PGUP_OR_PGDN) {
		this.PGUP_OR_PGDN = PGUP_OR_PGDN;
	}

	/**
	 * @return 本页记录总数
	 */
	public String getTOTAL_NUM() {
		return this.TOTAL_NUM;
	}

	/**
	 * @param 本页记录总数
	 */
	public void setTOTAL_NUM(String TOTAL_NUM) {
		this.TOTAL_NUM = TOTAL_NUM;
	}

	/**
	 * @return 当前记录号
	 */
	public String getCURRENT_NUM() {
		return this.CURRENT_NUM;
	}

	/**
	 * @param 当前记录号
	 */
	public void setCURRENT_NUM(String CURRENT_NUM) {
		this.CURRENT_NUM = CURRENT_NUM;
	}

	/**
	 * @return 汇总标志
	 */
	public String getTOTAL_FLAG() {
		return this.TOTAL_FLAG;
	}

	/**
	 * @param 汇总标志
	 */
	public void setTOTAL_FLAG(String TOTAL_FLAG) {
		this.TOTAL_FLAG = TOTAL_FLAG;
	}

	/**
	 * @return 账户类型
	 */
	public String getACCT_TYPE() {
		return this.ACCT_TYPE;
	}

	/**
	 * @param 账户类型
	 */
	public void setACCT_TYPE(String ACCT_TYPE) {
		this.ACCT_TYPE = ACCT_TYPE;
	}

	/**
	 * @return 设备类型
	 */
	public String getDevicemd() {
		return this.devicemd;
	}

	/**
	 * @param 设备类型
	 */
	public void setDevicemd(String devicemd) {
		this.devicemd = devicemd;
	}

	/**
	 * @return 设备语言
	 */
	public String getDevicelg() {
		return this.devicelg;
	}

	/**
	 * @param 设备语言
	 */
	public void setDevicelg(String devicelg) {
		this.devicelg = devicelg;
	}

	/**
	 * @return IP地址
	 */
	public String getIpdizhii() {
		return this.ipdizhii;
	}

	/**
	 * @param IP地址
	 */
	public void setIpdizhii(String ipdizhii) {
		this.ipdizhii = ipdizhii;
	}

	/**
	 * @return MAC地址
	 */
	public String getMacdizhi() {
		return this.macdizhi;
	}

	/**
	 * @param MAC地址
	 */
	public void setMacdizhi(String macdizhi) {
		this.macdizhi = macdizhi;
	}

	/**
	 * @return 设备号
	 */
	public String getDeviceha() {
		return this.deviceha;
	}

	/**
	 * @param 设备号
	 */
	public void setDeviceha(String deviceha) {
		this.deviceha = deviceha;
	}

	/**
	 * @return GPS位置
	 */
	public String getExsdloca() {
		return this.exsdloca;
	}

	/**
	 * @param GPS位置
	 */
	public void setExsdloca(String exsdloca) {
		this.exsdloca = exsdloca;
	}

	/**
	 * @return SIM卡号码
	 */
	public String getDevicenu() {
		return this.devicenu;
	}

	/**
	 * @param SIM卡号码
	 */
	public void setDevicenu(String devicenu) {
		this.devicenu = devicenu;
	}

	/**
	 * @return SIM卡数量
	 */
	public String getDevicesm() {
		return this.devicesm;
	}

	/**
	 * @param SIM卡数量
	 */
	public void setDevicesm(String devicesm) {
		this.devicesm = devicesm;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbNACSCommonReqEntityMap() {

		Map<String, Object> mshopDockEsbNACSCommonReqEntityMap = new HashMap<String, Object>();
        // 报文代码
        mshopDockEsbNACSCommonReqEntityMap.put("MESSAGECODE", this.MESSAGECODE);
        // 服务代码
        if (super.isNotEmpty(this.SERVICE_CODE)) {
            mshopDockEsbNACSCommonReqEntityMap.put("SERVICE_CODE", this.SERVICE_CODE);
        }
        // 报文类型
        mshopDockEsbNACSCommonReqEntityMap.put("MESSAGETYPE", this.MESSAGETYPE);
        // 线程号
        if (super.isNotEmpty(this.THREAD_NO)) {
            mshopDockEsbNACSCommonReqEntityMap.put("THREAD_NO", this.THREAD_NO);
        }
        // 交易模式
        if (super.isNotEmpty(this.TRAN_MODE)) {
            mshopDockEsbNACSCommonReqEntityMap.put("TRAN_MODE", this.TRAN_MODE);
        }
        // 授权柜员标识
        if (super.isNotEmpty(this.AuthTeller)) {
            mshopDockEsbNACSCommonReqEntityMap.put("AuthTeller", this.AuthTeller);
        }
        // 用户语言
        if (super.isNotEmpty(this.USER_LANG)) {
            mshopDockEsbNACSCommonReqEntityMap.put("USER_LANG", this.USER_LANG);
        }
        // 分支行标识
        if (super.isNotEmpty(this.Brc)) {
            mshopDockEsbNACSCommonReqEntityMap.put("Brc", this.Brc);
        }
        // 柜员标识
        if (super.isNotEmpty(this.Teller)) {
            mshopDockEsbNACSCommonReqEntityMap.put("Teller", this.Teller);
        }
        // 源节点编号
        if (super.isNotEmpty(this.SOURCE_BRANCH_NO)) {
            mshopDockEsbNACSCommonReqEntityMap.put("SOURCE_BRANCH_NO", this.SOURCE_BRANCH_NO);
        }
        // 目标节点编号
        if (super.isNotEmpty(this.DEST_BRANCH_NO)) {
            mshopDockEsbNACSCommonReqEntityMap.put("DEST_BRANCH_NO", this.DEST_BRANCH_NO);
        }
        // 模块标识
        if (super.isNotEmpty(this.MODULE_ID)) {
            mshopDockEsbNACSCommonReqEntityMap.put("MODULE_ID", this.MODULE_ID);
        }
        // 往来标识
        if (super.isNotEmpty(this.DIRECTION)) {
            mshopDockEsbNACSCommonReqEntityMap.put("DIRECTION", this.DIRECTION);
        }
        // 支付渠道标识
        if (super.isNotEmpty(this.FORMAT)) {
            mshopDockEsbNACSCommonReqEntityMap.put("FORMAT", this.FORMAT);
        }
        // 上翻/下翻标志
        if (super.isNotEmpty(this.PGUP_OR_PGDN)) {
            mshopDockEsbNACSCommonReqEntityMap.put("PGUP_OR_PGDN", this.PGUP_OR_PGDN);
        }
        // 本页记录总数
        if (super.isNotEmpty(this.TOTAL_NUM)) {
            mshopDockEsbNACSCommonReqEntityMap.put("TOTAL_NUM", this.TOTAL_NUM);
        }
        // 当前记录号
        if (super.isNotEmpty(this.CURRENT_NUM)) {
            mshopDockEsbNACSCommonReqEntityMap.put("CURRENT_NUM", this.CURRENT_NUM);
        }
        // 汇总标志
        if (super.isNotEmpty(this.TOTAL_FLAG)) {
            mshopDockEsbNACSCommonReqEntityMap.put("TOTAL_FLAG", this.TOTAL_FLAG);
        }
        // 账户类型
        if (super.isNotEmpty(this.ACCT_TYPE)) {
            mshopDockEsbNACSCommonReqEntityMap.put("ACCT_TYPE", this.ACCT_TYPE);
        }
        // 设备类型
        if (super.isNotEmpty(this.devicemd)) {
            mshopDockEsbNACSCommonReqEntityMap.put("devicemd", this.devicemd);
        }
        // 设备语言
        if (super.isNotEmpty(this.devicelg)) {
            mshopDockEsbNACSCommonReqEntityMap.put("devicelg", this.devicelg);
        }
        // IP地址
        if (super.isNotEmpty(this.ipdizhii)) {
            mshopDockEsbNACSCommonReqEntityMap.put("ipdizhii", this.ipdizhii);
        }
        // MAC地址
        if (super.isNotEmpty(this.macdizhi)) {
            mshopDockEsbNACSCommonReqEntityMap.put("macdizhi", this.macdizhi);
        }
        // 设备号
        if (super.isNotEmpty(this.deviceha)) {
            mshopDockEsbNACSCommonReqEntityMap.put("deviceha", this.deviceha);
        }
        // GPS位置
        if (super.isNotEmpty(this.exsdloca)) {
            mshopDockEsbNACSCommonReqEntityMap.put("exsdloca", this.exsdloca);
        }
        // SIM卡号码
        if (super.isNotEmpty(this.devicenu)) {
            mshopDockEsbNACSCommonReqEntityMap.put("devicenu", this.devicenu);
        }
        // SIM卡数量
        if (super.isNotEmpty(this.devicesm)) {
            mshopDockEsbNACSCommonReqEntityMap.put("devicesm", this.devicesm);
        }
		return mshopDockEsbNACSCommonReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbNACSCommonReqEntityMap(Map<String, Object> mshopDockEsbNACSCommonReqEntityMap) {

        // 报文代码
        this.MESSAGECODE = (String) mshopDockEsbNACSCommonReqEntityMap.get("MESSAGECODE");
        // 服务代码
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("SERVICE_CODE"))) {
            this.SERVICE_CODE = (String) mshopDockEsbNACSCommonReqEntityMap.get("SERVICE_CODE");
        }

        // 报文类型
        this.MESSAGETYPE = (String) mshopDockEsbNACSCommonReqEntityMap.get("MESSAGETYPE");
        // 线程号
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("THREAD_NO"))) {
            this.THREAD_NO = (String) mshopDockEsbNACSCommonReqEntityMap.get("THREAD_NO");
        }

        // 交易模式
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("TRAN_MODE"))) {
            this.TRAN_MODE = (String) mshopDockEsbNACSCommonReqEntityMap.get("TRAN_MODE");
        }

        // 授权柜员标识
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("AuthTeller"))) {
            this.AuthTeller = (String) mshopDockEsbNACSCommonReqEntityMap.get("AuthTeller");
        }

        // 用户语言
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("USER_LANG"))) {
            this.USER_LANG = (String) mshopDockEsbNACSCommonReqEntityMap.get("USER_LANG");
        }

        // 分支行标识
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("Brc"))) {
            this.Brc = (String) mshopDockEsbNACSCommonReqEntityMap.get("Brc");
        }

        // 柜员标识
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("Teller"))) {
            this.Teller = (String) mshopDockEsbNACSCommonReqEntityMap.get("Teller");
        }

        // 源节点编号
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("SOURCE_BRANCH_NO"))) {
            this.SOURCE_BRANCH_NO = (String) mshopDockEsbNACSCommonReqEntityMap.get("SOURCE_BRANCH_NO");
        }

        // 目标节点编号
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("DEST_BRANCH_NO"))) {
            this.DEST_BRANCH_NO = (String) mshopDockEsbNACSCommonReqEntityMap.get("DEST_BRANCH_NO");
        }

        // 模块标识
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("MODULE_ID"))) {
            this.MODULE_ID = (String) mshopDockEsbNACSCommonReqEntityMap.get("MODULE_ID");
        }

        // 往来标识
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("DIRECTION"))) {
            this.DIRECTION = (String) mshopDockEsbNACSCommonReqEntityMap.get("DIRECTION");
        }

        // 支付渠道标识
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("FORMAT"))) {
            this.FORMAT = (String) mshopDockEsbNACSCommonReqEntityMap.get("FORMAT");
        }

        // 上翻/下翻标志
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("PGUP_OR_PGDN"))) {
            this.PGUP_OR_PGDN = (String) mshopDockEsbNACSCommonReqEntityMap.get("PGUP_OR_PGDN");
        }

        // 本页记录总数
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("TOTAL_NUM"))) {
            this.TOTAL_NUM = (String) mshopDockEsbNACSCommonReqEntityMap.get("TOTAL_NUM");
        }

        // 当前记录号
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("CURRENT_NUM"))) {
            this.CURRENT_NUM = (String) mshopDockEsbNACSCommonReqEntityMap.get("CURRENT_NUM");
        }

        // 汇总标志
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("TOTAL_FLAG"))) {
            this.TOTAL_FLAG = (String) mshopDockEsbNACSCommonReqEntityMap.get("TOTAL_FLAG");
        }

        // 账户类型
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("ACCT_TYPE"))) {
            this.ACCT_TYPE = (String) mshopDockEsbNACSCommonReqEntityMap.get("ACCT_TYPE");
        }

        // 设备类型
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("devicemd"))) {
            this.devicemd = (String) mshopDockEsbNACSCommonReqEntityMap.get("devicemd");
        }

        // 设备语言
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("devicelg"))) {
            this.devicelg = (String) mshopDockEsbNACSCommonReqEntityMap.get("devicelg");
        }

        // IP地址
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("ipdizhii"))) {
            this.ipdizhii = (String) mshopDockEsbNACSCommonReqEntityMap.get("ipdizhii");
        }

        // MAC地址
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("macdizhi"))) {
            this.macdizhi = (String) mshopDockEsbNACSCommonReqEntityMap.get("macdizhi");
        }

        // 设备号
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("deviceha"))) {
            this.deviceha = (String) mshopDockEsbNACSCommonReqEntityMap.get("deviceha");
        }

        // GPS位置
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("exsdloca"))) {
            this.exsdloca = (String) mshopDockEsbNACSCommonReqEntityMap.get("exsdloca");
        }

        // SIM卡号码
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("devicenu"))) {
            this.devicenu = (String) mshopDockEsbNACSCommonReqEntityMap.get("devicenu");
        }

        // SIM卡数量
        if (super.isNotEmpty(mshopDockEsbNACSCommonReqEntityMap.get("devicesm"))) {
            this.devicesm = (String) mshopDockEsbNACSCommonReqEntityMap.get("devicesm");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.MESSAGECODE)) {
            super.setMessage("该请求参数MESSAGECODE为空！");
            return false;
        }
        if (super.isEmpty(this.MESSAGETYPE)) {
            super.setMessage("该请求参数MESSAGETYPE为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.MESSAGECODE) && this.MESSAGECODE.length() > 6) {
            super.setMessage("该请求参数MESSAGECODE:[" + this.MESSAGECODE + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.SERVICE_CODE) && this.SERVICE_CODE.length() > 30) {
            super.setMessage("该请求参数SERVICE_CODE:[" + this.SERVICE_CODE + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.MESSAGETYPE) && this.MESSAGETYPE.length() > 4) {
            super.setMessage("该请求参数MESSAGETYPE:[" + this.MESSAGETYPE + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.THREAD_NO) && this.THREAD_NO.length() > 512) {
            super.setMessage("该请求参数THREAD_NO:[" + this.THREAD_NO + "]超过规定最大长度（512位）！");
            return false;
        }
        if (super.isNotEmpty(this.TRAN_MODE) && this.TRAN_MODE.length() > 10) {
            super.setMessage("该请求参数TRAN_MODE:[" + this.TRAN_MODE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.AuthTeller) && this.AuthTeller.length() > 30) {
            super.setMessage("该请求参数AuthTeller:[" + this.AuthTeller + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.USER_LANG) && this.USER_LANG.length() > 20) {
            super.setMessage("该请求参数USER_LANG:[" + this.USER_LANG + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.Brc) && this.Brc.length() > 10) {
            super.setMessage("该请求参数Brc:[" + this.Brc + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Teller) && this.Teller.length() > 30) {
            super.setMessage("该请求参数Teller:[" + this.Teller + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.SOURCE_BRANCH_NO) && this.SOURCE_BRANCH_NO.length() > 10) {
            super.setMessage("该请求参数SOURCE_BRANCH_NO:[" + this.SOURCE_BRANCH_NO + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.DEST_BRANCH_NO) && this.DEST_BRANCH_NO.length() > 10) {
            super.setMessage("该请求参数DEST_BRANCH_NO:[" + this.DEST_BRANCH_NO + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.MODULE_ID) && this.MODULE_ID.length() > 2) {
            super.setMessage("该请求参数MODULE_ID:[" + this.MODULE_ID + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.DIRECTION) && this.DIRECTION.length() > 1) {
            super.setMessage("该请求参数DIRECTION:[" + this.DIRECTION + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.FORMAT) && this.FORMAT.length() > 10) {
            super.setMessage("该请求参数FORMAT:[" + this.FORMAT + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.PGUP_OR_PGDN) && this.PGUP_OR_PGDN.length() > 1) {
            super.setMessage("该请求参数PGUP_OR_PGDN:[" + this.PGUP_OR_PGDN + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.TOTAL_NUM) && this.TOTAL_NUM.length() > 12) {
            super.setMessage("该请求参数TOTAL_NUM:[" + this.TOTAL_NUM + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.CURRENT_NUM) && this.CURRENT_NUM.length() > 12) {
            super.setMessage("该请求参数CURRENT_NUM:[" + this.CURRENT_NUM + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.TOTAL_FLAG) && this.TOTAL_FLAG.length() > 1) {
            super.setMessage("该请求参数TOTAL_FLAG:[" + this.TOTAL_FLAG + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.ACCT_TYPE) && this.ACCT_TYPE.length() > 20) {
            super.setMessage("该请求参数ACCT_TYPE:[" + this.ACCT_TYPE + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.devicemd) && this.devicemd.length() > 256) {
            super.setMessage("该请求参数devicemd:[" + this.devicemd + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.devicelg) && this.devicelg.length() > 3) {
            super.setMessage("该请求参数devicelg:[" + this.devicelg + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.ipdizhii) && this.ipdizhii.length() > 128) {
            super.setMessage("该请求参数ipdizhii:[" + this.ipdizhii + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.macdizhi) && this.macdizhi.length() > 500) {
            super.setMessage("该请求参数macdizhi:[" + this.macdizhi + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.deviceha) && this.deviceha.length() > 129) {
            super.setMessage("该请求参数deviceha:[" + this.deviceha + "]超过规定最大长度（129位）！");
            return false;
        }
        if (super.isNotEmpty(this.exsdloca) && this.exsdloca.length() > 32) {
            super.setMessage("该请求参数exsdloca:[" + this.exsdloca + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.devicenu) && this.devicenu.length() > 32) {
            super.setMessage("该请求参数devicenu:[" + this.devicenu + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.devicesm) && this.devicesm.length() > 8) {
            super.setMessage("该请求参数devicesm:[" + this.devicesm + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
