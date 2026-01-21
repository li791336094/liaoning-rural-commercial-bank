package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--机构信息模糊查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-S013000602-机构信息模糊查询V1.1.xlsx
 */
public class MshopDockEsbCBSS013000602JigxinxmcRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 分行代码 */
    private String fenhdaim = null;

    /** 机构类型 */
    private String jigoleix = null;

    /** 机构中文名称 */
    private String jigouzwm = null;

    /** 机构简称 */
    private String jigoujch = null;

    /** 机构英文名称 */
    private String jigouywm = null;

    /** 机构简拼 */
    private String jigoujpi = null;

    /** 地区代号 */
    private String diqdaima = null;

    /** 省区代号 */
    private String shengquh = null;

    /** 地址 */
    private String dizhiiii = null;

    /** 英文地址 */
    private String yinwendz = null;

    /** 邮政编码 */
    private String youzhnbm = null;

    /** 电话号码 */
    private String dianhhma = null;

    /** 传真号码 */
    private String chunzhen = null;

    /** 联系人 */
    private String lianxirm = null;

    /** 联系人电话 */
    private String lnxrdhua = null;

    /** email地址 */
    private String emaildiz = null;

    /** 支付联行号 */
    private String wangzhii = null;

    /** 金融机构代码 */
    private String songbsbm = null;

    /** 机构别名 */
    private String dyduilmc = null;

    /** 分行ip地址 */
    private String fenhipdz = null;

    /** 分行port号 */
    private String fenhport = null;

    /** 村镇银行村志 */
    private String cunzyhbz = null;

    /** 自贸区标志 */
    private String zmaoqubz = null;

    /** 机构服务器地址名称 */
    private String jgfwqdzm = null;

    /** 启用 */
    private String qiyongrq = null;

    /** 金融机构编码 */
    private String beiyngzd = null;

    /** 序列号 */
    private String rowidddd = null;

    /** 维护柜员 */
    private String weihguiy = null;

    /** 维护机构 */
    private String weihjigo = null;

    /** 维护日期 */
    private String weihriqi = null;

    /** 记录状态  */
    private String jiluztai = null;

    /** 机构号 */
    private String jigouhao = null;

    /** 金融许可证号 */
    private String dbguahao = null;

    /** 机构开机标志 */
    private String jigkjbzh = null;

    /** 机构日结标记 */
    private String jgrjiebz = null;

    /** 机构启用状态 */
    private String jgouztai = null;

    /** 账务机构 */
    private String zhngjigo = null;

    /** 法人代码 */
    private String farendma = null;

    /** 行政级别 */
    private String xzhjibie = null;

    /** 机构网点类型 */
    private String wangdlex = null;

	/**
	 * @return 分行代码
	 */
	public String getFenhdaim() {
		return this.fenhdaim;
	}

	/**
	 * @param 分行代码
	 */
	public void setFenhdaim(String fenhdaim) {
		this.fenhdaim = fenhdaim;
	}

	/**
	 * @return 机构类型
	 */
	public String getJigoleix() {
		return this.jigoleix;
	}

	/**
	 * @param 机构类型
	 */
	public void setJigoleix(String jigoleix) {
		this.jigoleix = jigoleix;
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
	 * @return 机构英文名称
	 */
	public String getJigouywm() {
		return this.jigouywm;
	}

	/**
	 * @param 机构英文名称
	 */
	public void setJigouywm(String jigouywm) {
		this.jigouywm = jigouywm;
	}

	/**
	 * @return 机构简拼
	 */
	public String getJigoujpi() {
		return this.jigoujpi;
	}

	/**
	 * @param 机构简拼
	 */
	public void setJigoujpi(String jigoujpi) {
		this.jigoujpi = jigoujpi;
	}

	/**
	 * @return 地区代号
	 */
	public String getDiqdaima() {
		return this.diqdaima;
	}

	/**
	 * @param 地区代号
	 */
	public void setDiqdaima(String diqdaima) {
		this.diqdaima = diqdaima;
	}

	/**
	 * @return 省区代号
	 */
	public String getShengquh() {
		return this.shengquh;
	}

	/**
	 * @param 省区代号
	 */
	public void setShengquh(String shengquh) {
		this.shengquh = shengquh;
	}

	/**
	 * @return 地址
	 */
	public String getDizhiiii() {
		return this.dizhiiii;
	}

	/**
	 * @param 地址
	 */
	public void setDizhiiii(String dizhiiii) {
		this.dizhiiii = dizhiiii;
	}

	/**
	 * @return 英文地址
	 */
	public String getYinwendz() {
		return this.yinwendz;
	}

	/**
	 * @param 英文地址
	 */
	public void setYinwendz(String yinwendz) {
		this.yinwendz = yinwendz;
	}

	/**
	 * @return 邮政编码
	 */
	public String getYouzhnbm() {
		return this.youzhnbm;
	}

	/**
	 * @param 邮政编码
	 */
	public void setYouzhnbm(String youzhnbm) {
		this.youzhnbm = youzhnbm;
	}

	/**
	 * @return 电话号码
	 */
	public String getDianhhma() {
		return this.dianhhma;
	}

	/**
	 * @param 电话号码
	 */
	public void setDianhhma(String dianhhma) {
		this.dianhhma = dianhhma;
	}

	/**
	 * @return 传真号码
	 */
	public String getChunzhen() {
		return this.chunzhen;
	}

	/**
	 * @param 传真号码
	 */
	public void setChunzhen(String chunzhen) {
		this.chunzhen = chunzhen;
	}

	/**
	 * @return 联系人
	 */
	public String getLianxirm() {
		return this.lianxirm;
	}

	/**
	 * @param 联系人
	 */
	public void setLianxirm(String lianxirm) {
		this.lianxirm = lianxirm;
	}

	/**
	 * @return 联系人电话
	 */
	public String getLnxrdhua() {
		return this.lnxrdhua;
	}

	/**
	 * @param 联系人电话
	 */
	public void setLnxrdhua(String lnxrdhua) {
		this.lnxrdhua = lnxrdhua;
	}

	/**
	 * @return email地址
	 */
	public String getEmaildiz() {
		return this.emaildiz;
	}

	/**
	 * @param email地址
	 */
	public void setEmaildiz(String emaildiz) {
		this.emaildiz = emaildiz;
	}

	/**
	 * @return 支付联行号
	 */
	public String getWangzhii() {
		return this.wangzhii;
	}

	/**
	 * @param 支付联行号
	 */
	public void setWangzhii(String wangzhii) {
		this.wangzhii = wangzhii;
	}

	/**
	 * @return 金融机构代码
	 */
	public String getSongbsbm() {
		return this.songbsbm;
	}

	/**
	 * @param 金融机构代码
	 */
	public void setSongbsbm(String songbsbm) {
		this.songbsbm = songbsbm;
	}

	/**
	 * @return 机构别名
	 */
	public String getDyduilmc() {
		return this.dyduilmc;
	}

	/**
	 * @param 机构别名
	 */
	public void setDyduilmc(String dyduilmc) {
		this.dyduilmc = dyduilmc;
	}

	/**
	 * @return 分行ip地址
	 */
	public String getFenhipdz() {
		return this.fenhipdz;
	}

	/**
	 * @param 分行ip地址
	 */
	public void setFenhipdz(String fenhipdz) {
		this.fenhipdz = fenhipdz;
	}

	/**
	 * @return 分行port号
	 */
	public String getFenhport() {
		return this.fenhport;
	}

	/**
	 * @param 分行port号
	 */
	public void setFenhport(String fenhport) {
		this.fenhport = fenhport;
	}

	/**
	 * @return 村镇银行村志
	 */
	public String getCunzyhbz() {
		return this.cunzyhbz;
	}

	/**
	 * @param 村镇银行村志
	 */
	public void setCunzyhbz(String cunzyhbz) {
		this.cunzyhbz = cunzyhbz;
	}

	/**
	 * @return 自贸区标志
	 */
	public String getZmaoqubz() {
		return this.zmaoqubz;
	}

	/**
	 * @param 自贸区标志
	 */
	public void setZmaoqubz(String zmaoqubz) {
		this.zmaoqubz = zmaoqubz;
	}

	/**
	 * @return 机构服务器地址名称
	 */
	public String getJgfwqdzm() {
		return this.jgfwqdzm;
	}

	/**
	 * @param 机构服务器地址名称
	 */
	public void setJgfwqdzm(String jgfwqdzm) {
		this.jgfwqdzm = jgfwqdzm;
	}

	/**
	 * @return 启用
	 */
	public String getQiyongrq() {
		return this.qiyongrq;
	}

	/**
	 * @param 启用
	 */
	public void setQiyongrq(String qiyongrq) {
		this.qiyongrq = qiyongrq;
	}

	/**
	 * @return 金融机构编码
	 */
	public String getBeiyngzd() {
		return this.beiyngzd;
	}

	/**
	 * @param 金融机构编码
	 */
	public void setBeiyngzd(String beiyngzd) {
		this.beiyngzd = beiyngzd;
	}

	/**
	 * @return 序列号
	 */
	public String getRowidddd() {
		return this.rowidddd;
	}

	/**
	 * @param 序列号
	 */
	public void setRowidddd(String rowidddd) {
		this.rowidddd = rowidddd;
	}

	/**
	 * @return 维护柜员
	 */
	public String getWeihguiy() {
		return this.weihguiy;
	}

	/**
	 * @param 维护柜员
	 */
	public void setWeihguiy(String weihguiy) {
		this.weihguiy = weihguiy;
	}

	/**
	 * @return 维护机构
	 */
	public String getWeihjigo() {
		return this.weihjigo;
	}

	/**
	 * @param 维护机构
	 */
	public void setWeihjigo(String weihjigo) {
		this.weihjigo = weihjigo;
	}

	/**
	 * @return 维护日期
	 */
	public String getWeihriqi() {
		return this.weihriqi;
	}

	/**
	 * @param 维护日期
	 */
	public void setWeihriqi(String weihriqi) {
		this.weihriqi = weihriqi;
	}

	/**
	 * @return 记录状态 
	 */
	public String getJiluztai() {
		return this.jiluztai;
	}

	/**
	 * @param 记录状态 
	 */
	public void setJiluztai(String jiluztai) {
		this.jiluztai = jiluztai;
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
	 * @return 金融许可证号
	 */
	public String getDbguahao() {
		return this.dbguahao;
	}

	/**
	 * @param 金融许可证号
	 */
	public void setDbguahao(String dbguahao) {
		this.dbguahao = dbguahao;
	}

	/**
	 * @return 机构开机标志
	 */
	public String getJigkjbzh() {
		return this.jigkjbzh;
	}

	/**
	 * @param 机构开机标志
	 */
	public void setJigkjbzh(String jigkjbzh) {
		this.jigkjbzh = jigkjbzh;
	}

	/**
	 * @return 机构日结标记
	 */
	public String getJgrjiebz() {
		return this.jgrjiebz;
	}

	/**
	 * @param 机构日结标记
	 */
	public void setJgrjiebz(String jgrjiebz) {
		this.jgrjiebz = jgrjiebz;
	}

	/**
	 * @return 机构启用状态
	 */
	public String getJgouztai() {
		return this.jgouztai;
	}

	/**
	 * @param 机构启用状态
	 */
	public void setJgouztai(String jgouztai) {
		this.jgouztai = jgouztai;
	}

	/**
	 * @return 账务机构
	 */
	public String getZhngjigo() {
		return this.zhngjigo;
	}

	/**
	 * @param 账务机构
	 */
	public void setZhngjigo(String zhngjigo) {
		this.zhngjigo = zhngjigo;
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
	 * @return 行政级别
	 */
	public String getXzhjibie() {
		return this.xzhjibie;
	}

	/**
	 * @param 行政级别
	 */
	public void setXzhjibie(String xzhjibie) {
		this.xzhjibie = xzhjibie;
	}

	/**
	 * @return 机构网点类型
	 */
	public String getWangdlex() {
		return this.wangdlex;
	}

	/**
	 * @param 机构网点类型
	 */
	public void setWangdlex(String wangdlex) {
		this.wangdlex = wangdlex;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSS013000602JigxinxmcRespEntityMap() {

		Map<String, Object> mshopDockEsbCBSS013000602JigxinxmcRespEntityMap = new HashMap<String, Object>();
        // 分行代码
        if (super.isNotEmpty(this.fenhdaim)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("fenhdaim", this.fenhdaim);
        }
        // 机构类型
        if (super.isNotEmpty(this.jigoleix)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jigoleix", this.jigoleix);
        }
        // 机构中文名称
        if (super.isNotEmpty(this.jigouzwm)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jigouzwm", this.jigouzwm);
        }
        // 机构简称
        if (super.isNotEmpty(this.jigoujch)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jigoujch", this.jigoujch);
        }
        // 机构英文名称
        if (super.isNotEmpty(this.jigouywm)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jigouywm", this.jigouywm);
        }
        // 机构简拼
        if (super.isNotEmpty(this.jigoujpi)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jigoujpi", this.jigoujpi);
        }
        // 地区代号
        if (super.isNotEmpty(this.diqdaima)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("diqdaima", this.diqdaima);
        }
        // 省区代号
        if (super.isNotEmpty(this.shengquh)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("shengquh", this.shengquh);
        }
        // 地址
        if (super.isNotEmpty(this.dizhiiii)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("dizhiiii", this.dizhiiii);
        }
        // 英文地址
        if (super.isNotEmpty(this.yinwendz)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("yinwendz", this.yinwendz);
        }
        // 邮政编码
        if (super.isNotEmpty(this.youzhnbm)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("youzhnbm", this.youzhnbm);
        }
        // 电话号码
        if (super.isNotEmpty(this.dianhhma)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("dianhhma", this.dianhhma);
        }
        // 传真号码
        if (super.isNotEmpty(this.chunzhen)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("chunzhen", this.chunzhen);
        }
        // 联系人
        if (super.isNotEmpty(this.lianxirm)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("lianxirm", this.lianxirm);
        }
        // 联系人电话
        if (super.isNotEmpty(this.lnxrdhua)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("lnxrdhua", this.lnxrdhua);
        }
        // email地址
        if (super.isNotEmpty(this.emaildiz)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("emaildiz", this.emaildiz);
        }
        // 支付联行号
        if (super.isNotEmpty(this.wangzhii)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("wangzhii", this.wangzhii);
        }
        // 金融机构代码
        if (super.isNotEmpty(this.songbsbm)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("songbsbm", this.songbsbm);
        }
        // 机构别名
        if (super.isNotEmpty(this.dyduilmc)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("dyduilmc", this.dyduilmc);
        }
        // 分行ip地址
        if (super.isNotEmpty(this.fenhipdz)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("fenhipdz", this.fenhipdz);
        }
        // 分行port号
        if (super.isNotEmpty(this.fenhport)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("fenhport", this.fenhport);
        }
        // 村镇银行村志
        if (super.isNotEmpty(this.cunzyhbz)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("cunzyhbz", this.cunzyhbz);
        }
        // 自贸区标志
        if (super.isNotEmpty(this.zmaoqubz)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("zmaoqubz", this.zmaoqubz);
        }
        // 机构服务器地址名称
        if (super.isNotEmpty(this.jgfwqdzm)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jgfwqdzm", this.jgfwqdzm);
        }
        // 启用
        if (super.isNotEmpty(this.qiyongrq)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("qiyongrq", this.qiyongrq);
        }
        // 金融机构编码
        if (super.isNotEmpty(this.beiyngzd)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("beiyngzd", this.beiyngzd);
        }
        // 序列号
        if (super.isNotEmpty(this.rowidddd)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("rowidddd", this.rowidddd);
        }
        // 维护柜员
        if (super.isNotEmpty(this.weihguiy)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("weihguiy", this.weihguiy);
        }
        // 维护机构
        if (super.isNotEmpty(this.weihjigo)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("weihjigo", this.weihjigo);
        }
        // 维护日期
        if (super.isNotEmpty(this.weihriqi)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("weihriqi", this.weihriqi);
        }
        // 记录状态 
        if (super.isNotEmpty(this.jiluztai)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jiluztai", this.jiluztai);
        }
        // 机构号
        if (super.isNotEmpty(this.jigouhao)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jigouhao", this.jigouhao);
        }
        // 金融许可证号
        if (super.isNotEmpty(this.dbguahao)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("dbguahao", this.dbguahao);
        }
        // 机构开机标志
        if (super.isNotEmpty(this.jigkjbzh)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jigkjbzh", this.jigkjbzh);
        }
        // 机构日结标记
        if (super.isNotEmpty(this.jgrjiebz)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jgrjiebz", this.jgrjiebz);
        }
        // 机构启用状态
        if (super.isNotEmpty(this.jgouztai)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("jgouztai", this.jgouztai);
        }
        // 账务机构
        if (super.isNotEmpty(this.zhngjigo)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("zhngjigo", this.zhngjigo);
        }
        // 法人代码
        if (super.isNotEmpty(this.farendma)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("farendma", this.farendma);
        }
        // 行政级别
        if (super.isNotEmpty(this.xzhjibie)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("xzhjibie", this.xzhjibie);
        }
        // 机构网点类型
        if (super.isNotEmpty(this.wangdlex)) {
            mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.put("wangdlex", this.wangdlex);
        }
		return mshopDockEsbCBSS013000602JigxinxmcRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSS013000602JigxinxmcRespEntityMap(Map<String, Object> mshopDockEsbCBSS013000602JigxinxmcRespEntityMap) {

        // 分行代码
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("fenhdaim"))) {
            this.fenhdaim = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("fenhdaim");
        }

        // 机构类型
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigoleix"))) {
            this.jigoleix = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigoleix");
        }

        // 机构中文名称
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigouzwm"))) {
            this.jigouzwm = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigouzwm");
        }

        // 机构简称
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigoujch"))) {
            this.jigoujch = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigoujch");
        }

        // 机构英文名称
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigouywm"))) {
            this.jigouywm = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigouywm");
        }

        // 机构简拼
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigoujpi"))) {
            this.jigoujpi = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigoujpi");
        }

        // 地区代号
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("diqdaima"))) {
            this.diqdaima = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("diqdaima");
        }

        // 省区代号
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("shengquh"))) {
            this.shengquh = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("shengquh");
        }

        // 地址
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("dizhiiii"))) {
            this.dizhiiii = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("dizhiiii");
        }

        // 英文地址
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("yinwendz"))) {
            this.yinwendz = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("yinwendz");
        }

        // 邮政编码
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("youzhnbm"))) {
            this.youzhnbm = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("youzhnbm");
        }

        // 电话号码
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("dianhhma"))) {
            this.dianhhma = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("dianhhma");
        }

        // 传真号码
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("chunzhen"))) {
            this.chunzhen = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("chunzhen");
        }

        // 联系人
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("lianxirm"))) {
            this.lianxirm = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("lianxirm");
        }

        // 联系人电话
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("lnxrdhua"))) {
            this.lnxrdhua = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("lnxrdhua");
        }

        // email地址
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("emaildiz"))) {
            this.emaildiz = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("emaildiz");
        }

        // 支付联行号
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("wangzhii"))) {
            this.wangzhii = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("wangzhii");
        }

        // 金融机构代码
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("songbsbm"))) {
            this.songbsbm = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("songbsbm");
        }

        // 机构别名
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("dyduilmc"))) {
            this.dyduilmc = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("dyduilmc");
        }

        // 分行ip地址
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("fenhipdz"))) {
            this.fenhipdz = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("fenhipdz");
        }

        // 分行port号
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("fenhport"))) {
            this.fenhport = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("fenhport");
        }

        // 村镇银行村志
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("cunzyhbz"))) {
            this.cunzyhbz = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("cunzyhbz");
        }

        // 自贸区标志
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("zmaoqubz"))) {
            this.zmaoqubz = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("zmaoqubz");
        }

        // 机构服务器地址名称
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jgfwqdzm"))) {
            this.jgfwqdzm = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jgfwqdzm");
        }

        // 启用
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("qiyongrq"))) {
            this.qiyongrq = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("qiyongrq");
        }

        // 金融机构编码
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("beiyngzd"))) {
            this.beiyngzd = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("beiyngzd");
        }

        // 序列号
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("rowidddd"))) {
            this.rowidddd = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("rowidddd");
        }

        // 维护柜员
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("weihguiy"))) {
            this.weihguiy = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("weihguiy");
        }

        // 维护机构
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("weihjigo"))) {
            this.weihjigo = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("weihjigo");
        }

        // 维护日期
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("weihriqi"))) {
            this.weihriqi = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("weihriqi");
        }

        // 记录状态 
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jiluztai"))) {
            this.jiluztai = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jiluztai");
        }

        // 机构号
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigouhao"))) {
            this.jigouhao = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigouhao");
        }

        // 金融许可证号
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("dbguahao"))) {
            this.dbguahao = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("dbguahao");
        }

        // 机构开机标志
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigkjbzh"))) {
            this.jigkjbzh = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jigkjbzh");
        }

        // 机构日结标记
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jgrjiebz"))) {
            this.jgrjiebz = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jgrjiebz");
        }

        // 机构启用状态
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jgouztai"))) {
            this.jgouztai = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("jgouztai");
        }

        // 账务机构
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("zhngjigo"))) {
            this.zhngjigo = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("zhngjigo");
        }

        // 法人代码
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("farendma"))) {
            this.farendma = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("farendma");
        }

        // 行政级别
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("xzhjibie"))) {
            this.xzhjibie = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("xzhjibie");
        }

        // 机构网点类型
        if (super.isNotEmpty(mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("wangdlex"))) {
            this.wangdlex = (String) mshopDockEsbCBSS013000602JigxinxmcRespEntityMap.get("wangdlex");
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
        if (super.isNotEmpty(this.fenhdaim) && this.fenhdaim.length() > 4) {
            super.setMessage("该请求参数fenhdaim:[" + this.fenhdaim + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigoleix) && this.jigoleix.length() > 1) {
            super.setMessage("该请求参数jigoleix:[" + this.jigoleix + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigouzwm) && this.jigouzwm.length() > 500) {
            super.setMessage("该请求参数jigouzwm:[" + this.jigouzwm + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigoujch) && this.jigoujch.length() > 50) {
            super.setMessage("该请求参数jigoujch:[" + this.jigoujch + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigouywm) && this.jigouywm.length() > 500) {
            super.setMessage("该请求参数jigouywm:[" + this.jigouywm + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigoujpi) && this.jigoujpi.length() > 50) {
            super.setMessage("该请求参数jigoujpi:[" + this.jigoujpi + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.diqdaima) && this.diqdaima.length() > 20) {
            super.setMessage("该请求参数diqdaima:[" + this.diqdaima + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.shengquh) && this.shengquh.length() > 20) {
            super.setMessage("该请求参数shengquh:[" + this.shengquh + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.dizhiiii) && this.dizhiiii.length() > 500) {
            super.setMessage("该请求参数dizhiiii:[" + this.dizhiiii + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.yinwendz) && this.yinwendz.length() > 500) {
            super.setMessage("该请求参数yinwendz:[" + this.yinwendz + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.youzhnbm) && this.youzhnbm.length() > 12) {
            super.setMessage("该请求参数youzhnbm:[" + this.youzhnbm + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.dianhhma) && this.dianhhma.length() > 20) {
            super.setMessage("该请求参数dianhhma:[" + this.dianhhma + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.chunzhen) && this.chunzhen.length() > 80) {
            super.setMessage("该请求参数chunzhen:[" + this.chunzhen + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.lianxirm) && this.lianxirm.length() > 500) {
            super.setMessage("该请求参数lianxirm:[" + this.lianxirm + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.lnxrdhua) && this.lnxrdhua.length() > 80) {
            super.setMessage("该请求参数lnxrdhua:[" + this.lnxrdhua + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.emaildiz) && this.emaildiz.length() > 500) {
            super.setMessage("该请求参数emaildiz:[" + this.emaildiz + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.wangzhii) && this.wangzhii.length() > 500) {
            super.setMessage("该请求参数wangzhii:[" + this.wangzhii + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.songbsbm) && this.songbsbm.length() > 20) {
            super.setMessage("该请求参数songbsbm:[" + this.songbsbm + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.dyduilmc) && this.dyduilmc.length() > 4) {
            super.setMessage("该请求参数dyduilmc:[" + this.dyduilmc + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.fenhipdz) && this.fenhipdz.length() > 128) {
            super.setMessage("该请求参数fenhipdz:[" + this.fenhipdz + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.fenhport) && this.fenhport.length() > 4) {
            super.setMessage("该请求参数fenhport:[" + this.fenhport + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.cunzyhbz) && this.cunzyhbz.length() > 1) {
            super.setMessage("该请求参数cunzyhbz:[" + this.cunzyhbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zmaoqubz) && this.zmaoqubz.length() > 1) {
            super.setMessage("该请求参数zmaoqubz:[" + this.zmaoqubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jgfwqdzm) && this.jgfwqdzm.length() > 500) {
            super.setMessage("该请求参数jgfwqdzm:[" + this.jgfwqdzm + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.qiyongrq) && this.qiyongrq.length() > 8) {
            super.setMessage("该请求参数qiyongrq:[" + this.qiyongrq + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.beiyngzd) && this.beiyngzd.length() > 500) {
            super.setMessage("该请求参数beiyngzd:[" + this.beiyngzd + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.rowidddd) && this.rowidddd.length() > 30) {
            super.setMessage("该请求参数rowidddd:[" + this.rowidddd + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.weihguiy) && this.weihguiy.length() > 8) {
            super.setMessage("该请求参数weihguiy:[" + this.weihguiy + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.weihjigo) && this.weihjigo.length() > 12) {
            super.setMessage("该请求参数weihjigo:[" + this.weihjigo + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.weihriqi) && this.weihriqi.length() > 8) {
            super.setMessage("该请求参数weihriqi:[" + this.weihriqi + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiluztai) && this.jiluztai.length() > 1) {
            super.setMessage("该请求参数jiluztai:[" + this.jiluztai + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigouhao) && this.jigouhao.length() > 12) {
            super.setMessage("该请求参数jigouhao:[" + this.jigouhao + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.dbguahao) && this.dbguahao.length() > 20) {
            super.setMessage("该请求参数dbguahao:[" + this.dbguahao + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigkjbzh) && this.jigkjbzh.length() > 1) {
            super.setMessage("该请求参数jigkjbzh:[" + this.jigkjbzh + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jgrjiebz) && this.jgrjiebz.length() > 1) {
            super.setMessage("该请求参数jgrjiebz:[" + this.jgrjiebz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jgouztai) && this.jgouztai.length() > 1) {
            super.setMessage("该请求参数jgouztai:[" + this.jgouztai + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhngjigo) && this.zhngjigo.length() > 12) {
            super.setMessage("该请求参数zhngjigo:[" + this.zhngjigo + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.farendma) && this.farendma.length() > 4) {
            super.setMessage("该请求参数farendma:[" + this.farendma + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.xzhjibie) && this.xzhjibie.length() > 1) {
            super.setMessage("该请求参数xzhjibie:[" + this.xzhjibie + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.wangdlex) && this.wangdlex.length() > 1) {
            super.setMessage("该请求参数wangdlex:[" + this.wangdlex + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
