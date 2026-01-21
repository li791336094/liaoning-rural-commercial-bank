package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonShoqxinxReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonCjsfsvrlstReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonJiamixxlstReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonCplfyxinxReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonDalrinfoReqEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--请求--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCBSCommonReqEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 法人代码 */
    private String farendma = null;

    /** 交易日期 */
    private String jiaoyirq = null;

    /** 交易机构 */
    private String jiaoyijg = null;

    /** 交易柜员 */
    private String jiaoyigy = null;

    /** 第三方交易码 */
    private String waibclma = null;

    /** 第三方交易名称 */
    private String waibjymc = null;

    /** 第三方流水号 */
    private String waiblius = null;

    /** 第三方日期 */
    private String waibriqi = null;

    /** 交易类型 */
    private String jiaoyilx = null;

    /** IP地址 */
    private String ipdizhii = null;

    /** 终端号 */
    private String zhongdhm = null;

    /** 确认标志 */
    private String querenbz = null;

    /** 验印结果 */
    private String yanyinjg = null;

    /** 身份证核查结果 */
    private String sfzhecjg = null;

    /** 二磁道信息 */
    private String ercdxinx = null;

    /** 三磁道信息 */
    private String sacdxinx = null;

    /** 授权柜员 */
    private String shoqguiy = null;

    /** 授权密码 */
    private String shoqmima = null;

    /** 授权级别 */
    private String shoqjibe = null;

    /** 授权方式 */
    private String shoqfshi = null;

    /** 授权机构 */
    private String shoqjigo = null;

    /** 授权机构级别 */
    private String shoqjgjb = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息--请求--实体 */
    private List<MshopDockEsbCBSCommonShoqxinxReqEntity> lstMshopDockEsbCBSCommonShoqxinxReqEntity = new ArrayList<MshopDockEsbCBSCommonShoqxinxReqEntity>();

    /** 远程授权标志 */
    private String ycsqbzhi = null;

    /** 授权标志 */
    private String shoqbzhi = null;

    /** 总金额 */
    private String hejijine = null;

    /** 指定收费金额 */
    private String zhidsfje = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--请求--实体 */
    private List<MshopDockEsbCBSCommonCjsfsvrlstReqEntity> lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity = new ArrayList<MshopDockEsbCBSCommonCjsfsvrlstReqEntity>();

    /** 费用确认标志 */
    private String feiyqrbz = null;

    /** 授权指纹 */
    private String guiyzwen = null;

    /** 交易指纹 */
    private String jioyzwen = null;

    /** 授权指纹标识 */
    private String guiyzwbs = null;

    /** 交易指纹标识 */
    private String jioyzwbs = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--加密信息列表--请求--实体 */
    private List<MshopDockEsbCBSCommonJiamixxlstReqEntity> lstMshopDockEsbCBSCommonJiamixxlstReqEntity = new ArrayList<MshopDockEsbCBSCommonJiamixxlstReqEntity>();

    /** 总笔数 */
    private String zongbshu = null;

    /** 加密种子 */
    private String syspinsd = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--费用信息--请求--实体 */
    private List<MshopDockEsbCBSCommonCplfyxinxReqEntity> lstMshopDockEsbCBSCommonCplfyxinxReqEntity = new ArrayList<MshopDockEsbCBSCommonCplfyxinxReqEntity>();

    /** 降级卡标志 */
    private String jiangjbz = null;

    /** 联动标志 */
    private String ldbiaozi = null;

    /** 卡序列号 */
    private String kaxulieh = null;

    /** 授权确认标志 */
    private String sqqrenbz = null;

    /** 有无卡标志 */
    private String youwkabz = null;

    /** 授权确认柜员 */
    private String shoqqrgy = null;

    /** 授权确认人密码 */
    private String shoqqrmm = null;

    /** 本地授权次数 */
    private String bendsqcs = null;

    /** 授权确认人指纹 */
    private String shoqqrzw = null;

    /** 发起系统标识 */
    private String fqxtbios = null;

    /** 联动交易码 */
    private String ldjioyma = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--请求--实体 */
    private MshopDockEsbCBSCommonDalrinfoReqEntity mshopDockEsbCBSCommonDalrinfoReqEntity = new MshopDockEsbCBSCommonDalrinfoReqEntity();

    /** 交易营业机构 */
    private String jyyyjigo = null;

    /** 交易账务机构 */
    private String jyzwjigo = null;

    /** 卡层交易方式 */
    private String kcjioyfs = null;

    /** 允许法人透支标志 */
    private String yxfrtzbz = null;

    /** MAC地址 */
    private String macdizhi = null;

    /** 设备型号 */
    private String devicemd = null;

    /** 设备语言 */
    private String devicelg = null;

    /** 设备号 */
    private String deviceha = null;

    /** GPS位置 */
    private String exsdloca = null;

    /** SIM卡号码 */
    private String devicenu = null;

    /** SIM卡数量 */
    private String devicesm = null;

    /** 锁卡交易类型 */
    private String skjylxng = null;

    /** 当面核实标志 */
    private String dmhsbioz = null;

	/**
	 * @return 法人代码
	 */
	public String getFarendma() {
		return this.farendma;
	}

	/**
	 * @param 法人代码
	 */
	public void setFarendma(String farendma) {
		this.farendma = farendma;
	}

	/**
	 * @return 交易日期
	 */
	public String getJiaoyirq() {
		return this.jiaoyirq;
	}

	/**
	 * @param 交易日期
	 */
	public void setJiaoyirq(String jiaoyirq) {
		this.jiaoyirq = jiaoyirq;
	}

	/**
	 * @return 交易机构
	 */
	public String getJiaoyijg() {
		return this.jiaoyijg;
	}

	/**
	 * @param 交易机构
	 */
	public void setJiaoyijg(String jiaoyijg) {
		this.jiaoyijg = jiaoyijg;
	}

	/**
	 * @return 交易柜员
	 */
	public String getJiaoyigy() {
		return this.jiaoyigy;
	}

	/**
	 * @param 交易柜员
	 */
	public void setJiaoyigy(String jiaoyigy) {
		this.jiaoyigy = jiaoyigy;
	}

	/**
	 * @return 第三方交易码
	 */
	public String getWaibclma() {
		return this.waibclma;
	}

	/**
	 * @param 第三方交易码
	 */
	public void setWaibclma(String waibclma) {
		this.waibclma = waibclma;
	}

	/**
	 * @return 第三方交易名称
	 */
	public String getWaibjymc() {
		return this.waibjymc;
	}

	/**
	 * @param 第三方交易名称
	 */
	public void setWaibjymc(String waibjymc) {
		this.waibjymc = waibjymc;
	}

	/**
	 * @return 第三方流水号
	 */
	public String getWaiblius() {
		return this.waiblius;
	}

	/**
	 * @param 第三方流水号
	 */
	public void setWaiblius(String waiblius) {
		this.waiblius = waiblius;
	}

	/**
	 * @return 第三方日期
	 */
	public String getWaibriqi() {
		return this.waibriqi;
	}

	/**
	 * @param 第三方日期
	 */
	public void setWaibriqi(String waibriqi) {
		this.waibriqi = waibriqi;
	}

	/**
	 * @return 交易类型
	 */
	public String getJiaoyilx() {
		return this.jiaoyilx;
	}

	/**
	 * @param 交易类型
	 */
	public void setJiaoyilx(String jiaoyilx) {
		this.jiaoyilx = jiaoyilx;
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
	 * @return 终端号
	 */
	public String getZhongdhm() {
		return this.zhongdhm;
	}

	/**
	 * @param 终端号
	 */
	public void setZhongdhm(String zhongdhm) {
		this.zhongdhm = zhongdhm;
	}

	/**
	 * @return 确认标志
	 */
	public String getQuerenbz() {
		return this.querenbz;
	}

	/**
	 * @param 确认标志
	 */
	public void setQuerenbz(String querenbz) {
		this.querenbz = querenbz;
	}

	/**
	 * @return 验印结果
	 */
	public String getYanyinjg() {
		return this.yanyinjg;
	}

	/**
	 * @param 验印结果
	 */
	public void setYanyinjg(String yanyinjg) {
		this.yanyinjg = yanyinjg;
	}

	/**
	 * @return 身份证核查结果
	 */
	public String getSfzhecjg() {
		return this.sfzhecjg;
	}

	/**
	 * @param 身份证核查结果
	 */
	public void setSfzhecjg(String sfzhecjg) {
		this.sfzhecjg = sfzhecjg;
	}

	/**
	 * @return 二磁道信息
	 */
	public String getErcdxinx() {
		return this.ercdxinx;
	}

	/**
	 * @param 二磁道信息
	 */
	public void setErcdxinx(String ercdxinx) {
		this.ercdxinx = ercdxinx;
	}

	/**
	 * @return 三磁道信息
	 */
	public String getSacdxinx() {
		return this.sacdxinx;
	}

	/**
	 * @param 三磁道信息
	 */
	public void setSacdxinx(String sacdxinx) {
		this.sacdxinx = sacdxinx;
	}

	/**
	 * @return 授权柜员
	 */
	public String getShoqguiy() {
		return this.shoqguiy;
	}

	/**
	 * @param 授权柜员
	 */
	public void setShoqguiy(String shoqguiy) {
		this.shoqguiy = shoqguiy;
	}

	/**
	 * @return 授权密码
	 */
	public String getShoqmima() {
		return this.shoqmima;
	}

	/**
	 * @param 授权密码
	 */
	public void setShoqmima(String shoqmima) {
		this.shoqmima = shoqmima;
	}

	/**
	 * @return 授权级别
	 */
	public String getShoqjibe() {
		return this.shoqjibe;
	}

	/**
	 * @param 授权级别
	 */
	public void setShoqjibe(String shoqjibe) {
		this.shoqjibe = shoqjibe;
	}

	/**
	 * @return 授权方式
	 */
	public String getShoqfshi() {
		return this.shoqfshi;
	}

	/**
	 * @param 授权方式
	 */
	public void setShoqfshi(String shoqfshi) {
		this.shoqfshi = shoqfshi;
	}

	/**
	 * @return 授权机构
	 */
	public String getShoqjigo() {
		return this.shoqjigo;
	}

	/**
	 * @param 授权机构
	 */
	public void setShoqjigo(String shoqjigo) {
		this.shoqjigo = shoqjigo;
	}

	/**
	 * @return 授权机构级别
	 */
	public String getShoqjgjb() {
		return this.shoqjgjb;
	}

	/**
	 * @param 授权机构级别
	 */
	public void setShoqjgjb(String shoqjgjb) {
		this.shoqjgjb = shoqjgjb;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息--请求--实体
	 */
	public List<MshopDockEsbCBSCommonShoqxinxReqEntity> getLstMshopDockEsbCBSCommonShoqxinxReqEntity() {
		return this.lstMshopDockEsbCBSCommonShoqxinxReqEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息--请求--实体
	 */
	public void setLstMshopDockEsbCBSCommonShoqxinxReqEntity(List<MshopDockEsbCBSCommonShoqxinxReqEntity> lstMshopDockEsbCBSCommonShoqxinxReqEntity) {
		this.lstMshopDockEsbCBSCommonShoqxinxReqEntity = lstMshopDockEsbCBSCommonShoqxinxReqEntity;
	}

	/**
	 * @return 远程授权标志
	 */
	public String getYcsqbzhi() {
		return this.ycsqbzhi;
	}

	/**
	 * @param 远程授权标志
	 */
	public void setYcsqbzhi(String ycsqbzhi) {
		this.ycsqbzhi = ycsqbzhi;
	}

	/**
	 * @return 授权标志
	 */
	public String getShoqbzhi() {
		return this.shoqbzhi;
	}

	/**
	 * @param 授权标志
	 */
	public void setShoqbzhi(String shoqbzhi) {
		this.shoqbzhi = shoqbzhi;
	}

	/**
	 * @return 总金额
	 */
	public String getHejijine() {
		return this.hejijine;
	}

	/**
	 * @param 总金额
	 */
	public void setHejijine(String hejijine) {
		this.hejijine = hejijine;
	}

	/**
	 * @return 指定收费金额
	 */
	public String getZhidsfje() {
		return this.zhidsfje;
	}

	/**
	 * @param 指定收费金额
	 */
	public void setZhidsfje(String zhidsfje) {
		this.zhidsfje = zhidsfje;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--请求--实体
	 */
	public List<MshopDockEsbCBSCommonCjsfsvrlstReqEntity> getLstMshopDockEsbCBSCommonCjsfsvrlstReqEntity() {
		return this.lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--请求--实体
	 */
	public void setLstMshopDockEsbCBSCommonCjsfsvrlstReqEntity(List<MshopDockEsbCBSCommonCjsfsvrlstReqEntity> lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity) {
		this.lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity = lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity;
	}

	/**
	 * @return 费用确认标志
	 */
	public String getFeiyqrbz() {
		return this.feiyqrbz;
	}

	/**
	 * @param 费用确认标志
	 */
	public void setFeiyqrbz(String feiyqrbz) {
		this.feiyqrbz = feiyqrbz;
	}

	/**
	 * @return 授权指纹
	 */
	public String getGuiyzwen() {
		return this.guiyzwen;
	}

	/**
	 * @param 授权指纹
	 */
	public void setGuiyzwen(String guiyzwen) {
		this.guiyzwen = guiyzwen;
	}

	/**
	 * @return 交易指纹
	 */
	public String getJioyzwen() {
		return this.jioyzwen;
	}

	/**
	 * @param 交易指纹
	 */
	public void setJioyzwen(String jioyzwen) {
		this.jioyzwen = jioyzwen;
	}

	/**
	 * @return 授权指纹标识
	 */
	public String getGuiyzwbs() {
		return this.guiyzwbs;
	}

	/**
	 * @param 授权指纹标识
	 */
	public void setGuiyzwbs(String guiyzwbs) {
		this.guiyzwbs = guiyzwbs;
	}

	/**
	 * @return 交易指纹标识
	 */
	public String getJioyzwbs() {
		return this.jioyzwbs;
	}

	/**
	 * @param 交易指纹标识
	 */
	public void setJioyzwbs(String jioyzwbs) {
		this.jioyzwbs = jioyzwbs;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--加密信息列表--请求--实体
	 */
	public List<MshopDockEsbCBSCommonJiamixxlstReqEntity> getLstMshopDockEsbCBSCommonJiamixxlstReqEntity() {
		return this.lstMshopDockEsbCBSCommonJiamixxlstReqEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--加密信息列表--请求--实体
	 */
	public void setLstMshopDockEsbCBSCommonJiamixxlstReqEntity(List<MshopDockEsbCBSCommonJiamixxlstReqEntity> lstMshopDockEsbCBSCommonJiamixxlstReqEntity) {
		this.lstMshopDockEsbCBSCommonJiamixxlstReqEntity = lstMshopDockEsbCBSCommonJiamixxlstReqEntity;
	}

	/**
	 * @return 总笔数
	 */
	public String getZongbshu() {
		return this.zongbshu;
	}

	/**
	 * @param 总笔数
	 */
	public void setZongbshu(String zongbshu) {
		this.zongbshu = zongbshu;
	}

	/**
	 * @return 加密种子
	 */
	public String getSyspinsd() {
		return this.syspinsd;
	}

	/**
	 * @param 加密种子
	 */
	public void setSyspinsd(String syspinsd) {
		this.syspinsd = syspinsd;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--费用信息--请求--实体
	 */
	public List<MshopDockEsbCBSCommonCplfyxinxReqEntity> getLstMshopDockEsbCBSCommonCplfyxinxReqEntity() {
		return this.lstMshopDockEsbCBSCommonCplfyxinxReqEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--费用信息--请求--实体
	 */
	public void setLstMshopDockEsbCBSCommonCplfyxinxReqEntity(List<MshopDockEsbCBSCommonCplfyxinxReqEntity> lstMshopDockEsbCBSCommonCplfyxinxReqEntity) {
		this.lstMshopDockEsbCBSCommonCplfyxinxReqEntity = lstMshopDockEsbCBSCommonCplfyxinxReqEntity;
	}

	/**
	 * @return 降级卡标志
	 */
	public String getJiangjbz() {
		return this.jiangjbz;
	}

	/**
	 * @param 降级卡标志
	 */
	public void setJiangjbz(String jiangjbz) {
		this.jiangjbz = jiangjbz;
	}

	/**
	 * @return 联动标志
	 */
	public String getLdbiaozi() {
		return this.ldbiaozi;
	}

	/**
	 * @param 联动标志
	 */
	public void setLdbiaozi(String ldbiaozi) {
		this.ldbiaozi = ldbiaozi;
	}

	/**
	 * @return 卡序列号
	 */
	public String getKaxulieh() {
		return this.kaxulieh;
	}

	/**
	 * @param 卡序列号
	 */
	public void setKaxulieh(String kaxulieh) {
		this.kaxulieh = kaxulieh;
	}

	/**
	 * @return 授权确认标志
	 */
	public String getSqqrenbz() {
		return this.sqqrenbz;
	}

	/**
	 * @param 授权确认标志
	 */
	public void setSqqrenbz(String sqqrenbz) {
		this.sqqrenbz = sqqrenbz;
	}

	/**
	 * @return 有无卡标志
	 */
	public String getYouwkabz() {
		return this.youwkabz;
	}

	/**
	 * @param 有无卡标志
	 */
	public void setYouwkabz(String youwkabz) {
		this.youwkabz = youwkabz;
	}

	/**
	 * @return 授权确认柜员
	 */
	public String getShoqqrgy() {
		return this.shoqqrgy;
	}

	/**
	 * @param 授权确认柜员
	 */
	public void setShoqqrgy(String shoqqrgy) {
		this.shoqqrgy = shoqqrgy;
	}

	/**
	 * @return 授权确认人密码
	 */
	public String getShoqqrmm() {
		return this.shoqqrmm;
	}

	/**
	 * @param 授权确认人密码
	 */
	public void setShoqqrmm(String shoqqrmm) {
		this.shoqqrmm = shoqqrmm;
	}

	/**
	 * @return 本地授权次数
	 */
	public String getBendsqcs() {
		return this.bendsqcs;
	}

	/**
	 * @param 本地授权次数
	 */
	public void setBendsqcs(String bendsqcs) {
		this.bendsqcs = bendsqcs;
	}

	/**
	 * @return 授权确认人指纹
	 */
	public String getShoqqrzw() {
		return this.shoqqrzw;
	}

	/**
	 * @param 授权确认人指纹
	 */
	public void setShoqqrzw(String shoqqrzw) {
		this.shoqqrzw = shoqqrzw;
	}

	/**
	 * @return 发起系统标识
	 */
	public String getFqxtbios() {
		return this.fqxtbios;
	}

	/**
	 * @param 发起系统标识
	 */
	public void setFqxtbios(String fqxtbios) {
		this.fqxtbios = fqxtbios;
	}

	/**
	 * @return 联动交易码
	 */
	public String getLdjioyma() {
		return this.ldjioyma;
	}

	/**
	 * @param 联动交易码
	 */
	public void setLdjioyma(String ldjioyma) {
		this.ldjioyma = ldjioyma;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--请求--实体
	 */
	public MshopDockEsbCBSCommonDalrinfoReqEntity getMshopDockEsbCBSCommonDalrinfoReqEntity() {
		return this.mshopDockEsbCBSCommonDalrinfoReqEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--请求--实体
	 */
	public void setMshopDockEsbCBSCommonDalrinfoReqEntity(MshopDockEsbCBSCommonDalrinfoReqEntity mshopDockEsbCBSCommonDalrinfoReqEntity) {
		this.mshopDockEsbCBSCommonDalrinfoReqEntity = mshopDockEsbCBSCommonDalrinfoReqEntity;
	}

	/**
	 * @return 交易营业机构
	 */
	public String getJyyyjigo() {
		return this.jyyyjigo;
	}

	/**
	 * @param 交易营业机构
	 */
	public void setJyyyjigo(String jyyyjigo) {
		this.jyyyjigo = jyyyjigo;
	}

	/**
	 * @return 交易账务机构
	 */
	public String getJyzwjigo() {
		return this.jyzwjigo;
	}

	/**
	 * @param 交易账务机构
	 */
	public void setJyzwjigo(String jyzwjigo) {
		this.jyzwjigo = jyzwjigo;
	}

	/**
	 * @return 卡层交易方式
	 */
	public String getKcjioyfs() {
		return this.kcjioyfs;
	}

	/**
	 * @param 卡层交易方式
	 */
	public void setKcjioyfs(String kcjioyfs) {
		this.kcjioyfs = kcjioyfs;
	}

	/**
	 * @return 允许法人透支标志
	 */
	public String getYxfrtzbz() {
		return this.yxfrtzbz;
	}

	/**
	 * @param 允许法人透支标志
	 */
	public void setYxfrtzbz(String yxfrtzbz) {
		this.yxfrtzbz = yxfrtzbz;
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
	 * @return 设备型号
	 */
	public String getDevicemd() {
		return this.devicemd;
	}

	/**
	 * @param 设备型号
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
	 * @return 锁卡交易类型
	 */
	public String getSkjylxng() {
		return this.skjylxng;
	}

	/**
	 * @param 锁卡交易类型
	 */
	public void setSkjylxng(String skjylxng) {
		this.skjylxng = skjylxng;
	}

	/**
	 * @return 当面核实标志
	 */
	public String getDmhsbioz() {
		return this.dmhsbioz;
	}

	/**
	 * @param 当面核实标志
	 */
	public void setDmhsbioz(String dmhsbioz) {
		this.dmhsbioz = dmhsbioz;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSCommonReqEntityMap() {

		Map<String, Object> mshopDockEsbCBSCommonReqEntityMap = new HashMap<String, Object>();
        // 法人代码
        if (super.isNotEmpty(this.farendma)) {
            mshopDockEsbCBSCommonReqEntityMap.put("farendma", this.farendma);
        }
        // 交易日期
        if (super.isNotEmpty(this.jiaoyirq)) {
            mshopDockEsbCBSCommonReqEntityMap.put("jiaoyirq", this.jiaoyirq);
        }
        // 交易机构
        mshopDockEsbCBSCommonReqEntityMap.put("jiaoyijg", this.jiaoyijg);
        // 交易柜员
        mshopDockEsbCBSCommonReqEntityMap.put("jiaoyigy", this.jiaoyigy);
        // 第三方交易码
        if (super.isNotEmpty(this.waibclma)) {
            mshopDockEsbCBSCommonReqEntityMap.put("waibclma", this.waibclma);
        }
        // 第三方交易名称
        if (super.isNotEmpty(this.waibjymc)) {
            mshopDockEsbCBSCommonReqEntityMap.put("waibjymc", this.waibjymc);
        }
        // 第三方流水号
        if (super.isNotEmpty(this.waiblius)) {
            mshopDockEsbCBSCommonReqEntityMap.put("waiblius", this.waiblius);
        }
        // 第三方日期
        if (super.isNotEmpty(this.waibriqi)) {
            mshopDockEsbCBSCommonReqEntityMap.put("waibriqi", this.waibriqi);
        }
        // 交易类型
        if (super.isNotEmpty(this.jiaoyilx)) {
            mshopDockEsbCBSCommonReqEntityMap.put("jiaoyilx", this.jiaoyilx);
        }
        // IP地址
        if (super.isNotEmpty(this.ipdizhii)) {
            mshopDockEsbCBSCommonReqEntityMap.put("ipdizhii", this.ipdizhii);
        }
        // 终端号
        if (super.isNotEmpty(this.zhongdhm)) {
            mshopDockEsbCBSCommonReqEntityMap.put("zhongdhm", this.zhongdhm);
        }
        // 确认标志
        if (super.isNotEmpty(this.querenbz)) {
            mshopDockEsbCBSCommonReqEntityMap.put("querenbz", this.querenbz);
        }
        // 验印结果
        if (super.isNotEmpty(this.yanyinjg)) {
            mshopDockEsbCBSCommonReqEntityMap.put("yanyinjg", this.yanyinjg);
        }
        // 身份证核查结果
        if (super.isNotEmpty(this.sfzhecjg)) {
            mshopDockEsbCBSCommonReqEntityMap.put("sfzhecjg", this.sfzhecjg);
        }
        // 二磁道信息
        if (super.isNotEmpty(this.ercdxinx)) {
            mshopDockEsbCBSCommonReqEntityMap.put("ercdxinx", this.ercdxinx);
        }
        // 三磁道信息
        if (super.isNotEmpty(this.sacdxinx)) {
            mshopDockEsbCBSCommonReqEntityMap.put("sacdxinx", this.sacdxinx);
        }
        // 授权柜员
        if (super.isNotEmpty(this.shoqguiy)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqguiy", this.shoqguiy);
        }
        // 授权密码
        if (super.isNotEmpty(this.shoqmima)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqmima", this.shoqmima);
        }
        // 授权级别
        if (super.isNotEmpty(this.shoqjibe)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqjibe", this.shoqjibe);
        }
        // 授权方式
        if (super.isNotEmpty(this.shoqfshi)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqfshi", this.shoqfshi);
        }
        // 授权机构
        if (super.isNotEmpty(this.shoqjigo)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqjigo", this.shoqjigo);
        }
        // 授权机构级别
        if (super.isNotEmpty(this.shoqjgjb)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqjgjb", this.shoqjgjb);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSCommonShoqxinxReqEntity) && this.lstMshopDockEsbCBSCommonShoqxinxReqEntity.size() > 0) {
            List<Map<String, Object>> shoqxinx = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSCommonShoqxinxReqEntity mshopDockEsbCBSCommonShoqxinxReqEntity : this.lstMshopDockEsbCBSCommonShoqxinxReqEntity) {
                shoqxinx.add(mshopDockEsbCBSCommonShoqxinxReqEntity.getMshopDockEsbCBSCommonShoqxinxReqEntityMap());
            }
             mshopDockEsbCBSCommonReqEntityMap.put("shoqxinx", shoqxinx);
        }
        // 远程授权标志
        if (super.isNotEmpty(this.ycsqbzhi)) {
            mshopDockEsbCBSCommonReqEntityMap.put("ycsqbzhi", this.ycsqbzhi);
        }
        // 授权标志
        if (super.isNotEmpty(this.shoqbzhi)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqbzhi", this.shoqbzhi);
        }
        // 总金额
        if (super.isNotEmpty(this.hejijine)) {
            mshopDockEsbCBSCommonReqEntityMap.put("hejijine", this.hejijine);
        }
        // 指定收费金额
        if (super.isNotEmpty(this.zhidsfje)) {
            mshopDockEsbCBSCommonReqEntityMap.put("zhidsfje", this.zhidsfje);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity) && this.lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity.size() > 0) {
            List<Map<String, Object>> cjsfsvrlst = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSCommonCjsfsvrlstReqEntity mshopDockEsbCBSCommonCjsfsvrlstReqEntity : this.lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity) {
                cjsfsvrlst.add(mshopDockEsbCBSCommonCjsfsvrlstReqEntity.getMshopDockEsbCBSCommonCjsfsvrlstReqEntityMap());
            }
             mshopDockEsbCBSCommonReqEntityMap.put("cjsfsvrlst", cjsfsvrlst);
        }
        // 费用确认标志
        if (super.isNotEmpty(this.feiyqrbz)) {
            mshopDockEsbCBSCommonReqEntityMap.put("feiyqrbz", this.feiyqrbz);
        }
        // 授权指纹
        if (super.isNotEmpty(this.guiyzwen)) {
            mshopDockEsbCBSCommonReqEntityMap.put("guiyzwen", this.guiyzwen);
        }
        // 交易指纹
        if (super.isNotEmpty(this.jioyzwen)) {
            mshopDockEsbCBSCommonReqEntityMap.put("jioyzwen", this.jioyzwen);
        }
        // 授权指纹标识
        if (super.isNotEmpty(this.guiyzwbs)) {
            mshopDockEsbCBSCommonReqEntityMap.put("guiyzwbs", this.guiyzwbs);
        }
        // 交易指纹标识
        if (super.isNotEmpty(this.jioyzwbs)) {
            mshopDockEsbCBSCommonReqEntityMap.put("jioyzwbs", this.jioyzwbs);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--加密信息列表--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSCommonJiamixxlstReqEntity) && this.lstMshopDockEsbCBSCommonJiamixxlstReqEntity.size() > 0) {
            List<Map<String, Object>> jiamixxlst = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSCommonJiamixxlstReqEntity mshopDockEsbCBSCommonJiamixxlstReqEntity : this.lstMshopDockEsbCBSCommonJiamixxlstReqEntity) {
                jiamixxlst.add(mshopDockEsbCBSCommonJiamixxlstReqEntity.getMshopDockEsbCBSCommonJiamixxlstReqEntityMap());
            }
             mshopDockEsbCBSCommonReqEntityMap.put("jiamixxlst", jiamixxlst);
        }
        // 总笔数
        if (super.isNotEmpty(this.zongbshu)) {
            mshopDockEsbCBSCommonReqEntityMap.put("zongbshu", this.zongbshu);
        }
        // 加密种子
        if (super.isNotEmpty(this.syspinsd)) {
            mshopDockEsbCBSCommonReqEntityMap.put("syspinsd", this.syspinsd);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--费用信息--请求--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSCommonCplfyxinxReqEntity) && this.lstMshopDockEsbCBSCommonCplfyxinxReqEntity.size() > 0) {
            List<Map<String, Object>> cplfyxinx = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSCommonCplfyxinxReqEntity mshopDockEsbCBSCommonCplfyxinxReqEntity : this.lstMshopDockEsbCBSCommonCplfyxinxReqEntity) {
                cplfyxinx.add(mshopDockEsbCBSCommonCplfyxinxReqEntity.getMshopDockEsbCBSCommonCplfyxinxReqEntityMap());
            }
             mshopDockEsbCBSCommonReqEntityMap.put("cplfyxinx", cplfyxinx);
        }
        // 降级卡标志
        if (super.isNotEmpty(this.jiangjbz)) {
            mshopDockEsbCBSCommonReqEntityMap.put("jiangjbz", this.jiangjbz);
        }
        // 联动标志
        if (super.isNotEmpty(this.ldbiaozi)) {
            mshopDockEsbCBSCommonReqEntityMap.put("ldbiaozi", this.ldbiaozi);
        }
        // 卡序列号
        if (super.isNotEmpty(this.kaxulieh)) {
            mshopDockEsbCBSCommonReqEntityMap.put("kaxulieh", this.kaxulieh);
        }
        // 授权确认标志
        if (super.isNotEmpty(this.sqqrenbz)) {
            mshopDockEsbCBSCommonReqEntityMap.put("sqqrenbz", this.sqqrenbz);
        }
        // 有无卡标志
        if (super.isNotEmpty(this.youwkabz)) {
            mshopDockEsbCBSCommonReqEntityMap.put("youwkabz", this.youwkabz);
        }
        // 授权确认柜员
        if (super.isNotEmpty(this.shoqqrgy)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqqrgy", this.shoqqrgy);
        }
        // 授权确认人密码
        if (super.isNotEmpty(this.shoqqrmm)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqqrmm", this.shoqqrmm);
        }
        // 本地授权次数
        if (super.isNotEmpty(this.bendsqcs)) {
            mshopDockEsbCBSCommonReqEntityMap.put("bendsqcs", this.bendsqcs);
        }
        // 授权确认人指纹
        if (super.isNotEmpty(this.shoqqrzw)) {
            mshopDockEsbCBSCommonReqEntityMap.put("shoqqrzw", this.shoqqrzw);
        }
        // 发起系统标识
        if (super.isNotEmpty(this.fqxtbios)) {
            mshopDockEsbCBSCommonReqEntityMap.put("fqxtbios", this.fqxtbios);
        }
        // 联动交易码
        if (super.isNotEmpty(this.ldjioyma)) {
            mshopDockEsbCBSCommonReqEntityMap.put("ldjioyma", this.ldjioyma);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--请求--实体
        if (super.isNotEmpty(this.mshopDockEsbCBSCommonDalrinfoReqEntity)) {
            mshopDockEsbCBSCommonReqEntityMap.put("dalrinfo", this.mshopDockEsbCBSCommonDalrinfoReqEntity.getMshopDockEsbCBSCommonDalrinfoReqEntityMap());
        }
        // 交易营业机构
        if (super.isNotEmpty(this.jyyyjigo)) {
            mshopDockEsbCBSCommonReqEntityMap.put("jyyyjigo", this.jyyyjigo);
        }
        // 交易账务机构
        if (super.isNotEmpty(this.jyzwjigo)) {
            mshopDockEsbCBSCommonReqEntityMap.put("jyzwjigo", this.jyzwjigo);
        }
        // 卡层交易方式
        if (super.isNotEmpty(this.kcjioyfs)) {
            mshopDockEsbCBSCommonReqEntityMap.put("kcjioyfs", this.kcjioyfs);
        }
        // 允许法人透支标志
        if (super.isNotEmpty(this.yxfrtzbz)) {
            mshopDockEsbCBSCommonReqEntityMap.put("yxfrtzbz", this.yxfrtzbz);
        }
        // MAC地址
        if (super.isNotEmpty(this.macdizhi)) {
            mshopDockEsbCBSCommonReqEntityMap.put("macdizhi", this.macdizhi);
        }
        // 设备型号
        if (super.isNotEmpty(this.devicemd)) {
            mshopDockEsbCBSCommonReqEntityMap.put("devicemd", this.devicemd);
        }
        // 设备语言
        if (super.isNotEmpty(this.devicelg)) {
            mshopDockEsbCBSCommonReqEntityMap.put("devicelg", this.devicelg);
        }
        // 设备号
        if (super.isNotEmpty(this.deviceha)) {
            mshopDockEsbCBSCommonReqEntityMap.put("deviceha", this.deviceha);
        }
        // GPS位置
        if (super.isNotEmpty(this.exsdloca)) {
            mshopDockEsbCBSCommonReqEntityMap.put("exsdloca", this.exsdloca);
        }
        // SIM卡号码
        if (super.isNotEmpty(this.devicenu)) {
            mshopDockEsbCBSCommonReqEntityMap.put("devicenu", this.devicenu);
        }
        // SIM卡数量
        if (super.isNotEmpty(this.devicesm)) {
            mshopDockEsbCBSCommonReqEntityMap.put("devicesm", this.devicesm);
        }
        // 锁卡交易类型
        if (super.isNotEmpty(this.skjylxng)) {
            mshopDockEsbCBSCommonReqEntityMap.put("skjylxng", this.skjylxng);
        }
        // 当面核实标志
        if (super.isNotEmpty(this.dmhsbioz)) {
            mshopDockEsbCBSCommonReqEntityMap.put("dmhsbioz", this.dmhsbioz);
        }
		return mshopDockEsbCBSCommonReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSCommonReqEntityMap(Map<String, Object> mshopDockEsbCBSCommonReqEntityMap) {

        // 法人代码
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("farendma"))) {
            this.farendma = (String) mshopDockEsbCBSCommonReqEntityMap.get("farendma");
        }

        // 交易日期
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("jiaoyirq"))) {
            this.jiaoyirq = (String) mshopDockEsbCBSCommonReqEntityMap.get("jiaoyirq");
        }

        // 交易机构
        this.jiaoyijg = (String) mshopDockEsbCBSCommonReqEntityMap.get("jiaoyijg");
        // 交易柜员
        this.jiaoyigy = (String) mshopDockEsbCBSCommonReqEntityMap.get("jiaoyigy");
        // 第三方交易码
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("waibclma"))) {
            this.waibclma = (String) mshopDockEsbCBSCommonReqEntityMap.get("waibclma");
        }

        // 第三方交易名称
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("waibjymc"))) {
            this.waibjymc = (String) mshopDockEsbCBSCommonReqEntityMap.get("waibjymc");
        }

        // 第三方流水号
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("waiblius"))) {
            this.waiblius = (String) mshopDockEsbCBSCommonReqEntityMap.get("waiblius");
        }

        // 第三方日期
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("waibriqi"))) {
            this.waibriqi = (String) mshopDockEsbCBSCommonReqEntityMap.get("waibriqi");
        }

        // 交易类型
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("jiaoyilx"))) {
            this.jiaoyilx = (String) mshopDockEsbCBSCommonReqEntityMap.get("jiaoyilx");
        }

        // IP地址
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("ipdizhii"))) {
            this.ipdizhii = (String) mshopDockEsbCBSCommonReqEntityMap.get("ipdizhii");
        }

        // 终端号
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("zhongdhm"))) {
            this.zhongdhm = (String) mshopDockEsbCBSCommonReqEntityMap.get("zhongdhm");
        }

        // 确认标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("querenbz"))) {
            this.querenbz = (String) mshopDockEsbCBSCommonReqEntityMap.get("querenbz");
        }

        // 验印结果
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("yanyinjg"))) {
            this.yanyinjg = (String) mshopDockEsbCBSCommonReqEntityMap.get("yanyinjg");
        }

        // 身份证核查结果
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("sfzhecjg"))) {
            this.sfzhecjg = (String) mshopDockEsbCBSCommonReqEntityMap.get("sfzhecjg");
        }

        // 二磁道信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("ercdxinx"))) {
            this.ercdxinx = (String) mshopDockEsbCBSCommonReqEntityMap.get("ercdxinx");
        }

        // 三磁道信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("sacdxinx"))) {
            this.sacdxinx = (String) mshopDockEsbCBSCommonReqEntityMap.get("sacdxinx");
        }

        // 授权柜员
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqguiy"))) {
            this.shoqguiy = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqguiy");
        }

        // 授权密码
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqmima"))) {
            this.shoqmima = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqmima");
        }

        // 授权级别
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqjibe"))) {
            this.shoqjibe = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqjibe");
        }

        // 授权方式
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqfshi"))) {
            this.shoqfshi = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqfshi");
        }

        // 授权机构
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqjigo"))) {
            this.shoqjigo = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqjigo");
        }

        // 授权机构级别
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqjgjb"))) {
            this.shoqjgjb = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqjgjb");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息--请求--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqxinx"))) {
            List<Map<String, Object>> shoqxinx = (List<Map<String, Object>>) mshopDockEsbCBSCommonReqEntityMap.get("shoqxinx");
            List<MshopDockEsbCBSCommonShoqxinxReqEntity> lstMshopDockEsbCBSCommonShoqxinxReqEntity = new ArrayList<MshopDockEsbCBSCommonShoqxinxReqEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSCommonShoqxinxReqEntityMap: shoqxinx) {
                MshopDockEsbCBSCommonShoqxinxReqEntity mshopDockEsbCBSCommonShoqxinxReqEntity = new MshopDockEsbCBSCommonShoqxinxReqEntity();
                mshopDockEsbCBSCommonShoqxinxReqEntity.setMshopDockEsbCBSCommonShoqxinxReqEntityMap(lstMshopDockEsbCBSCommonShoqxinxReqEntityMap);
                lstMshopDockEsbCBSCommonShoqxinxReqEntity.add(mshopDockEsbCBSCommonShoqxinxReqEntity);
            }
            this.lstMshopDockEsbCBSCommonShoqxinxReqEntity = lstMshopDockEsbCBSCommonShoqxinxReqEntity;
        }

        // 远程授权标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("ycsqbzhi"))) {
            this.ycsqbzhi = (String) mshopDockEsbCBSCommonReqEntityMap.get("ycsqbzhi");
        }

        // 授权标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqbzhi"))) {
            this.shoqbzhi = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqbzhi");
        }

        // 总金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("hejijine"))) {
            this.hejijine = (String) mshopDockEsbCBSCommonReqEntityMap.get("hejijine");
        }

        // 指定收费金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("zhidsfje"))) {
            this.zhidsfje = (String) mshopDockEsbCBSCommonReqEntityMap.get("zhidsfje");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--请求--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("cjsfsvrlst"))) {
            List<Map<String, Object>> cjsfsvrlst = (List<Map<String, Object>>) mshopDockEsbCBSCommonReqEntityMap.get("cjsfsvrlst");
            List<MshopDockEsbCBSCommonCjsfsvrlstReqEntity> lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity = new ArrayList<MshopDockEsbCBSCommonCjsfsvrlstReqEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSCommonCjsfsvrlstReqEntityMap: cjsfsvrlst) {
                MshopDockEsbCBSCommonCjsfsvrlstReqEntity mshopDockEsbCBSCommonCjsfsvrlstReqEntity = new MshopDockEsbCBSCommonCjsfsvrlstReqEntity();
                mshopDockEsbCBSCommonCjsfsvrlstReqEntity.setMshopDockEsbCBSCommonCjsfsvrlstReqEntityMap(lstMshopDockEsbCBSCommonCjsfsvrlstReqEntityMap);
                lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity.add(mshopDockEsbCBSCommonCjsfsvrlstReqEntity);
            }
            this.lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity = lstMshopDockEsbCBSCommonCjsfsvrlstReqEntity;
        }

        // 费用确认标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("feiyqrbz"))) {
            this.feiyqrbz = (String) mshopDockEsbCBSCommonReqEntityMap.get("feiyqrbz");
        }

        // 授权指纹
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("guiyzwen"))) {
            this.guiyzwen = (String) mshopDockEsbCBSCommonReqEntityMap.get("guiyzwen");
        }

        // 交易指纹
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("jioyzwen"))) {
            this.jioyzwen = (String) mshopDockEsbCBSCommonReqEntityMap.get("jioyzwen");
        }

        // 授权指纹标识
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("guiyzwbs"))) {
            this.guiyzwbs = (String) mshopDockEsbCBSCommonReqEntityMap.get("guiyzwbs");
        }

        // 交易指纹标识
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("jioyzwbs"))) {
            this.jioyzwbs = (String) mshopDockEsbCBSCommonReqEntityMap.get("jioyzwbs");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--加密信息列表--请求--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("jiamixxlst"))) {
            List<Map<String, Object>> jiamixxlst = (List<Map<String, Object>>) mshopDockEsbCBSCommonReqEntityMap.get("jiamixxlst");
            List<MshopDockEsbCBSCommonJiamixxlstReqEntity> lstMshopDockEsbCBSCommonJiamixxlstReqEntity = new ArrayList<MshopDockEsbCBSCommonJiamixxlstReqEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSCommonJiamixxlstReqEntityMap: jiamixxlst) {
                MshopDockEsbCBSCommonJiamixxlstReqEntity mshopDockEsbCBSCommonJiamixxlstReqEntity = new MshopDockEsbCBSCommonJiamixxlstReqEntity();
                mshopDockEsbCBSCommonJiamixxlstReqEntity.setMshopDockEsbCBSCommonJiamixxlstReqEntityMap(lstMshopDockEsbCBSCommonJiamixxlstReqEntityMap);
                lstMshopDockEsbCBSCommonJiamixxlstReqEntity.add(mshopDockEsbCBSCommonJiamixxlstReqEntity);
            }
            this.lstMshopDockEsbCBSCommonJiamixxlstReqEntity = lstMshopDockEsbCBSCommonJiamixxlstReqEntity;
        }

        // 总笔数
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("zongbshu"))) {
            this.zongbshu = (String) mshopDockEsbCBSCommonReqEntityMap.get("zongbshu");
        }

        // 加密种子
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("syspinsd"))) {
            this.syspinsd = (String) mshopDockEsbCBSCommonReqEntityMap.get("syspinsd");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--费用信息--请求--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("cplfyxinx"))) {
            List<Map<String, Object>> cplfyxinx = (List<Map<String, Object>>) mshopDockEsbCBSCommonReqEntityMap.get("cplfyxinx");
            List<MshopDockEsbCBSCommonCplfyxinxReqEntity> lstMshopDockEsbCBSCommonCplfyxinxReqEntity = new ArrayList<MshopDockEsbCBSCommonCplfyxinxReqEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSCommonCplfyxinxReqEntityMap: cplfyxinx) {
                MshopDockEsbCBSCommonCplfyxinxReqEntity mshopDockEsbCBSCommonCplfyxinxReqEntity = new MshopDockEsbCBSCommonCplfyxinxReqEntity();
                mshopDockEsbCBSCommonCplfyxinxReqEntity.setMshopDockEsbCBSCommonCplfyxinxReqEntityMap(lstMshopDockEsbCBSCommonCplfyxinxReqEntityMap);
                lstMshopDockEsbCBSCommonCplfyxinxReqEntity.add(mshopDockEsbCBSCommonCplfyxinxReqEntity);
            }
            this.lstMshopDockEsbCBSCommonCplfyxinxReqEntity = lstMshopDockEsbCBSCommonCplfyxinxReqEntity;
        }

        // 降级卡标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("jiangjbz"))) {
            this.jiangjbz = (String) mshopDockEsbCBSCommonReqEntityMap.get("jiangjbz");
        }

        // 联动标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("ldbiaozi"))) {
            this.ldbiaozi = (String) mshopDockEsbCBSCommonReqEntityMap.get("ldbiaozi");
        }

        // 卡序列号
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("kaxulieh"))) {
            this.kaxulieh = (String) mshopDockEsbCBSCommonReqEntityMap.get("kaxulieh");
        }

        // 授权确认标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("sqqrenbz"))) {
            this.sqqrenbz = (String) mshopDockEsbCBSCommonReqEntityMap.get("sqqrenbz");
        }

        // 有无卡标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("youwkabz"))) {
            this.youwkabz = (String) mshopDockEsbCBSCommonReqEntityMap.get("youwkabz");
        }

        // 授权确认柜员
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqqrgy"))) {
            this.shoqqrgy = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqqrgy");
        }

        // 授权确认人密码
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqqrmm"))) {
            this.shoqqrmm = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqqrmm");
        }

        // 本地授权次数
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("bendsqcs"))) {
            this.bendsqcs = (String) mshopDockEsbCBSCommonReqEntityMap.get("bendsqcs");
        }

        // 授权确认人指纹
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("shoqqrzw"))) {
            this.shoqqrzw = (String) mshopDockEsbCBSCommonReqEntityMap.get("shoqqrzw");
        }

        // 发起系统标识
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("fqxtbios"))) {
            this.fqxtbios = (String) mshopDockEsbCBSCommonReqEntityMap.get("fqxtbios");
        }

        // 联动交易码
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("ldjioyma"))) {
            this.ldjioyma = (String) mshopDockEsbCBSCommonReqEntityMap.get("ldjioyma");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--请求--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("dalrinfo"))) {
            MshopDockEsbCBSCommonDalrinfoReqEntity mshopDockEsbCBSCommonDalrinfoReqEntity = new MshopDockEsbCBSCommonDalrinfoReqEntity();
            mshopDockEsbCBSCommonDalrinfoReqEntity.setMshopDockEsbCBSCommonDalrinfoReqEntityMap((Map<String, Object>) mshopDockEsbCBSCommonReqEntityMap.get("dalrinfo"));
            this.mshopDockEsbCBSCommonDalrinfoReqEntity = mshopDockEsbCBSCommonDalrinfoReqEntity;
        }

        // 交易营业机构
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("jyyyjigo"))) {
            this.jyyyjigo = (String) mshopDockEsbCBSCommonReqEntityMap.get("jyyyjigo");
        }

        // 交易账务机构
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("jyzwjigo"))) {
            this.jyzwjigo = (String) mshopDockEsbCBSCommonReqEntityMap.get("jyzwjigo");
        }

        // 卡层交易方式
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("kcjioyfs"))) {
            this.kcjioyfs = (String) mshopDockEsbCBSCommonReqEntityMap.get("kcjioyfs");
        }

        // 允许法人透支标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("yxfrtzbz"))) {
            this.yxfrtzbz = (String) mshopDockEsbCBSCommonReqEntityMap.get("yxfrtzbz");
        }

        // MAC地址
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("macdizhi"))) {
            this.macdizhi = (String) mshopDockEsbCBSCommonReqEntityMap.get("macdizhi");
        }

        // 设备型号
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("devicemd"))) {
            this.devicemd = (String) mshopDockEsbCBSCommonReqEntityMap.get("devicemd");
        }

        // 设备语言
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("devicelg"))) {
            this.devicelg = (String) mshopDockEsbCBSCommonReqEntityMap.get("devicelg");
        }

        // 设备号
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("deviceha"))) {
            this.deviceha = (String) mshopDockEsbCBSCommonReqEntityMap.get("deviceha");
        }

        // GPS位置
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("exsdloca"))) {
            this.exsdloca = (String) mshopDockEsbCBSCommonReqEntityMap.get("exsdloca");
        }

        // SIM卡号码
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("devicenu"))) {
            this.devicenu = (String) mshopDockEsbCBSCommonReqEntityMap.get("devicenu");
        }

        // SIM卡数量
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("devicesm"))) {
            this.devicesm = (String) mshopDockEsbCBSCommonReqEntityMap.get("devicesm");
        }

        // 锁卡交易类型
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("skjylxng"))) {
            this.skjylxng = (String) mshopDockEsbCBSCommonReqEntityMap.get("skjylxng");
        }

        // 当面核实标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonReqEntityMap.get("dmhsbioz"))) {
            this.dmhsbioz = (String) mshopDockEsbCBSCommonReqEntityMap.get("dmhsbioz");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.jiaoyijg)) {
            super.setMessage("该请求参数jiaoyijg为空！");
            return false;
        }
        if (super.isEmpty(this.jiaoyigy)) {
            super.setMessage("该请求参数jiaoyigy为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.farendma) && this.farendma.length() > 4) {
            super.setMessage("该请求参数farendma:[" + this.farendma + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyirq) && this.jiaoyirq.length() > 8) {
            super.setMessage("该请求参数jiaoyirq:[" + this.jiaoyirq + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyijg) && this.jiaoyijg.length() > 12) {
            super.setMessage("该请求参数jiaoyijg:[" + this.jiaoyijg + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyigy) && this.jiaoyigy.length() > 8) {
            super.setMessage("该请求参数jiaoyigy:[" + this.jiaoyigy + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.waibclma) && this.waibclma.length() > 20) {
            super.setMessage("该请求参数waibclma:[" + this.waibclma + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.waibjymc) && this.waibjymc.length() > 200) {
            super.setMessage("该请求参数waibjymc:[" + this.waibjymc + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.waiblius) && this.waiblius.length() > 32) {
            super.setMessage("该请求参数waiblius:[" + this.waiblius + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.waibriqi) && this.waibriqi.length() > 8) {
            super.setMessage("该请求参数waibriqi:[" + this.waibriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyilx) && this.jiaoyilx.length() > 1) {
            super.setMessage("该请求参数jiaoyilx:[" + this.jiaoyilx + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.ipdizhii) && this.ipdizhii.length() > 128) {
            super.setMessage("该请求参数ipdizhii:[" + this.ipdizhii + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhongdhm) && this.zhongdhm.length() > 32) {
            super.setMessage("该请求参数zhongdhm:[" + this.zhongdhm + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.querenbz) && this.querenbz.length() > 1) {
            super.setMessage("该请求参数querenbz:[" + this.querenbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.yanyinjg) && this.yanyinjg.length() > 200) {
            super.setMessage("该请求参数yanyinjg:[" + this.yanyinjg + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.sfzhecjg) && this.sfzhecjg.length() > 2) {
            super.setMessage("该请求参数sfzhecjg:[" + this.sfzhecjg + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.ercdxinx) && this.ercdxinx.length() > 60) {
            super.setMessage("该请求参数ercdxinx:[" + this.ercdxinx + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.sacdxinx) && this.sacdxinx.length() > 120) {
            super.setMessage("该请求参数sacdxinx:[" + this.sacdxinx + "]超过规定最大长度（120位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqguiy) && this.shoqguiy.length() > 8) {
            super.setMessage("该请求参数shoqguiy:[" + this.shoqguiy + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqmima) && this.shoqmima.length() > 32) {
            super.setMessage("该请求参数shoqmima:[" + this.shoqmima + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqjibe) && this.shoqjibe.length() > 1) {
            super.setMessage("该请求参数shoqjibe:[" + this.shoqjibe + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqfshi) && this.shoqfshi.length() > 1) {
            super.setMessage("该请求参数shoqfshi:[" + this.shoqfshi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqjigo) && this.shoqjigo.length() > 12) {
            super.setMessage("该请求参数shoqjigo:[" + this.shoqjigo + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqjgjb) && this.shoqjgjb.length() > 1) {
            super.setMessage("该请求参数shoqjgjb:[" + this.shoqjgjb + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.ycsqbzhi) && this.ycsqbzhi.length() > 1) {
            super.setMessage("该请求参数ycsqbzhi:[" + this.ycsqbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqbzhi) && this.shoqbzhi.length() > 1) {
            super.setMessage("该请求参数shoqbzhi:[" + this.shoqbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.hejijine) && this.hejijine.length() > 17) {
            super.setMessage("该请求参数hejijine:[" + this.hejijine + "]超过规定最大长度（17位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhidsfje) && this.zhidsfje.length() > 21) {
            super.setMessage("该请求参数zhidsfje:[" + this.zhidsfje + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.feiyqrbz) && this.feiyqrbz.length() > 1) {
            super.setMessage("该请求参数feiyqrbz:[" + this.feiyqrbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.guiyzwen) && this.guiyzwen.length() > 3072) {
            super.setMessage("该请求参数guiyzwen:[" + this.guiyzwen + "]超过规定最大长度（3072位）！");
            return false;
        }
        if (super.isNotEmpty(this.jioyzwen) && this.jioyzwen.length() > 3072) {
            super.setMessage("该请求参数jioyzwen:[" + this.jioyzwen + "]超过规定最大长度（3072位）！");
            return false;
        }
        if (super.isNotEmpty(this.guiyzwbs) && this.guiyzwbs.length() > 1) {
            super.setMessage("该请求参数guiyzwbs:[" + this.guiyzwbs + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jioyzwbs) && this.jioyzwbs.length() > 1) {
            super.setMessage("该请求参数jioyzwbs:[" + this.jioyzwbs + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zongbshu) && this.zongbshu.length() > 8) {
            super.setMessage("该请求参数zongbshu:[" + this.zongbshu + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.syspinsd) && this.syspinsd.length() > 16) {
            super.setMessage("该请求参数syspinsd:[" + this.syspinsd + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiangjbz) && this.jiangjbz.length() > 1) {
            super.setMessage("该请求参数jiangjbz:[" + this.jiangjbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.ldbiaozi) && this.ldbiaozi.length() > 1) {
            super.setMessage("该请求参数ldbiaozi:[" + this.ldbiaozi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.kaxulieh) && this.kaxulieh.length() > 8) {
            super.setMessage("该请求参数kaxulieh:[" + this.kaxulieh + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.sqqrenbz) && this.sqqrenbz.length() > 1) {
            super.setMessage("该请求参数sqqrenbz:[" + this.sqqrenbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.youwkabz) && this.youwkabz.length() > 1) {
            super.setMessage("该请求参数youwkabz:[" + this.youwkabz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqqrgy) && this.shoqqrgy.length() > 8) {
            super.setMessage("该请求参数shoqqrgy:[" + this.shoqqrgy + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqqrmm) && this.shoqqrmm.length() > 32) {
            super.setMessage("该请求参数shoqqrmm:[" + this.shoqqrmm + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.bendsqcs) && this.bendsqcs.length() > 8) {
            super.setMessage("该请求参数bendsqcs:[" + this.bendsqcs + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqqrzw) && this.shoqqrzw.length() > 3072) {
            super.setMessage("该请求参数shoqqrzw:[" + this.shoqqrzw + "]超过规定最大长度（3072位）！");
            return false;
        }
        if (super.isNotEmpty(this.fqxtbios) && this.fqxtbios.length() > 3) {
            super.setMessage("该请求参数fqxtbios:[" + this.fqxtbios + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.ldjioyma) && this.ldjioyma.length() > 20) {
            super.setMessage("该请求参数ldjioyma:[" + this.ldjioyma + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.jyyyjigo) && this.jyyyjigo.length() > 12) {
            super.setMessage("该请求参数jyyyjigo:[" + this.jyyyjigo + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.jyzwjigo) && this.jyzwjigo.length() > 12) {
            super.setMessage("该请求参数jyzwjigo:[" + this.jyzwjigo + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.kcjioyfs) && this.kcjioyfs.length() > 1) {
            super.setMessage("该请求参数kcjioyfs:[" + this.kcjioyfs + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.yxfrtzbz) && this.yxfrtzbz.length() > 1) {
            super.setMessage("该请求参数yxfrtzbz:[" + this.yxfrtzbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.macdizhi) && this.macdizhi.length() > 500) {
            super.setMessage("该请求参数macdizhi:[" + this.macdizhi + "]超过规定最大长度（500位）！");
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
        if (super.isNotEmpty(this.skjylxng) && this.skjylxng.length() > 1) {
            super.setMessage("该请求参数skjylxng:[" + this.skjylxng + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.dmhsbioz) && this.dmhsbioz.length() > 1) {
            super.setMessage("该请求参数dmhsbioz:[" + this.dmhsbioz + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
