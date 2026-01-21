package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000438-智能厅堂系统客户详细信息查询V1.0.xlsx
 */
public class MshopDockEsbBSSC013000438ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户账号 */
    private String kehuzhao = null;

    /** 查询类型 */
    private String chaxleix = null;

    /** 产品定活标志 */
    private String dinhuobz = null;

    /** 机构号 */
    private String jigouhao = null;

    /** 密码种类 */
    private String mimazlei = null;

    /** 子账户序号 */
    private String zhhaoxuh = null;

    /** 货币代号 */
    private String huobdaih = null;

    /** 产品编号 */
    private String chapbhao = null;

    /** 账户钞汇标志 */
    private String chaohubz = null;

    /** 起始日期 */
    private String qishriqi = null;

    /** 终止日期 */
    private String zhzhriqi = null;

    /** 查询密码 */
    private String chaxmima = null;

    /** 是否收费标志 */
    private String sfsfbzhi = null;

    /** 起始笔数 */
    private String qishibis = null;

    /** 查询笔数 */
    private String chxunbis = null;

    /** 查询范围 */
    private String chaxfanw = null;

    /** 交易币种 */
    private String jiaoybiz = null;

    /** 柜员流水号 */
    private String guiylius = null;

    /** 是否标志 */
    private String shifoubz = null;

    /** 标志值 */
    private String biaozhiz = null;

    /** 借贷标志 */
    private String jiedaibz = null;

    /** 交易渠道 */
    private String qdaoleix = null;

    /** 最小金额 */
    private String zxjineee = null;

    /** 最大金额 */
    private String zdjineee = null;

    /** 起始时间 */
    private String qishisjj = null;

    /** 终止时间 */
    private String zhongzsj = null;

    /** 查询打印标识 */
    private String chaxdybz = null;

    /** 渠道 */
    private String qudaohao = null;

    /** 是否查询关联账户 */
    private String sfcxglzh = null;

    /** 明细序号 */
    private String mxixuhao = null;

    /** 摘要代码 */
    private String zhaiyodm = null;

    /** 对方户名 */
    private String duifminc = null;

    /** 交易金额 */
    private String jiaoyije = null;

    /** 现转标志 */
    private String xianzzbz = null;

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
	 * @return 查询类型
	 */
	public String getChaxleix() {
		return this.chaxleix;
	}

	/**
	 * @param 查询类型
	 */
	public void setChaxleix(String chaxleix) {
		this.chaxleix = chaxleix;
	}

	/**
	 * @return 产品定活标志
	 */
	public String getDinhuobz() {
		return this.dinhuobz;
	}

	/**
	 * @param 产品定活标志
	 */
	public void setDinhuobz(String dinhuobz) {
		this.dinhuobz = dinhuobz;
	}

	/**
	 * @return 机构号
	 */
	public String getJigouhao() {
		return this.jigouhao;
	}

	/**
	 * @param 机构号
	 */
	public void setJigouhao(String jigouhao) {
		this.jigouhao = jigouhao;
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
	 * @return 起始日期
	 */
	public String getQishriqi() {
		return this.qishriqi;
	}

	/**
	 * @param 起始日期
	 */
	public void setQishriqi(String qishriqi) {
		this.qishriqi = qishriqi;
	}

	/**
	 * @return 终止日期
	 */
	public String getZhzhriqi() {
		return this.zhzhriqi;
	}

	/**
	 * @param 终止日期
	 */
	public void setZhzhriqi(String zhzhriqi) {
		this.zhzhriqi = zhzhriqi;
	}

	/**
	 * @return 查询密码
	 */
	public String getChaxmima() {
		return this.chaxmima;
	}

	/**
	 * @param 查询密码
	 */
	public void setChaxmima(String chaxmima) {
		this.chaxmima = chaxmima;
	}

	/**
	 * @return 是否收费标志
	 */
	public String getSfsfbzhi() {
		return this.sfsfbzhi;
	}

	/**
	 * @param 是否收费标志
	 */
	public void setSfsfbzhi(String sfsfbzhi) {
		this.sfsfbzhi = sfsfbzhi;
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
	 * @return 查询范围
	 */
	public String getChaxfanw() {
		return this.chaxfanw;
	}

	/**
	 * @param 查询范围
	 */
	public void setChaxfanw(String chaxfanw) {
		this.chaxfanw = chaxfanw;
	}

	/**
	 * @return 交易币种
	 */
	public String getJiaoybiz() {
		return this.jiaoybiz;
	}

	/**
	 * @param 交易币种
	 */
	public void setJiaoybiz(String jiaoybiz) {
		this.jiaoybiz = jiaoybiz;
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
	 * @return 标志值
	 */
	public String getBiaozhiz() {
		return this.biaozhiz;
	}

	/**
	 * @param 标志值
	 */
	public void setBiaozhiz(String biaozhiz) {
		this.biaozhiz = biaozhiz;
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
	 * @return 最小金额
	 */
	public String getZxjineee() {
		return this.zxjineee;
	}

	/**
	 * @param 最小金额
	 */
	public void setZxjineee(String zxjineee) {
		this.zxjineee = zxjineee;
	}

	/**
	 * @return 最大金额
	 */
	public String getZdjineee() {
		return this.zdjineee;
	}

	/**
	 * @param 最大金额
	 */
	public void setZdjineee(String zdjineee) {
		this.zdjineee = zdjineee;
	}

	/**
	 * @return 起始时间
	 */
	public String getQishisjj() {
		return this.qishisjj;
	}

	/**
	 * @param 起始时间
	 */
	public void setQishisjj(String qishisjj) {
		this.qishisjj = qishisjj;
	}

	/**
	 * @return 终止时间
	 */
	public String getZhongzsj() {
		return this.zhongzsj;
	}

	/**
	 * @param 终止时间
	 */
	public void setZhongzsj(String zhongzsj) {
		this.zhongzsj = zhongzsj;
	}

	/**
	 * @return 查询打印标识
	 */
	public String getChaxdybz() {
		return this.chaxdybz;
	}

	/**
	 * @param 查询打印标识
	 */
	public void setChaxdybz(String chaxdybz) {
		this.chaxdybz = chaxdybz;
	}

	/**
	 * @return 渠道
	 */
	public String getQudaohao() {
		return this.qudaohao;
	}

	/**
	 * @param 渠道
	 */
	public void setQudaohao(String qudaohao) {
		this.qudaohao = qudaohao;
	}

	/**
	 * @return 是否查询关联账户
	 */
	public String getSfcxglzh() {
		return this.sfcxglzh;
	}

	/**
	 * @param 是否查询关联账户
	 */
	public void setSfcxglzh(String sfcxglzh) {
		this.sfcxglzh = sfcxglzh;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC013000438ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC013000438ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC013000438ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC013000438ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC013000438ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC013000438ReqEntityMapAppHead);
        }
        // 客户账号
        mshopDockEsbBSSC013000438ReqEntityMapBody.put("kehuzhao", this.kehuzhao);
        // 查询类型
        if (super.isNotEmpty(this.chaxleix)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("chaxleix", this.chaxleix);
        }
        // 产品定活标志
        if (super.isNotEmpty(this.dinhuobz)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("dinhuobz", this.dinhuobz);
        }
        // 机构号
        if (super.isNotEmpty(this.jigouhao)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("jigouhao", this.jigouhao);
        }
        // 密码种类
        if (super.isNotEmpty(this.mimazlei)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("mimazlei", this.mimazlei);
        }
        // 子账户序号
        if (super.isNotEmpty(this.zhhaoxuh)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("zhhaoxuh", this.zhhaoxuh);
        }
        // 货币代号
        if (super.isNotEmpty(this.huobdaih)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("huobdaih", this.huobdaih);
        }
        // 产品编号
        if (super.isNotEmpty(this.chapbhao)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("chapbhao", this.chapbhao);
        }
        // 账户钞汇标志
        if (super.isNotEmpty(this.chaohubz)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("chaohubz", this.chaohubz);
        }
        // 起始日期
        if (super.isNotEmpty(this.qishriqi)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("qishriqi", this.qishriqi);
        }
        // 终止日期
        if (super.isNotEmpty(this.zhzhriqi)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("zhzhriqi", this.zhzhriqi);
        }
        // 查询密码
        if (super.isNotEmpty(this.chaxmima)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("chaxmima", this.chaxmima);
        }
        // 是否收费标志
        if (super.isNotEmpty(this.sfsfbzhi)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("sfsfbzhi", this.sfsfbzhi);
        }
        // 起始笔数
        if (super.isNotEmpty(this.qishibis)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("qishibis", this.qishibis);
        }
        // 查询笔数
        if (super.isNotEmpty(this.chxunbis)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("chxunbis", this.chxunbis);
        }
        // 查询范围
        if (super.isNotEmpty(this.chaxfanw)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("chaxfanw", this.chaxfanw);
        }
        // 交易币种
        if (super.isNotEmpty(this.jiaoybiz)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("jiaoybiz", this.jiaoybiz);
        }
        // 柜员流水号
        if (super.isNotEmpty(this.guiylius)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("guiylius", this.guiylius);
        }
        // 是否标志
        if (super.isNotEmpty(this.shifoubz)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("shifoubz", this.shifoubz);
        }
        // 标志值
        if (super.isNotEmpty(this.biaozhiz)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("biaozhiz", this.biaozhiz);
        }
        // 借贷标志
        if (super.isNotEmpty(this.jiedaibz)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("jiedaibz", this.jiedaibz);
        }
        // 交易渠道
        if (super.isNotEmpty(this.qdaoleix)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("qdaoleix", this.qdaoleix);
        }
        // 最小金额
        if (super.isNotEmpty(this.zxjineee)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("zxjineee", this.zxjineee);
        }
        // 最大金额
        if (super.isNotEmpty(this.zdjineee)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("zdjineee", this.zdjineee);
        }
        // 起始时间
        if (super.isNotEmpty(this.qishisjj)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("qishisjj", this.qishisjj);
        }
        // 终止时间
        if (super.isNotEmpty(this.zhongzsj)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("zhongzsj", this.zhongzsj);
        }
        // 查询打印标识
        if (super.isNotEmpty(this.chaxdybz)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("chaxdybz", this.chaxdybz);
        }
        // 渠道
        if (super.isNotEmpty(this.qudaohao)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("qudaohao", this.qudaohao);
        }
        // 是否查询关联账户
        if (super.isNotEmpty(this.sfcxglzh)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("sfcxglzh", this.sfcxglzh);
        }
        // 明细序号
        if (super.isNotEmpty(this.mxixuhao)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("mxixuhao", this.mxixuhao);
        }
        // 摘要代码
        if (super.isNotEmpty(this.zhaiyodm)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("zhaiyodm", this.zhaiyodm);
        }
        // 对方户名
        if (super.isNotEmpty(this.duifminc)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("duifminc", this.duifminc);
        }
        // 交易金额
        if (super.isNotEmpty(this.jiaoyije)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("jiaoyije", this.jiaoyije);
        }
        // 现转标志
        if (super.isNotEmpty(this.xianzzbz)) {
            mshopDockEsbBSSC013000438ReqEntityMapBody.put("xianzzbz", this.xianzzbz);
        }
        mshopDockEsbBSSC013000438ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC013000438ReqEntityMap.put("Body", mshopDockEsbBSSC013000438ReqEntityMapBody);
		return mshopDockEsbBSSC013000438ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC013000438ReqEntityMap(Map<String, Object> mshopDockEsbBSSC013000438ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC013000438ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC013000438ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC013000438ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC013000438ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC013000438ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC013000438ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC013000438ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC013000438ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC013000438ReqEntityMapBody == null
        		|| mshopDockEsbBSSC013000438ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC013000438ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC013000438ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC013000438ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC013000438ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC013000438ReqEntityMapAppHead);
        }
        // 客户账号
        this.kehuzhao = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("kehuzhao");
        // 查询类型
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaxleix"))) {
            this.chaxleix = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaxleix");
        }

        // 产品定活标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("dinhuobz"))) {
            this.dinhuobz = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("dinhuobz");
        }

        // 机构号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("jigouhao"))) {
            this.jigouhao = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("jigouhao");
        }

        // 密码种类
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("mimazlei"))) {
            this.mimazlei = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("mimazlei");
        }

        // 子账户序号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("zhhaoxuh"))) {
            this.zhhaoxuh = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("zhhaoxuh");
        }

        // 货币代号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("huobdaih"))) {
            this.huobdaih = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("huobdaih");
        }

        // 产品编号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("chapbhao"))) {
            this.chapbhao = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("chapbhao");
        }

        // 账户钞汇标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaohubz"))) {
            this.chaohubz = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaohubz");
        }

        // 起始日期
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("qishriqi"))) {
            this.qishriqi = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("qishriqi");
        }

        // 终止日期
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("zhzhriqi"))) {
            this.zhzhriqi = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("zhzhriqi");
        }

        // 查询密码
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaxmima"))) {
            this.chaxmima = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaxmima");
        }

        // 是否收费标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("sfsfbzhi"))) {
            this.sfsfbzhi = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("sfsfbzhi");
        }

        // 起始笔数
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("qishibis"))) {
            this.qishibis = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("qishibis");
        }

        // 查询笔数
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("chxunbis"))) {
            this.chxunbis = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("chxunbis");
        }

        // 查询范围
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaxfanw"))) {
            this.chaxfanw = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaxfanw");
        }

        // 交易币种
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("jiaoybiz"))) {
            this.jiaoybiz = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("jiaoybiz");
        }

        // 柜员流水号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("guiylius"))) {
            this.guiylius = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("guiylius");
        }

        // 是否标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("shifoubz"))) {
            this.shifoubz = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("shifoubz");
        }

        // 标志值
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("biaozhiz"))) {
            this.biaozhiz = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("biaozhiz");
        }

        // 借贷标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("jiedaibz"))) {
            this.jiedaibz = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("jiedaibz");
        }

        // 交易渠道
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("qdaoleix"))) {
            this.qdaoleix = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("qdaoleix");
        }

        // 最小金额
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("zxjineee"))) {
            this.zxjineee = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("zxjineee");
        }

        // 最大金额
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("zdjineee"))) {
            this.zdjineee = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("zdjineee");
        }

        // 起始时间
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("qishisjj"))) {
            this.qishisjj = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("qishisjj");
        }

        // 终止时间
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("zhongzsj"))) {
            this.zhongzsj = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("zhongzsj");
        }

        // 查询打印标识
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaxdybz"))) {
            this.chaxdybz = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("chaxdybz");
        }

        // 渠道
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("qudaohao"))) {
            this.qudaohao = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("qudaohao");
        }

        // 是否查询关联账户
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("sfcxglzh"))) {
            this.sfcxglzh = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("sfcxglzh");
        }

        // 明细序号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("mxixuhao"))) {
            this.mxixuhao = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("mxixuhao");
        }

        // 摘要代码
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("zhaiyodm"))) {
            this.zhaiyodm = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("zhaiyodm");
        }

        // 对方户名
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("duifminc"))) {
            this.duifminc = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("duifminc");
        }

        // 交易金额
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("jiaoyije"))) {
            this.jiaoyije = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("jiaoyije");
        }

        // 现转标志
        if (super.isNotEmpty(mshopDockEsbBSSC013000438ReqEntityMapBody.get("xianzzbz"))) {
            this.xianzzbz = (String) mshopDockEsbBSSC013000438ReqEntityMapBody.get("xianzzbz");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.kehuzhao)) {
            super.setMessage("该请求参数kehuzhao为空！");
            return false;
        }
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
        if (super.isNotEmpty(this.chaxleix) && this.chaxleix.length() > 1) {
            super.setMessage("该请求参数chaxleix:[" + this.chaxleix + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.dinhuobz) && this.dinhuobz.length() > 1) {
            super.setMessage("该请求参数dinhuobz:[" + this.dinhuobz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigouhao) && this.jigouhao.length() > 12) {
            super.setMessage("该请求参数jigouhao:[" + this.jigouhao + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.mimazlei) && this.mimazlei.length() > 2) {
            super.setMessage("该请求参数mimazlei:[" + this.mimazlei + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhhaoxuh) && this.zhhaoxuh.length() > 10) {
            super.setMessage("该请求参数zhhaoxuh:[" + this.zhhaoxuh + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.huobdaih) && this.huobdaih.length() > 3) {
            super.setMessage("该请求参数huobdaih:[" + this.huobdaih + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.chapbhao) && this.chapbhao.length() > 10) {
            super.setMessage("该请求参数chapbhao:[" + this.chapbhao + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.chaohubz) && this.chaohubz.length() > 1) {
            super.setMessage("该请求参数chaohubz:[" + this.chaohubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.qishriqi) && this.qishriqi.length() > 8) {
            super.setMessage("该请求参数qishriqi:[" + this.qishriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhzhriqi) && this.zhzhriqi.length() > 8) {
            super.setMessage("该请求参数zhzhriqi:[" + this.zhzhriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.chaxmima) && this.chaxmima.length() > 32) {
            super.setMessage("该请求参数chaxmima:[" + this.chaxmima + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.sfsfbzhi) && this.sfsfbzhi.length() > 1) {
            super.setMessage("该请求参数sfsfbzhi:[" + this.sfsfbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.qishibis) && this.qishibis.length() > 5) {
            super.setMessage("该请求参数qishibis:[" + this.qishibis + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.chxunbis) && this.chxunbis.length() > 5) {
            super.setMessage("该请求参数chxunbis:[" + this.chxunbis + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.chaxfanw) && this.chaxfanw.length() > 1) {
            super.setMessage("该请求参数chaxfanw:[" + this.chaxfanw + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoybiz) && this.jiaoybiz.length() > 3) {
            super.setMessage("该请求参数jiaoybiz:[" + this.jiaoybiz + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.guiylius) && this.guiylius.length() > 32) {
            super.setMessage("该请求参数guiylius:[" + this.guiylius + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.shifoubz) && this.shifoubz.length() > 1) {
            super.setMessage("该请求参数shifoubz:[" + this.shifoubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.biaozhiz) && this.biaozhiz.length() > 50) {
            super.setMessage("该请求参数biaozhiz:[" + this.biaozhiz + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiedaibz) && this.jiedaibz.length() > 1) {
            super.setMessage("该请求参数jiedaibz:[" + this.jiedaibz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.qdaoleix) && this.qdaoleix.length() > 9) {
            super.setMessage("该请求参数qdaoleix:[" + this.qdaoleix + "]超过规定最大长度（9位）！");
            return false;
        }
        if (super.isNotEmpty(this.zxjineee) && this.zxjineee.length() > 19) {
            super.setMessage("该请求参数zxjineee:[" + this.zxjineee + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.zdjineee) && this.zdjineee.length() > 19) {
            super.setMessage("该请求参数zdjineee:[" + this.zdjineee + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.qishisjj) && this.qishisjj.length() > 22) {
            super.setMessage("该请求参数qishisjj:[" + this.qishisjj + "]超过规定最大长度（22位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhongzsj) && this.zhongzsj.length() > 22) {
            super.setMessage("该请求参数zhongzsj:[" + this.zhongzsj + "]超过规定最大长度（22位）！");
            return false;
        }
        if (super.isNotEmpty(this.chaxdybz) && this.chaxdybz.length() > 1) {
            super.setMessage("该请求参数chaxdybz:[" + this.chaxdybz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.qudaohao) && this.qudaohao.length() > 9) {
            super.setMessage("该请求参数qudaohao:[" + this.qudaohao + "]超过规定最大长度（9位）！");
            return false;
        }
        if (super.isNotEmpty(this.sfcxglzh) && this.sfcxglzh.length() > 1) {
            super.setMessage("该请求参数sfcxglzh:[" + this.sfcxglzh + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.mxixuhao) && this.mxixuhao.length() > 20) {
            super.setMessage("该请求参数mxixuhao:[" + this.mxixuhao + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhaiyodm) && this.zhaiyodm.length() > 10) {
            super.setMessage("该请求参数zhaiyodm:[" + this.zhaiyodm + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.duifminc) && this.duifminc.length() > 500) {
            super.setMessage("该请求参数duifminc:[" + this.duifminc + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyije) && this.jiaoyije.length() > 19) {
            super.setMessage("该请求参数jiaoyije:[" + this.jiaoyije + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.xianzzbz) && this.xianzzbz.length() > 1) {
            super.setMessage("该请求参数xianzzbz:[" + this.xianzzbz + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
