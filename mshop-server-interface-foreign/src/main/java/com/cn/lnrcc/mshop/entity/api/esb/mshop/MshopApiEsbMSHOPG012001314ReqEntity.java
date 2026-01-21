package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--外呼推送客户经理消息--请求--实体
 * @author 
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001314-外呼推送客户经理消息V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001314ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 请求随机数 */
    private String nonceStr = null;

    /** 人力资源编号 */
    private String hrNum = null;

    /** 模板号 */
    private String mouldNum = null;

    /** 标题1 */
    private String title1 = null;

    /** 标题2 */
    private String title2 = null;

    /** 标题3 */
    private String title3 = null;

    /** 内容1 */
    private String content1 = null;

    /** 内容2 */
    private String content2 = null;

    /** 内容3 */
    private String content3 = null;

    /** 内容4 */
    private String content4 = null;

    /** 内容5 */
    private String content5 = null;

    /** 内容6 */
    private String content6 = null;

    /** 内容7 */
    private String content7 = null;

    /** 内容8 */
    private String content8 = null;

    /** 内容9 */
    private String content9 = null;

    /** 内容10 */
    private String content10 = null;

	/**
	 * @return 请求随机数
	 */
	public String getNonceStr() {
		return this.nonceStr;
	}

	/**
	 * @param 请求随机数
	 */
	public void setNonceStr(String nonceStr) {
		this.nonceStr = nonceStr;
	}

	/**
	 * @return 人力资源编号
	 */
	public String getHrNum() {
		return this.hrNum;
	}

	/**
	 * @param 人力资源编号
	 */
	public void setHrNum(String hrNum) {
		this.hrNum = hrNum;
	}

	/**
	 * @return 模板号
	 */
	public String getMouldNum() {
		return this.mouldNum;
	}

	/**
	 * @param 模板号
	 */
	public void setMouldNum(String mouldNum) {
		this.mouldNum = mouldNum;
	}

	/**
	 * @return 标题1
	 */
	public String getTitle1() {
		return this.title1;
	}

	/**
	 * @param 标题1
	 */
	public void setTitle1(String title1) {
		this.title1 = title1;
	}

	/**
	 * @return 标题2
	 */
	public String getTitle2() {
		return this.title2;
	}

	/**
	 * @param 标题2
	 */
	public void setTitle2(String title2) {
		this.title2 = title2;
	}

	/**
	 * @return 标题3
	 */
	public String getTitle3() {
		return this.title3;
	}

	/**
	 * @param 标题3
	 */
	public void setTitle3(String title3) {
		this.title3 = title3;
	}

	/**
	 * @return 内容1
	 */
	public String getContent1() {
		return this.content1;
	}

	/**
	 * @param 内容1
	 */
	public void setContent1(String content1) {
		this.content1 = content1;
	}

	/**
	 * @return 内容2
	 */
	public String getContent2() {
		return this.content2;
	}

	/**
	 * @param 内容2
	 */
	public void setContent2(String content2) {
		this.content2 = content2;
	}

	/**
	 * @return 内容3
	 */
	public String getContent3() {
		return this.content3;
	}

	/**
	 * @param 内容3
	 */
	public void setContent3(String content3) {
		this.content3 = content3;
	}

	/**
	 * @return 内容4
	 */
	public String getContent4() {
		return this.content4;
	}

	/**
	 * @param 内容4
	 */
	public void setContent4(String content4) {
		this.content4 = content4;
	}

	/**
	 * @return 内容5
	 */
	public String getContent5() {
		return this.content5;
	}

	/**
	 * @param 内容5
	 */
	public void setContent5(String content5) {
		this.content5 = content5;
	}

	/**
	 * @return 内容6
	 */
	public String getContent6() {
		return this.content6;
	}

	/**
	 * @param 内容6
	 */
	public void setContent6(String content6) {
		this.content6 = content6;
	}

	/**
	 * @return 内容7
	 */
	public String getContent7() {
		return this.content7;
	}

	/**
	 * @param 内容7
	 */
	public void setContent7(String content7) {
		this.content7 = content7;
	}

	/**
	 * @return 内容8
	 */
	public String getContent8() {
		return this.content8;
	}

	/**
	 * @param 内容8
	 */
	public void setContent8(String content8) {
		this.content8 = content8;
	}

	/**
	 * @return 内容9
	 */
	public String getContent9() {
		return this.content9;
	}

	/**
	 * @param 内容9
	 */
	public void setContent9(String content9) {
		this.content9 = content9;
	}

	/**
	 * @return 内容10
	 */
	public String getContent10() {
		return this.content10;
	}

	/**
	 * @param 内容10
	 */
	public void setContent10(String content10) {
		this.content10 = content10;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001314ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001314ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001314ReqEntityMap(mshopApiEsbMSHOPG012001314ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001314ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMapBody = new HashMap<String, Object>();
//        Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
//        if (mshopApiEsbMSHOPG012001314ReqEntityMapAppHead != null
//        		&& !mshopApiEsbMSHOPG012001314ReqEntityMapAppHead.isEmpty()
//        		&& mshopApiEsbMSHOPG012001314ReqEntityMapAppHead.size() > 0) {
//            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001314ReqEntityMapAppHead);
//        }
        // 请求随机数
        mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 人力资源编号
        mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("hrNum", this.hrNum);
        // 模板号
        mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("mouldNum", this.mouldNum);
        // 标题1
        if (super.isNotEmpty(this.title1)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("title1", this.title1);
        }
        // 标题2
        if (super.isNotEmpty(this.title2)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("title2", this.title2);
        }
        // 标题3
        if (super.isNotEmpty(this.title3)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("title3", this.title3);
        }
        // 内容1
        if (super.isNotEmpty(this.content1)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content1", this.content1);
        }
        // 内容2
        if (super.isNotEmpty(this.content2)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content2", this.content2);
        }
        // 内容3
        if (super.isNotEmpty(this.content3)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content3", this.content3);
        }
        // 内容4
        if (super.isNotEmpty(this.content4)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content4", this.content4);
        }
        // 内容5
        if (super.isNotEmpty(this.content5)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content5", this.content5);
        }
        // 内容6
        if (super.isNotEmpty(this.content6)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content6", this.content6);
        }
        // 内容7
        if (super.isNotEmpty(this.content7)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content7", this.content7);
        }
        // 内容8
        if (super.isNotEmpty(this.content8)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content8", this.content8);
        }
        // 内容9
        if (super.isNotEmpty(this.content9)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content9", this.content9);
        }
        // 内容10
        if (super.isNotEmpty(this.content10)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content10", this.content10);
        }
        mshopApiEsbMSHOPG012001314ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001314ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001314ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001314ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001314ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001314ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001314ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001314ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001314ReqEntityMapAppHead);
        }
        // 请求随机数
        mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 人力资源编号
        mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("hrNum", this.hrNum);
        // 模板号
        mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("mouldNum", this.mouldNum);
        // 标题1
        if (super.isNotEmpty(this.title1)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("title1", this.title1);
        }
        // 标题2
        if (super.isNotEmpty(this.title2)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("title2", this.title2);
        }
        // 标题3
        if (super.isNotEmpty(this.title3)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("title3", this.title3);
        }
        // 内容1
        if (super.isNotEmpty(this.content1)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content1", this.content1);
        }
        // 内容2
        if (super.isNotEmpty(this.content2)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content2", this.content2);
        }
        // 内容3
        if (super.isNotEmpty(this.content3)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content3", this.content3);
        }
        // 内容4
        if (super.isNotEmpty(this.content4)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content4", this.content4);
        }
        // 内容5
        if (super.isNotEmpty(this.content5)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content5", this.content5);
        }
        // 内容6
        if (super.isNotEmpty(this.content6)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content6", this.content6);
        }
        // 内容7
        if (super.isNotEmpty(this.content7)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content7", this.content7);
        }
        // 内容8
        if (super.isNotEmpty(this.content8)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content8", this.content8);
        }
        // 内容9
        if (super.isNotEmpty(this.content9)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content9", this.content9);
        }
        // 内容10
        if (super.isNotEmpty(this.content10)) {
            mshopApiEsbMSHOPG012001314ReqEntityMapBody.put("content10", this.content10);
        }
		return mshopApiEsbMSHOPG012001314ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001314ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001314ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001314ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001314ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001314ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001314ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001314ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001314ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001314ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001314ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001314ReqEntityMapAppHead != null) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001314ReqEntityMapAppHead);
        }
        // 请求随机数
        this.nonceStr = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("nonceStr");
        // 人力资源编号
        this.hrNum = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("hrNum");
        // 模板号
        this.mouldNum = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("mouldNum");
        // 标题1
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title1"))) {
            this.title1 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title1");
        }

        // 标题2
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title2"))) {
            this.title2 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title2");
        }

        // 标题3
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title3"))) {
            this.title3 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title3");
        }

        // 内容1
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content1"))) {
            this.content1 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content1");
        }

        // 内容2
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content2"))) {
            this.content2 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content2");
        }

        // 内容3
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content3"))) {
            this.content3 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content3");
        }

        // 内容4
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content4"))) {
            this.content4 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content4");
        }

        // 内容5
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content5"))) {
            this.content5 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content5");
        }

        // 内容6
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content6"))) {
            this.content6 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content6");
        }

        // 内容7
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content7"))) {
            this.content7 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content7");
        }

        // 内容8
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content8"))) {
            this.content8 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content8");
        }

        // 内容9
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content9"))) {
            this.content9 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content9");
        }

        // 内容10
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content10"))) {
            this.content10 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content10");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001314ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001314ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get(super.getRespMsg()));
        // 请求随机数
        this.nonceStr = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("nonceStr");
        // 人力资源编号
        this.hrNum = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("hrNum");
        // 模板号
        this.mouldNum = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("mouldNum");
        // 标题1
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title1"))) {
            this.title1 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title1");
        }

        // 标题2
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title2"))) {
            this.title2 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title2");
        }

        // 标题3
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title3"))) {
            this.title3 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("title3");
        }

        // 内容1
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content1"))) {
            this.content1 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content1");
        }

        // 内容2
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content2"))) {
            this.content2 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content2");
        }

        // 内容3
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content3"))) {
            this.content3 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content3");
        }

        // 内容4
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content4"))) {
            this.content4 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content4");
        }

        // 内容5
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content5"))) {
            this.content5 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content5");
        }

        // 内容6
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content6"))) {
            this.content6 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content6");
        }

        // 内容7
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content7"))) {
            this.content7 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content7");
        }

        // 内容8
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content8"))) {
            this.content8 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content8");
        }

        // 内容9
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content9"))) {
            this.content9 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content9");
        }

        // 内容10
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content10"))) {
            this.content10 = (String) mshopApiEsbMSHOPG012001314ReqEntityMapBody.get("content10");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.nonceStr)) {
            super.setMessage("该请求参数nonceStr为空！");
            return false;
        }
        if (super.isEmpty(this.hrNum)) {
            super.setMessage("该请求参数hrNum为空！");
            return false;
        }
        if (super.isEmpty(this.mouldNum)) {
            super.setMessage("该请求参数mouldNum为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
            super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.hrNum) && this.hrNum.length() > 10) {
            super.setMessage("该请求参数hrNum:[" + this.hrNum + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.mouldNum) && this.mouldNum.length() > 10) {
            super.setMessage("该请求参数mouldNum:[" + this.mouldNum + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.title1) && this.title1.length() > 30) {
            super.setMessage("该请求参数title1:[" + this.title1 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.title2) && this.title2.length() > 30) {
            super.setMessage("该请求参数title2:[" + this.title2 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.title3) && this.title3.length() > 30) {
            super.setMessage("该请求参数title3:[" + this.title3 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content1) && this.content1.length() > 30) {
            super.setMessage("该请求参数content1:[" + this.content1 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content2) && this.content2.length() > 30) {
            super.setMessage("该请求参数content2:[" + this.content2 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content3) && this.content3.length() > 30) {
            super.setMessage("该请求参数content3:[" + this.content3 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content4) && this.content4.length() > 30) {
            super.setMessage("该请求参数content4:[" + this.content4 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content5) && this.content5.length() > 30) {
            super.setMessage("该请求参数content5:[" + this.content5 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content6) && this.content6.length() > 30) {
            super.setMessage("该请求参数content6:[" + this.content6 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content7) && this.content7.length() > 30) {
            super.setMessage("该请求参数content7:[" + this.content7 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content8) && this.content8.length() > 30) {
            super.setMessage("该请求参数content8:[" + this.content8 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content9) && this.content9.length() > 30) {
            super.setMessage("该请求参数content9:[" + this.content9 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.content10) && this.content10.length() > 30) {
            super.setMessage("该请求参数content10:[" + this.content10 + "]超过规定最大长度（30位）！");
            return false;
        }
		return true;
	}

}
