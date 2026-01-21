package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC023000507LstminxiRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023000507-账户信息查询V2.8.xlsx
 */
public class MshopDockEsbCBSC023000507RespEntity extends MshopDockEsbCBSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 批次号 */
    private String picihaoo = null;

    /** 客户账号 */
    private String kehuzhao = null;

    /** 账户名称 */
    private String zhhuzwmc = null;

    /** 客户账号类型 */
    private String kehuzhlx = null;

    /** 账户状态 */
    private String zhhuztai = null;

    /** 开户机构 */
    private String kaihjigo = null;

    /** 可用余额 */
    private String keyongye = new String("0.00");

    /** 账户余额 */
    private String zhanghye = new String("0.00");

    /** 移动电话 */
    private String yidongdh = null;

    /** 凭证状态 */
    private String pngzztai = null;

    /** 支付条件 */
    private String zhfutojn = null;

    /** 货币代号 */
    private String huobdaih = null;

    /** 通兑范围 */
    private String tduifwei = null;

    /** 证件种类 */
    private String zhjnzlei = null;

    /** 证件号码 */
    private String zhjhaoma = null;

    /** 子户个数 */
    private String zihugshu = new String("0");

    /** 卡级别 */
    private String kajibiee = null;

    /** 账户类别 */
    private String zhhuleib = null;

    /** 是否财政代发户标志 */
    private String caizdfbz = null;

    /** 备用字段01 */
    private String beiyzd01 = null;

    /** 产品所属对象 */
    private String suoshudx = null;

    /** 机构中文名称 */
    private String jigouzwm = null;

    /** 凭证批号 */
    private String pngzphao = null;

    /** 凭证种类 */
    private String pngzzlei = null;

    /** 凭证序号 */
    private String pngzxhao = null;

    /** 开户日期 */
    private String kaihriqi = null;

    /** 账户开户柜员 */
    private String kaihguiy = null;

    /** 账户销户机构 */
    private String xiohjigo = null;

    /** 账户销户日期 */
    private String xiohriqi = null;

    /** 账户销户柜员 */
    private String xiohguiy = null;

    /** 账户金额冻结标志 */
    private String zhjedjbz = null;

    /** 账户封闭冻结标志 */
    private String zhfbdjbz = null;

    /** 账户只收不付标志 */
    private String zhzsbfbz = null;

    /** 账户只付不收标志 */
    private String zhzfbsbz = null;

    /** 当前账户余额 */
    private String zhhuyuee = null;

    /** 账户分类代码1 */
    private String zhufldm1 = null;

    /** 账户分类代码2 */
    private String zhufldm2 = null;

    /** 客户号 */
    private String kehuhaoo = null;

    /** 最后一笔登折金额 */
    private String zhybdzje = null;

    /** 模块 */
    private String mokuaiii = null;

    /** 名单类型 */
    private String hemdleix = null;

    /** 业务编码 */
    private String yewubima = null;

    /** 商户流水号 */
    private String shanghls = null;

    /** 卡产品编号 */
    private String kachapbh = null;

    /** 备用字符01 */
    private String beiyzif1 = null;

    /** 备用字符02 */
    private String beiyzif2 = null;

    /** 备用字符03 */
    private String beiyzif3 = null;

    /** 备用字符04 */
    private String beiyzif4 = null;

    /** 备用字符05 */
    private String beiyzif5 = null;

    /** 备用金额01 */
    private String beiyjie1 = null;

    /** 备用金额02 */
    private String beiyjie2 = null;

    /** 备用金额03 */
    private String beiyjie3 = null;

    /** 备用金额04 */
    private String beiyjie4 = null;

    /** 备用金额05 */
    private String beiyjie5 = null;

    /** 是否标志 */
    private String shifoubz = null;

    /** 是否开通此功能 */
    private String shfktcgn = null;

    /** 是否验证通过 */
    private String shifyztg = null;

    /** 通兑标志 */
    private String tduibzhi = null;

    /** 现金通兑标志 */
    private String xnjntdbz = null;

    /** 转账通兑标志 */
    private String zhnztdbz = null;

    /** 通存标志 */
    private String tcunbzhi = null;

    /** 通存范围 */
    private String tcunfwei = null;

    /** 现金通存标志 */
    private String xjtcbzhi = null;

    /** 转账通存标志 */
    private String zztcbzhi = null;

    /** 挂失到期日 */
    private String gshdqiri = null;

    /** 旧账号 */
    private String jiuzhaoo = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--账户明细信息--应答--实体 */
    private List<MshopDockEsbCBSC023000507LstminxiRespEntity> lstMshopDockEsbCBSC023000507LstminxiRespEntity = new ArrayList<MshopDockEsbCBSC023000507LstminxiRespEntity>();

    /** 卡等级 */
    private String kadengji = null;

    /** 是否有折标志 */
    private String sfyzbzhi = null;

    /** 机构简称 */
    private String jigoujch = null;

    /** 联系人地址 */
    private String slflxdiz = null;

    /** 上日账户余额 */
    private String shrizhye = null;

    /** 法人代码 */
    private String farendma = null;

    /** 是否折配卡标志 */
    private String sfczpkbz = null;

    /** 密码容错次数 */
    private String mimarccs = null;

    /** 卡对象 */
    private String kadxiang = null;

    /** 证件失效日期 */
    private String zhjsxriq = null;

	/**
	 * @return 批次号
	 */
	public String getPicihaoo() {
		return this.picihaoo;
	}

	/**
	 * @param 批次号
	 */
	public void setPicihaoo(String picihaoo) {
		this.picihaoo = picihaoo;
	}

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
	 * @return 客户账号类型
	 */
	public String getKehuzhlx() {
		return this.kehuzhlx;
	}

	/**
	 * @param 客户账号类型
	 */
	public void setKehuzhlx(String kehuzhlx) {
		this.kehuzhlx = kehuzhlx;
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
	 * @return 移动电话
	 */
	public String getYidongdh() {
		return this.yidongdh;
	}

	/**
	 * @param 移动电话
	 */
	public void setYidongdh(String yidongdh) {
		this.yidongdh = yidongdh;
	}

	/**
	 * @return 凭证状态
	 */
	public String getPngzztai() {
		return this.pngzztai;
	}

	/**
	 * @param 凭证状态
	 */
	public void setPngzztai(String pngzztai) {
		this.pngzztai = pngzztai;
	}

	/**
	 * @return 支付条件
	 */
	public String getZhfutojn() {
		return this.zhfutojn;
	}

	/**
	 * @param 支付条件
	 */
	public void setZhfutojn(String zhfutojn) {
		this.zhfutojn = zhfutojn;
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
	 * @return 通兑范围
	 */
	public String getTduifwei() {
		return this.tduifwei;
	}

	/**
	 * @param 通兑范围
	 */
	public void setTduifwei(String tduifwei) {
		this.tduifwei = tduifwei;
	}

	/**
	 * @return 证件种类
	 */
	public String getZhjnzlei() {
		return this.zhjnzlei;
	}

	/**
	 * @param 证件种类
	 */
	public void setZhjnzlei(String zhjnzlei) {
		this.zhjnzlei = zhjnzlei;
	}

	/**
	 * @return 证件号码
	 */
	public String getZhjhaoma() {
		return this.zhjhaoma;
	}

	/**
	 * @param 证件号码
	 */
	public void setZhjhaoma(String zhjhaoma) {
		this.zhjhaoma = zhjhaoma;
	}

	/**
	 * @return 子户个数
	 */
	public String getZihugshu() {
		return this.zihugshu;
	}

	/**
	 * @param 子户个数
	 */
	public void setZihugshu(String zihugshu) {
		this.zihugshu = zihugshu;
	}

	/**
	 * @return 卡级别
	 */
	public String getKajibiee() {
		return this.kajibiee;
	}

	/**
	 * @param 卡级别
	 */
	public void setKajibiee(String kajibiee) {
		this.kajibiee = kajibiee;
	}

	/**
	 * @return 账户类别
	 */
	public String getZhhuleib() {
		return this.zhhuleib;
	}

	/**
	 * @param 账户类别
	 */
	public void setZhhuleib(String zhhuleib) {
		this.zhhuleib = zhhuleib;
	}

	/**
	 * @return 是否财政代发户标志
	 */
	public String getCaizdfbz() {
		return this.caizdfbz;
	}

	/**
	 * @param 是否财政代发户标志
	 */
	public void setCaizdfbz(String caizdfbz) {
		this.caizdfbz = caizdfbz;
	}

	/**
	 * @return 备用字段01
	 */
	public String getBeiyzd01() {
		return this.beiyzd01;
	}

	/**
	 * @param 备用字段01
	 */
	public void setBeiyzd01(String beiyzd01) {
		this.beiyzd01 = beiyzd01;
	}

	/**
	 * @return 产品所属对象
	 */
	public String getSuoshudx() {
		return this.suoshudx;
	}

	/**
	 * @param 产品所属对象
	 */
	public void setSuoshudx(String suoshudx) {
		this.suoshudx = suoshudx;
	}

	/**
	 * @return 机构中文名称
	 */
	public String getJigouzwm() {
		return this.jigouzwm;
	}

	/**
	 * @param 机构中文名称
	 */
	public void setJigouzwm(String jigouzwm) {
		this.jigouzwm = jigouzwm;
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
	 * @return 当前账户余额
	 */
	public String getZhhuyuee() {
		return this.zhhuyuee;
	}

	/**
	 * @param 当前账户余额
	 */
	public void setZhhuyuee(String zhhuyuee) {
		this.zhhuyuee = zhhuyuee;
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
	 * @return 最后一笔登折金额
	 */
	public String getZhybdzje() {
		return this.zhybdzje;
	}

	/**
	 * @param 最后一笔登折金额
	 */
	public void setZhybdzje(String zhybdzje) {
		this.zhybdzje = zhybdzje;
	}

	/**
	 * @return 模块
	 */
	public String getMokuaiii() {
		return this.mokuaiii;
	}

	/**
	 * @param 模块
	 */
	public void setMokuaiii(String mokuaiii) {
		this.mokuaiii = mokuaiii;
	}

	/**
	 * @return 名单类型
	 */
	public String getHemdleix() {
		return this.hemdleix;
	}

	/**
	 * @param 名单类型
	 */
	public void setHemdleix(String hemdleix) {
		this.hemdleix = hemdleix;
	}

	/**
	 * @return 业务编码
	 */
	public String getYewubima() {
		return this.yewubima;
	}

	/**
	 * @param 业务编码
	 */
	public void setYewubima(String yewubima) {
		this.yewubima = yewubima;
	}

	/**
	 * @return 商户流水号
	 */
	public String getShanghls() {
		return this.shanghls;
	}

	/**
	 * @param 商户流水号
	 */
	public void setShanghls(String shanghls) {
		this.shanghls = shanghls;
	}

	/**
	 * @return 卡产品编号
	 */
	public String getKachapbh() {
		return this.kachapbh;
	}

	/**
	 * @param 卡产品编号
	 */
	public void setKachapbh(String kachapbh) {
		this.kachapbh = kachapbh;
	}

	/**
	 * @return 备用字符01
	 */
	public String getBeiyzif1() {
		return this.beiyzif1;
	}

	/**
	 * @param 备用字符01
	 */
	public void setBeiyzif1(String beiyzif1) {
		this.beiyzif1 = beiyzif1;
	}

	/**
	 * @return 备用字符02
	 */
	public String getBeiyzif2() {
		return this.beiyzif2;
	}

	/**
	 * @param 备用字符02
	 */
	public void setBeiyzif2(String beiyzif2) {
		this.beiyzif2 = beiyzif2;
	}

	/**
	 * @return 备用字符03
	 */
	public String getBeiyzif3() {
		return this.beiyzif3;
	}

	/**
	 * @param 备用字符03
	 */
	public void setBeiyzif3(String beiyzif3) {
		this.beiyzif3 = beiyzif3;
	}

	/**
	 * @return 备用字符04
	 */
	public String getBeiyzif4() {
		return this.beiyzif4;
	}

	/**
	 * @param 备用字符04
	 */
	public void setBeiyzif4(String beiyzif4) {
		this.beiyzif4 = beiyzif4;
	}

	/**
	 * @return 备用字符05
	 */
	public String getBeiyzif5() {
		return this.beiyzif5;
	}

	/**
	 * @param 备用字符05
	 */
	public void setBeiyzif5(String beiyzif5) {
		this.beiyzif5 = beiyzif5;
	}

	/**
	 * @return 备用金额01
	 */
	public String getBeiyjie1() {
		return this.beiyjie1;
	}

	/**
	 * @param 备用金额01
	 */
	public void setBeiyjie1(String beiyjie1) {
		this.beiyjie1 = beiyjie1;
	}

	/**
	 * @return 备用金额02
	 */
	public String getBeiyjie2() {
		return this.beiyjie2;
	}

	/**
	 * @param 备用金额02
	 */
	public void setBeiyjie2(String beiyjie2) {
		this.beiyjie2 = beiyjie2;
	}

	/**
	 * @return 备用金额03
	 */
	public String getBeiyjie3() {
		return this.beiyjie3;
	}

	/**
	 * @param 备用金额03
	 */
	public void setBeiyjie3(String beiyjie3) {
		this.beiyjie3 = beiyjie3;
	}

	/**
	 * @return 备用金额04
	 */
	public String getBeiyjie4() {
		return this.beiyjie4;
	}

	/**
	 * @param 备用金额04
	 */
	public void setBeiyjie4(String beiyjie4) {
		this.beiyjie4 = beiyjie4;
	}

	/**
	 * @return 备用金额05
	 */
	public String getBeiyjie5() {
		return this.beiyjie5;
	}

	/**
	 * @param 备用金额05
	 */
	public void setBeiyjie5(String beiyjie5) {
		this.beiyjie5 = beiyjie5;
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
	 * @return 是否开通此功能
	 */
	public String getShfktcgn() {
		return this.shfktcgn;
	}

	/**
	 * @param 是否开通此功能
	 */
	public void setShfktcgn(String shfktcgn) {
		this.shfktcgn = shfktcgn;
	}

	/**
	 * @return 是否验证通过
	 */
	public String getShifyztg() {
		return this.shifyztg;
	}

	/**
	 * @param 是否验证通过
	 */
	public void setShifyztg(String shifyztg) {
		this.shifyztg = shifyztg;
	}

	/**
	 * @return 通兑标志
	 */
	public String getTduibzhi() {
		return this.tduibzhi;
	}

	/**
	 * @param 通兑标志
	 */
	public void setTduibzhi(String tduibzhi) {
		this.tduibzhi = tduibzhi;
	}

	/**
	 * @return 现金通兑标志
	 */
	public String getXnjntdbz() {
		return this.xnjntdbz;
	}

	/**
	 * @param 现金通兑标志
	 */
	public void setXnjntdbz(String xnjntdbz) {
		this.xnjntdbz = xnjntdbz;
	}

	/**
	 * @return 转账通兑标志
	 */
	public String getZhnztdbz() {
		return this.zhnztdbz;
	}

	/**
	 * @param 转账通兑标志
	 */
	public void setZhnztdbz(String zhnztdbz) {
		this.zhnztdbz = zhnztdbz;
	}

	/**
	 * @return 通存标志
	 */
	public String getTcunbzhi() {
		return this.tcunbzhi;
	}

	/**
	 * @param 通存标志
	 */
	public void setTcunbzhi(String tcunbzhi) {
		this.tcunbzhi = tcunbzhi;
	}

	/**
	 * @return 通存范围
	 */
	public String getTcunfwei() {
		return this.tcunfwei;
	}

	/**
	 * @param 通存范围
	 */
	public void setTcunfwei(String tcunfwei) {
		this.tcunfwei = tcunfwei;
	}

	/**
	 * @return 现金通存标志
	 */
	public String getXjtcbzhi() {
		return this.xjtcbzhi;
	}

	/**
	 * @param 现金通存标志
	 */
	public void setXjtcbzhi(String xjtcbzhi) {
		this.xjtcbzhi = xjtcbzhi;
	}

	/**
	 * @return 转账通存标志
	 */
	public String getZztcbzhi() {
		return this.zztcbzhi;
	}

	/**
	 * @param 转账通存标志
	 */
	public void setZztcbzhi(String zztcbzhi) {
		this.zztcbzhi = zztcbzhi;
	}

	/**
	 * @return 挂失到期日
	 */
	public String getGshdqiri() {
		return this.gshdqiri;
	}

	/**
	 * @param 挂失到期日
	 */
	public void setGshdqiri(String gshdqiri) {
		this.gshdqiri = gshdqiri;
	}

	/**
	 * @return 旧账号
	 */
	public String getJiuzhaoo() {
		return this.jiuzhaoo;
	}

	/**
	 * @param 旧账号
	 */
	public void setJiuzhaoo(String jiuzhaoo) {
		this.jiuzhaoo = jiuzhaoo;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--账户明细信息--应答--实体
	 */
	public List<MshopDockEsbCBSC023000507LstminxiRespEntity> getLstMshopDockEsbCBSC023000507LstminxiRespEntity() {
		return this.lstMshopDockEsbCBSC023000507LstminxiRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--账户明细信息--应答--实体
	 */
	public void setLstMshopDockEsbCBSC023000507LstminxiRespEntity(List<MshopDockEsbCBSC023000507LstminxiRespEntity> lstMshopDockEsbCBSC023000507LstminxiRespEntity) {
		this.lstMshopDockEsbCBSC023000507LstminxiRespEntity = lstMshopDockEsbCBSC023000507LstminxiRespEntity;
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
	 * @return 是否折配卡标志
	 */
	public String getSfczpkbz() {
		return this.sfczpkbz;
	}

	/**
	 * @param 是否折配卡标志
	 */
	public void setSfczpkbz(String sfczpkbz) {
		this.sfczpkbz = sfczpkbz;
	}

	/**
	 * @return 密码容错次数
	 */
	public String getMimarccs() {
		return this.mimarccs;
	}

	/**
	 * @param 密码容错次数
	 */
	public void setMimarccs(String mimarccs) {
		this.mimarccs = mimarccs;
	}

	/**
	 * @return 卡对象
	 */
	public String getKadxiang() {
		return this.kadxiang;
	}

	/**
	 * @param 卡对象
	 */
	public void setKadxiang(String kadxiang) {
		this.kadxiang = kadxiang;
	}

	/**
	 * @return 证件失效日期
	 */
	public String getZhjsxriq() {
		return this.zhjsxriq;
	}

	/**
	 * @param 证件失效日期
	 */
	public void setZhjsxriq(String zhjsxriq) {
		this.zhjsxriq = zhjsxriq;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSC023000507RespEntityMap() {

		Map<String, Object> mshopDockEsbCBSC023000507RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSC023000507RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSC023000507RespEntityMapAppHead = super.getMshopDockEsbCBSCommonRespEntityMap();
        if (mshopDockEsbCBSC023000507RespEntityMapAppHead != null
        		&& !mshopDockEsbCBSC023000507RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSC023000507RespEntityMapAppHead.size() > 0) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("AppHead", mshopDockEsbCBSC023000507RespEntityMapAppHead);
        }
        // 批次号
        if (super.isNotEmpty(this.picihaoo)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("picihaoo", this.picihaoo);
        }
        // 客户账号
        if (super.isNotEmpty(this.kehuzhao)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kehuzhao", this.kehuzhao);
        }
        // 账户名称
        if (super.isNotEmpty(this.zhhuzwmc)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhhuzwmc", this.zhhuzwmc);
        }
        // 客户账号类型
        if (super.isNotEmpty(this.kehuzhlx)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kehuzhlx", this.kehuzhlx);
        }
        // 账户状态
        if (super.isNotEmpty(this.zhhuztai)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhhuztai", this.zhhuztai);
        }
        // 开户机构
        if (super.isNotEmpty(this.kaihjigo)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kaihjigo", this.kaihjigo);
        }
        // 可用余额
        if (super.isNotEmpty(this.keyongye)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("keyongye", this.keyongye);
        }
        // 账户余额
        if (super.isNotEmpty(this.zhanghye)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhanghye", this.zhanghye);
        }
        // 移动电话
        if (super.isNotEmpty(this.yidongdh)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("yidongdh", this.yidongdh);
        }
        // 凭证状态
        if (super.isNotEmpty(this.pngzztai)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("pngzztai", this.pngzztai);
        }
        // 支付条件
        if (super.isNotEmpty(this.zhfutojn)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhfutojn", this.zhfutojn);
        }
        // 货币代号
        if (super.isNotEmpty(this.huobdaih)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("huobdaih", this.huobdaih);
        }
        // 通兑范围
        if (super.isNotEmpty(this.tduifwei)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("tduifwei", this.tduifwei);
        }
        // 证件种类
        if (super.isNotEmpty(this.zhjnzlei)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhjnzlei", this.zhjnzlei);
        }
        // 证件号码
        if (super.isNotEmpty(this.zhjhaoma)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhjhaoma", this.zhjhaoma);
        }
        // 子户个数
        if (super.isNotEmpty(this.zihugshu)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zihugshu", this.zihugshu);
        }
        // 卡级别
        if (super.isNotEmpty(this.kajibiee)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kajibiee", this.kajibiee);
        }
        // 账户类别
        if (super.isNotEmpty(this.zhhuleib)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhhuleib", this.zhhuleib);
        }
        // 是否财政代发户标志
        if (super.isNotEmpty(this.caizdfbz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("caizdfbz", this.caizdfbz);
        }
        // 备用字段01
        if (super.isNotEmpty(this.beiyzd01)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyzd01", this.beiyzd01);
        }
        // 产品所属对象
        if (super.isNotEmpty(this.suoshudx)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("suoshudx", this.suoshudx);
        }
        // 机构中文名称
        if (super.isNotEmpty(this.jigouzwm)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("jigouzwm", this.jigouzwm);
        }
        // 凭证批号
        if (super.isNotEmpty(this.pngzphao)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("pngzphao", this.pngzphao);
        }
        // 凭证种类
        if (super.isNotEmpty(this.pngzzlei)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("pngzzlei", this.pngzzlei);
        }
        // 凭证序号
        if (super.isNotEmpty(this.pngzxhao)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("pngzxhao", this.pngzxhao);
        }
        // 开户日期
        if (super.isNotEmpty(this.kaihriqi)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kaihriqi", this.kaihriqi);
        }
        // 账户开户柜员
        if (super.isNotEmpty(this.kaihguiy)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kaihguiy", this.kaihguiy);
        }
        // 账户销户机构
        if (super.isNotEmpty(this.xiohjigo)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("xiohjigo", this.xiohjigo);
        }
        // 账户销户日期
        if (super.isNotEmpty(this.xiohriqi)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("xiohriqi", this.xiohriqi);
        }
        // 账户销户柜员
        if (super.isNotEmpty(this.xiohguiy)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("xiohguiy", this.xiohguiy);
        }
        // 账户金额冻结标志
        if (super.isNotEmpty(this.zhjedjbz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhjedjbz", this.zhjedjbz);
        }
        // 账户封闭冻结标志
        if (super.isNotEmpty(this.zhfbdjbz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhfbdjbz", this.zhfbdjbz);
        }
        // 账户只收不付标志
        if (super.isNotEmpty(this.zhzsbfbz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhzsbfbz", this.zhzsbfbz);
        }
        // 账户只付不收标志
        if (super.isNotEmpty(this.zhzfbsbz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhzfbsbz", this.zhzfbsbz);
        }
        // 当前账户余额
        if (super.isNotEmpty(this.zhhuyuee)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhhuyuee", this.zhhuyuee);
        }
        // 账户分类代码1
        if (super.isNotEmpty(this.zhufldm1)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhufldm1", this.zhufldm1);
        }
        // 账户分类代码2
        if (super.isNotEmpty(this.zhufldm2)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhufldm2", this.zhufldm2);
        }
        // 客户号
        if (super.isNotEmpty(this.kehuhaoo)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kehuhaoo", this.kehuhaoo);
        }
        // 最后一笔登折金额
        if (super.isNotEmpty(this.zhybdzje)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhybdzje", this.zhybdzje);
        }
        // 模块
        if (super.isNotEmpty(this.mokuaiii)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("mokuaiii", this.mokuaiii);
        }
        // 名单类型
        if (super.isNotEmpty(this.hemdleix)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("hemdleix", this.hemdleix);
        }
        // 业务编码
        if (super.isNotEmpty(this.yewubima)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("yewubima", this.yewubima);
        }
        // 商户流水号
        if (super.isNotEmpty(this.shanghls)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("shanghls", this.shanghls);
        }
        // 卡产品编号
        if (super.isNotEmpty(this.kachapbh)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kachapbh", this.kachapbh);
        }
        // 备用字符01
        if (super.isNotEmpty(this.beiyzif1)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyzif1", this.beiyzif1);
        }
        // 备用字符02
        if (super.isNotEmpty(this.beiyzif2)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyzif2", this.beiyzif2);
        }
        // 备用字符03
        if (super.isNotEmpty(this.beiyzif3)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyzif3", this.beiyzif3);
        }
        // 备用字符04
        if (super.isNotEmpty(this.beiyzif4)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyzif4", this.beiyzif4);
        }
        // 备用字符05
        if (super.isNotEmpty(this.beiyzif5)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyzif5", this.beiyzif5);
        }
        // 备用金额01
        if (super.isNotEmpty(this.beiyjie1)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyjie1", this.beiyjie1);
        }
        // 备用金额02
        if (super.isNotEmpty(this.beiyjie2)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyjie2", this.beiyjie2);
        }
        // 备用金额03
        if (super.isNotEmpty(this.beiyjie3)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyjie3", this.beiyjie3);
        }
        // 备用金额04
        if (super.isNotEmpty(this.beiyjie4)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyjie4", this.beiyjie4);
        }
        // 备用金额05
        if (super.isNotEmpty(this.beiyjie5)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("beiyjie5", this.beiyjie5);
        }
        // 是否标志
        if (super.isNotEmpty(this.shifoubz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("shifoubz", this.shifoubz);
        }
        // 是否开通此功能
        if (super.isNotEmpty(this.shfktcgn)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("shfktcgn", this.shfktcgn);
        }
        // 是否验证通过
        if (super.isNotEmpty(this.shifyztg)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("shifyztg", this.shifyztg);
        }
        // 通兑标志
        if (super.isNotEmpty(this.tduibzhi)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("tduibzhi", this.tduibzhi);
        }
        // 现金通兑标志
        if (super.isNotEmpty(this.xnjntdbz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("xnjntdbz", this.xnjntdbz);
        }
        // 转账通兑标志
        if (super.isNotEmpty(this.zhnztdbz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhnztdbz", this.zhnztdbz);
        }
        // 通存标志
        if (super.isNotEmpty(this.tcunbzhi)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("tcunbzhi", this.tcunbzhi);
        }
        // 通存范围
        if (super.isNotEmpty(this.tcunfwei)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("tcunfwei", this.tcunfwei);
        }
        // 现金通存标志
        if (super.isNotEmpty(this.xjtcbzhi)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("xjtcbzhi", this.xjtcbzhi);
        }
        // 转账通存标志
        if (super.isNotEmpty(this.zztcbzhi)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zztcbzhi", this.zztcbzhi);
        }
        // 挂失到期日
        if (super.isNotEmpty(this.gshdqiri)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("gshdqiri", this.gshdqiri);
        }
        // 旧账号
        if (super.isNotEmpty(this.jiuzhaoo)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("jiuzhaoo", this.jiuzhaoo);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--账户明细信息--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSC023000507LstminxiRespEntity) && this.lstMshopDockEsbCBSC023000507LstminxiRespEntity.size() > 0) {
            List<Map<String, Object>> lstminxi = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSC023000507LstminxiRespEntity mshopDockEsbCBSC023000507LstminxiRespEntity : this.lstMshopDockEsbCBSC023000507LstminxiRespEntity) {
                lstminxi.add(mshopDockEsbCBSC023000507LstminxiRespEntity.getMshopDockEsbCBSC023000507LstminxiRespEntityMap());
            }
             mshopDockEsbCBSC023000507RespEntityMapBody.put("lstminxi", lstminxi);
        }
        // 卡等级
        if (super.isNotEmpty(this.kadengji)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kadengji", this.kadengji);
        }
        // 是否有折标志
        if (super.isNotEmpty(this.sfyzbzhi)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("sfyzbzhi", this.sfyzbzhi);
        }
        // 机构简称
        if (super.isNotEmpty(this.jigoujch)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("jigoujch", this.jigoujch);
        }
        // 联系人地址
        if (super.isNotEmpty(this.slflxdiz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("slflxdiz", this.slflxdiz);
        }
        // 上日账户余额
        if (super.isNotEmpty(this.shrizhye)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("shrizhye", this.shrizhye);
        }
        // 法人代码
        if (super.isNotEmpty(this.farendma)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("farendma", this.farendma);
        }
        // 是否折配卡标志
        if (super.isNotEmpty(this.sfczpkbz)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("sfczpkbz", this.sfczpkbz);
        }
        // 密码容错次数
        if (super.isNotEmpty(this.mimarccs)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("mimarccs", this.mimarccs);
        }
        // 卡对象
        if (super.isNotEmpty(this.kadxiang)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("kadxiang", this.kadxiang);
        }
        // 证件失效日期
        if (super.isNotEmpty(this.zhjsxriq)) {
            mshopDockEsbCBSC023000507RespEntityMapBody.put("zhjsxriq", this.zhjsxriq);
        }
        mshopDockEsbCBSC023000507RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCBSC023000507RespEntityMap.put("Body", mshopDockEsbCBSC023000507RespEntityMapBody);
		return mshopDockEsbCBSC023000507RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSC023000507RespEntityMap(Map<String, Object> mshopDockEsbCBSC023000507RespEntityMap) {

        Map<String, Object> mshopDockEsbCBSC023000507RespEntityMapHead = (Map<String, Object>) mshopDockEsbCBSC023000507RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCBSC023000507RespEntityMapBody = (Map<String, Object>) mshopDockEsbCBSC023000507RespEntityMap.get("Body");
        if (mshopDockEsbCBSC023000507RespEntityMapHead != null
        		&& !mshopDockEsbCBSC023000507RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCBSC023000507RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCBSC023000507RespEntityMapHead);
        }
        if (mshopDockEsbCBSC023000507RespEntityMapBody == null
        		|| mshopDockEsbCBSC023000507RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCBSC023000507RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCBSC023000507RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCBSC023000507RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCBSC023000507RespEntityMapAppHead != null
        		&& !mshopDockEsbCBSC023000507RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSC023000507RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbCBSCommonRespEntityMap(mshopDockEsbCBSC023000507RespEntityMapAppHead);
        }
        // 批次号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("picihaoo"))) {
            this.picihaoo = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("picihaoo");
        }

        // 客户账号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kehuzhao"))) {
            this.kehuzhao = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kehuzhao");
        }

        // 账户名称
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhhuzwmc"))) {
            this.zhhuzwmc = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhhuzwmc");
        }

        // 客户账号类型
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kehuzhlx"))) {
            this.kehuzhlx = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kehuzhlx");
        }

        // 账户状态
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhhuztai"))) {
            this.zhhuztai = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhhuztai");
        }

        // 开户机构
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kaihjigo"))) {
            this.kaihjigo = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kaihjigo");
        }

        // 可用余额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("keyongye"))) {
            this.keyongye = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("keyongye");
        }

        // 账户余额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhanghye"))) {
            this.zhanghye = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhanghye");
        }

        // 移动电话
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("yidongdh"))) {
            this.yidongdh = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("yidongdh");
        }

        // 凭证状态
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("pngzztai"))) {
            this.pngzztai = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("pngzztai");
        }

        // 支付条件
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhfutojn"))) {
            this.zhfutojn = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhfutojn");
        }

        // 货币代号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("huobdaih"))) {
            this.huobdaih = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("huobdaih");
        }

        // 通兑范围
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("tduifwei"))) {
            this.tduifwei = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("tduifwei");
        }

        // 证件种类
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhjnzlei"))) {
            this.zhjnzlei = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhjnzlei");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhjhaoma"))) {
            this.zhjhaoma = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhjhaoma");
        }

        // 子户个数
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zihugshu"))) {
            this.zihugshu = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zihugshu");
        }

        // 卡级别
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kajibiee"))) {
            this.kajibiee = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kajibiee");
        }

        // 账户类别
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhhuleib"))) {
            this.zhhuleib = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhhuleib");
        }

        // 是否财政代发户标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("caizdfbz"))) {
            this.caizdfbz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("caizdfbz");
        }

        // 备用字段01
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzd01"))) {
            this.beiyzd01 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzd01");
        }

        // 产品所属对象
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("suoshudx"))) {
            this.suoshudx = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("suoshudx");
        }

        // 机构中文名称
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("jigouzwm"))) {
            this.jigouzwm = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("jigouzwm");
        }

        // 凭证批号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("pngzphao"))) {
            this.pngzphao = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("pngzphao");
        }

        // 凭证种类
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("pngzzlei"))) {
            this.pngzzlei = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("pngzzlei");
        }

        // 凭证序号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("pngzxhao"))) {
            this.pngzxhao = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("pngzxhao");
        }

        // 开户日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kaihriqi"))) {
            this.kaihriqi = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kaihriqi");
        }

        // 账户开户柜员
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kaihguiy"))) {
            this.kaihguiy = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kaihguiy");
        }

        // 账户销户机构
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("xiohjigo"))) {
            this.xiohjigo = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("xiohjigo");
        }

        // 账户销户日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("xiohriqi"))) {
            this.xiohriqi = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("xiohriqi");
        }

        // 账户销户柜员
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("xiohguiy"))) {
            this.xiohguiy = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("xiohguiy");
        }

        // 账户金额冻结标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhjedjbz"))) {
            this.zhjedjbz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhjedjbz");
        }

        // 账户封闭冻结标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhfbdjbz"))) {
            this.zhfbdjbz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhfbdjbz");
        }

        // 账户只收不付标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhzsbfbz"))) {
            this.zhzsbfbz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhzsbfbz");
        }

        // 账户只付不收标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhzfbsbz"))) {
            this.zhzfbsbz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhzfbsbz");
        }

        // 当前账户余额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhhuyuee"))) {
            this.zhhuyuee = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhhuyuee");
        }

        // 账户分类代码1
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhufldm1"))) {
            this.zhufldm1 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhufldm1");
        }

        // 账户分类代码2
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhufldm2"))) {
            this.zhufldm2 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhufldm2");
        }

        // 客户号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kehuhaoo"))) {
            this.kehuhaoo = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kehuhaoo");
        }

        // 最后一笔登折金额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhybdzje"))) {
            this.zhybdzje = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhybdzje");
        }

        // 模块
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("mokuaiii"))) {
            this.mokuaiii = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("mokuaiii");
        }

        // 名单类型
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("hemdleix"))) {
            this.hemdleix = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("hemdleix");
        }

        // 业务编码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("yewubima"))) {
            this.yewubima = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("yewubima");
        }

        // 商户流水号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("shanghls"))) {
            this.shanghls = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("shanghls");
        }

        // 卡产品编号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kachapbh"))) {
            this.kachapbh = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kachapbh");
        }

        // 备用字符01
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif1"))) {
            this.beiyzif1 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif1");
        }

        // 备用字符02
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif2"))) {
            this.beiyzif2 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif2");
        }

        // 备用字符03
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif3"))) {
            this.beiyzif3 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif3");
        }

        // 备用字符04
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif4"))) {
            this.beiyzif4 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif4");
        }

        // 备用字符05
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif5"))) {
            this.beiyzif5 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyzif5");
        }

        // 备用金额01
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie1"))) {
            this.beiyjie1 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie1");
        }

        // 备用金额02
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie2"))) {
            this.beiyjie2 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie2");
        }

        // 备用金额03
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie3"))) {
            this.beiyjie3 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie3");
        }

        // 备用金额04
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie4"))) {
            this.beiyjie4 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie4");
        }

        // 备用金额05
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie5"))) {
            this.beiyjie5 = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("beiyjie5");
        }

        // 是否标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("shifoubz"))) {
            this.shifoubz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("shifoubz");
        }

        // 是否开通此功能
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("shfktcgn"))) {
            this.shfktcgn = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("shfktcgn");
        }

        // 是否验证通过
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("shifyztg"))) {
            this.shifyztg = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("shifyztg");
        }

        // 通兑标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("tduibzhi"))) {
            this.tduibzhi = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("tduibzhi");
        }

        // 现金通兑标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("xnjntdbz"))) {
            this.xnjntdbz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("xnjntdbz");
        }

        // 转账通兑标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhnztdbz"))) {
            this.zhnztdbz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhnztdbz");
        }

        // 通存标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("tcunbzhi"))) {
            this.tcunbzhi = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("tcunbzhi");
        }

        // 通存范围
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("tcunfwei"))) {
            this.tcunfwei = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("tcunfwei");
        }

        // 现金通存标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("xjtcbzhi"))) {
            this.xjtcbzhi = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("xjtcbzhi");
        }

        // 转账通存标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zztcbzhi"))) {
            this.zztcbzhi = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zztcbzhi");
        }

        // 挂失到期日
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("gshdqiri"))) {
            this.gshdqiri = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("gshdqiri");
        }

        // 旧账号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("jiuzhaoo"))) {
            this.jiuzhaoo = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("jiuzhaoo");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--账户明细信息--应答--实体
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("lstminxi"))) {
            List<Map<String, Object>> lstminxi = (List<Map<String, Object>>) mshopDockEsbCBSC023000507RespEntityMapBody.get("lstminxi");
            List<MshopDockEsbCBSC023000507LstminxiRespEntity> lstMshopDockEsbCBSC023000507LstminxiRespEntity = new ArrayList<MshopDockEsbCBSC023000507LstminxiRespEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSC023000507LstminxiRespEntityMap: lstminxi) {
                MshopDockEsbCBSC023000507LstminxiRespEntity mshopDockEsbCBSC023000507LstminxiRespEntity = new MshopDockEsbCBSC023000507LstminxiRespEntity();
                mshopDockEsbCBSC023000507LstminxiRespEntity.setMshopDockEsbCBSC023000507LstminxiRespEntityMap(lstMshopDockEsbCBSC023000507LstminxiRespEntityMap);
                lstMshopDockEsbCBSC023000507LstminxiRespEntity.add(mshopDockEsbCBSC023000507LstminxiRespEntity);
            }
            this.lstMshopDockEsbCBSC023000507LstminxiRespEntity = lstMshopDockEsbCBSC023000507LstminxiRespEntity;
        }

        // 卡等级
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kadengji"))) {
            this.kadengji = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kadengji");
        }

        // 是否有折标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("sfyzbzhi"))) {
            this.sfyzbzhi = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("sfyzbzhi");
        }

        // 机构简称
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("jigoujch"))) {
            this.jigoujch = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("jigoujch");
        }

        // 联系人地址
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("slflxdiz"))) {
            this.slflxdiz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("slflxdiz");
        }

        // 上日账户余额
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("shrizhye"))) {
            this.shrizhye = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("shrizhye");
        }

        // 法人代码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("farendma"))) {
            this.farendma = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("farendma");
        }

        // 是否折配卡标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("sfczpkbz"))) {
            this.sfczpkbz = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("sfczpkbz");
        }

        // 密码容错次数
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("mimarccs"))) {
            this.mimarccs = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("mimarccs");
        }

        // 卡对象
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("kadxiang"))) {
            this.kadxiang = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("kadxiang");
        }

        // 证件失效日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntityMapBody.get("zhjsxriq"))) {
            this.zhjsxriq = (String) mshopDockEsbCBSC023000507RespEntityMapBody.get("zhjsxriq");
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
        if (super.isNotEmpty(this.picihaoo) && this.picihaoo.length() > 8) {
            super.setMessage("该请求参数picihaoo:[" + this.picihaoo + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuzhao) && this.kehuzhao.length() > 35) {
            super.setMessage("该请求参数kehuzhao:[" + this.kehuzhao + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhuzwmc) && this.zhhuzwmc.length() > 500) {
            super.setMessage("该请求参数zhhuzwmc:[" + this.zhhuzwmc + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuzhlx) && this.kehuzhlx.length() > 1) {
            super.setMessage("该请求参数kehuzhlx:[" + this.kehuzhlx + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhuztai) && this.zhhuztai.length() > 1) {
            super.setMessage("该请求参数zhhuztai:[" + this.zhhuztai + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.kaihjigo) && this.kaihjigo.length() > 12) {
            super.setMessage("该请求参数kaihjigo:[" + this.kaihjigo + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.keyongye) && this.keyongye.length() > 21) {
            super.setMessage("该请求参数keyongye:[" + this.keyongye + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhanghye) && this.zhanghye.length() > 21) {
            super.setMessage("该请求参数zhanghye:[" + this.zhanghye + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.yidongdh) && this.yidongdh.length() > 80) {
            super.setMessage("该请求参数yidongdh:[" + this.yidongdh + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.pngzztai) && this.pngzztai.length() > 1) {
            super.setMessage("该请求参数pngzztai:[" + this.pngzztai + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhfutojn) && this.zhfutojn.length() > 1) {
            super.setMessage("该请求参数zhfutojn:[" + this.zhfutojn + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.huobdaih) && this.huobdaih.length() > 3) {
            super.setMessage("该请求参数huobdaih:[" + this.huobdaih + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.tduifwei) && this.tduifwei.length() > 1) {
            super.setMessage("该请求参数tduifwei:[" + this.tduifwei + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhjnzlei) && this.zhjnzlei.length() > 6) {
            super.setMessage("该请求参数zhjnzlei:[" + this.zhjnzlei + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhjhaoma) && this.zhjhaoma.length() > 80) {
            super.setMessage("该请求参数zhjhaoma:[" + this.zhjhaoma + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.zihugshu) && this.zihugshu.length() > 19) {
            super.setMessage("该请求参数zihugshu:[" + this.zihugshu + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.kajibiee) && this.kajibiee.length() > 1) {
            super.setMessage("该请求参数kajibiee:[" + this.kajibiee + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhuleib) && this.zhhuleib.length() > 1) {
            super.setMessage("该请求参数zhhuleib:[" + this.zhhuleib + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.caizdfbz) && this.caizdfbz.length() > 1) {
            super.setMessage("该请求参数caizdfbz:[" + this.caizdfbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzd01) && this.beiyzd01.length() > 50) {
            super.setMessage("该请求参数beiyzd01:[" + this.beiyzd01 + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.suoshudx) && this.suoshudx.length() > 1) {
            super.setMessage("该请求参数suoshudx:[" + this.suoshudx + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigouzwm) && this.jigouzwm.length() > 500) {
            super.setMessage("该请求参数jigouzwm:[" + this.jigouzwm + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.pngzphao) && this.pngzphao.length() > 10) {
            super.setMessage("该请求参数pngzphao:[" + this.pngzphao + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.pngzzlei) && this.pngzzlei.length() > 3) {
            super.setMessage("该请求参数pngzzlei:[" + this.pngzzlei + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.pngzxhao) && this.pngzxhao.length() > 20) {
            super.setMessage("该请求参数pngzxhao:[" + this.pngzxhao + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.kaihriqi) && this.kaihriqi.length() > 8) {
            super.setMessage("该请求参数kaihriqi:[" + this.kaihriqi + "]超过规定最大长度（8位）！");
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
        if (super.isNotEmpty(this.zhhuyuee) && this.zhhuyuee.length() > 21) {
            super.setMessage("该请求参数zhhuyuee:[" + this.zhhuyuee + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhufldm1) && this.zhufldm1.length() > 10) {
            super.setMessage("该请求参数zhufldm1:[" + this.zhufldm1 + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhufldm2) && this.zhufldm2.length() > 10) {
            super.setMessage("该请求参数zhufldm2:[" + this.zhufldm2 + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuhaoo) && this.kehuhaoo.length() > 16) {
            super.setMessage("该请求参数kehuhaoo:[" + this.kehuhaoo + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhybdzje) && this.zhybdzje.length() > 17) {
            super.setMessage("该请求参数zhybdzje:[" + this.zhybdzje + "]超过规定最大长度（17位）！");
            return false;
        }
        if (super.isNotEmpty(this.mokuaiii) && this.mokuaiii.length() > 2) {
            super.setMessage("该请求参数mokuaiii:[" + this.mokuaiii + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.hemdleix) && this.hemdleix.length() > 2) {
            super.setMessage("该请求参数hemdleix:[" + this.hemdleix + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.yewubima) && this.yewubima.length() > 32) {
            super.setMessage("该请求参数yewubima:[" + this.yewubima + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.shanghls) && this.shanghls.length() > 32) {
            super.setMessage("该请求参数shanghls:[" + this.shanghls + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.kachapbh) && this.kachapbh.length() > 10) {
            super.setMessage("该请求参数kachapbh:[" + this.kachapbh + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzif1) && this.beiyzif1.length() > 10) {
            super.setMessage("该请求参数beiyzif1:[" + this.beiyzif1 + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzif2) && this.beiyzif2.length() > 10) {
            super.setMessage("该请求参数beiyzif2:[" + this.beiyzif2 + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzif3) && this.beiyzif3.length() > 10) {
            super.setMessage("该请求参数beiyzif3:[" + this.beiyzif3 + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzif4) && this.beiyzif4.length() > 10) {
            super.setMessage("该请求参数beiyzif4:[" + this.beiyzif4 + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzif5) && this.beiyzif5.length() > 10) {
            super.setMessage("该请求参数beiyzif5:[" + this.beiyzif5 + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyjie1) && this.beiyjie1.length() > 21) {
            super.setMessage("该请求参数beiyjie1:[" + this.beiyjie1 + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyjie2) && this.beiyjie2.length() > 21) {
            super.setMessage("该请求参数beiyjie2:[" + this.beiyjie2 + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyjie3) && this.beiyjie3.length() > 21) {
            super.setMessage("该请求参数beiyjie3:[" + this.beiyjie3 + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyjie4) && this.beiyjie4.length() > 21) {
            super.setMessage("该请求参数beiyjie4:[" + this.beiyjie4 + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyjie5) && this.beiyjie5.length() > 21) {
            super.setMessage("该请求参数beiyjie5:[" + this.beiyjie5 + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.shifoubz) && this.shifoubz.length() > 1) {
            super.setMessage("该请求参数shifoubz:[" + this.shifoubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shfktcgn) && this.shfktcgn.length() > 1) {
            super.setMessage("该请求参数shfktcgn:[" + this.shfktcgn + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shifyztg) && this.shifyztg.length() > 1) {
            super.setMessage("该请求参数shifyztg:[" + this.shifyztg + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.tduibzhi) && this.tduibzhi.length() > 1) {
            super.setMessage("该请求参数tduibzhi:[" + this.tduibzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.xnjntdbz) && this.xnjntdbz.length() > 1) {
            super.setMessage("该请求参数xnjntdbz:[" + this.xnjntdbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhnztdbz) && this.zhnztdbz.length() > 1) {
            super.setMessage("该请求参数zhnztdbz:[" + this.zhnztdbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.tcunbzhi) && this.tcunbzhi.length() > 1) {
            super.setMessage("该请求参数tcunbzhi:[" + this.tcunbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.tcunfwei) && this.tcunfwei.length() > 1) {
            super.setMessage("该请求参数tcunfwei:[" + this.tcunfwei + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.xjtcbzhi) && this.xjtcbzhi.length() > 1) {
            super.setMessage("该请求参数xjtcbzhi:[" + this.xjtcbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zztcbzhi) && this.zztcbzhi.length() > 1) {
            super.setMessage("该请求参数zztcbzhi:[" + this.zztcbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.gshdqiri) && this.gshdqiri.length() > 8) {
            super.setMessage("该请求参数gshdqiri:[" + this.gshdqiri + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiuzhaoo) && this.jiuzhaoo.length() > 40) {
            super.setMessage("该请求参数jiuzhaoo:[" + this.jiuzhaoo + "]超过规定最大长度（40位）！");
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
        if (super.isNotEmpty(this.jigoujch) && this.jigoujch.length() > 50) {
            super.setMessage("该请求参数jigoujch:[" + this.jigoujch + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.slflxdiz) && this.slflxdiz.length() > 500) {
            super.setMessage("该请求参数slflxdiz:[" + this.slflxdiz + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.shrizhye) && this.shrizhye.length() > 21) {
            super.setMessage("该请求参数shrizhye:[" + this.shrizhye + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.farendma) && this.farendma.length() > 4) {
            super.setMessage("该请求参数farendma:[" + this.farendma + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.sfczpkbz) && this.sfczpkbz.length() > 1) {
            super.setMessage("该请求参数sfczpkbz:[" + this.sfczpkbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.mimarccs) && this.mimarccs.length() > 19) {
            super.setMessage("该请求参数mimarccs:[" + this.mimarccs + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.kadxiang) && this.kadxiang.length() > 1) {
            super.setMessage("该请求参数kadxiang:[" + this.kadxiang + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhjsxriq) && this.zhjsxriq.length() > 8) {
            super.setMessage("该请求参数zhjsxriq:[" + this.zhjsxriq + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
