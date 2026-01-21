package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--账户明细信息--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023000507-账户信息查询V2.8.xlsx
 */
public class MshopDockEsbCBSC023000507LstminxiRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户账号 */
    private String kehuzhao = null;

    /** 子账户序号 */
    private String zhhaoxuh = null;

    /** 负债账号 */
    private String zhanghao = null;

    /** 客户号 */
    private String kehuhaoo = null;

    /** 开户机构 */
    private String kaihjigo = null;

    /** 货币代号 */
    private String huobdaih = null;

    /** 存期 */
    private String cunqiiii = null;

    /** 余额方向 */
    private String yuefangx = null;

    /** 账户余额 */
    private String zhanghye = new String("0.00");

    /** 账户钞汇标志 */
    private String chaohubz = null;

    /** 上日账户余额 */
    private String shrizhye = new String("0.00");

    /** 冻结金额 */
    private String donjjine = new String("0.00");

    /** 利率 */
    private String lilvlilv = new String("0.00");

    /** 开户日期 */
    private String kaihriqi = null;

    /** 开户机构名称 */
    private String kaihujgm = null;

    /** 存款种类 */
    private String cunkzlei = null;

    /** 起息日期 */
    private String qixiriqi = null;

    /** 到期日期 */
    private String doqiriqi = null;

    /** 日均余额 */
    private String rijunyue = new String("0.00");

    /** 账户分类代码1 */
    private String zhufldm1 = null;

    /** 产品编号 */
    private String chapbhao = null;

    /** 负债产品类型 */
    private String fzcpleix = null;

    /** 账户状态 */
    private String zhhuztai = null;

    /** 账户分类代码2 */
    private String zhufldm2 = null;

    /** 账户有效期 */
    private String youxriqi = null;

    /** 余额最近更新日期 */
    private String yegxriqi = null;

    /** 首次存入日期 */
    private String sccrriqi = null;

    /** 上次业务日期 */
    private String scywriqi = null;

    /** 上次代收付日期 */
    private String scsfriqi = null;

    /** 账户限制标志 */
    private String zhhuxzbz = null;

    /** 转存方式 */
    private String zhcunfsh = null;

    /** 账户开户柜员 */
    private String kaihguiy = null;

    /** 账户销户机构 */
    private String xiohjigo = null;

    /** 账户销户日期 */
    private String xiohriqi = null;

    /** 账户销户柜员 */
    private String xiohguiy = null;

    /** 开户金额 */
    private String kaihjine = null;

    /** 最小留存余额 */
    private String zuixlcye = null;

    /** 本/息转入账号 */
    private String bjlxzrzh = null;

    /** 计息标志 */
    private String jixibioz = null;

    /** 账户属性 */
    private String zhshuxin = null;

    /** 可用余额 */
    private String keyongye = null;

    /** 支取间隔 */
    private String zhiqjnge = null;

    /** 自贸区账户标志 */
    private String zmqzhubz = null;

    /** 自贸区账户类型 */
    private String zmswiflx = null;

    /** 托管类账户标志 */
    private String tglzhubz = null;

    /** 托管账户类型 */
    private String tuogzhlx = null;

    /** 备付金账户标志 */
    private String bfujzhbz = null;

    /** 备付金账户类型 */
    private String bfjzhhlx = null;

    /** 财政账户标志 */
    private String czzhhubz = null;

    /** 财政存款账户类型 */
    private String czckzhlx = null;

    /** 核准备案标志 */
    private String hzbabzhi = null;

    /** 可用额度 */
    private String keyonedu = null;

    /** 开户渠道 */
    private String kaihuqud = null;

    /** 备用字段1 */
    private String beiyzd01 = null;

    /** 备用字段2 */
    private String beiyzd02 = null;

    /** 备用字段3 */
    private String beiyzd03 = null;

    /** 备用余额01 */
    private String beiyye01 = null;

    /** 备用余额02 */
    private String beiyye02 = null;

    /** 备用余额03 */
    private String beiyye03 = null;

    /** 账务机构 */
    private String zhwujigo = null;

    /** 现金管理签约标志 */
    private String xjglqybz = null;

    /** 保证金存款标志 */
    private String bzhjckbz = null;

    /** 控制金额 */
    private String konzjine = null;

    /** 账户名称 */
    private String zhhuzwmc = null;

    /** 账户金额冻结标志 */
    private String zhjedjbz = null;

    /** 账户封闭冻结标志 */
    private String zhfbdjbz = null;

    /** 账户只收不付标志 */
    private String zhzsbfbz = null;

    /** 账户只付不收标志 */
    private String zhzfbsbz = null;

    /** 外管账户性质 */
    private String waigzhxz = null;

    /** 结算账户标志 */
    private String jieszhbz = null;

    /** 开户流水 */
    private String kahulius = null;

    /** 统计代码 */
    private String tongjdam = null;

    /** 余额总账同步标志 */
    private String yezztbbz = null;

    /** 卡等级 */
    private String kadengji = null;

    /** 是否有折标志 */
    private String sfyzbzhi = null;

    /** 机构名称 */
    private String jigoumch = null;

    /** 机构简称 */
    private String jigoujch = null;

    /** 联系人地址 */
    private String slflxdiz = null;

    /** 智能存款标志 */
    private String znegckbz = null;

    /** 法人代码 */
    private String farendma = null;

    /** 产品说明 */
    private String chanpshm = null;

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
	 * @return 子账户序号
	 */
	public String getZhhaoxuh() {
		return this.zhhaoxuh;
	}

	/**
	 * @param 子账户序号
	 */
	public void setZhhaoxuh(String zhhaoxuh) {
		this.zhhaoxuh = zhhaoxuh;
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
	 * @return 开户机构
	 */
	public String getKaihjigo() {
		return this.kaihjigo;
	}

	/**
	 * @param 开户机构
	 */
	public void setKaihjigo(String kaihjigo) {
		this.kaihjigo = kaihjigo;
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
	 * @return 存期
	 */
	public String getCunqiiii() {
		return this.cunqiiii;
	}

	/**
	 * @param 存期
	 */
	public void setCunqiiii(String cunqiiii) {
		this.cunqiiii = cunqiiii;
	}

	/**
	 * @return 余额方向
	 */
	public String getYuefangx() {
		return this.yuefangx;
	}

	/**
	 * @param 余额方向
	 */
	public void setYuefangx(String yuefangx) {
		this.yuefangx = yuefangx;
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
	 * @return 上日账户余额
	 */
	public String getShrizhye() {
		return this.shrizhye;
	}

	/**
	 * @param 上日账户余额
	 */
	public void setShrizhye(String shrizhye) {
		this.shrizhye = shrizhye;
	}

	/**
	 * @return 冻结金额
	 */
	public String getDonjjine() {
		return this.donjjine;
	}

	/**
	 * @param 冻结金额
	 */
	public void setDonjjine(String donjjine) {
		this.donjjine = donjjine;
	}

	/**
	 * @return 利率
	 */
	public String getLilvlilv() {
		return this.lilvlilv;
	}

	/**
	 * @param 利率
	 */
	public void setLilvlilv(String lilvlilv) {
		this.lilvlilv = lilvlilv;
	}

	/**
	 * @return 开户日期
	 */
	public String getKaihriqi() {
		return this.kaihriqi;
	}

	/**
	 * @param 开户日期
	 */
	public void setKaihriqi(String kaihriqi) {
		this.kaihriqi = kaihriqi;
	}

	/**
	 * @return 开户机构名称
	 */
	public String getKaihujgm() {
		return this.kaihujgm;
	}

	/**
	 * @param 开户机构名称
	 */
	public void setKaihujgm(String kaihujgm) {
		this.kaihujgm = kaihujgm;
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
	 * @return 起息日期
	 */
	public String getQixiriqi() {
		return this.qixiriqi;
	}

	/**
	 * @param 起息日期
	 */
	public void setQixiriqi(String qixiriqi) {
		this.qixiriqi = qixiriqi;
	}

	/**
	 * @return 到期日期
	 */
	public String getDoqiriqi() {
		return this.doqiriqi;
	}

	/**
	 * @param 到期日期
	 */
	public void setDoqiriqi(String doqiriqi) {
		this.doqiriqi = doqiriqi;
	}

	/**
	 * @return 日均余额
	 */
	public String getRijunyue() {
		return this.rijunyue;
	}

	/**
	 * @param 日均余额
	 */
	public void setRijunyue(String rijunyue) {
		this.rijunyue = rijunyue;
	}

	/**
	 * @return 账户分类代码1
	 */
	public String getZhufldm1() {
		return this.zhufldm1;
	}

	/**
	 * @param 账户分类代码1
	 */
	public void setZhufldm1(String zhufldm1) {
		this.zhufldm1 = zhufldm1;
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
	 * @return 账户状态
	 */
	public String getZhhuztai() {
		return this.zhhuztai;
	}

	/**
	 * @param 账户状态
	 */
	public void setZhhuztai(String zhhuztai) {
		this.zhhuztai = zhhuztai;
	}

	/**
	 * @return 账户分类代码2
	 */
	public String getZhufldm2() {
		return this.zhufldm2;
	}

	/**
	 * @param 账户分类代码2
	 */
	public void setZhufldm2(String zhufldm2) {
		this.zhufldm2 = zhufldm2;
	}

	/**
	 * @return 账户有效期
	 */
	public String getYouxriqi() {
		return this.youxriqi;
	}

	/**
	 * @param 账户有效期
	 */
	public void setYouxriqi(String youxriqi) {
		this.youxriqi = youxriqi;
	}

	/**
	 * @return 余额最近更新日期
	 */
	public String getYegxriqi() {
		return this.yegxriqi;
	}

	/**
	 * @param 余额最近更新日期
	 */
	public void setYegxriqi(String yegxriqi) {
		this.yegxriqi = yegxriqi;
	}

	/**
	 * @return 首次存入日期
	 */
	public String getSccrriqi() {
		return this.sccrriqi;
	}

	/**
	 * @param 首次存入日期
	 */
	public void setSccrriqi(String sccrriqi) {
		this.sccrriqi = sccrriqi;
	}

	/**
	 * @return 上次业务日期
	 */
	public String getScywriqi() {
		return this.scywriqi;
	}

	/**
	 * @param 上次业务日期
	 */
	public void setScywriqi(String scywriqi) {
		this.scywriqi = scywriqi;
	}

	/**
	 * @return 上次代收付日期
	 */
	public String getScsfriqi() {
		return this.scsfriqi;
	}

	/**
	 * @param 上次代收付日期
	 */
	public void setScsfriqi(String scsfriqi) {
		this.scsfriqi = scsfriqi;
	}

	/**
	 * @return 账户限制标志
	 */
	public String getZhhuxzbz() {
		return this.zhhuxzbz;
	}

	/**
	 * @param 账户限制标志
	 */
	public void setZhhuxzbz(String zhhuxzbz) {
		this.zhhuxzbz = zhhuxzbz;
	}

	/**
	 * @return 转存方式
	 */
	public String getZhcunfsh() {
		return this.zhcunfsh;
	}

	/**
	 * @param 转存方式
	 */
	public void setZhcunfsh(String zhcunfsh) {
		this.zhcunfsh = zhcunfsh;
	}

	/**
	 * @return 账户开户柜员
	 */
	public String getKaihguiy() {
		return this.kaihguiy;
	}

	/**
	 * @param 账户开户柜员
	 */
	public void setKaihguiy(String kaihguiy) {
		this.kaihguiy = kaihguiy;
	}

	/**
	 * @return 账户销户机构
	 */
	public String getXiohjigo() {
		return this.xiohjigo;
	}

	/**
	 * @param 账户销户机构
	 */
	public void setXiohjigo(String xiohjigo) {
		this.xiohjigo = xiohjigo;
	}

	/**
	 * @return 账户销户日期
	 */
	public String getXiohriqi() {
		return this.xiohriqi;
	}

	/**
	 * @param 账户销户日期
	 */
	public void setXiohriqi(String xiohriqi) {
		this.xiohriqi = xiohriqi;
	}

	/**
	 * @return 账户销户柜员
	 */
	public String getXiohguiy() {
		return this.xiohguiy;
	}

	/**
	 * @param 账户销户柜员
	 */
	public void setXiohguiy(String xiohguiy) {
		this.xiohguiy = xiohguiy;
	}

	/**
	 * @return 开户金额
	 */
	public String getKaihjine() {
		return this.kaihjine;
	}

	/**
	 * @param 开户金额
	 */
	public void setKaihjine(String kaihjine) {
		this.kaihjine = kaihjine;
	}

	/**
	 * @return 最小留存余额
	 */
	public String getZuixlcye() {
		return this.zuixlcye;
	}

	/**
	 * @param 最小留存余额
	 */
	public void setZuixlcye(String zuixlcye) {
		this.zuixlcye = zuixlcye;
	}

	/**
	 * @return 本/息转入账号
	 */
	public String getBjlxzrzh() {
		return this.bjlxzrzh;
	}

	/**
	 * @param 本/息转入账号
	 */
	public void setBjlxzrzh(String bjlxzrzh) {
		this.bjlxzrzh = bjlxzrzh;
	}

	/**
	 * @return 计息标志
	 */
	public String getJixibioz() {
		return this.jixibioz;
	}

	/**
	 * @param 计息标志
	 */
	public void setJixibioz(String jixibioz) {
		this.jixibioz = jixibioz;
	}

	/**
	 * @return 账户属性
	 */
	public String getZhshuxin() {
		return this.zhshuxin;
	}

	/**
	 * @param 账户属性
	 */
	public void setZhshuxin(String zhshuxin) {
		this.zhshuxin = zhshuxin;
	}

	/**
	 * @return 可用余额
	 */
	public String getKeyongye() {
		return this.keyongye;
	}

	/**
	 * @param 可用余额
	 */
	public void setKeyongye(String keyongye) {
		this.keyongye = keyongye;
	}

	/**
	 * @return 支取间隔
	 */
	public String getZhiqjnge() {
		return this.zhiqjnge;
	}

	/**
	 * @param 支取间隔
	 */
	public void setZhiqjnge(String zhiqjnge) {
		this.zhiqjnge = zhiqjnge;
	}

	/**
	 * @return 自贸区账户标志
	 */
	public String getZmqzhubz() {
		return this.zmqzhubz;
	}

	/**
	 * @param 自贸区账户标志
	 */
	public void setZmqzhubz(String zmqzhubz) {
		this.zmqzhubz = zmqzhubz;
	}

	/**
	 * @return 自贸区账户类型
	 */
	public String getZmswiflx() {
		return this.zmswiflx;
	}

	/**
	 * @param 自贸区账户类型
	 */
	public void setZmswiflx(String zmswiflx) {
		this.zmswiflx = zmswiflx;
	}

	/**
	 * @return 托管类账户标志
	 */
	public String getTglzhubz() {
		return this.tglzhubz;
	}

	/**
	 * @param 托管类账户标志
	 */
	public void setTglzhubz(String tglzhubz) {
		this.tglzhubz = tglzhubz;
	}

	/**
	 * @return 托管账户类型
	 */
	public String getTuogzhlx() {
		return this.tuogzhlx;
	}

	/**
	 * @param 托管账户类型
	 */
	public void setTuogzhlx(String tuogzhlx) {
		this.tuogzhlx = tuogzhlx;
	}

	/**
	 * @return 备付金账户标志
	 */
	public String getBfujzhbz() {
		return this.bfujzhbz;
	}

	/**
	 * @param 备付金账户标志
	 */
	public void setBfujzhbz(String bfujzhbz) {
		this.bfujzhbz = bfujzhbz;
	}

	/**
	 * @return 备付金账户类型
	 */
	public String getBfjzhhlx() {
		return this.bfjzhhlx;
	}

	/**
	 * @param 备付金账户类型
	 */
	public void setBfjzhhlx(String bfjzhhlx) {
		this.bfjzhhlx = bfjzhhlx;
	}

	/**
	 * @return 财政账户标志
	 */
	public String getCzzhhubz() {
		return this.czzhhubz;
	}

	/**
	 * @param 财政账户标志
	 */
	public void setCzzhhubz(String czzhhubz) {
		this.czzhhubz = czzhhubz;
	}

	/**
	 * @return 财政存款账户类型
	 */
	public String getCzckzhlx() {
		return this.czckzhlx;
	}

	/**
	 * @param 财政存款账户类型
	 */
	public void setCzckzhlx(String czckzhlx) {
		this.czckzhlx = czckzhlx;
	}

	/**
	 * @return 核准备案标志
	 */
	public String getHzbabzhi() {
		return this.hzbabzhi;
	}

	/**
	 * @param 核准备案标志
	 */
	public void setHzbabzhi(String hzbabzhi) {
		this.hzbabzhi = hzbabzhi;
	}

	/**
	 * @return 可用额度
	 */
	public String getKeyonedu() {
		return this.keyonedu;
	}

	/**
	 * @param 可用额度
	 */
	public void setKeyonedu(String keyonedu) {
		this.keyonedu = keyonedu;
	}

	/**
	 * @return 开户渠道
	 */
	public String getKaihuqud() {
		return this.kaihuqud;
	}

	/**
	 * @param 开户渠道
	 */
	public void setKaihuqud(String kaihuqud) {
		this.kaihuqud = kaihuqud;
	}

	/**
	 * @return 备用字段1
	 */
	public String getBeiyzd01() {
		return this.beiyzd01;
	}

	/**
	 * @param 备用字段1
	 */
	public void setBeiyzd01(String beiyzd01) {
		this.beiyzd01 = beiyzd01;
	}

	/**
	 * @return 备用字段2
	 */
	public String getBeiyzd02() {
		return this.beiyzd02;
	}

	/**
	 * @param 备用字段2
	 */
	public void setBeiyzd02(String beiyzd02) {
		this.beiyzd02 = beiyzd02;
	}

	/**
	 * @return 备用字段3
	 */
	public String getBeiyzd03() {
		return this.beiyzd03;
	}

	/**
	 * @param 备用字段3
	 */
	public void setBeiyzd03(String beiyzd03) {
		this.beiyzd03 = beiyzd03;
	}

	/**
	 * @return 备用余额01
	 */
	public String getBeiyye01() {
		return this.beiyye01;
	}

	/**
	 * @param 备用余额01
	 */
	public void setBeiyye01(String beiyye01) {
		this.beiyye01 = beiyye01;
	}

	/**
	 * @return 备用余额02
	 */
	public String getBeiyye02() {
		return this.beiyye02;
	}

	/**
	 * @param 备用余额02
	 */
	public void setBeiyye02(String beiyye02) {
		this.beiyye02 = beiyye02;
	}

	/**
	 * @return 备用余额03
	 */
	public String getBeiyye03() {
		return this.beiyye03;
	}

	/**
	 * @param 备用余额03
	 */
	public void setBeiyye03(String beiyye03) {
		this.beiyye03 = beiyye03;
	}

	/**
	 * @return 账务机构
	 */
	public String getZhwujigo() {
		return this.zhwujigo;
	}

	/**
	 * @param 账务机构
	 */
	public void setZhwujigo(String zhwujigo) {
		this.zhwujigo = zhwujigo;
	}

	/**
	 * @return 现金管理签约标志
	 */
	public String getXjglqybz() {
		return this.xjglqybz;
	}

	/**
	 * @param 现金管理签约标志
	 */
	public void setXjglqybz(String xjglqybz) {
		this.xjglqybz = xjglqybz;
	}

	/**
	 * @return 保证金存款标志
	 */
	public String getBzhjckbz() {
		return this.bzhjckbz;
	}

	/**
	 * @param 保证金存款标志
	 */
	public void setBzhjckbz(String bzhjckbz) {
		this.bzhjckbz = bzhjckbz;
	}

	/**
	 * @return 控制金额
	 */
	public String getKonzjine() {
		return this.konzjine;
	}

	/**
	 * @param 控制金额
	 */
	public void setKonzjine(String konzjine) {
		this.konzjine = konzjine;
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
	 * @return 账户金额冻结标志
	 */
	public String getZhjedjbz() {
		return this.zhjedjbz;
	}

	/**
	 * @param 账户金额冻结标志
	 */
	public void setZhjedjbz(String zhjedjbz) {
		this.zhjedjbz = zhjedjbz;
	}

	/**
	 * @return 账户封闭冻结标志
	 */
	public String getZhfbdjbz() {
		return this.zhfbdjbz;
	}

	/**
	 * @param 账户封闭冻结标志
	 */
	public void setZhfbdjbz(String zhfbdjbz) {
		this.zhfbdjbz = zhfbdjbz;
	}

	/**
	 * @return 账户只收不付标志
	 */
	public String getZhzsbfbz() {
		return this.zhzsbfbz;
	}

	/**
	 * @param 账户只收不付标志
	 */
	public void setZhzsbfbz(String zhzsbfbz) {
		this.zhzsbfbz = zhzsbfbz;
	}

	/**
	 * @return 账户只付不收标志
	 */
	public String getZhzfbsbz() {
		return this.zhzfbsbz;
	}

	/**
	 * @param 账户只付不收标志
	 */
	public void setZhzfbsbz(String zhzfbsbz) {
		this.zhzfbsbz = zhzfbsbz;
	}

	/**
	 * @return 外管账户性质
	 */
	public String getWaigzhxz() {
		return this.waigzhxz;
	}

	/**
	 * @param 外管账户性质
	 */
	public void setWaigzhxz(String waigzhxz) {
		this.waigzhxz = waigzhxz;
	}

	/**
	 * @return 结算账户标志
	 */
	public String getJieszhbz() {
		return this.jieszhbz;
	}

	/**
	 * @param 结算账户标志
	 */
	public void setJieszhbz(String jieszhbz) {
		this.jieszhbz = jieszhbz;
	}

	/**
	 * @return 开户流水
	 */
	public String getKahulius() {
		return this.kahulius;
	}

	/**
	 * @param 开户流水
	 */
	public void setKahulius(String kahulius) {
		this.kahulius = kahulius;
	}

	/**
	 * @return 统计代码
	 */
	public String getTongjdam() {
		return this.tongjdam;
	}

	/**
	 * @param 统计代码
	 */
	public void setTongjdam(String tongjdam) {
		this.tongjdam = tongjdam;
	}

	/**
	 * @return 余额总账同步标志
	 */
	public String getYezztbbz() {
		return this.yezztbbz;
	}

	/**
	 * @param 余额总账同步标志
	 */
	public void setYezztbbz(String yezztbbz) {
		this.yezztbbz = yezztbbz;
	}

	/**
	 * @return 卡等级
	 */
	public String getKadengji() {
		return this.kadengji;
	}

	/**
	 * @param 卡等级
	 */
	public void setKadengji(String kadengji) {
		this.kadengji = kadengji;
	}

	/**
	 * @return 是否有折标志
	 */
	public String getSfyzbzhi() {
		return this.sfyzbzhi;
	}

	/**
	 * @param 是否有折标志
	 */
	public void setSfyzbzhi(String sfyzbzhi) {
		this.sfyzbzhi = sfyzbzhi;
	}

	/**
	 * @return 机构名称
	 */
	public String getJigoumch() {
		return this.jigoumch;
	}

	/**
	 * @param 机构名称
	 */
	public void setJigoumch(String jigoumch) {
		this.jigoumch = jigoumch;
	}

	/**
	 * @return 机构简称
	 */
	public String getJigoujch() {
		return this.jigoujch;
	}

	/**
	 * @param 机构简称
	 */
	public void setJigoujch(String jigoujch) {
		this.jigoujch = jigoujch;
	}

	/**
	 * @return 联系人地址
	 */
	public String getSlflxdiz() {
		return this.slflxdiz;
	}

	/**
	 * @param 联系人地址
	 */
	public void setSlflxdiz(String slflxdiz) {
		this.slflxdiz = slflxdiz;
	}

	/**
	 * @return 智能存款标志
	 */
	public String getZnegckbz() {
		return this.znegckbz;
	}

	/**
	 * @param 智能存款标志
	 */
	public void setZnegckbz(String znegckbz) {
		this.znegckbz = znegckbz;
	}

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSC023000507LstminxiRespEntityMap() {

		Map<String, Object> mshopDockEsbCBSC023000507LstminxiRespEntityMap = new HashMap<String, Object>();
        // 客户账号
        if (super.isNotEmpty(this.kehuzhao)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kehuzhao", this.kehuzhao);
        }
        // 子账户序号
        if (super.isNotEmpty(this.zhhaoxuh)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhhaoxuh", this.zhhaoxuh);
        }
        // 负债账号
        if (super.isNotEmpty(this.zhanghao)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhanghao", this.zhanghao);
        }
        // 客户号
        if (super.isNotEmpty(this.kehuhaoo)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kehuhaoo", this.kehuhaoo);
        }
        // 开户机构
        if (super.isNotEmpty(this.kaihjigo)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kaihjigo", this.kaihjigo);
        }
        // 货币代号
        if (super.isNotEmpty(this.huobdaih)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("huobdaih", this.huobdaih);
        }
        // 存期
        if (super.isNotEmpty(this.cunqiiii)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("cunqiiii", this.cunqiiii);
        }
        // 余额方向
        if (super.isNotEmpty(this.yuefangx)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("yuefangx", this.yuefangx);
        }
        // 账户余额
        if (super.isNotEmpty(this.zhanghye)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhanghye", this.zhanghye);
        }
        // 账户钞汇标志
        if (super.isNotEmpty(this.chaohubz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("chaohubz", this.chaohubz);
        }
        // 上日账户余额
        if (super.isNotEmpty(this.shrizhye)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("shrizhye", this.shrizhye);
        }
        // 冻结金额
        if (super.isNotEmpty(this.donjjine)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("donjjine", this.donjjine);
        }
        // 利率
        if (super.isNotEmpty(this.lilvlilv)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("lilvlilv", this.lilvlilv);
        }
        // 开户日期
        if (super.isNotEmpty(this.kaihriqi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kaihriqi", this.kaihriqi);
        }
        // 开户机构名称
        if (super.isNotEmpty(this.kaihujgm)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kaihujgm", this.kaihujgm);
        }
        // 存款种类
        if (super.isNotEmpty(this.cunkzlei)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("cunkzlei", this.cunkzlei);
        }
        // 起息日期
        if (super.isNotEmpty(this.qixiriqi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("qixiriqi", this.qixiriqi);
        }
        // 到期日期
        if (super.isNotEmpty(this.doqiriqi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("doqiriqi", this.doqiriqi);
        }
        // 日均余额
        if (super.isNotEmpty(this.rijunyue)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("rijunyue", this.rijunyue);
        }
        // 账户分类代码1
        if (super.isNotEmpty(this.zhufldm1)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhufldm1", this.zhufldm1);
        }
        // 产品编号
        if (super.isNotEmpty(this.chapbhao)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("chapbhao", this.chapbhao);
        }
        // 负债产品类型
        if (super.isNotEmpty(this.fzcpleix)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("fzcpleix", this.fzcpleix);
        }
        // 账户状态
        if (super.isNotEmpty(this.zhhuztai)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhhuztai", this.zhhuztai);
        }
        // 账户分类代码2
        if (super.isNotEmpty(this.zhufldm2)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhufldm2", this.zhufldm2);
        }
        // 账户有效期
        if (super.isNotEmpty(this.youxriqi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("youxriqi", this.youxriqi);
        }
        // 余额最近更新日期
        if (super.isNotEmpty(this.yegxriqi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("yegxriqi", this.yegxriqi);
        }
        // 首次存入日期
        if (super.isNotEmpty(this.sccrriqi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("sccrriqi", this.sccrriqi);
        }
        // 上次业务日期
        if (super.isNotEmpty(this.scywriqi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("scywriqi", this.scywriqi);
        }
        // 上次代收付日期
        if (super.isNotEmpty(this.scsfriqi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("scsfriqi", this.scsfriqi);
        }
        // 账户限制标志
        if (super.isNotEmpty(this.zhhuxzbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhhuxzbz", this.zhhuxzbz);
        }
        // 转存方式
        if (super.isNotEmpty(this.zhcunfsh)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhcunfsh", this.zhcunfsh);
        }
        // 账户开户柜员
        if (super.isNotEmpty(this.kaihguiy)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kaihguiy", this.kaihguiy);
        }
        // 账户销户机构
        if (super.isNotEmpty(this.xiohjigo)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("xiohjigo", this.xiohjigo);
        }
        // 账户销户日期
        if (super.isNotEmpty(this.xiohriqi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("xiohriqi", this.xiohriqi);
        }
        // 账户销户柜员
        if (super.isNotEmpty(this.xiohguiy)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("xiohguiy", this.xiohguiy);
        }
        // 开户金额
        if (super.isNotEmpty(this.kaihjine)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kaihjine", this.kaihjine);
        }
        // 最小留存余额
        if (super.isNotEmpty(this.zuixlcye)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zuixlcye", this.zuixlcye);
        }
        // 本/息转入账号
        if (super.isNotEmpty(this.bjlxzrzh)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("bjlxzrzh", this.bjlxzrzh);
        }
        // 计息标志
        if (super.isNotEmpty(this.jixibioz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("jixibioz", this.jixibioz);
        }
        // 账户属性
        if (super.isNotEmpty(this.zhshuxin)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhshuxin", this.zhshuxin);
        }
        // 可用余额
        if (super.isNotEmpty(this.keyongye)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("keyongye", this.keyongye);
        }
        // 支取间隔
        if (super.isNotEmpty(this.zhiqjnge)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhiqjnge", this.zhiqjnge);
        }
        // 自贸区账户标志
        if (super.isNotEmpty(this.zmqzhubz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zmqzhubz", this.zmqzhubz);
        }
        // 自贸区账户类型
        if (super.isNotEmpty(this.zmswiflx)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zmswiflx", this.zmswiflx);
        }
        // 托管类账户标志
        if (super.isNotEmpty(this.tglzhubz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("tglzhubz", this.tglzhubz);
        }
        // 托管账户类型
        if (super.isNotEmpty(this.tuogzhlx)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("tuogzhlx", this.tuogzhlx);
        }
        // 备付金账户标志
        if (super.isNotEmpty(this.bfujzhbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("bfujzhbz", this.bfujzhbz);
        }
        // 备付金账户类型
        if (super.isNotEmpty(this.bfjzhhlx)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("bfjzhhlx", this.bfjzhhlx);
        }
        // 财政账户标志
        if (super.isNotEmpty(this.czzhhubz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("czzhhubz", this.czzhhubz);
        }
        // 财政存款账户类型
        if (super.isNotEmpty(this.czckzhlx)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("czckzhlx", this.czckzhlx);
        }
        // 核准备案标志
        if (super.isNotEmpty(this.hzbabzhi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("hzbabzhi", this.hzbabzhi);
        }
        // 可用额度
        if (super.isNotEmpty(this.keyonedu)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("keyonedu", this.keyonedu);
        }
        // 开户渠道
        if (super.isNotEmpty(this.kaihuqud)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kaihuqud", this.kaihuqud);
        }
        // 备用字段1
        if (super.isNotEmpty(this.beiyzd01)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("beiyzd01", this.beiyzd01);
        }
        // 备用字段2
        if (super.isNotEmpty(this.beiyzd02)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("beiyzd02", this.beiyzd02);
        }
        // 备用字段3
        if (super.isNotEmpty(this.beiyzd03)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("beiyzd03", this.beiyzd03);
        }
        // 备用余额01
        if (super.isNotEmpty(this.beiyye01)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("beiyye01", this.beiyye01);
        }
        // 备用余额02
        if (super.isNotEmpty(this.beiyye02)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("beiyye02", this.beiyye02);
        }
        // 备用余额03
        if (super.isNotEmpty(this.beiyye03)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("beiyye03", this.beiyye03);
        }
        // 账务机构
        if (super.isNotEmpty(this.zhwujigo)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhwujigo", this.zhwujigo);
        }
        // 现金管理签约标志
        if (super.isNotEmpty(this.xjglqybz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("xjglqybz", this.xjglqybz);
        }
        // 保证金存款标志
        if (super.isNotEmpty(this.bzhjckbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("bzhjckbz", this.bzhjckbz);
        }
        // 控制金额
        if (super.isNotEmpty(this.konzjine)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("konzjine", this.konzjine);
        }
        // 账户名称
        if (super.isNotEmpty(this.zhhuzwmc)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhhuzwmc", this.zhhuzwmc);
        }
        // 账户金额冻结标志
        if (super.isNotEmpty(this.zhjedjbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhjedjbz", this.zhjedjbz);
        }
        // 账户封闭冻结标志
        if (super.isNotEmpty(this.zhfbdjbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhfbdjbz", this.zhfbdjbz);
        }
        // 账户只收不付标志
        if (super.isNotEmpty(this.zhzsbfbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhzsbfbz", this.zhzsbfbz);
        }
        // 账户只付不收标志
        if (super.isNotEmpty(this.zhzfbsbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("zhzfbsbz", this.zhzfbsbz);
        }
        // 外管账户性质
        if (super.isNotEmpty(this.waigzhxz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("waigzhxz", this.waigzhxz);
        }
        // 结算账户标志
        if (super.isNotEmpty(this.jieszhbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("jieszhbz", this.jieszhbz);
        }
        // 开户流水
        if (super.isNotEmpty(this.kahulius)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kahulius", this.kahulius);
        }
        // 统计代码
        if (super.isNotEmpty(this.tongjdam)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("tongjdam", this.tongjdam);
        }
        // 余额总账同步标志
        if (super.isNotEmpty(this.yezztbbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("yezztbbz", this.yezztbbz);
        }
        // 卡等级
        if (super.isNotEmpty(this.kadengji)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("kadengji", this.kadengji);
        }
        // 是否有折标志
        if (super.isNotEmpty(this.sfyzbzhi)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("sfyzbzhi", this.sfyzbzhi);
        }
        // 机构名称
        if (super.isNotEmpty(this.jigoumch)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("jigoumch", this.jigoumch);
        }
        // 机构简称
        if (super.isNotEmpty(this.jigoujch)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("jigoujch", this.jigoujch);
        }
        // 联系人地址
        if (super.isNotEmpty(this.slflxdiz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("slflxdiz", this.slflxdiz);
        }
        // 智能存款标志
        if (super.isNotEmpty(this.znegckbz)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("znegckbz", this.znegckbz);
        }
        // 法人代码
        if (super.isNotEmpty(this.farendma)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("farendma", this.farendma);
        }
        // 产品说明
        if (super.isNotEmpty(this.chanpshm)) {
            mshopDockEsbCBSC023000507LstminxiRespEntityMap.put("chanpshm", this.chanpshm);
        }
		return mshopDockEsbCBSC023000507LstminxiRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSC023000507LstminxiRespEntityMap(Map<String, Object> mshopDockEsbCBSC023000507LstminxiRespEntityMap) {

        // 客户账号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kehuzhao"))) {
            this.kehuzhao = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kehuzhao");
        }

        // 子账户序号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhhaoxuh"))) {
            this.zhhaoxuh = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhhaoxuh");
        }

        // 负债账号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhanghao"))) {
            this.zhanghao = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhanghao");
        }

        // 客户号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kehuhaoo"))) {
            this.kehuhaoo = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kehuhaoo");
        }

        // 开户机构
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihjigo"))) {
            this.kaihjigo = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihjigo");
        }

        // 货币代号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("huobdaih"))) {
            this.huobdaih = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("huobdaih");
        }

        // 存期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("cunqiiii"))) {
            this.cunqiiii = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("cunqiiii");
        }

        // 余额方向
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("yuefangx"))) {
            this.yuefangx = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("yuefangx");
        }

        // 账户余额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhanghye"))) {
            this.zhanghye = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhanghye");
        }

        // 账户钞汇标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("chaohubz"))) {
            this.chaohubz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("chaohubz");
        }

        // 上日账户余额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("shrizhye"))) {
            this.shrizhye = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("shrizhye");
        }

        // 冻结金额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("donjjine"))) {
            this.donjjine = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("donjjine");
        }

        // 利率
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("lilvlilv"))) {
            this.lilvlilv = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("lilvlilv");
        }

        // 开户日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihriqi"))) {
            this.kaihriqi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihriqi");
        }

        // 开户机构名称
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihujgm"))) {
            this.kaihujgm = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihujgm");
        }

        // 存款种类
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("cunkzlei"))) {
            this.cunkzlei = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("cunkzlei");
        }

        // 起息日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("qixiriqi"))) {
            this.qixiriqi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("qixiriqi");
        }

        // 到期日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("doqiriqi"))) {
            this.doqiriqi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("doqiriqi");
        }

        // 日均余额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("rijunyue"))) {
            this.rijunyue = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("rijunyue");
        }

        // 账户分类代码1
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhufldm1"))) {
            this.zhufldm1 = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhufldm1");
        }

        // 产品编号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("chapbhao"))) {
            this.chapbhao = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("chapbhao");
        }

        // 负债产品类型
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("fzcpleix"))) {
            this.fzcpleix = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("fzcpleix");
        }

        // 账户状态
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhhuztai"))) {
            this.zhhuztai = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhhuztai");
        }

        // 账户分类代码2
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhufldm2"))) {
            this.zhufldm2 = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhufldm2");
        }

        // 账户有效期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("youxriqi"))) {
            this.youxriqi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("youxriqi");
        }

        // 余额最近更新日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("yegxriqi"))) {
            this.yegxriqi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("yegxriqi");
        }

        // 首次存入日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("sccrriqi"))) {
            this.sccrriqi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("sccrriqi");
        }

        // 上次业务日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("scywriqi"))) {
            this.scywriqi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("scywriqi");
        }

        // 上次代收付日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("scsfriqi"))) {
            this.scsfriqi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("scsfriqi");
        }

        // 账户限制标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhhuxzbz"))) {
            this.zhhuxzbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhhuxzbz");
        }

        // 转存方式
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhcunfsh"))) {
            this.zhcunfsh = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhcunfsh");
        }

        // 账户开户柜员
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihguiy"))) {
            this.kaihguiy = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihguiy");
        }

        // 账户销户机构
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("xiohjigo"))) {
            this.xiohjigo = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("xiohjigo");
        }

        // 账户销户日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("xiohriqi"))) {
            this.xiohriqi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("xiohriqi");
        }

        // 账户销户柜员
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("xiohguiy"))) {
            this.xiohguiy = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("xiohguiy");
        }

        // 开户金额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihjine"))) {
            this.kaihjine = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihjine");
        }

        // 最小留存余额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zuixlcye"))) {
            this.zuixlcye = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zuixlcye");
        }

        // 本/息转入账号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("bjlxzrzh"))) {
            this.bjlxzrzh = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("bjlxzrzh");
        }

        // 计息标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("jixibioz"))) {
            this.jixibioz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("jixibioz");
        }

        // 账户属性
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhshuxin"))) {
            this.zhshuxin = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhshuxin");
        }

        // 可用余额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("keyongye"))) {
            this.keyongye = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("keyongye");
        }

        // 支取间隔
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhiqjnge"))) {
            this.zhiqjnge = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhiqjnge");
        }

        // 自贸区账户标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zmqzhubz"))) {
            this.zmqzhubz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zmqzhubz");
        }

        // 自贸区账户类型
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zmswiflx"))) {
            this.zmswiflx = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zmswiflx");
        }

        // 托管类账户标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("tglzhubz"))) {
            this.tglzhubz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("tglzhubz");
        }

        // 托管账户类型
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("tuogzhlx"))) {
            this.tuogzhlx = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("tuogzhlx");
        }

        // 备付金账户标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("bfujzhbz"))) {
            this.bfujzhbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("bfujzhbz");
        }

        // 备付金账户类型
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("bfjzhhlx"))) {
            this.bfjzhhlx = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("bfjzhhlx");
        }

        // 财政账户标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("czzhhubz"))) {
            this.czzhhubz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("czzhhubz");
        }

        // 财政存款账户类型
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("czckzhlx"))) {
            this.czckzhlx = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("czckzhlx");
        }

        // 核准备案标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("hzbabzhi"))) {
            this.hzbabzhi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("hzbabzhi");
        }

        // 可用额度
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("keyonedu"))) {
            this.keyonedu = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("keyonedu");
        }

        // 开户渠道
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihuqud"))) {
            this.kaihuqud = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kaihuqud");
        }

        // 备用字段1
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyzd01"))) {
            this.beiyzd01 = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyzd01");
        }

        // 备用字段2
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyzd02"))) {
            this.beiyzd02 = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyzd02");
        }

        // 备用字段3
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyzd03"))) {
            this.beiyzd03 = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyzd03");
        }

        // 备用余额01
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyye01"))) {
            this.beiyye01 = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyye01");
        }

        // 备用余额02
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyye02"))) {
            this.beiyye02 = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyye02");
        }

        // 备用余额03
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyye03"))) {
            this.beiyye03 = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("beiyye03");
        }

        // 账务机构
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhwujigo"))) {
            this.zhwujigo = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhwujigo");
        }

        // 现金管理签约标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("xjglqybz"))) {
            this.xjglqybz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("xjglqybz");
        }

        // 保证金存款标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("bzhjckbz"))) {
            this.bzhjckbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("bzhjckbz");
        }

        // 控制金额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("konzjine"))) {
            this.konzjine = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("konzjine");
        }

        // 账户名称
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhhuzwmc"))) {
            this.zhhuzwmc = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhhuzwmc");
        }

        // 账户金额冻结标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhjedjbz"))) {
            this.zhjedjbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhjedjbz");
        }

        // 账户封闭冻结标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhfbdjbz"))) {
            this.zhfbdjbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhfbdjbz");
        }

        // 账户只收不付标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhzsbfbz"))) {
            this.zhzsbfbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhzsbfbz");
        }

        // 账户只付不收标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhzfbsbz"))) {
            this.zhzfbsbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("zhzfbsbz");
        }

        // 外管账户性质
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("waigzhxz"))) {
            this.waigzhxz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("waigzhxz");
        }

        // 结算账户标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("jieszhbz"))) {
            this.jieszhbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("jieszhbz");
        }

        // 开户流水
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kahulius"))) {
            this.kahulius = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kahulius");
        }

        // 统计代码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("tongjdam"))) {
            this.tongjdam = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("tongjdam");
        }

        // 余额总账同步标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("yezztbbz"))) {
            this.yezztbbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("yezztbbz");
        }

        // 卡等级
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kadengji"))) {
            this.kadengji = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("kadengji");
        }

        // 是否有折标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("sfyzbzhi"))) {
            this.sfyzbzhi = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("sfyzbzhi");
        }

        // 机构名称
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("jigoumch"))) {
            this.jigoumch = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("jigoumch");
        }

        // 机构简称
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("jigoujch"))) {
            this.jigoujch = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("jigoujch");
        }

        // 联系人地址
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("slflxdiz"))) {
            this.slflxdiz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("slflxdiz");
        }

        // 智能存款标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("znegckbz"))) {
            this.znegckbz = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("znegckbz");
        }

        // 法人代码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("farendma"))) {
            this.farendma = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("farendma");
        }

        // 产品说明
        if (super.isNotEmpty(mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("chanpshm"))) {
            this.chanpshm = (String) mshopDockEsbCBSC023000507LstminxiRespEntityMap.get("chanpshm");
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
        if (super.isNotEmpty(this.kehuzhao) && this.kehuzhao.length() > 35) {
            super.setMessage("该请求参数kehuzhao:[" + this.kehuzhao + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhaoxuh) && this.zhhaoxuh.length() > 10) {
            super.setMessage("该请求参数zhhaoxuh:[" + this.zhhaoxuh + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhanghao) && this.zhanghao.length() > 40) {
            super.setMessage("该请求参数zhanghao:[" + this.zhanghao + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuhaoo) && this.kehuhaoo.length() > 16) {
            super.setMessage("该请求参数kehuhaoo:[" + this.kehuhaoo + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.kaihjigo) && this.kaihjigo.length() > 12) {
            super.setMessage("该请求参数kaihjigo:[" + this.kaihjigo + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.huobdaih) && this.huobdaih.length() > 3) {
            super.setMessage("该请求参数huobdaih:[" + this.huobdaih + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.cunqiiii) && this.cunqiiii.length() > 6) {
            super.setMessage("该请求参数cunqiiii:[" + this.cunqiiii + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.yuefangx) && this.yuefangx.length() > 1) {
            super.setMessage("该请求参数yuefangx:[" + this.yuefangx + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhanghye) && this.zhanghye.length() > 21) {
            super.setMessage("该请求参数zhanghye:[" + this.zhanghye + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.chaohubz) && this.chaohubz.length() > 1) {
            super.setMessage("该请求参数chaohubz:[" + this.chaohubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shrizhye) && this.shrizhye.length() > 21) {
            super.setMessage("该请求参数shrizhye:[" + this.shrizhye + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.donjjine) && this.donjjine.length() > 21) {
            super.setMessage("该请求参数donjjine:[" + this.donjjine + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.lilvlilv) && this.lilvlilv.length() > 12) {
            super.setMessage("该请求参数lilvlilv:[" + this.lilvlilv + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.kaihriqi) && this.kaihriqi.length() > 8) {
            super.setMessage("该请求参数kaihriqi:[" + this.kaihriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.kaihujgm) && this.kaihujgm.length() > 200) {
            super.setMessage("该请求参数kaihujgm:[" + this.kaihujgm + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.cunkzlei) && this.cunkzlei.length() > 2) {
            super.setMessage("该请求参数cunkzlei:[" + this.cunkzlei + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.qixiriqi) && this.qixiriqi.length() > 8) {
            super.setMessage("该请求参数qixiriqi:[" + this.qixiriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.doqiriqi) && this.doqiriqi.length() > 8) {
            super.setMessage("该请求参数doqiriqi:[" + this.doqiriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.rijunyue) && this.rijunyue.length() > 21) {
            super.setMessage("该请求参数rijunyue:[" + this.rijunyue + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhufldm1) && this.zhufldm1.length() > 10) {
            super.setMessage("该请求参数zhufldm1:[" + this.zhufldm1 + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.chapbhao) && this.chapbhao.length() > 10) {
            super.setMessage("该请求参数chapbhao:[" + this.chapbhao + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.fzcpleix) && this.fzcpleix.length() > 1) {
            super.setMessage("该请求参数fzcpleix:[" + this.fzcpleix + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhuztai) && this.zhhuztai.length() > 1) {
            super.setMessage("该请求参数zhhuztai:[" + this.zhhuztai + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhufldm2) && this.zhufldm2.length() > 10) {
            super.setMessage("该请求参数zhufldm2:[" + this.zhufldm2 + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.youxriqi) && this.youxriqi.length() > 8) {
            super.setMessage("该请求参数youxriqi:[" + this.youxriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.yegxriqi) && this.yegxriqi.length() > 8) {
            super.setMessage("该请求参数yegxriqi:[" + this.yegxriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.sccrriqi) && this.sccrriqi.length() > 8) {
            super.setMessage("该请求参数sccrriqi:[" + this.sccrriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.scywriqi) && this.scywriqi.length() > 8) {
            super.setMessage("该请求参数scywriqi:[" + this.scywriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.scsfriqi) && this.scsfriqi.length() > 8) {
            super.setMessage("该请求参数scsfriqi:[" + this.scsfriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhuxzbz) && this.zhhuxzbz.length() > 1) {
            super.setMessage("该请求参数zhhuxzbz:[" + this.zhhuxzbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhcunfsh) && this.zhcunfsh.length() > 1) {
            super.setMessage("该请求参数zhcunfsh:[" + this.zhcunfsh + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.kaihguiy) && this.kaihguiy.length() > 8) {
            super.setMessage("该请求参数kaihguiy:[" + this.kaihguiy + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.xiohjigo) && this.xiohjigo.length() > 12) {
            super.setMessage("该请求参数xiohjigo:[" + this.xiohjigo + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.xiohriqi) && this.xiohriqi.length() > 8) {
            super.setMessage("该请求参数xiohriqi:[" + this.xiohriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.xiohguiy) && this.xiohguiy.length() > 12) {
            super.setMessage("该请求参数xiohguiy:[" + this.xiohguiy + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.kaihjine) && this.kaihjine.length() > 21) {
            super.setMessage("该请求参数kaihjine:[" + this.kaihjine + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.zuixlcye) && this.zuixlcye.length() > 21) {
            super.setMessage("该请求参数zuixlcye:[" + this.zuixlcye + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.bjlxzrzh) && this.bjlxzrzh.length() > 35) {
            super.setMessage("该请求参数bjlxzrzh:[" + this.bjlxzrzh + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.jixibioz) && this.jixibioz.length() > 1) {
            super.setMessage("该请求参数jixibioz:[" + this.jixibioz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhshuxin) && this.zhshuxin.length() > 10) {
            super.setMessage("该请求参数zhshuxin:[" + this.zhshuxin + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.keyongye) && this.keyongye.length() > 21) {
            super.setMessage("该请求参数keyongye:[" + this.keyongye + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhiqjnge) && this.zhiqjnge.length() > 8) {
            super.setMessage("该请求参数zhiqjnge:[" + this.zhiqjnge + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.zmqzhubz) && this.zmqzhubz.length() > 1) {
            super.setMessage("该请求参数zmqzhubz:[" + this.zmqzhubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zmswiflx) && this.zmswiflx.length() > 1) {
            super.setMessage("该请求参数zmswiflx:[" + this.zmswiflx + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.tglzhubz) && this.tglzhubz.length() > 1) {
            super.setMessage("该请求参数tglzhubz:[" + this.tglzhubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.tuogzhlx) && this.tuogzhlx.length() > 2) {
            super.setMessage("该请求参数tuogzhlx:[" + this.tuogzhlx + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.bfujzhbz) && this.bfujzhbz.length() > 1) {
            super.setMessage("该请求参数bfujzhbz:[" + this.bfujzhbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.bfjzhhlx) && this.bfjzhhlx.length() > 2) {
            super.setMessage("该请求参数bfjzhhlx:[" + this.bfjzhhlx + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.czzhhubz) && this.czzhhubz.length() > 1) {
            super.setMessage("该请求参数czzhhubz:[" + this.czzhhubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.czckzhlx) && this.czckzhlx.length() > 2) {
            super.setMessage("该请求参数czckzhlx:[" + this.czckzhlx + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.hzbabzhi) && this.hzbabzhi.length() > 1) {
            super.setMessage("该请求参数hzbabzhi:[" + this.hzbabzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.keyonedu) && this.keyonedu.length() > 17) {
            super.setMessage("该请求参数keyonedu:[" + this.keyonedu + "]超过规定最大长度（17位）！");
            return false;
        }
        if (super.isNotEmpty(this.kaihuqud) && this.kaihuqud.length() > 9) {
            super.setMessage("该请求参数kaihuqud:[" + this.kaihuqud + "]超过规定最大长度（9位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzd01) && this.beiyzd01.length() > 500) {
            super.setMessage("该请求参数beiyzd01:[" + this.beiyzd01 + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzd02) && this.beiyzd02.length() > 500) {
            super.setMessage("该请求参数beiyzd02:[" + this.beiyzd02 + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzd03) && this.beiyzd03.length() > 500) {
            super.setMessage("该请求参数beiyzd03:[" + this.beiyzd03 + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyye01) && this.beiyye01.length() > 21) {
            super.setMessage("该请求参数beiyye01:[" + this.beiyye01 + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyye02) && this.beiyye02.length() > 21) {
            super.setMessage("该请求参数beiyye02:[" + this.beiyye02 + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyye03) && this.beiyye03.length() > 21) {
            super.setMessage("该请求参数beiyye03:[" + this.beiyye03 + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhwujigo) && this.zhwujigo.length() > 12) {
            super.setMessage("该请求参数zhwujigo:[" + this.zhwujigo + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.xjglqybz) && this.xjglqybz.length() > 1) {
            super.setMessage("该请求参数xjglqybz:[" + this.xjglqybz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.bzhjckbz) && this.bzhjckbz.length() > 1) {
            super.setMessage("该请求参数bzhjckbz:[" + this.bzhjckbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.konzjine) && this.konzjine.length() > 17) {
            super.setMessage("该请求参数konzjine:[" + this.konzjine + "]超过规定最大长度（17位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhuzwmc) && this.zhhuzwmc.length() > 500) {
            super.setMessage("该请求参数zhhuzwmc:[" + this.zhhuzwmc + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhjedjbz) && this.zhjedjbz.length() > 1) {
            super.setMessage("该请求参数zhjedjbz:[" + this.zhjedjbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhfbdjbz) && this.zhfbdjbz.length() > 1) {
            super.setMessage("该请求参数zhfbdjbz:[" + this.zhfbdjbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhzsbfbz) && this.zhzsbfbz.length() > 1) {
            super.setMessage("该请求参数zhzsbfbz:[" + this.zhzsbfbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhzfbsbz) && this.zhzfbsbz.length() > 1) {
            super.setMessage("该请求参数zhzfbsbz:[" + this.zhzfbsbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.waigzhxz) && this.waigzhxz.length() > 4) {
            super.setMessage("该请求参数waigzhxz:[" + this.waigzhxz + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.jieszhbz) && this.jieszhbz.length() > 1) {
            super.setMessage("该请求参数jieszhbz:[" + this.jieszhbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.kahulius) && this.kahulius.length() > 32) {
            super.setMessage("该请求参数kahulius:[" + this.kahulius + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.tongjdam) && this.tongjdam.length() > 4) {
            super.setMessage("该请求参数tongjdam:[" + this.tongjdam + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.yezztbbz) && this.yezztbbz.length() > 1) {
            super.setMessage("该请求参数yezztbbz:[" + this.yezztbbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.kadengji) && this.kadengji.length() > 1) {
            super.setMessage("该请求参数kadengji:[" + this.kadengji + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.sfyzbzhi) && this.sfyzbzhi.length() > 1) {
            super.setMessage("该请求参数sfyzbzhi:[" + this.sfyzbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigoumch) && this.jigoumch.length() > 200) {
            super.setMessage("该请求参数jigoumch:[" + this.jigoumch + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigoujch) && this.jigoujch.length() > 50) {
            super.setMessage("该请求参数jigoujch:[" + this.jigoujch + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.slflxdiz) && this.slflxdiz.length() > 500) {
            super.setMessage("该请求参数slflxdiz:[" + this.slflxdiz + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.znegckbz) && this.znegckbz.length() > 1) {
            super.setMessage("该请求参数znegckbz:[" + this.znegckbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.farendma) && this.farendma.length() > 4) {
            super.setMessage("该请求参数farendma:[" + this.farendma + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.chanpshm) && this.chanpshm.length() > 500) {
            super.setMessage("该请求参数chanpshm:[" + this.chanpshm + "]超过规定最大长度（500位）！");
            return false;
        }
		return true;
	}

}
