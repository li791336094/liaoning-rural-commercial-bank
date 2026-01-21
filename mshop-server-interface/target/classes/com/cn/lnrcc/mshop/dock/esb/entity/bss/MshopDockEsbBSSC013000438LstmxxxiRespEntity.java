package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--负债账户明细信息列表展示--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000438-智能厅堂系统客户详细信息查询V1.0.xlsx
 */
public class MshopDockEsbBSSC013000438LstmxxxiRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户账号 */
    private String kehuzhao = null;

    /** 账户序号 */
    private String zhaoxhao = null;

    /** 交易日期 */
    private String jiaoyirq = null;

    /** 借方发生额 */
    private String jffashee = null;

    /** 贷方发生额 */
    private String dffashee = null;

    /** 账户余额 */
    private String zhanghye = null;

    /** 借贷标志 */
    private String jiedaibz = null;

    /** 冲正标志 */
    private String chongzbz = null;

    /** 凭证种类 */
    private String pngzzlei = null;

    /** 凭证批号 */
    private String pngzphao = null;

    /** 凭证序号 */
    private String pngzxhao = null;

    /** 摘要代码 */
    private String zhaiyodm = null;

    /** 负债账号 */
    private String zhanghao = null;

    /** 产品说明 */
    private String chanpshm = null;

    /** 对方客户账号 */
    private String duifkhzh = null;

    /** 对方户名 */
    private String duifminc = null;

    /** 交易代码 */
    private String jiaoyima = null;

    /** 内部交易码 */
    private String nbjoyima = null;

    /** 摘要描述 */
    private String zhaiyoms = null;

    /** 柜员代号 */
    private String guiydaih = null;

    /** 柜员流水号 */
    private String guiylius = null;

    /** 营业机构 */
    private String yingyjig = null;

    /** 交易时间 */
    private String jiaoyisj = null;

    /** 交易时间字符串 */
    private String jysjzifu = null;

    /** 货币代号 */
    private String huobdaih = null;

    /** 账户钞汇标志 */
    private String chaohubz = null;

    /** 授权柜员 */
    private String shoqguiy = null;

    /** 产品编号 */
    private String chapbhao = null;

    /** 存款种类 */
    private String cunkzlei = null;

    /** 备注信息 */
    private String beizhuxx = null;

    /** 代理人姓名 */
    private String dailxinm = null;

    /** 代理人证件类型 */
    private String dailzjlx = null;

    /** 代理人证件号码 */
    private String dailzjho = null;

    /** 代理人证件有效期 */
    private String dlrzjyxq = null;

    /** 余额字段名称 */
    private String yezdminc = null;

    /** 余额与总账同步标志 */
    private String yezztbbz = null;

    /** 对方金融机构代码 */
    private String duifjgdm = null;

    /** 对方金融机构名称 */
    private String duifjgmc = null;

    /** 现转标志 */
    private String xianzzbz = null;

    /** 账户名称 */
    private String zhhuzwmc = null;

    /** 明细序号 */
    private String mxixuhao = null;

    /** 被冲正标志 */
    private String bchongbz = null;

    /** 实际子账户序号 */
    private String sjzhhxho = null;

    /** 交易渠道 */
    private String qdaoleix = null;

    /** 是否标志 */
    private String shifoubz = null;

    /** 对方子账户序号 */
    private String dfzhhxuh = null;

    /** 虚实户标志 */
    private String xushihbz = null;

    /** 涉密标志 */
    private String shmibzhi = null;

    /** 交易金额 */
    private String jiaoyije = null;

    /** 负债产品类型 */
    private String fzcpleix = null;

    /** 客户号 */
    private String kehuhaoo = null;

    /** 客户账户名称 */
    private String kehuzhmc = null;

    /** 对方账号类型 */
    private String duifzhlx = null;

    /** 对方所在地区 */
    private String duifszdq = null;

    /** 对方金融机构国家 */
    private String dfjrjggj = null;

    /** 是否本行账号 */
    private String sfbhzhao = null;

    /** 附言 */
    private String tfrmtinf = null;

    /** 全局流水 */
    private String quanjuls = null;

    /** 无纸化标志 */
    private String paperlessflag = null;

    /** 影像批次号 */
    private String noticebatchno = null;

	/**
	 * @return 客户账号
	 */
	public String getKehuzhao() {
		return this.kehuzhao;
	}

	/**
	 * @param 客户账号
	 */
	public void setKehuzhao(String kehuzhao) {
		this.kehuzhao = kehuzhao;
	}

	/**
	 * @return 账户序号
	 */
	public String getZhaoxhao() {
		return this.zhaoxhao;
	}

	/**
	 * @param 账户序号
	 */
	public void setZhaoxhao(String zhaoxhao) {
		this.zhaoxhao = zhaoxhao;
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
	 * @return 借方发生额
	 */
	public String getJffashee() {
		return this.jffashee;
	}

	/**
	 * @param 借方发生额
	 */
	public void setJffashee(String jffashee) {
		this.jffashee = jffashee;
	}

	/**
	 * @return 贷方发生额
	 */
	public String getDffashee() {
		return this.dffashee;
	}

	/**
	 * @param 贷方发生额
	 */
	public void setDffashee(String dffashee) {
		this.dffashee = dffashee;
	}

	/**
	 * @return 账户余额
	 */
	public String getZhanghye() {
		return this.zhanghye;
	}

	/**
	 * @param 账户余额
	 */
	public void setZhanghye(String zhanghye) {
		this.zhanghye = zhanghye;
	}

	/**
	 * @return 借贷标志
	 */
	public String getJiedaibz() {
		return this.jiedaibz;
	}

	/**
	 * @param 借贷标志
	 */
	public void setJiedaibz(String jiedaibz) {
		this.jiedaibz = jiedaibz;
	}

	/**
	 * @return 冲正标志
	 */
	public String getChongzbz() {
		return this.chongzbz;
	}

	/**
	 * @param 冲正标志
	 */
	public void setChongzbz(String chongzbz) {
		this.chongzbz = chongzbz;
	}

	/**
	 * @return 凭证种类
	 */
	public String getPngzzlei() {
		return this.pngzzlei;
	}

	/**
	 * @param 凭证种类
	 */
	public void setPngzzlei(String pngzzlei) {
		this.pngzzlei = pngzzlei;
	}

	/**
	 * @return 凭证批号
	 */
	public String getPngzphao() {
		return this.pngzphao;
	}

	/**
	 * @param 凭证批号
	 */
	public void setPngzphao(String pngzphao) {
		this.pngzphao = pngzphao;
	}

	/**
	 * @return 凭证序号
	 */
	public String getPngzxhao() {
		return this.pngzxhao;
	}

	/**
	 * @param 凭证序号
	 */
	public void setPngzxhao(String pngzxhao) {
		this.pngzxhao = pngzxhao;
	}

	/**
	 * @return 摘要代码
	 */
	public String getZhaiyodm() {
		return this.zhaiyodm;
	}

	/**
	 * @param 摘要代码
	 */
	public void setZhaiyodm(String zhaiyodm) {
		this.zhaiyodm = zhaiyodm;
	}

	/**
	 * @return 负债账号
	 */
	public String getZhanghao() {
		return this.zhanghao;
	}

	/**
	 * @param 负债账号
	 */
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}

	/**
	 * @return 产品说明
	 */
	public String getChanpshm() {
		return this.chanpshm;
	}

	/**
	 * @param 产品说明
	 */
	public void setChanpshm(String chanpshm) {
		this.chanpshm = chanpshm;
	}

	/**
	 * @return 对方客户账号
	 */
	public String getDuifkhzh() {
		return this.duifkhzh;
	}

	/**
	 * @param 对方客户账号
	 */
	public void setDuifkhzh(String duifkhzh) {
		this.duifkhzh = duifkhzh;
	}

	/**
	 * @return 对方户名
	 */
	public String getDuifminc() {
		return this.duifminc;
	}

	/**
	 * @param 对方户名
	 */
	public void setDuifminc(String duifminc) {
		this.duifminc = duifminc;
	}

	/**
	 * @return 交易代码
	 */
	public String getJiaoyima() {
		return this.jiaoyima;
	}

	/**
	 * @param 交易代码
	 */
	public void setJiaoyima(String jiaoyima) {
		this.jiaoyima = jiaoyima;
	}

	/**
	 * @return 内部交易码
	 */
	public String getNbjoyima() {
		return this.nbjoyima;
	}

	/**
	 * @param 内部交易码
	 */
	public void setNbjoyima(String nbjoyima) {
		this.nbjoyima = nbjoyima;
	}

	/**
	 * @return 摘要描述
	 */
	public String getZhaiyoms() {
		return this.zhaiyoms;
	}

	/**
	 * @param 摘要描述
	 */
	public void setZhaiyoms(String zhaiyoms) {
		this.zhaiyoms = zhaiyoms;
	}

	/**
	 * @return 柜员代号
	 */
	public String getGuiydaih() {
		return this.guiydaih;
	}

	/**
	 * @param 柜员代号
	 */
	public void setGuiydaih(String guiydaih) {
		this.guiydaih = guiydaih;
	}

	/**
	 * @return 柜员流水号
	 */
	public String getGuiylius() {
		return this.guiylius;
	}

	/**
	 * @param 柜员流水号
	 */
	public void setGuiylius(String guiylius) {
		this.guiylius = guiylius;
	}

	/**
	 * @return 营业机构
	 */
	public String getYingyjig() {
		return this.yingyjig;
	}

	/**
	 * @param 营业机构
	 */
	public void setYingyjig(String yingyjig) {
		this.yingyjig = yingyjig;
	}

	/**
	 * @return 交易时间
	 */
	public String getJiaoyisj() {
		return this.jiaoyisj;
	}

	/**
	 * @param 交易时间
	 */
	public void setJiaoyisj(String jiaoyisj) {
		this.jiaoyisj = jiaoyisj;
	}

	/**
	 * @return 交易时间字符串
	 */
	public String getJysjzifu() {
		return this.jysjzifu;
	}

	/**
	 * @param 交易时间字符串
	 */
	public void setJysjzifu(String jysjzifu) {
		this.jysjzifu = jysjzifu;
	}

	/**
	 * @return 货币代号
	 */
	public String getHuobdaih() {
		return this.huobdaih;
	}

	/**
	 * @param 货币代号
	 */
	public void setHuobdaih(String huobdaih) {
		this.huobdaih = huobdaih;
	}

	/**
	 * @return 账户钞汇标志
	 */
	public String getChaohubz() {
		return this.chaohubz;
	}

	/**
	 * @param 账户钞汇标志
	 */
	public void setChaohubz(String chaohubz) {
		this.chaohubz = chaohubz;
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
	 * @return 产品编号
	 */
	public String getChapbhao() {
		return this.chapbhao;
	}

	/**
	 * @param 产品编号
	 */
	public void setChapbhao(String chapbhao) {
		this.chapbhao = chapbhao;
	}

	/**
	 * @return 存款种类
	 */
	public String getCunkzlei() {
		return this.cunkzlei;
	}

	/**
	 * @param 存款种类
	 */
	public void setCunkzlei(String cunkzlei) {
		this.cunkzlei = cunkzlei;
	}

	/**
	 * @return 备注信息
	 */
	public String getBeizhuxx() {
		return this.beizhuxx;
	}

	/**
	 * @param 备注信息
	 */
	public void setBeizhuxx(String beizhuxx) {
		this.beizhuxx = beizhuxx;
	}

	/**
	 * @return 代理人姓名
	 */
	public String getDailxinm() {
		return this.dailxinm;
	}

	/**
	 * @param 代理人姓名
	 */
	public void setDailxinm(String dailxinm) {
		this.dailxinm = dailxinm;
	}

	/**
	 * @return 代理人证件类型
	 */
	public String getDailzjlx() {
		return this.dailzjlx;
	}

	/**
	 * @param 代理人证件类型
	 */
	public void setDailzjlx(String dailzjlx) {
		this.dailzjlx = dailzjlx;
	}

	/**
	 * @return 代理人证件号码
	 */
	public String getDailzjho() {
		return this.dailzjho;
	}

	/**
	 * @param 代理人证件号码
	 */
	public void setDailzjho(String dailzjho) {
		this.dailzjho = dailzjho;
	}

	/**
	 * @return 代理人证件有效期
	 */
	public String getDlrzjyxq() {
		return this.dlrzjyxq;
	}

	/**
	 * @param 代理人证件有效期
	 */
	public void setDlrzjyxq(String dlrzjyxq) {
		this.dlrzjyxq = dlrzjyxq;
	}

	/**
	 * @return 余额字段名称
	 */
	public String getYezdminc() {
		return this.yezdminc;
	}

	/**
	 * @param 余额字段名称
	 */
	public void setYezdminc(String yezdminc) {
		this.yezdminc = yezdminc;
	}

	/**
	 * @return 余额与总账同步标志
	 */
	public String getYezztbbz() {
		return this.yezztbbz;
	}

	/**
	 * @param 余额与总账同步标志
	 */
	public void setYezztbbz(String yezztbbz) {
		this.yezztbbz = yezztbbz;
	}

	/**
	 * @return 对方金融机构代码
	 */
	public String getDuifjgdm() {
		return this.duifjgdm;
	}

	/**
	 * @param 对方金融机构代码
	 */
	public void setDuifjgdm(String duifjgdm) {
		this.duifjgdm = duifjgdm;
	}

	/**
	 * @return 对方金融机构名称
	 */
	public String getDuifjgmc() {
		return this.duifjgmc;
	}

	/**
	 * @param 对方金融机构名称
	 */
	public void setDuifjgmc(String duifjgmc) {
		this.duifjgmc = duifjgmc;
	}

	/**
	 * @return 现转标志
	 */
	public String getXianzzbz() {
		return this.xianzzbz;
	}

	/**
	 * @param 现转标志
	 */
	public void setXianzzbz(String xianzzbz) {
		this.xianzzbz = xianzzbz;
	}

	/**
	 * @return 账户名称
	 */
	public String getZhhuzwmc() {
		return this.zhhuzwmc;
	}

	/**
	 * @param 账户名称
	 */
	public void setZhhuzwmc(String zhhuzwmc) {
		this.zhhuzwmc = zhhuzwmc;
	}

	/**
	 * @return 明细序号
	 */
	public String getMxixuhao() {
		return this.mxixuhao;
	}

	/**
	 * @param 明细序号
	 */
	public void setMxixuhao(String mxixuhao) {
		this.mxixuhao = mxixuhao;
	}

	/**
	 * @return 被冲正标志
	 */
	public String getBchongbz() {
		return this.bchongbz;
	}

	/**
	 * @param 被冲正标志
	 */
	public void setBchongbz(String bchongbz) {
		this.bchongbz = bchongbz;
	}

	/**
	 * @return 实际子账户序号
	 */
	public String getSjzhhxho() {
		return this.sjzhhxho;
	}

	/**
	 * @param 实际子账户序号
	 */
	public void setSjzhhxho(String sjzhhxho) {
		this.sjzhhxho = sjzhhxho;
	}

	/**
	 * @return 交易渠道
	 */
	public String getQdaoleix() {
		return this.qdaoleix;
	}

	/**
	 * @param 交易渠道
	 */
	public void setQdaoleix(String qdaoleix) {
		this.qdaoleix = qdaoleix;
	}

	/**
	 * @return 是否标志
	 */
	public String getShifoubz() {
		return this.shifoubz;
	}

	/**
	 * @param 是否标志
	 */
	public void setShifoubz(String shifoubz) {
		this.shifoubz = shifoubz;
	}

	/**
	 * @return 对方子账户序号
	 */
	public String getDfzhhxuh() {
		return this.dfzhhxuh;
	}

	/**
	 * @param 对方子账户序号
	 */
	public void setDfzhhxuh(String dfzhhxuh) {
		this.dfzhhxuh = dfzhhxuh;
	}

	/**
	 * @return 虚实户标志
	 */
	public String getXushihbz() {
		return this.xushihbz;
	}

	/**
	 * @param 虚实户标志
	 */
	public void setXushihbz(String xushihbz) {
		this.xushihbz = xushihbz;
	}

	/**
	 * @return 涉密标志
	 */
	public String getShmibzhi() {
		return this.shmibzhi;
	}

	/**
	 * @param 涉密标志
	 */
	public void setShmibzhi(String shmibzhi) {
		this.shmibzhi = shmibzhi;
	}

	/**
	 * @return 交易金额
	 */
	public String getJiaoyije() {
		return this.jiaoyije;
	}

	/**
	 * @param 交易金额
	 */
	public void setJiaoyije(String jiaoyije) {
		this.jiaoyije = jiaoyije;
	}

	/**
	 * @return 负债产品类型
	 */
	public String getFzcpleix() {
		return this.fzcpleix;
	}

	/**
	 * @param 负债产品类型
	 */
	public void setFzcpleix(String fzcpleix) {
		this.fzcpleix = fzcpleix;
	}

	/**
	 * @return 客户号
	 */
	public String getKehuhaoo() {
		return this.kehuhaoo;
	}

	/**
	 * @param 客户号
	 */
	public void setKehuhaoo(String kehuhaoo) {
		this.kehuhaoo = kehuhaoo;
	}

	/**
	 * @return 客户账户名称
	 */
	public String getKehuzhmc() {
		return this.kehuzhmc;
	}

	/**
	 * @param 客户账户名称
	 */
	public void setKehuzhmc(String kehuzhmc) {
		this.kehuzhmc = kehuzhmc;
	}

	/**
	 * @return 对方账号类型
	 */
	public String getDuifzhlx() {
		return this.duifzhlx;
	}

	/**
	 * @param 对方账号类型
	 */
	public void setDuifzhlx(String duifzhlx) {
		this.duifzhlx = duifzhlx;
	}

	/**
	 * @return 对方所在地区
	 */
	public String getDuifszdq() {
		return this.duifszdq;
	}

	/**
	 * @param 对方所在地区
	 */
	public void setDuifszdq(String duifszdq) {
		this.duifszdq = duifszdq;
	}

	/**
	 * @return 对方金融机构国家
	 */
	public String getDfjrjggj() {
		return this.dfjrjggj;
	}

	/**
	 * @param 对方金融机构国家
	 */
	public void setDfjrjggj(String dfjrjggj) {
		this.dfjrjggj = dfjrjggj;
	}

	/**
	 * @return 是否本行账号
	 */
	public String getSfbhzhao() {
		return this.sfbhzhao;
	}

	/**
	 * @param 是否本行账号
	 */
	public void setSfbhzhao(String sfbhzhao) {
		this.sfbhzhao = sfbhzhao;
	}

	/**
	 * @return 附言
	 */
	public String getTfrmtinf() {
		return this.tfrmtinf;
	}

	/**
	 * @param 附言
	 */
	public void setTfrmtinf(String tfrmtinf) {
		this.tfrmtinf = tfrmtinf;
	}

	/**
	 * @return 全局流水
	 */
	public String getQuanjuls() {
		return this.quanjuls;
	}

	/**
	 * @param 全局流水
	 */
	public void setQuanjuls(String quanjuls) {
		this.quanjuls = quanjuls;
	}

	/**
	 * @return 无纸化标志
	 */
	public String getPaperlessflag() {
		return this.paperlessflag;
	}

	/**
	 * @param 无纸化标志
	 */
	public void setPaperlessflag(String paperlessflag) {
		this.paperlessflag = paperlessflag;
	}

	/**
	 * @return 影像批次号
	 */
	public String getNoticebatchno() {
		return this.noticebatchno;
	}

	/**
	 * @param 影像批次号
	 */
	public void setNoticebatchno(String noticebatchno) {
		this.noticebatchno = noticebatchno;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC013000438LstmxxxiRespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC013000438LstmxxxiRespEntityMap = new HashMap<String, Object>();
        // 客户账号
        if (super.isNotEmpty(this.kehuzhao)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("kehuzhao", this.kehuzhao);
        }
        // 账户序号
        if (super.isNotEmpty(this.zhaoxhao)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("zhaoxhao", this.zhaoxhao);
        }
        // 交易日期
        if (super.isNotEmpty(this.jiaoyirq)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("jiaoyirq", this.jiaoyirq);
        }
        // 借方发生额
        if (super.isNotEmpty(this.jffashee)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("jffashee", this.jffashee);
        }
        // 贷方发生额
        if (super.isNotEmpty(this.dffashee)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("dffashee", this.dffashee);
        }
        // 账户余额
        if (super.isNotEmpty(this.zhanghye)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("zhanghye", this.zhanghye);
        }
        // 借贷标志
        if (super.isNotEmpty(this.jiedaibz)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("jiedaibz", this.jiedaibz);
        }
        // 冲正标志
        if (super.isNotEmpty(this.chongzbz)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("chongzbz", this.chongzbz);
        }
        // 凭证种类
        if (super.isNotEmpty(this.pngzzlei)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("pngzzlei", this.pngzzlei);
        }
        // 凭证批号
        if (super.isNotEmpty(this.pngzphao)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("pngzphao", this.pngzphao);
        }
        // 凭证序号
        if (super.isNotEmpty(this.pngzxhao)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("pngzxhao", this.pngzxhao);
        }
        // 摘要代码
        if (super.isNotEmpty(this.zhaiyodm)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("zhaiyodm", this.zhaiyodm);
        }
        // 负债账号
        if (super.isNotEmpty(this.zhanghao)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("zhanghao", this.zhanghao);
        }
        // 产品说明
        if (super.isNotEmpty(this.chanpshm)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("chanpshm", this.chanpshm);
        }
        // 对方客户账号
        if (super.isNotEmpty(this.duifkhzh)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("duifkhzh", this.duifkhzh);
        }
        // 对方户名
        if (super.isNotEmpty(this.duifminc)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("duifminc", this.duifminc);
        }
        // 交易代码
        if (super.isNotEmpty(this.jiaoyima)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("jiaoyima", this.jiaoyima);
        }
        // 内部交易码
        if (super.isNotEmpty(this.nbjoyima)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("nbjoyima", this.nbjoyima);
        }
        // 摘要描述
        if (super.isNotEmpty(this.zhaiyoms)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("zhaiyoms", this.zhaiyoms);
        }
        // 柜员代号
        if (super.isNotEmpty(this.guiydaih)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("guiydaih", this.guiydaih);
        }
        // 柜员流水号
        if (super.isNotEmpty(this.guiylius)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("guiylius", this.guiylius);
        }
        // 营业机构
        if (super.isNotEmpty(this.yingyjig)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("yingyjig", this.yingyjig);
        }
        // 交易时间
        if (super.isNotEmpty(this.jiaoyisj)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("jiaoyisj", this.jiaoyisj);
        }
        // 交易时间字符串
        if (super.isNotEmpty(this.jysjzifu)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("jysjzifu", this.jysjzifu);
        }
        // 货币代号
        if (super.isNotEmpty(this.huobdaih)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("huobdaih", this.huobdaih);
        }
        // 账户钞汇标志
        if (super.isNotEmpty(this.chaohubz)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("chaohubz", this.chaohubz);
        }
        // 授权柜员
        if (super.isNotEmpty(this.shoqguiy)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("shoqguiy", this.shoqguiy);
        }
        // 产品编号
        if (super.isNotEmpty(this.chapbhao)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("chapbhao", this.chapbhao);
        }
        // 存款种类
        if (super.isNotEmpty(this.cunkzlei)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("cunkzlei", this.cunkzlei);
        }
        // 备注信息
        if (super.isNotEmpty(this.beizhuxx)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("beizhuxx", this.beizhuxx);
        }
        // 代理人姓名
        if (super.isNotEmpty(this.dailxinm)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("dailxinm", this.dailxinm);
        }
        // 代理人证件类型
        if (super.isNotEmpty(this.dailzjlx)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("dailzjlx", this.dailzjlx);
        }
        // 代理人证件号码
        if (super.isNotEmpty(this.dailzjho)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("dailzjho", this.dailzjho);
        }
        // 代理人证件有效期
        if (super.isNotEmpty(this.dlrzjyxq)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("dlrzjyxq", this.dlrzjyxq);
        }
        // 余额字段名称
        if (super.isNotEmpty(this.yezdminc)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("yezdminc", this.yezdminc);
        }
        // 余额与总账同步标志
        if (super.isNotEmpty(this.yezztbbz)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("yezztbbz", this.yezztbbz);
        }
        // 对方金融机构代码
        if (super.isNotEmpty(this.duifjgdm)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("duifjgdm", this.duifjgdm);
        }
        // 对方金融机构名称
        if (super.isNotEmpty(this.duifjgmc)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("duifjgmc", this.duifjgmc);
        }
        // 现转标志
        if (super.isNotEmpty(this.xianzzbz)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("xianzzbz", this.xianzzbz);
        }
        // 账户名称
        if (super.isNotEmpty(this.zhhuzwmc)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("zhhuzwmc", this.zhhuzwmc);
        }
        // 明细序号
        if (super.isNotEmpty(this.mxixuhao)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("mxixuhao", this.mxixuhao);
        }
        // 被冲正标志
        if (super.isNotEmpty(this.bchongbz)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("bchongbz", this.bchongbz);
        }
        // 实际子账户序号
        if (super.isNotEmpty(this.sjzhhxho)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("sjzhhxho", this.sjzhhxho);
        }
        // 交易渠道
        if (super.isNotEmpty(this.qdaoleix)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("qdaoleix", this.qdaoleix);
        }
        // 是否标志
        if (super.isNotEmpty(this.shifoubz)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("shifoubz", this.shifoubz);
        }
        // 对方子账户序号
        if (super.isNotEmpty(this.dfzhhxuh)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("dfzhhxuh", this.dfzhhxuh);
        }
        // 虚实户标志
        if (super.isNotEmpty(this.xushihbz)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("xushihbz", this.xushihbz);
        }
        // 涉密标志
        if (super.isNotEmpty(this.shmibzhi)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("shmibzhi", this.shmibzhi);
        }
        // 交易金额
        if (super.isNotEmpty(this.jiaoyije)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("jiaoyije", this.jiaoyije);
        }
        // 负债产品类型
        if (super.isNotEmpty(this.fzcpleix)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("fzcpleix", this.fzcpleix);
        }
        // 客户号
        if (super.isNotEmpty(this.kehuhaoo)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("kehuhaoo", this.kehuhaoo);
        }
        // 客户账户名称
        if (super.isNotEmpty(this.kehuzhmc)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("kehuzhmc", this.kehuzhmc);
        }
        // 对方账号类型
        if (super.isNotEmpty(this.duifzhlx)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("duifzhlx", this.duifzhlx);
        }
        // 对方所在地区
        if (super.isNotEmpty(this.duifszdq)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("duifszdq", this.duifszdq);
        }
        // 对方金融机构国家
        if (super.isNotEmpty(this.dfjrjggj)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("dfjrjggj", this.dfjrjggj);
        }
        // 是否本行账号
        if (super.isNotEmpty(this.sfbhzhao)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("sfbhzhao", this.sfbhzhao);
        }
        // 附言
        if (super.isNotEmpty(this.tfrmtinf)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("tfrmtinf", this.tfrmtinf);
        }
        // 全局流水
        if (super.isNotEmpty(this.quanjuls)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("quanjuls", this.quanjuls);
        }
        // 无纸化标志
        if (super.isNotEmpty(this.paperlessflag)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("paperlessflag", this.paperlessflag);
        }
        // 影像批次号
        if (super.isNotEmpty(this.noticebatchno)) {
            mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.put("noticebatchno", this.noticebatchno);
        }
		return mshopDockEsbBSSC013000438LstmxxxiRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC013000438LstmxxxiRespEntityMap(Map<String, Object> mshopDockEsbBSSC013000438LstmxxxiRespEntityMap) {

        // 客户账号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("kehuzhao"))) {
            this.kehuzhao = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("kehuzhao");
        }

        // 账户序号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhaoxhao"))) {
            this.zhaoxhao = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhaoxhao");
        }

        // 交易日期
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiaoyirq"))) {
            this.jiaoyirq = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiaoyirq");
        }

        // 借方发生额
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jffashee"))) {
            this.jffashee = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jffashee");
        }

        // 贷方发生额
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dffashee"))) {
            this.dffashee = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dffashee");
        }

        // 账户余额
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhanghye"))) {
            this.zhanghye = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhanghye");
        }

        // 借贷标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiedaibz"))) {
            this.jiedaibz = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiedaibz");
        }

        // 冲正标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("chongzbz"))) {
            this.chongzbz = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("chongzbz");
        }

        // 凭证种类
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("pngzzlei"))) {
            this.pngzzlei = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("pngzzlei");
        }

        // 凭证批号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("pngzphao"))) {
            this.pngzphao = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("pngzphao");
        }

        // 凭证序号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("pngzxhao"))) {
            this.pngzxhao = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("pngzxhao");
        }

        // 摘要代码
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhaiyodm"))) {
            this.zhaiyodm = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhaiyodm");
        }

        // 负债账号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhanghao"))) {
            this.zhanghao = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhanghao");
        }

        // 产品说明
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("chanpshm"))) {
            this.chanpshm = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("chanpshm");
        }

        // 对方客户账号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifkhzh"))) {
            this.duifkhzh = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifkhzh");
        }

        // 对方户名
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifminc"))) {
            this.duifminc = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifminc");
        }

        // 交易代码
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiaoyima"))) {
            this.jiaoyima = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiaoyima");
        }

        // 内部交易码
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("nbjoyima"))) {
            this.nbjoyima = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("nbjoyima");
        }

        // 摘要描述
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhaiyoms"))) {
            this.zhaiyoms = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhaiyoms");
        }

        // 柜员代号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("guiydaih"))) {
            this.guiydaih = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("guiydaih");
        }

        // 柜员流水号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("guiylius"))) {
            this.guiylius = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("guiylius");
        }

        // 营业机构
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("yingyjig"))) {
            this.yingyjig = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("yingyjig");
        }

        // 交易时间
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiaoyisj"))) {
            this.jiaoyisj = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiaoyisj");
        }

        // 交易时间字符串
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jysjzifu"))) {
            this.jysjzifu = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jysjzifu");
        }

        // 货币代号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("huobdaih"))) {
            this.huobdaih = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("huobdaih");
        }

        // 账户钞汇标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("chaohubz"))) {
            this.chaohubz = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("chaohubz");
        }

        // 授权柜员
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("shoqguiy"))) {
            this.shoqguiy = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("shoqguiy");
        }

        // 产品编号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("chapbhao"))) {
            this.chapbhao = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("chapbhao");
        }

        // 存款种类
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("cunkzlei"))) {
            this.cunkzlei = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("cunkzlei");
        }

        // 备注信息
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("beizhuxx"))) {
            this.beizhuxx = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("beizhuxx");
        }

        // 代理人姓名
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dailxinm"))) {
            this.dailxinm = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dailxinm");
        }

        // 代理人证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dailzjlx"))) {
            this.dailzjlx = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dailzjlx");
        }

        // 代理人证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dailzjho"))) {
            this.dailzjho = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dailzjho");
        }

        // 代理人证件有效期
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dlrzjyxq"))) {
            this.dlrzjyxq = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dlrzjyxq");
        }

        // 余额字段名称
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("yezdminc"))) {
            this.yezdminc = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("yezdminc");
        }

        // 余额与总账同步标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("yezztbbz"))) {
            this.yezztbbz = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("yezztbbz");
        }

        // 对方金融机构代码
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifjgdm"))) {
            this.duifjgdm = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifjgdm");
        }

        // 对方金融机构名称
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifjgmc"))) {
            this.duifjgmc = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifjgmc");
        }

        // 现转标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("xianzzbz"))) {
            this.xianzzbz = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("xianzzbz");
        }

        // 账户名称
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhhuzwmc"))) {
            this.zhhuzwmc = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("zhhuzwmc");
        }

        // 明细序号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("mxixuhao"))) {
            this.mxixuhao = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("mxixuhao");
        }

        // 被冲正标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("bchongbz"))) {
            this.bchongbz = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("bchongbz");
        }

        // 实际子账户序号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("sjzhhxho"))) {
            this.sjzhhxho = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("sjzhhxho");
        }

        // 交易渠道
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("qdaoleix"))) {
            this.qdaoleix = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("qdaoleix");
        }

        // 是否标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("shifoubz"))) {
            this.shifoubz = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("shifoubz");
        }

        // 对方子账户序号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dfzhhxuh"))) {
            this.dfzhhxuh = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dfzhhxuh");
        }

        // 虚实户标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("xushihbz"))) {
            this.xushihbz = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("xushihbz");
        }

        // 涉密标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("shmibzhi"))) {
            this.shmibzhi = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("shmibzhi");
        }

        // 交易金额
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiaoyije"))) {
            this.jiaoyije = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("jiaoyije");
        }

        // 负债产品类型
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("fzcpleix"))) {
            this.fzcpleix = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("fzcpleix");
        }

        // 客户号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("kehuhaoo"))) {
            this.kehuhaoo = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("kehuhaoo");
        }

        // 客户账户名称
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("kehuzhmc"))) {
            this.kehuzhmc = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("kehuzhmc");
        }

        // 对方账号类型
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifzhlx"))) {
            this.duifzhlx = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifzhlx");
        }

        // 对方所在地区
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifszdq"))) {
            this.duifszdq = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("duifszdq");
        }

        // 对方金融机构国家
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dfjrjggj"))) {
            this.dfjrjggj = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("dfjrjggj");
        }

        // 是否本行账号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("sfbhzhao"))) {
            this.sfbhzhao = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("sfbhzhao");
        }

        // 附言
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("tfrmtinf"))) {
            this.tfrmtinf = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("tfrmtinf");
        }

        // 全局流水
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("quanjuls"))) {
            this.quanjuls = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("quanjuls");
        }

        // 无纸化标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("paperlessflag"))) {
            this.paperlessflag = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("paperlessflag");
        }

        // 影像批次号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("noticebatchno"))) {
            this.noticebatchno = (String) mshopDockEsbBSSC013000438LstmxxxiRespEntityMap.get("noticebatchno");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC013000438LstmxxxiRespEntity(MshopDockEsbBSSC013000438LstmxxxiRespEntity mshopDockEsbBSSC013000438LstmxxxiRespEntity) {

        // 客户账号
        this.kehuzhao = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getKehuzhao();

        // 账户序号
        this.zhaoxhao = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getZhaoxhao();

        // 交易日期
        this.jiaoyirq = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getJiaoyirq();

        // 借方发生额
        this.jffashee = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getJffashee();

        // 贷方发生额
        this.dffashee = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDffashee();

        // 账户余额
        this.zhanghye = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getZhanghye();

        // 借贷标志
        this.jiedaibz = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getJiedaibz();

        // 冲正标志
        this.chongzbz = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getChongzbz();

        // 凭证种类
        this.pngzzlei = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getPngzzlei();

        // 凭证批号
        this.pngzphao = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getPngzphao();

        // 凭证序号
        this.pngzxhao = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getPngzxhao();

        // 摘要代码
        this.zhaiyodm = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getZhaiyodm();

        // 负债账号
        this.zhanghao = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getZhanghao();

        // 产品说明
        this.chanpshm = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getChanpshm();

        // 对方客户账号
        this.duifkhzh = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDuifkhzh();

        // 对方户名
        this.duifminc = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDuifminc();

        // 交易代码
        this.jiaoyima = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getJiaoyima();

        // 内部交易码
        this.nbjoyima = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getNbjoyima();

        // 摘要描述
        this.zhaiyoms = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getZhaiyoms();

        // 柜员代号
        this.guiydaih = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getGuiydaih();

        // 柜员流水号
        this.guiylius = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getGuiylius();

        // 营业机构
        this.yingyjig = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getYingyjig();

        // 交易时间
        this.jiaoyisj = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getJiaoyisj();

        // 交易时间字符串
        this.jysjzifu = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getJysjzifu();

        // 货币代号
        this.huobdaih = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getHuobdaih();

        // 账户钞汇标志
        this.chaohubz = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getChaohubz();

        // 授权柜员
        this.shoqguiy = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getShoqguiy();

        // 产品编号
        this.chapbhao = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getChapbhao();

        // 存款种类
        this.cunkzlei = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getCunkzlei();

        // 备注信息
        this.beizhuxx = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getBeizhuxx();

        // 代理人姓名
        this.dailxinm = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDailxinm();

        // 代理人证件类型
        this.dailzjlx = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDailzjlx();

        // 代理人证件号码
        this.dailzjho = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDailzjho();

        // 代理人证件有效期
        this.dlrzjyxq = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDlrzjyxq();

        // 余额字段名称
        this.yezdminc = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getYezdminc();

        // 余额与总账同步标志
        this.yezztbbz = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getYezztbbz();

        // 对方金融机构代码
        this.duifjgdm = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDuifjgdm();

        // 对方金融机构名称
        this.duifjgmc = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDuifjgmc();

        // 现转标志
        this.xianzzbz = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getXianzzbz();

        // 账户名称
        this.zhhuzwmc = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getZhhuzwmc();

        // 明细序号
        this.mxixuhao = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getMxixuhao();

        // 被冲正标志
        this.bchongbz = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getBchongbz();

        // 实际子账户序号
        this.sjzhhxho = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getSjzhhxho();

        // 交易渠道
        this.qdaoleix = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getQdaoleix();

        // 是否标志
        this.shifoubz = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getShifoubz();

        // 对方子账户序号
        this.dfzhhxuh = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDfzhhxuh();

        // 虚实户标志
        this.xushihbz = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getXushihbz();

        // 涉密标志
        this.shmibzhi = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getShmibzhi();

        // 交易金额
        this.jiaoyije = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getJiaoyije();

        // 负债产品类型
        this.fzcpleix = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getFzcpleix();

        // 客户号
        this.kehuhaoo = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getKehuhaoo();

        // 客户账户名称
        this.kehuzhmc = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getKehuzhmc();

        // 对方账号类型
        this.duifzhlx = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDuifzhlx();

        // 对方所在地区
        this.duifszdq = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDuifszdq();

        // 对方金融机构国家
        this.dfjrjggj = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getDfjrjggj();

        // 是否本行账号
        this.sfbhzhao = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getSfbhzhao();

        // 附言
        this.tfrmtinf = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getTfrmtinf();

        // 全局流水
        this.quanjuls = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getQuanjuls();

        // 无纸化标志
        this.paperlessflag = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getPaperlessflag();

        // 影像批次号
        this.noticebatchno = mshopDockEsbBSSC013000438LstmxxxiRespEntity.getNoticebatchno();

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
        if (super.isNotEmpty(this.kehuzhao) && this.kehuzhao.length() > 35) {
            super.setMessage("该请求参数kehuzhao:[" + this.kehuzhao + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhaoxhao) && this.zhaoxhao.length() > 10) {
            super.setMessage("该请求参数zhaoxhao:[" + this.zhaoxhao + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyirq) && this.jiaoyirq.length() > 8) {
            super.setMessage("该请求参数jiaoyirq:[" + this.jiaoyirq + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.jffashee) && this.jffashee.length() > 20) {
            super.setMessage("该请求参数jffashee:[" + this.jffashee + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.dffashee) && this.dffashee.length() > 20) {
            super.setMessage("该请求参数dffashee:[" + this.dffashee + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhanghye) && this.zhanghye.length() > 24) {
            super.setMessage("该请求参数zhanghye:[" + this.zhanghye + "]超过规定最大长度（24位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiedaibz) && this.jiedaibz.length() > 1) {
            super.setMessage("该请求参数jiedaibz:[" + this.jiedaibz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.chongzbz) && this.chongzbz.length() > 1) {
            super.setMessage("该请求参数chongzbz:[" + this.chongzbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.pngzzlei) && this.pngzzlei.length() > 3) {
            super.setMessage("该请求参数pngzzlei:[" + this.pngzzlei + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.pngzphao) && this.pngzphao.length() > 10) {
            super.setMessage("该请求参数pngzphao:[" + this.pngzphao + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.pngzxhao) && this.pngzxhao.length() > 20) {
            super.setMessage("该请求参数pngzxhao:[" + this.pngzxhao + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhaiyodm) && this.zhaiyodm.length() > 10) {
            super.setMessage("该请求参数zhaiyodm:[" + this.zhaiyodm + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhanghao) && this.zhanghao.length() > 40) {
            super.setMessage("该请求参数zhanghao:[" + this.zhanghao + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.chanpshm) && this.chanpshm.length() > 500) {
            super.setMessage("该请求参数chanpshm:[" + this.chanpshm + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.duifkhzh) && this.duifkhzh.length() > 35) {
            super.setMessage("该请求参数duifkhzh:[" + this.duifkhzh + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.duifminc) && this.duifminc.length() > 500) {
            super.setMessage("该请求参数duifminc:[" + this.duifminc + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyima) && this.jiaoyima.length() > 20) {
            super.setMessage("该请求参数jiaoyima:[" + this.jiaoyima + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.nbjoyima) && this.nbjoyima.length() > 20) {
            super.setMessage("该请求参数nbjoyima:[" + this.nbjoyima + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhaiyoms) && this.zhaiyoms.length() > 150) {
            super.setMessage("该请求参数zhaiyoms:[" + this.zhaiyoms + "]超过规定最大长度（150位）！");
            return false;
        }
        if (super.isNotEmpty(this.guiydaih) && this.guiydaih.length() > 8) {
            super.setMessage("该请求参数guiydaih:[" + this.guiydaih + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.guiylius) && this.guiylius.length() > 32) {
            super.setMessage("该请求参数guiylius:[" + this.guiylius + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.yingyjig) && this.yingyjig.length() > 12) {
            super.setMessage("该请求参数yingyjig:[" + this.yingyjig + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyisj) && this.jiaoyisj.length() > 10) {
            super.setMessage("该请求参数jiaoyisj:[" + this.jiaoyisj + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.jysjzifu) && this.jysjzifu.length() > 16) {
            super.setMessage("该请求参数jysjzifu:[" + this.jysjzifu + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.huobdaih) && this.huobdaih.length() > 3) {
            super.setMessage("该请求参数huobdaih:[" + this.huobdaih + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.chaohubz) && this.chaohubz.length() > 1) {
            super.setMessage("该请求参数chaohubz:[" + this.chaohubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqguiy) && this.shoqguiy.length() > 8) {
            super.setMessage("该请求参数shoqguiy:[" + this.shoqguiy + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.chapbhao) && this.chapbhao.length() > 10) {
            super.setMessage("该请求参数chapbhao:[" + this.chapbhao + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.cunkzlei) && this.cunkzlei.length() > 2) {
            super.setMessage("该请求参数cunkzlei:[" + this.cunkzlei + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.beizhuxx) && this.beizhuxx.length() > 500) {
            super.setMessage("该请求参数beizhuxx:[" + this.beizhuxx + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailxinm) && this.dailxinm.length() > 500) {
            super.setMessage("该请求参数dailxinm:[" + this.dailxinm + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailzjlx) && this.dailzjlx.length() > 6) {
            super.setMessage("该请求参数dailzjlx:[" + this.dailzjlx + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailzjho) && this.dailzjho.length() > 80) {
            super.setMessage("该请求参数dailzjho:[" + this.dailzjho + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.dlrzjyxq) && this.dlrzjyxq.length() > 8) {
            super.setMessage("该请求参数dlrzjyxq:[" + this.dlrzjyxq + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.yezdminc) && this.yezdminc.length() > 32) {
            super.setMessage("该请求参数yezdminc:[" + this.yezdminc + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.yezztbbz) && this.yezztbbz.length() > 1) {
            super.setMessage("该请求参数yezztbbz:[" + this.yezztbbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.duifjgdm) && this.duifjgdm.length() > 40) {
            super.setMessage("该请求参数duifjgdm:[" + this.duifjgdm + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.duifjgmc) && this.duifjgmc.length() > 200) {
            super.setMessage("该请求参数duifjgmc:[" + this.duifjgmc + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.xianzzbz) && this.xianzzbz.length() > 1) {
            super.setMessage("该请求参数xianzzbz:[" + this.xianzzbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhuzwmc) && this.zhhuzwmc.length() > 500) {
            super.setMessage("该请求参数zhhuzwmc:[" + this.zhhuzwmc + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.mxixuhao) && this.mxixuhao.length() > 30) {
            super.setMessage("该请求参数mxixuhao:[" + this.mxixuhao + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.bchongbz) && this.bchongbz.length() > 1) {
            super.setMessage("该请求参数bchongbz:[" + this.bchongbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.sjzhhxho) && this.sjzhhxho.length() > 10) {
            super.setMessage("该请求参数sjzhhxho:[" + this.sjzhhxho + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.qdaoleix) && this.qdaoleix.length() > 9) {
            super.setMessage("该请求参数qdaoleix:[" + this.qdaoleix + "]超过规定最大长度（9位）！");
            return false;
        }
        if (super.isNotEmpty(this.shifoubz) && this.shifoubz.length() > 1) {
            super.setMessage("该请求参数shifoubz:[" + this.shifoubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.dfzhhxuh) && this.dfzhhxuh.length() > 30) {
            super.setMessage("该请求参数dfzhhxuh:[" + this.dfzhhxuh + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.xushihbz) && this.xushihbz.length() > 1) {
            super.setMessage("该请求参数xushihbz:[" + this.xushihbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shmibzhi) && this.shmibzhi.length() > 1) {
            super.setMessage("该请求参数shmibzhi:[" + this.shmibzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyije) && this.jiaoyije.length() > 20) {
            super.setMessage("该请求参数jiaoyije:[" + this.jiaoyije + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.fzcpleix) && this.fzcpleix.length() > 1) {
            super.setMessage("该请求参数fzcpleix:[" + this.fzcpleix + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuhaoo) && this.kehuhaoo.length() > 16) {
            super.setMessage("该请求参数kehuhaoo:[" + this.kehuhaoo + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuzhmc) && this.kehuzhmc.length() > 500) {
            super.setMessage("该请求参数kehuzhmc:[" + this.kehuzhmc + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.duifzhlx) && this.duifzhlx.length() > 1) {
            super.setMessage("该请求参数duifzhlx:[" + this.duifzhlx + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.duifszdq) && this.duifszdq.length() > 10) {
            super.setMessage("该请求参数duifszdq:[" + this.duifszdq + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.dfjrjggj) && this.dfjrjggj.length() > 10) {
            super.setMessage("该请求参数dfjrjggj:[" + this.dfjrjggj + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.sfbhzhao) && this.sfbhzhao.length() > 1) {
            super.setMessage("该请求参数sfbhzhao:[" + this.sfbhzhao + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.tfrmtinf) && this.tfrmtinf.length() > 500) {
            super.setMessage("该请求参数tfrmtinf:[" + this.tfrmtinf + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.quanjuls) && this.quanjuls.length() > 32) {
            super.setMessage("该请求参数quanjuls:[" + this.quanjuls + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.paperlessflag) && this.paperlessflag.length() > 1) {
            super.setMessage("该请求参数paperlessflag:[" + this.paperlessflag + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.noticebatchno) && this.noticebatchno.length() > 50) {
            super.setMessage("该请求参数noticebatchno:[" + this.noticebatchno + "]超过规定最大长度（50位）！");
            return false;
        }
		return true;
	}

}
