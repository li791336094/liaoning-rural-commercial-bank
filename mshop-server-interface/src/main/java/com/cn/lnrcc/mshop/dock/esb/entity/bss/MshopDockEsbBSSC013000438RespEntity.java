package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC013000438LstmxxxiRespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000438-智能厅堂系统客户详细信息查询V1.0.xlsx
 */
public class MshopDockEsbBSSC013000438RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户号 */
    private String kehuhaoo = null;

    /** 客户账号 */
    private String khuzhao1 = null;

    /** 客户账户名称 */
    private String kehuzhmc = null;

    /** 总笔数 */
    private String zongbshu = null;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--负债账户明细信息列表展示--应答--实体 */
    private List<MshopDockEsbBSSC013000438LstmxxxiRespEntity> lstMshopDockEsbBSSC013000438LstmxxxiRespEntity = new ArrayList<MshopDockEsbBSSC013000438LstmxxxiRespEntity>();

    /** 应答文件路径 */
    private String yingdluj = null;

    /** 报文文件名称 */
    private String baowwjmc = null;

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
	 * @return 客户账号
	 */
	public String getKhuzhao1() {
		return this.khuzhao1;
	}

	/**
	 * @param 客户账号
	 */
	public void setKhuzhao1(String khuzhao1) {
		this.khuzhao1 = khuzhao1;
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
	 * @return 金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--负债账户明细信息列表展示--应答--实体
	 */
	public List<MshopDockEsbBSSC013000438LstmxxxiRespEntity> getLstMshopDockEsbBSSC013000438LstmxxxiRespEntity() {
		return this.lstMshopDockEsbBSSC013000438LstmxxxiRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--负债账户明细信息列表展示--应答--实体
	 */
	public void setLstMshopDockEsbBSSC013000438LstmxxxiRespEntity(List<MshopDockEsbBSSC013000438LstmxxxiRespEntity> lstMshopDockEsbBSSC013000438LstmxxxiRespEntity) {
		this.lstMshopDockEsbBSSC013000438LstmxxxiRespEntity = lstMshopDockEsbBSSC013000438LstmxxxiRespEntity;
	}

	/**
	 * @return 应答文件路径
	 */
	public String getYingdluj() {
		return this.yingdluj;
	}

	/**
	 * @param 应答文件路径
	 */
	public void setYingdluj(String yingdluj) {
		this.yingdluj = yingdluj;
	}

	/**
	 * @return 报文文件名称
	 */
	public String getBaowwjmc() {
		return this.baowwjmc;
	}

	/**
	 * @param 报文文件名称
	 */
	public void setBaowwjmc(String baowwjmc) {
		this.baowwjmc = baowwjmc;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC013000438RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC013000438RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC013000438RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC013000438RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC013000438RespEntityMapAppHead != null) {
            mshopDockEsbBSSC013000438RespEntityMapBody.put("AppHead", mshopDockEsbBSSC013000438RespEntityMapAppHead);
        }
        // 客户号
        if (super.isNotEmpty(this.kehuhaoo)) {
            mshopDockEsbBSSC013000438RespEntityMapBody.put("kehuhaoo", this.kehuhaoo);
        }
        // 客户账号
        if (super.isNotEmpty(this.khuzhao1)) {
            mshopDockEsbBSSC013000438RespEntityMapBody.put("khuzhao1", this.khuzhao1);
        }
        // 客户账户名称
        if (super.isNotEmpty(this.kehuzhmc)) {
            mshopDockEsbBSSC013000438RespEntityMapBody.put("kehuzhmc", this.kehuzhmc);
        }
        // 总笔数
        if (super.isNotEmpty(this.zongbshu)) {
            mshopDockEsbBSSC013000438RespEntityMapBody.put("zongbshu", this.zongbshu);
        }
        // 金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--负债账户明细信息列表展示--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbBSSC013000438LstmxxxiRespEntity) && this.lstMshopDockEsbBSSC013000438LstmxxxiRespEntity.size() > 0) {
            List<Map<String, Object>> lstmxxxi = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbBSSC013000438LstmxxxiRespEntity mshopDockEsbBSSC013000438LstmxxxiRespEntity : this.lstMshopDockEsbBSSC013000438LstmxxxiRespEntity) {
                lstmxxxi.add(mshopDockEsbBSSC013000438LstmxxxiRespEntity.getMshopDockEsbBSSC013000438LstmxxxiRespEntityMap());
            }
             mshopDockEsbBSSC013000438RespEntityMapBody.put("lstmxxxi", lstmxxxi);
        }
        // 应答文件路径
        if (super.isNotEmpty(this.yingdluj)) {
            mshopDockEsbBSSC013000438RespEntityMapBody.put("yingdluj", this.yingdluj);
        }
        // 报文文件名称
        if (super.isNotEmpty(this.baowwjmc)) {
            mshopDockEsbBSSC013000438RespEntityMapBody.put("baowwjmc", this.baowwjmc);
        }
        mshopDockEsbBSSC013000438RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC013000438RespEntityMap.put("Body", mshopDockEsbBSSC013000438RespEntityMapBody);
		return mshopDockEsbBSSC013000438RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC013000438RespEntityMap(Map<String, Object> mshopDockEsbBSSC013000438RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC013000438RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC013000438RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC013000438RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC013000438RespEntityMap.get("Body");
        if (mshopDockEsbBSSC013000438RespEntityMapHead != null
        		&& !mshopDockEsbBSSC013000438RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC013000438RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC013000438RespEntityMapHead);
        }
        if (mshopDockEsbBSSC013000438RespEntityMapBody == null
        		|| mshopDockEsbBSSC013000438RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC013000438RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC013000438RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC013000438RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC013000438RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC013000438RespEntityMapAppHead);
        }
        // 客户号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438RespEntityMapBody.get("kehuhaoo"))) {
            this.kehuhaoo = (String) mshopDockEsbBSSC013000438RespEntityMapBody.get("kehuhaoo");
        }

        // 客户账号
        if (super.isNotEmpty(mshopDockEsbBSSC013000438RespEntityMapBody.get("khuzhao1"))) {
            this.khuzhao1 = (String) mshopDockEsbBSSC013000438RespEntityMapBody.get("khuzhao1");
        }

        // 客户账户名称
        if (super.isNotEmpty(mshopDockEsbBSSC013000438RespEntityMapBody.get("kehuzhmc"))) {
            this.kehuzhmc = (String) mshopDockEsbBSSC013000438RespEntityMapBody.get("kehuzhmc");
        }

        // 总笔数
        if (super.isNotEmpty(mshopDockEsbBSSC013000438RespEntityMapBody.get("zongbshu"))) {
            this.zongbshu = (String) mshopDockEsbBSSC013000438RespEntityMapBody.get("zongbshu");
        }

        // 金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--负债账户明细信息列表展示--应答--实体
        if (super.isNotEmpty(mshopDockEsbBSSC013000438RespEntityMapBody.get("lstmxxxi"))) {
            List<Map<String, Object>> lstmxxxi = (List<Map<String, Object>>) mshopDockEsbBSSC013000438RespEntityMapBody.get("lstmxxxi");
            List<MshopDockEsbBSSC013000438LstmxxxiRespEntity> lstMshopDockEsbBSSC013000438LstmxxxiRespEntity = new ArrayList<MshopDockEsbBSSC013000438LstmxxxiRespEntity>();
            for (Map<String, Object> lstMshopDockEsbBSSC013000438LstmxxxiRespEntityMap: lstmxxxi) {
                MshopDockEsbBSSC013000438LstmxxxiRespEntity mshopDockEsbBSSC013000438LstmxxxiRespEntity = new MshopDockEsbBSSC013000438LstmxxxiRespEntity();
                mshopDockEsbBSSC013000438LstmxxxiRespEntity.setMshopDockEsbBSSC013000438LstmxxxiRespEntityMap(lstMshopDockEsbBSSC013000438LstmxxxiRespEntityMap);
                lstMshopDockEsbBSSC013000438LstmxxxiRespEntity.add(mshopDockEsbBSSC013000438LstmxxxiRespEntity);
            }
            this.lstMshopDockEsbBSSC013000438LstmxxxiRespEntity = lstMshopDockEsbBSSC013000438LstmxxxiRespEntity;
        }

        // 应答文件路径
        if (super.isNotEmpty(mshopDockEsbBSSC013000438RespEntityMapBody.get("yingdluj"))) {
            this.yingdluj = (String) mshopDockEsbBSSC013000438RespEntityMapBody.get("yingdluj");
        }

        // 报文文件名称
        if (super.isNotEmpty(mshopDockEsbBSSC013000438RespEntityMapBody.get("baowwjmc"))) {
            this.baowwjmc = (String) mshopDockEsbBSSC013000438RespEntityMapBody.get("baowwjmc");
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
        if (super.isNotEmpty(this.kehuhaoo) && this.kehuhaoo.length() > 16) {
            super.setMessage("该请求参数kehuhaoo:[" + this.kehuhaoo + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.khuzhao1) && this.khuzhao1.length() > 35) {
            super.setMessage("该请求参数khuzhao1:[" + this.khuzhao1 + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuzhmc) && this.kehuzhmc.length() > 500) {
            super.setMessage("该请求参数kehuzhmc:[" + this.kehuzhmc + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.zongbshu) && this.zongbshu.length() > 10) {
            super.setMessage("该请求参数zongbshu:[" + this.zongbshu + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.yingdluj) && this.yingdluj.length() > 400) {
            super.setMessage("该请求参数yingdluj:[" + this.yingdluj + "]超过规定最大长度（400位）！");
            return false;
        }
        if (super.isNotEmpty(this.baowwjmc) && this.baowwjmc.length() > 400) {
            super.setMessage("该请求参数baowwjmc:[" + this.baowwjmc + "]超过规定最大长度（400位）！");
            return false;
        }
		return true;
	}

}
