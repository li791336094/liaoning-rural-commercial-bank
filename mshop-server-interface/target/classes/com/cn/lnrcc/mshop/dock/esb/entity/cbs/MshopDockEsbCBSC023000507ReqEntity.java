package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023000507-账户信息查询V2.8.xlsx
 */
public class MshopDockEsbCBSC023000507ReqEntity extends MshopDockEsbCBSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 批次号 */
    private String picihaoo = null;

    /** 操作类别 */
    private String caozleib = null;

    /** 客户账号类型 */
    private String kehuzhlx = null;

    /** 客户账号 */
    private String kehuzhao = null;

    /** 货币代号 */
    private String huobdaih = null;

    /** 支付条件 */
    private String zhfutojn = null;

    /** 交易密码 */
    private String jiaoymma = null;

    /** 证件种类 */
    private String zhjnzlei = null;

    /** 证件号码 */
    private String zhjhaoma = null;

    /** 产品码 */
    private String chanpinm = null;

    /** 平台标志 */
    private String pngtaibz = null;

    /** 备用字段01 */
    private String beiyzd01 = null;

    /** CVN码 */
    private String cvnmaaaa = null;

    /** CVN2码 */
    private String cvn2maaa = null;

    /** 是否返回凭证子户明细 */
    private String pngzzhmx = null;

    /** 翻页序号 */
    private String fanyxhao = new String("0");

    /** 账户钞汇标志 */
    private String chaohubz = null;

    /** 子账户序号 */
    private String zhhaoxuh = null;

    /** 起始笔数 */
    private String qishibis = new String("0");

    /** 查询笔数 */
    private String chxunbis = new String("0");

    /** 机构标识码 */
    private String jigobshi = null;

    /** 境内外标志 */
    private String jinneibz = null;

    /** 密码种类 */
    private String mimazlei = null;

    /** 存款种类 */
    private String cunkzlei = null;

    /** 商户流水号 */
    private String shanghls = null;

    /** 是否标志 */
    private String shifoubz = null;

    /** 是否销户标志 */
    private String shifxhbz = null;

    /** 现转标志 */
    private String xianzzbz = null;

    /** 交易机构 */
    private String jiaoyijg = null;

    /** 存入支取标志 */
    private String cunrzqbz = null;

    /** 是否文件标识 */
    private String wenjbzhi = null;

    /** 对账日期 */
    private String duizriqi = null;

    /** 业务种类编号 */
    private String ywzlbhao = null;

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
	 * @return 操作类别
	 */
	public String getCaozleib() {
		return this.caozleib;
	}

	/**
	 * @param 操作类别
	 */
	public void setCaozleib(String caozleib) {
		this.caozleib = caozleib;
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
	 * @return 交易密码
	 */
	public String getJiaoymma() {
		return this.jiaoymma;
	}

	/**
	 * @param 交易密码
	 */
	public void setJiaoymma(String jiaoymma) {
		this.jiaoymma = jiaoymma;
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
	 * @return 产品码
	 */
	public String getChanpinm() {
		return this.chanpinm;
	}

	/**
	 * @param 产品码
	 */
	public void setChanpinm(String chanpinm) {
		this.chanpinm = chanpinm;
	}

	/**
	 * @return 平台标志
	 */
	public String getPngtaibz() {
		return this.pngtaibz;
	}

	/**
	 * @param 平台标志
	 */
	public void setPngtaibz(String pngtaibz) {
		this.pngtaibz = pngtaibz;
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
	 * @return CVN码
	 */
	public String getCvnmaaaa() {
		return this.cvnmaaaa;
	}

	/**
	 * @param CVN码
	 */
	public void setCvnmaaaa(String cvnmaaaa) {
		this.cvnmaaaa = cvnmaaaa;
	}

	/**
	 * @return CVN2码
	 */
	public String getCvn2maaa() {
		return this.cvn2maaa;
	}

	/**
	 * @param CVN2码
	 */
	public void setCvn2maaa(String cvn2maaa) {
		this.cvn2maaa = cvn2maaa;
	}

	/**
	 * @return 是否返回凭证子户明细
	 */
	public String getPngzzhmx() {
		return this.pngzzhmx;
	}

	/**
	 * @param 是否返回凭证子户明细
	 */
	public void setPngzzhmx(String pngzzhmx) {
		this.pngzzhmx = pngzzhmx;
	}

	/**
	 * @return 翻页序号
	 */
	public String getFanyxhao() {
		return this.fanyxhao;
	}

	/**
	 * @param 翻页序号
	 */
	public void setFanyxhao(String fanyxhao) {
		this.fanyxhao = fanyxhao;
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
	 * @return 起始笔数
	 */
	public String getQishibis() {
		return this.qishibis;
	}

	/**
	 * @param 起始笔数
	 */
	public void setQishibis(String qishibis) {
		this.qishibis = qishibis;
	}

	/**
	 * @return 查询笔数
	 */
	public String getChxunbis() {
		return this.chxunbis;
	}

	/**
	 * @param 查询笔数
	 */
	public void setChxunbis(String chxunbis) {
		this.chxunbis = chxunbis;
	}

	/**
	 * @return 机构标识码
	 */
	public String getJigobshi() {
		return this.jigobshi;
	}

	/**
	 * @param 机构标识码
	 */
	public void setJigobshi(String jigobshi) {
		this.jigobshi = jigobshi;
	}

	/**
	 * @return 境内外标志
	 */
	public String getJinneibz() {
		return this.jinneibz;
	}

	/**
	 * @param 境内外标志
	 */
	public void setJinneibz(String jinneibz) {
		this.jinneibz = jinneibz;
	}

	/**
	 * @return 密码种类
	 */
	public String getMimazlei() {
		return this.mimazlei;
	}

	/**
	 * @param 密码种类
	 */
	public void setMimazlei(String mimazlei) {
		this.mimazlei = mimazlei;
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
	 * @return 是否销户标志
	 */
	public String getShifxhbz() {
		return this.shifxhbz;
	}

	/**
	 * @param 是否销户标志
	 */
	public void setShifxhbz(String shifxhbz) {
		this.shifxhbz = shifxhbz;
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
		super.setJiaoyijg(this.jiaoyijg);
	}

	/**
	 * @return 存入支取标志
	 */
	public String getCunrzqbz() {
		return this.cunrzqbz;
	}

	/**
	 * @param 存入支取标志
	 */
	public void setCunrzqbz(String cunrzqbz) {
		this.cunrzqbz = cunrzqbz;
	}

	/**
	 * @return 是否文件标识
	 */
	public String getWenjbzhi() {
		return this.wenjbzhi;
	}

	/**
	 * @param 是否文件标识
	 */
	public void setWenjbzhi(String wenjbzhi) {
		this.wenjbzhi = wenjbzhi;
	}

	/**
	 * @return 对账日期
	 */
	public String getDuizriqi() {
		return this.duizriqi;
	}

	/**
	 * @param 对账日期
	 */
	public void setDuizriqi(String duizriqi) {
		this.duizriqi = duizriqi;
	}

	/**
	 * @return 业务种类编号
	 */
	public String getYwzlbhao() {
		return this.ywzlbhao;
	}

	/**
	 * @param 业务种类编号
	 */
	public void setYwzlbhao(String ywzlbhao) {
		this.ywzlbhao = ywzlbhao;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSC023000507ReqEntityMap() {

		Map<String, Object> mshopDockEsbCBSC023000507ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSC023000507ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSC023000507ReqEntityMapAppHead = super.getMshopDockEsbCBSCommonReqEntityMap();
        if (mshopDockEsbCBSC023000507ReqEntityMapAppHead != null
        		&& !mshopDockEsbCBSC023000507ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSC023000507ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("AppHead", mshopDockEsbCBSC023000507ReqEntityMapAppHead);
        }
        // 批次号
        if (super.isNotEmpty(this.picihaoo)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("picihaoo", this.picihaoo);
        }
        // 操作类别
        mshopDockEsbCBSC023000507ReqEntityMapBody.put("caozleib", this.caozleib);
        // 客户账号类型
        if (super.isNotEmpty(this.kehuzhlx)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("kehuzhlx", this.kehuzhlx);
        }
        // 客户账号
        mshopDockEsbCBSC023000507ReqEntityMapBody.put("kehuzhao", this.kehuzhao);
        // 货币代号
        if (super.isNotEmpty(this.huobdaih)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("huobdaih", this.huobdaih);
        }
        // 支付条件
        if (super.isNotEmpty(this.zhfutojn)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("zhfutojn", this.zhfutojn);
        }
        // 交易密码
        if (super.isNotEmpty(this.jiaoymma)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("jiaoymma", this.jiaoymma);
        }
        // 证件种类
        if (super.isNotEmpty(this.zhjnzlei)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("zhjnzlei", this.zhjnzlei);
        }
        // 证件号码
        if (super.isNotEmpty(this.zhjhaoma)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("zhjhaoma", this.zhjhaoma);
        }
        // 产品码
        if (super.isNotEmpty(this.chanpinm)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("chanpinm", this.chanpinm);
        }
        // 平台标志
        if (super.isNotEmpty(this.pngtaibz)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("pngtaibz", this.pngtaibz);
        }
        // 备用字段01
        if (super.isNotEmpty(this.beiyzd01)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("beiyzd01", this.beiyzd01);
        }
        // CVN码
        if (super.isNotEmpty(this.cvnmaaaa)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("cvnmaaaa", this.cvnmaaaa);
        }
        // CVN2码
        if (super.isNotEmpty(this.cvn2maaa)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("cvn2maaa", this.cvn2maaa);
        }
        // 是否返回凭证子户明细
        if (super.isNotEmpty(this.pngzzhmx)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("pngzzhmx", this.pngzzhmx);
        }
        // 翻页序号
        if (super.isNotEmpty(this.fanyxhao)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("fanyxhao", this.fanyxhao);
        }
        // 账户钞汇标志
        if (super.isNotEmpty(this.chaohubz)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("chaohubz", this.chaohubz);
        }
        // 子账户序号
        if (super.isNotEmpty(this.zhhaoxuh)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("zhhaoxuh", this.zhhaoxuh);
        }
        // 起始笔数
        mshopDockEsbCBSC023000507ReqEntityMapBody.put("qishibis", this.qishibis);
        // 查询笔数
        mshopDockEsbCBSC023000507ReqEntityMapBody.put("chxunbis", this.chxunbis);
        // 机构标识码
        if (super.isNotEmpty(this.jigobshi)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("jigobshi", this.jigobshi);
        }
        // 境内外标志
        if (super.isNotEmpty(this.jinneibz)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("jinneibz", this.jinneibz);
        }
        // 密码种类
        if (super.isNotEmpty(this.mimazlei)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("mimazlei", this.mimazlei);
        }
        // 存款种类
        if (super.isNotEmpty(this.cunkzlei)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("cunkzlei", this.cunkzlei);
        }
        // 商户流水号
        if (super.isNotEmpty(this.shanghls)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("shanghls", this.shanghls);
        }
        // 是否标志
        if (super.isNotEmpty(this.shifoubz)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("shifoubz", this.shifoubz);
        }
        // 是否销户标志
        if (super.isNotEmpty(this.shifxhbz)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("shifxhbz", this.shifxhbz);
        }
        // 现转标志
        if (super.isNotEmpty(this.xianzzbz)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("xianzzbz", this.xianzzbz);
        }
        // 交易机构
        if (super.isNotEmpty(this.jiaoyijg)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("jiaoyijg", this.jiaoyijg);
        }
        // 存入支取标志
        if (super.isNotEmpty(this.cunrzqbz)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("cunrzqbz", this.cunrzqbz);
        }
        // 是否文件标识
        if (super.isNotEmpty(this.wenjbzhi)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("wenjbzhi", this.wenjbzhi);
        }
        // 对账日期
        if (super.isNotEmpty(this.duizriqi)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("duizriqi", this.duizriqi);
        }
        // 业务种类编号
        if (super.isNotEmpty(this.ywzlbhao)) {
            mshopDockEsbCBSC023000507ReqEntityMapBody.put("ywzlbhao", this.ywzlbhao);
        }
        mshopDockEsbCBSC023000507ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCBSC023000507ReqEntityMap.put("Body", mshopDockEsbCBSC023000507ReqEntityMapBody);
		return mshopDockEsbCBSC023000507ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSC023000507ReqEntityMap(Map<String, Object> mshopDockEsbCBSC023000507ReqEntityMap) {

        Map<String, Object> mshopDockEsbCBSC023000507ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCBSC023000507ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCBSC023000507ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCBSC023000507ReqEntityMap.get("Body");
        if (mshopDockEsbCBSC023000507ReqEntityMapHead != null
        		&& !mshopDockEsbCBSC023000507ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCBSC023000507ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCBSC023000507ReqEntityMapHead);
        }
        if (mshopDockEsbCBSC023000507ReqEntityMapBody == null
        		|| mshopDockEsbCBSC023000507ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCBSC023000507ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCBSC023000507ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCBSC023000507ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCBSC023000507ReqEntityMapAppHead != null
        		&& !mshopDockEsbCBSC023000507ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSC023000507ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbCBSCommonReqEntityMap(mshopDockEsbCBSC023000507ReqEntityMapAppHead);
        }
        // 批次号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("picihaoo"))) {
            this.picihaoo = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("picihaoo");
        }

        // 操作类别
        this.caozleib = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("caozleib");
        // 客户账号类型
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("kehuzhlx"))) {
            this.kehuzhlx = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("kehuzhlx");
        }

        // 客户账号
        this.kehuzhao = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("kehuzhao");
        // 货币代号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("huobdaih"))) {
            this.huobdaih = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("huobdaih");
        }

        // 支付条件
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("zhfutojn"))) {
            this.zhfutojn = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("zhfutojn");
        }

        // 交易密码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("jiaoymma"))) {
            this.jiaoymma = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("jiaoymma");
        }

        // 证件种类
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("zhjnzlei"))) {
            this.zhjnzlei = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("zhjnzlei");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("zhjhaoma"))) {
            this.zhjhaoma = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("zhjhaoma");
        }

        // 产品码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("chanpinm"))) {
            this.chanpinm = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("chanpinm");
        }

        // 平台标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("pngtaibz"))) {
            this.pngtaibz = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("pngtaibz");
        }

        // 备用字段01
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("beiyzd01"))) {
            this.beiyzd01 = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("beiyzd01");
        }

        // CVN码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("cvnmaaaa"))) {
            this.cvnmaaaa = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("cvnmaaaa");
        }

        // CVN2码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("cvn2maaa"))) {
            this.cvn2maaa = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("cvn2maaa");
        }

        // 是否返回凭证子户明细
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("pngzzhmx"))) {
            this.pngzzhmx = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("pngzzhmx");
        }

        // 翻页序号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("fanyxhao"))) {
            this.fanyxhao = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("fanyxhao");
        }

        // 账户钞汇标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("chaohubz"))) {
            this.chaohubz = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("chaohubz");
        }

        // 子账户序号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("zhhaoxuh"))) {
            this.zhhaoxuh = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("zhhaoxuh");
        }

        // 起始笔数
        this.qishibis = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("qishibis");
        // 查询笔数
        this.chxunbis = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("chxunbis");
        // 机构标识码
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("jigobshi"))) {
            this.jigobshi = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("jigobshi");
        }

        // 境内外标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("jinneibz"))) {
            this.jinneibz = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("jinneibz");
        }

        // 密码种类
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("mimazlei"))) {
            this.mimazlei = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("mimazlei");
        }

        // 存款种类
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("cunkzlei"))) {
            this.cunkzlei = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("cunkzlei");
        }

        // 商户流水号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("shanghls"))) {
            this.shanghls = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("shanghls");
        }

        // 是否标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("shifoubz"))) {
            this.shifoubz = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("shifoubz");
        }

        // 是否销户标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("shifxhbz"))) {
            this.shifxhbz = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("shifxhbz");
        }

        // 现转标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("xianzzbz"))) {
            this.xianzzbz = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("xianzzbz");
        }

        // 交易机构
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("jiaoyijg"))) {
            this.jiaoyijg = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("jiaoyijg");
        }

        // 存入支取标志
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("cunrzqbz"))) {
            this.cunrzqbz = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("cunrzqbz");
        }

        // 是否文件标识
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("wenjbzhi"))) {
            this.wenjbzhi = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("wenjbzhi");
        }

        // 对账日期
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("duizriqi"))) {
            this.duizriqi = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("duizriqi");
        }

        // 业务种类编号
        if (super.isNotEmpty(mshopDockEsbCBSC023000507ReqEntityMapBody.get("ywzlbhao"))) {
            this.ywzlbhao = (String) mshopDockEsbCBSC023000507ReqEntityMapBody.get("ywzlbhao");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.caozleib)) {
            super.setMessage("该请求参数caozleib为空！");
            return false;
        }
        if (super.isEmpty(this.kehuzhao)) {
            super.setMessage("该请求参数kehuzhao为空！");
            return false;
        }
        if (super.isEmpty(this.qishibis)) {
            super.setMessage("该请求参数qishibis为空！");
            return false;
        }
        if (super.isEmpty(this.chxunbis)) {
            super.setMessage("该请求参数chxunbis为空！");
            return false;
        }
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
        if (super.isNotEmpty(this.caozleib) && this.caozleib.length() > 1) {
            super.setMessage("该请求参数caozleib:[" + this.caozleib + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuzhlx) && this.kehuzhlx.length() > 1) {
            super.setMessage("该请求参数kehuzhlx:[" + this.kehuzhlx + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuzhao) && this.kehuzhao.length() > 35) {
            super.setMessage("该请求参数kehuzhao:[" + this.kehuzhao + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.huobdaih) && this.huobdaih.length() > 3) {
            super.setMessage("该请求参数huobdaih:[" + this.huobdaih + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhfutojn) && this.zhfutojn.length() > 1) {
            super.setMessage("该请求参数zhfutojn:[" + this.zhfutojn + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoymma) && this.jiaoymma.length() > 32) {
            super.setMessage("该请求参数jiaoymma:[" + this.jiaoymma + "]超过规定最大长度（32位）！");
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
        if (super.isNotEmpty(this.chanpinm) && this.chanpinm.length() > 10) {
            super.setMessage("该请求参数chanpinm:[" + this.chanpinm + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.pngtaibz) && this.pngtaibz.length() > 10) {
            super.setMessage("该请求参数pngtaibz:[" + this.pngtaibz + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyzd01) && this.beiyzd01.length() > 50) {
            super.setMessage("该请求参数beiyzd01:[" + this.beiyzd01 + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.cvnmaaaa) && this.cvnmaaaa.length() > 8) {
            super.setMessage("该请求参数cvnmaaaa:[" + this.cvnmaaaa + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.cvn2maaa) && this.cvn2maaa.length() > 8) {
            super.setMessage("该请求参数cvn2maaa:[" + this.cvn2maaa + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.pngzzhmx) && this.pngzzhmx.length() > 1) {
            super.setMessage("该请求参数pngzzhmx:[" + this.pngzzhmx + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.fanyxhao) && this.fanyxhao.length() > 19) {
            super.setMessage("该请求参数fanyxhao:[" + this.fanyxhao + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.chaohubz) && this.chaohubz.length() > 1) {
            super.setMessage("该请求参数chaohubz:[" + this.chaohubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhaoxuh) && this.zhhaoxuh.length() > 10) {
            super.setMessage("该请求参数zhhaoxuh:[" + this.zhhaoxuh + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.qishibis) && this.qishibis.length() > 19) {
            super.setMessage("该请求参数qishibis:[" + this.qishibis + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.chxunbis) && this.chxunbis.length() > 19) {
            super.setMessage("该请求参数chxunbis:[" + this.chxunbis + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigobshi) && this.jigobshi.length() > 40) {
            super.setMessage("该请求参数jigobshi:[" + this.jigobshi + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.jinneibz) && this.jinneibz.length() > 1) {
            super.setMessage("该请求参数jinneibz:[" + this.jinneibz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.mimazlei) && this.mimazlei.length() > 2) {
            super.setMessage("该请求参数mimazlei:[" + this.mimazlei + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.cunkzlei) && this.cunkzlei.length() > 2) {
            super.setMessage("该请求参数cunkzlei:[" + this.cunkzlei + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.shanghls) && this.shanghls.length() > 32) {
            super.setMessage("该请求参数shanghls:[" + this.shanghls + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.shifoubz) && this.shifoubz.length() > 1) {
            super.setMessage("该请求参数shifoubz:[" + this.shifoubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shifxhbz) && this.shifxhbz.length() > 1) {
            super.setMessage("该请求参数shifxhbz:[" + this.shifxhbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.xianzzbz) && this.xianzzbz.length() > 1) {
            super.setMessage("该请求参数xianzzbz:[" + this.xianzzbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyijg) && this.jiaoyijg.length() > 12) {
            super.setMessage("该请求参数jiaoyijg:[" + this.jiaoyijg + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.cunrzqbz) && this.cunrzqbz.length() > 1) {
            super.setMessage("该请求参数cunrzqbz:[" + this.cunrzqbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.wenjbzhi) && this.wenjbzhi.length() > 1) {
            super.setMessage("该请求参数wenjbzhi:[" + this.wenjbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.duizriqi) && this.duizriqi.length() > 8) {
            super.setMessage("该请求参数duizriqi:[" + this.duizriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.ywzlbhao) && this.ywzlbhao.length() > 30) {
            super.setMessage("该请求参数ywzlbhao:[" + this.ywzlbhao + "]超过规定最大长度（30位）！");
            return false;
        }
		return true;
	}

}
