package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonShoqxinxRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonTishxinxRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonJgaoxinxRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonCjsfsvrlstRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSCommonDalrinfoRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--应答--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCBSCommonRespEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 交易日期 */
    private String jiaoyirq = null;

    /** 交易码 */
    private String jiaoyima = null;

    /** 第三方交易码 */
    private String waibclma = null;

    /** 会计系统日期 */
    private String kuaijirq = null;

    /** 交易流水 */
    private String jiaoyils = null;

    /** 交易时间 */
    private String jiaoyisj = null;

    /** 交易柜员 */
    private String jiaoyigy = null;

    /** 交易机构 */
    private String jiaoyijg = null;

    /** 二磁道信息 */
    private String ercdxinx = null;

    /** 三磁道信息 */
    private String sacdxinx = null;

    /** F55域信息 */
    private String f55yxinx = null;

    /** 55域转入信息 */
    private String f55yzrxx = null;

    /** 授权流水号 */
    private String shoqlius = null;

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

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息集合--应答--实体 */
    private List<MshopDockEsbCBSCommonShoqxinxRespEntity> lstMshopDockEsbCBSCommonShoqxinxRespEntity = new ArrayList<MshopDockEsbCBSCommonShoqxinxRespEntity>();

    /** 授权标志 */
    private String shoqbzhi = null;

    /** 远程授权标志 */
    private String ycsqbzhi = null;

    /** 打印信息 */
    private String dyinxinx = null;

    /** 提示标志 */
    private String tishbzhi = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--提示信息集合--应答--实体 */
    private List<MshopDockEsbCBSCommonTishxinxRespEntity> lstMshopDockEsbCBSCommonTishxinxRespEntity = new ArrayList<MshopDockEsbCBSCommonTishxinxRespEntity>();

    /** 警告标志 */
    private String jgaobzhi = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--警告信息集合--应答--实体 */
    private List<MshopDockEsbCBSCommonJgaoxinxRespEntity> lstMshopDockEsbCBSCommonJgaoxinxRespEntity = new ArrayList<MshopDockEsbCBSCommonJgaoxinxRespEntity>();

    /** 总金额 */
    private String hejijine = null;

    /** 指定收费金额 */
    private String zhidsfje = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--应答--实体 */
    private List<MshopDockEsbCBSCommonCjsfsvrlstRespEntity> lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity = new ArrayList<MshopDockEsbCBSCommonCjsfsvrlstRespEntity>();

    /** 费用确认标志 */
    private String feiyqrbz = null;

    /** 报表路径 */
    private String bblujing = null;

    /** 总笔数 */
    private String zongbshu = null;

    /** arpc */
    private String arpcxinx = null;

    /** 55域返回信息 */
    private String f55yfhxx = null;

    /** 授权确认柜员 */
    private String shoqqrgy = null;

    /** 授权确认人密码 */
    private String shoqqrmm = null;

    /** 本地授权次数 */
    private String bendsqcs = null;

    /** 授权确认人指纹 */
    private String shoqqrzw = null;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--应答--实体 */
    private MshopDockEsbCBSCommonDalrinfoRespEntity mshopDockEsbCBSCommonDalrinfoRespEntity = new MshopDockEsbCBSCommonDalrinfoRespEntity();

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
	 * @return 交易码
	 */
	public String getJiaoyima() {
		return this.jiaoyima;
	}

	/**
	 * @param 交易码
	 */
	public void setJiaoyima(String jiaoyima) {
		this.jiaoyima = jiaoyima;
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
	 * @return 会计系统日期
	 */
	public String getKuaijirq() {
		return this.kuaijirq;
	}

	/**
	 * @param 会计系统日期
	 */
	public void setKuaijirq(String kuaijirq) {
		this.kuaijirq = kuaijirq;
	}

	/**
	 * @return 交易流水
	 */
	public String getJiaoyils() {
		return this.jiaoyils;
	}

	/**
	 * @param 交易流水
	 */
	public void setJiaoyils(String jiaoyils) {
		this.jiaoyils = jiaoyils;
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
	 * @return F55域信息
	 */
	public String getF55yxinx() {
		return this.f55yxinx;
	}

	/**
	 * @param F55域信息
	 */
	public void setF55yxinx(String f55yxinx) {
		this.f55yxinx = f55yxinx;
	}

	/**
	 * @return 55域转入信息
	 */
	public String getF55yzrxx() {
		return this.f55yzrxx;
	}

	/**
	 * @param 55域转入信息
	 */
	public void setF55yzrxx(String f55yzrxx) {
		this.f55yzrxx = f55yzrxx;
	}

	/**
	 * @return 授权流水号
	 */
	public String getShoqlius() {
		return this.shoqlius;
	}

	/**
	 * @param 授权流水号
	 */
	public void setShoqlius(String shoqlius) {
		this.shoqlius = shoqlius;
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
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息集合--应答--实体
	 */
	public List<MshopDockEsbCBSCommonShoqxinxRespEntity> getLstMshopDockEsbCBSCommonShoqxinxRespEntity() {
		return this.lstMshopDockEsbCBSCommonShoqxinxRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息集合--应答--实体
	 */
	public void setLstMshopDockEsbCBSCommonShoqxinxRespEntity(List<MshopDockEsbCBSCommonShoqxinxRespEntity> lstMshopDockEsbCBSCommonShoqxinxRespEntity) {
		this.lstMshopDockEsbCBSCommonShoqxinxRespEntity = lstMshopDockEsbCBSCommonShoqxinxRespEntity;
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
	 * @return 打印信息
	 */
	public String getDyinxinx() {
		return this.dyinxinx;
	}

	/**
	 * @param 打印信息
	 */
	public void setDyinxinx(String dyinxinx) {
		this.dyinxinx = dyinxinx;
	}

	/**
	 * @return 提示标志
	 */
	public String getTishbzhi() {
		return this.tishbzhi;
	}

	/**
	 * @param 提示标志
	 */
	public void setTishbzhi(String tishbzhi) {
		this.tishbzhi = tishbzhi;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--提示信息集合--应答--实体
	 */
	public List<MshopDockEsbCBSCommonTishxinxRespEntity> getLstMshopDockEsbCBSCommonTishxinxRespEntity() {
		return this.lstMshopDockEsbCBSCommonTishxinxRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--提示信息集合--应答--实体
	 */
	public void setLstMshopDockEsbCBSCommonTishxinxRespEntity(List<MshopDockEsbCBSCommonTishxinxRespEntity> lstMshopDockEsbCBSCommonTishxinxRespEntity) {
		this.lstMshopDockEsbCBSCommonTishxinxRespEntity = lstMshopDockEsbCBSCommonTishxinxRespEntity;
	}

	/**
	 * @return 警告标志
	 */
	public String getJgaobzhi() {
		return this.jgaobzhi;
	}

	/**
	 * @param 警告标志
	 */
	public void setJgaobzhi(String jgaobzhi) {
		this.jgaobzhi = jgaobzhi;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--警告信息集合--应答--实体
	 */
	public List<MshopDockEsbCBSCommonJgaoxinxRespEntity> getLstMshopDockEsbCBSCommonJgaoxinxRespEntity() {
		return this.lstMshopDockEsbCBSCommonJgaoxinxRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--警告信息集合--应答--实体
	 */
	public void setLstMshopDockEsbCBSCommonJgaoxinxRespEntity(List<MshopDockEsbCBSCommonJgaoxinxRespEntity> lstMshopDockEsbCBSCommonJgaoxinxRespEntity) {
		this.lstMshopDockEsbCBSCommonJgaoxinxRespEntity = lstMshopDockEsbCBSCommonJgaoxinxRespEntity;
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
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--应答--实体
	 */
	public List<MshopDockEsbCBSCommonCjsfsvrlstRespEntity> getLstMshopDockEsbCBSCommonCjsfsvrlstRespEntity() {
		return this.lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--应答--实体
	 */
	public void setLstMshopDockEsbCBSCommonCjsfsvrlstRespEntity(List<MshopDockEsbCBSCommonCjsfsvrlstRespEntity> lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity) {
		this.lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity = lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity;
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
	 * @return 报表路径
	 */
	public String getBblujing() {
		return this.bblujing;
	}

	/**
	 * @param 报表路径
	 */
	public void setBblujing(String bblujing) {
		this.bblujing = bblujing;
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
	 * @return arpc
	 */
	public String getArpcxinx() {
		return this.arpcxinx;
	}

	/**
	 * @param arpc
	 */
	public void setArpcxinx(String arpcxinx) {
		this.arpcxinx = arpcxinx;
	}

	/**
	 * @return 55域返回信息
	 */
	public String getF55yfhxx() {
		return this.f55yfhxx;
	}

	/**
	 * @param 55域返回信息
	 */
	public void setF55yfhxx(String f55yfhxx) {
		this.f55yfhxx = f55yfhxx;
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
	 * @return 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--应答--实体
	 */
	public MshopDockEsbCBSCommonDalrinfoRespEntity getMshopDockEsbCBSCommonDalrinfoRespEntity() {
		return this.mshopDockEsbCBSCommonDalrinfoRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--应答--实体
	 */
	public void setMshopDockEsbCBSCommonDalrinfoRespEntity(MshopDockEsbCBSCommonDalrinfoRespEntity mshopDockEsbCBSCommonDalrinfoRespEntity) {
		this.mshopDockEsbCBSCommonDalrinfoRespEntity = mshopDockEsbCBSCommonDalrinfoRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSCommonRespEntityMap() {

		Map<String, Object> mshopDockEsbCBSCommonRespEntityMap = new HashMap<String, Object>();
        // 交易日期
        if (super.isNotEmpty(this.jiaoyirq)) {
            mshopDockEsbCBSCommonRespEntityMap.put("jiaoyirq", this.jiaoyirq);
        }
        // 交易码
        if (super.isNotEmpty(this.jiaoyima)) {
            mshopDockEsbCBSCommonRespEntityMap.put("jiaoyima", this.jiaoyima);
        }
        // 第三方交易码
        if (super.isNotEmpty(this.waibclma)) {
            mshopDockEsbCBSCommonRespEntityMap.put("waibclma", this.waibclma);
        }
        // 会计系统日期
        if (super.isNotEmpty(this.kuaijirq)) {
            mshopDockEsbCBSCommonRespEntityMap.put("kuaijirq", this.kuaijirq);
        }
        // 交易流水
        if (super.isNotEmpty(this.jiaoyils)) {
            mshopDockEsbCBSCommonRespEntityMap.put("jiaoyils", this.jiaoyils);
        }
        // 交易时间
        if (super.isNotEmpty(this.jiaoyisj)) {
            mshopDockEsbCBSCommonRespEntityMap.put("jiaoyisj", this.jiaoyisj);
        }
        // 交易柜员
        if (super.isNotEmpty(this.jiaoyigy)) {
            mshopDockEsbCBSCommonRespEntityMap.put("jiaoyigy", this.jiaoyigy);
        }
        // 交易机构
        if (super.isNotEmpty(this.jiaoyijg)) {
            mshopDockEsbCBSCommonRespEntityMap.put("jiaoyijg", this.jiaoyijg);
        }
        // 二磁道信息
        if (super.isNotEmpty(this.ercdxinx)) {
            mshopDockEsbCBSCommonRespEntityMap.put("ercdxinx", this.ercdxinx);
        }
        // 三磁道信息
        if (super.isNotEmpty(this.sacdxinx)) {
            mshopDockEsbCBSCommonRespEntityMap.put("sacdxinx", this.sacdxinx);
        }
        // F55域信息
        if (super.isNotEmpty(this.f55yxinx)) {
            mshopDockEsbCBSCommonRespEntityMap.put("f55yxinx", this.f55yxinx);
        }
        // 55域转入信息
        if (super.isNotEmpty(this.f55yzrxx)) {
            mshopDockEsbCBSCommonRespEntityMap.put("f55yzrxx", this.f55yzrxx);
        }
        // 授权流水号
        if (super.isNotEmpty(this.shoqlius)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqlius", this.shoqlius);
        }
        // 授权柜员
        if (super.isNotEmpty(this.shoqguiy)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqguiy", this.shoqguiy);
        }
        // 授权密码
        if (super.isNotEmpty(this.shoqmima)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqmima", this.shoqmima);
        }
        // 授权级别
        if (super.isNotEmpty(this.shoqjibe)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqjibe", this.shoqjibe);
        }
        // 授权方式
        if (super.isNotEmpty(this.shoqfshi)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqfshi", this.shoqfshi);
        }
        // 授权机构
        if (super.isNotEmpty(this.shoqjigo)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqjigo", this.shoqjigo);
        }
        // 授权机构级别
        if (super.isNotEmpty(this.shoqjgjb)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqjgjb", this.shoqjgjb);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息集合--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSCommonShoqxinxRespEntity) && this.lstMshopDockEsbCBSCommonShoqxinxRespEntity.size() > 0) {
            List<Map<String, Object>> shoqxinx = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSCommonShoqxinxRespEntity mshopDockEsbCBSCommonShoqxinxRespEntity : this.lstMshopDockEsbCBSCommonShoqxinxRespEntity) {
                shoqxinx.add(mshopDockEsbCBSCommonShoqxinxRespEntity.getMshopDockEsbCBSCommonShoqxinxRespEntityMap());
            }
             mshopDockEsbCBSCommonRespEntityMap.put("shoqxinx", shoqxinx);
        }
        // 授权标志
        if (super.isNotEmpty(this.shoqbzhi)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqbzhi", this.shoqbzhi);
        }
        // 远程授权标志
        if (super.isNotEmpty(this.ycsqbzhi)) {
            mshopDockEsbCBSCommonRespEntityMap.put("ycsqbzhi", this.ycsqbzhi);
        }
        // 打印信息
        if (super.isNotEmpty(this.dyinxinx)) {
            mshopDockEsbCBSCommonRespEntityMap.put("dyinxinx", this.dyinxinx);
        }
        // 提示标志
        if (super.isNotEmpty(this.tishbzhi)) {
            mshopDockEsbCBSCommonRespEntityMap.put("tishbzhi", this.tishbzhi);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--提示信息集合--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSCommonTishxinxRespEntity) && this.lstMshopDockEsbCBSCommonTishxinxRespEntity.size() > 0) {
            List<Map<String, Object>> tishxinx = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSCommonTishxinxRespEntity mshopDockEsbCBSCommonTishxinxRespEntity : this.lstMshopDockEsbCBSCommonTishxinxRespEntity) {
                tishxinx.add(mshopDockEsbCBSCommonTishxinxRespEntity.getMshopDockEsbCBSCommonTishxinxRespEntityMap());
            }
             mshopDockEsbCBSCommonRespEntityMap.put("tishxinx", tishxinx);
        }
        // 警告标志
        if (super.isNotEmpty(this.jgaobzhi)) {
            mshopDockEsbCBSCommonRespEntityMap.put("jgaobzhi", this.jgaobzhi);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--警告信息集合--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSCommonJgaoxinxRespEntity) && this.lstMshopDockEsbCBSCommonJgaoxinxRespEntity.size() > 0) {
            List<Map<String, Object>> jgaoxinx = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSCommonJgaoxinxRespEntity mshopDockEsbCBSCommonJgaoxinxRespEntity : this.lstMshopDockEsbCBSCommonJgaoxinxRespEntity) {
                jgaoxinx.add(mshopDockEsbCBSCommonJgaoxinxRespEntity.getMshopDockEsbCBSCommonJgaoxinxRespEntityMap());
            }
             mshopDockEsbCBSCommonRespEntityMap.put("jgaoxinx", jgaoxinx);
        }
        // 总金额
        if (super.isNotEmpty(this.hejijine)) {
            mshopDockEsbCBSCommonRespEntityMap.put("hejijine", this.hejijine);
        }
        // 指定收费金额
        if (super.isNotEmpty(this.zhidsfje)) {
            mshopDockEsbCBSCommonRespEntityMap.put("zhidsfje", this.zhidsfje);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity) && this.lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity.size() > 0) {
            List<Map<String, Object>> cjsfsvrlst = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbCBSCommonCjsfsvrlstRespEntity mshopDockEsbCBSCommonCjsfsvrlstRespEntity : this.lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity) {
                cjsfsvrlst.add(mshopDockEsbCBSCommonCjsfsvrlstRespEntity.getMshopDockEsbCBSCommonCjsfsvrlstRespEntityMap());
            }
             mshopDockEsbCBSCommonRespEntityMap.put("cjsfsvrlst", cjsfsvrlst);
        }
        // 费用确认标志
        if (super.isNotEmpty(this.feiyqrbz)) {
            mshopDockEsbCBSCommonRespEntityMap.put("feiyqrbz", this.feiyqrbz);
        }
        // 报表路径
        if (super.isNotEmpty(this.bblujing)) {
            mshopDockEsbCBSCommonRespEntityMap.put("bblujing", this.bblujing);
        }
        // 总笔数
        if (super.isNotEmpty(this.zongbshu)) {
            mshopDockEsbCBSCommonRespEntityMap.put("zongbshu", this.zongbshu);
        }
        // arpc
        if (super.isNotEmpty(this.arpcxinx)) {
            mshopDockEsbCBSCommonRespEntityMap.put("arpcxinx", this.arpcxinx);
        }
        // 55域返回信息
        if (super.isNotEmpty(this.f55yfhxx)) {
            mshopDockEsbCBSCommonRespEntityMap.put("f55yfhxx", this.f55yfhxx);
        }
        // 授权确认柜员
        if (super.isNotEmpty(this.shoqqrgy)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqqrgy", this.shoqqrgy);
        }
        // 授权确认人密码
        if (super.isNotEmpty(this.shoqqrmm)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqqrmm", this.shoqqrmm);
        }
        // 本地授权次数
        if (super.isNotEmpty(this.bendsqcs)) {
            mshopDockEsbCBSCommonRespEntityMap.put("bendsqcs", this.bendsqcs);
        }
        // 授权确认人指纹
        if (super.isNotEmpty(this.shoqqrzw)) {
            mshopDockEsbCBSCommonRespEntityMap.put("shoqqrzw", this.shoqqrzw);
        }
        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--应答--实体
        if (super.isNotEmpty(this.mshopDockEsbCBSCommonDalrinfoRespEntity)) {
            mshopDockEsbCBSCommonRespEntityMap.put("dalrinfo", this.mshopDockEsbCBSCommonDalrinfoRespEntity.getMshopDockEsbCBSCommonDalrinfoRespEntityMap());
        }
		return mshopDockEsbCBSCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSCommonRespEntityMap(Map<String, Object> mshopDockEsbCBSCommonRespEntityMap) {

        // 交易日期
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("jiaoyirq"))) {
            this.jiaoyirq = (String) mshopDockEsbCBSCommonRespEntityMap.get("jiaoyirq");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("jiaoyima"))) {
            this.jiaoyima = (String) mshopDockEsbCBSCommonRespEntityMap.get("jiaoyima");
        }

        // 第三方交易码
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("waibclma"))) {
            this.waibclma = (String) mshopDockEsbCBSCommonRespEntityMap.get("waibclma");
        }

        // 会计系统日期
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("kuaijirq"))) {
            this.kuaijirq = (String) mshopDockEsbCBSCommonRespEntityMap.get("kuaijirq");
        }

        // 交易流水
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("jiaoyils"))) {
            this.jiaoyils = (String) mshopDockEsbCBSCommonRespEntityMap.get("jiaoyils");
        }

        // 交易时间
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("jiaoyisj"))) {
            this.jiaoyisj = (String) mshopDockEsbCBSCommonRespEntityMap.get("jiaoyisj");
        }

        // 交易柜员
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("jiaoyigy"))) {
            this.jiaoyigy = (String) mshopDockEsbCBSCommonRespEntityMap.get("jiaoyigy");
        }

        // 交易机构
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("jiaoyijg"))) {
            this.jiaoyijg = (String) mshopDockEsbCBSCommonRespEntityMap.get("jiaoyijg");
        }

        // 二磁道信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("ercdxinx"))) {
            this.ercdxinx = (String) mshopDockEsbCBSCommonRespEntityMap.get("ercdxinx");
        }

        // 三磁道信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("sacdxinx"))) {
            this.sacdxinx = (String) mshopDockEsbCBSCommonRespEntityMap.get("sacdxinx");
        }

        // F55域信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("f55yxinx"))) {
            this.f55yxinx = (String) mshopDockEsbCBSCommonRespEntityMap.get("f55yxinx");
        }

        // 55域转入信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("f55yzrxx"))) {
            this.f55yzrxx = (String) mshopDockEsbCBSCommonRespEntityMap.get("f55yzrxx");
        }

        // 授权流水号
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqlius"))) {
            this.shoqlius = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqlius");
        }

        // 授权柜员
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqguiy"))) {
            this.shoqguiy = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqguiy");
        }

        // 授权密码
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqmima"))) {
            this.shoqmima = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqmima");
        }

        // 授权级别
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqjibe"))) {
            this.shoqjibe = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqjibe");
        }

        // 授权方式
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqfshi"))) {
            this.shoqfshi = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqfshi");
        }

        // 授权机构
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqjigo"))) {
            this.shoqjigo = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqjigo");
        }

        // 授权机构级别
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqjgjb"))) {
            this.shoqjgjb = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqjgjb");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息集合--应答--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqxinx"))) {
            List<Map<String, Object>> shoqxinx = (List<Map<String, Object>>) mshopDockEsbCBSCommonRespEntityMap.get("shoqxinx");
            List<MshopDockEsbCBSCommonShoqxinxRespEntity> lstMshopDockEsbCBSCommonShoqxinxRespEntity = new ArrayList<MshopDockEsbCBSCommonShoqxinxRespEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSCommonShoqxinxRespEntityMap: shoqxinx) {
                MshopDockEsbCBSCommonShoqxinxRespEntity mshopDockEsbCBSCommonShoqxinxRespEntity = new MshopDockEsbCBSCommonShoqxinxRespEntity();
                mshopDockEsbCBSCommonShoqxinxRespEntity.setMshopDockEsbCBSCommonShoqxinxRespEntityMap(lstMshopDockEsbCBSCommonShoqxinxRespEntityMap);
                lstMshopDockEsbCBSCommonShoqxinxRespEntity.add(mshopDockEsbCBSCommonShoqxinxRespEntity);
            }
            this.lstMshopDockEsbCBSCommonShoqxinxRespEntity = lstMshopDockEsbCBSCommonShoqxinxRespEntity;
        }

        // 授权标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqbzhi"))) {
            this.shoqbzhi = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqbzhi");
        }

        // 远程授权标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("ycsqbzhi"))) {
            this.ycsqbzhi = (String) mshopDockEsbCBSCommonRespEntityMap.get("ycsqbzhi");
        }

        // 打印信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("dyinxinx"))) {
            this.dyinxinx = (String) mshopDockEsbCBSCommonRespEntityMap.get("dyinxinx");
        }

        // 提示标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("tishbzhi"))) {
            this.tishbzhi = (String) mshopDockEsbCBSCommonRespEntityMap.get("tishbzhi");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--提示信息集合--应答--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("tishxinx"))) {
            List<Map<String, Object>> tishxinx = (List<Map<String, Object>>) mshopDockEsbCBSCommonRespEntityMap.get("tishxinx");
            List<MshopDockEsbCBSCommonTishxinxRespEntity> lstMshopDockEsbCBSCommonTishxinxRespEntity = new ArrayList<MshopDockEsbCBSCommonTishxinxRespEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSCommonTishxinxRespEntityMap: tishxinx) {
                MshopDockEsbCBSCommonTishxinxRespEntity mshopDockEsbCBSCommonTishxinxRespEntity = new MshopDockEsbCBSCommonTishxinxRespEntity();
                mshopDockEsbCBSCommonTishxinxRespEntity.setMshopDockEsbCBSCommonTishxinxRespEntityMap(lstMshopDockEsbCBSCommonTishxinxRespEntityMap);
                lstMshopDockEsbCBSCommonTishxinxRespEntity.add(mshopDockEsbCBSCommonTishxinxRespEntity);
            }
            this.lstMshopDockEsbCBSCommonTishxinxRespEntity = lstMshopDockEsbCBSCommonTishxinxRespEntity;
        }

        // 警告标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("jgaobzhi"))) {
            this.jgaobzhi = (String) mshopDockEsbCBSCommonRespEntityMap.get("jgaobzhi");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--警告信息集合--应答--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("jgaoxinx"))) {
            List<Map<String, Object>> jgaoxinx = (List<Map<String, Object>>) mshopDockEsbCBSCommonRespEntityMap.get("jgaoxinx");
            List<MshopDockEsbCBSCommonJgaoxinxRespEntity> lstMshopDockEsbCBSCommonJgaoxinxRespEntity = new ArrayList<MshopDockEsbCBSCommonJgaoxinxRespEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSCommonJgaoxinxRespEntityMap: jgaoxinx) {
                MshopDockEsbCBSCommonJgaoxinxRespEntity mshopDockEsbCBSCommonJgaoxinxRespEntity = new MshopDockEsbCBSCommonJgaoxinxRespEntity();
                mshopDockEsbCBSCommonJgaoxinxRespEntity.setMshopDockEsbCBSCommonJgaoxinxRespEntityMap(lstMshopDockEsbCBSCommonJgaoxinxRespEntityMap);
                lstMshopDockEsbCBSCommonJgaoxinxRespEntity.add(mshopDockEsbCBSCommonJgaoxinxRespEntity);
            }
            this.lstMshopDockEsbCBSCommonJgaoxinxRespEntity = lstMshopDockEsbCBSCommonJgaoxinxRespEntity;
        }

        // 总金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("hejijine"))) {
            this.hejijine = (String) mshopDockEsbCBSCommonRespEntityMap.get("hejijine");
        }

        // 指定收费金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("zhidsfje"))) {
            this.zhidsfje = (String) mshopDockEsbCBSCommonRespEntityMap.get("zhidsfje");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--应答--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("cjsfsvrlst"))) {
            List<Map<String, Object>> cjsfsvrlst = (List<Map<String, Object>>) mshopDockEsbCBSCommonRespEntityMap.get("cjsfsvrlst");
            List<MshopDockEsbCBSCommonCjsfsvrlstRespEntity> lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity = new ArrayList<MshopDockEsbCBSCommonCjsfsvrlstRespEntity>();
            for (Map<String, Object> lstMshopDockEsbCBSCommonCjsfsvrlstRespEntityMap: cjsfsvrlst) {
                MshopDockEsbCBSCommonCjsfsvrlstRespEntity mshopDockEsbCBSCommonCjsfsvrlstRespEntity = new MshopDockEsbCBSCommonCjsfsvrlstRespEntity();
                mshopDockEsbCBSCommonCjsfsvrlstRespEntity.setMshopDockEsbCBSCommonCjsfsvrlstRespEntityMap(lstMshopDockEsbCBSCommonCjsfsvrlstRespEntityMap);
                lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity.add(mshopDockEsbCBSCommonCjsfsvrlstRespEntity);
            }
            this.lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity = lstMshopDockEsbCBSCommonCjsfsvrlstRespEntity;
        }

        // 费用确认标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("feiyqrbz"))) {
            this.feiyqrbz = (String) mshopDockEsbCBSCommonRespEntityMap.get("feiyqrbz");
        }

        // 报表路径
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("bblujing"))) {
            this.bblujing = (String) mshopDockEsbCBSCommonRespEntityMap.get("bblujing");
        }

        // 总笔数
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("zongbshu"))) {
            this.zongbshu = (String) mshopDockEsbCBSCommonRespEntityMap.get("zongbshu");
        }

        // arpc
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("arpcxinx"))) {
            this.arpcxinx = (String) mshopDockEsbCBSCommonRespEntityMap.get("arpcxinx");
        }

        // 55域返回信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("f55yfhxx"))) {
            this.f55yfhxx = (String) mshopDockEsbCBSCommonRespEntityMap.get("f55yfhxx");
        }

        // 授权确认柜员
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqqrgy"))) {
            this.shoqqrgy = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqqrgy");
        }

        // 授权确认人密码
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqqrmm"))) {
            this.shoqqrmm = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqqrmm");
        }

        // 本地授权次数
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("bendsqcs"))) {
            this.bendsqcs = (String) mshopDockEsbCBSCommonRespEntityMap.get("bendsqcs");
        }

        // 授权确认人指纹
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("shoqqrzw"))) {
            this.shoqqrzw = (String) mshopDockEsbCBSCommonRespEntityMap.get("shoqqrzw");
        }

        // 金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--应答--实体
        if (super.isNotEmpty(mshopDockEsbCBSCommonRespEntityMap.get("dalrinfo"))) {
            MshopDockEsbCBSCommonDalrinfoRespEntity mshopDockEsbCBSCommonDalrinfoRespEntity = new MshopDockEsbCBSCommonDalrinfoRespEntity();
            mshopDockEsbCBSCommonDalrinfoRespEntity.setMshopDockEsbCBSCommonDalrinfoRespEntityMap((Map<String, Object>) mshopDockEsbCBSCommonRespEntityMap.get("dalrinfo"));
            this.mshopDockEsbCBSCommonDalrinfoRespEntity = mshopDockEsbCBSCommonDalrinfoRespEntity;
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
        if (super.isNotEmpty(this.jiaoyirq) && this.jiaoyirq.length() > 8) {
            super.setMessage("该请求参数jiaoyirq:[" + this.jiaoyirq + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyima) && this.jiaoyima.length() > 20) {
            super.setMessage("该请求参数jiaoyima:[" + this.jiaoyima + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.waibclma) && this.waibclma.length() > 20) {
            super.setMessage("该请求参数waibclma:[" + this.waibclma + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.kuaijirq) && this.kuaijirq.length() > 8) {
            super.setMessage("该请求参数kuaijirq:[" + this.kuaijirq + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyils) && this.jiaoyils.length() > 32) {
            super.setMessage("该请求参数jiaoyils:[" + this.jiaoyils + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyisj) && this.jiaoyisj.length() > 9) {
            super.setMessage("该请求参数jiaoyisj:[" + this.jiaoyisj + "]超过规定最大长度（9位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyigy) && this.jiaoyigy.length() > 8) {
            super.setMessage("该请求参数jiaoyigy:[" + this.jiaoyigy + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiaoyijg) && this.jiaoyijg.length() > 12) {
            super.setMessage("该请求参数jiaoyijg:[" + this.jiaoyijg + "]超过规定最大长度（12位）！");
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
        if (super.isNotEmpty(this.f55yxinx) && this.f55yxinx.length() > 512) {
            super.setMessage("该请求参数f55yxinx:[" + this.f55yxinx + "]超过规定最大长度（512位）！");
            return false;
        }
        if (super.isNotEmpty(this.f55yzrxx) && this.f55yzrxx.length() > 512) {
            super.setMessage("该请求参数f55yzrxx:[" + this.f55yzrxx + "]超过规定最大长度（512位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqlius) && this.shoqlius.length() > 32) {
            super.setMessage("该请求参数shoqlius:[" + this.shoqlius + "]超过规定最大长度（32位）！");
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
        if (super.isNotEmpty(this.shoqbzhi) && this.shoqbzhi.length() > 1) {
            super.setMessage("该请求参数shoqbzhi:[" + this.shoqbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.ycsqbzhi) && this.ycsqbzhi.length() > 1) {
            super.setMessage("该请求参数ycsqbzhi:[" + this.ycsqbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.dyinxinx) && this.dyinxinx.length() > 255) {
            super.setMessage("该请求参数dyinxinx:[" + this.dyinxinx + "]超过规定最大长度（255位）！");
            return false;
        }
        if (super.isNotEmpty(this.tishbzhi) && this.tishbzhi.length() > 1) {
            super.setMessage("该请求参数tishbzhi:[" + this.tishbzhi + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jgaobzhi) && this.jgaobzhi.length() > 1) {
            super.setMessage("该请求参数jgaobzhi:[" + this.jgaobzhi + "]超过规定最大长度（1位）！");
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
        if (super.isNotEmpty(this.bblujing) && this.bblujing.length() > 200) {
            super.setMessage("该请求参数bblujing:[" + this.bblujing + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.zongbshu) && this.zongbshu.length() > 8) {
            super.setMessage("该请求参数zongbshu:[" + this.zongbshu + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.arpcxinx) && this.arpcxinx.length() > 32) {
            super.setMessage("该请求参数arpcxinx:[" + this.arpcxinx + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.f55yfhxx) && this.f55yfhxx.length() > 512) {
            super.setMessage("该请求参数f55yfhxx:[" + this.f55yfhxx + "]超过规定最大长度（512位）！");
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
		return true;
	}

}
