package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValue;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValueKey;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonMngLogWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSign;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSignKey;
import com.cn.lnrcc.mshop.bean.mobile.TblQrcodeJumpParam;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;

/**
 * @金信微金融数据层手机端通用管理基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileCommonMngSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileCommonMngSelectBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileCommonMngSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileCommonMngSelectBaseService.class);

    /** 通用管理日志表 */
    @Autowired
    protected TblCommonMngLogMapper tblCommonMngLogMapper;

    /** 客户经理扩展功能签约表 */
    @Autowired
    protected TblCustMngExtendFuncSignMapper tblCustMngExtendFuncSignMapper;

    /** 通用码值表 */
    @Autowired
    protected TblCommonCodeValueMapper tblCommonCodeValueMapper;

    /** 二维码跳转参数表 */
    @Autowired
    protected TblQrcodeJumpParamMapper tblQrcodeJumpParamMapper;

    /**
     * @通用管理日志表-基础查询
     * @param logId 日志ID
     * @return TblCommonMngLogWithBLOBs 通用管理日志表--数据块实体
     * @throws Exception
     */
    public TblCommonMngLogWithBLOBs selectByPrimaryKeyTblCommonMngLogMapper(String logId) throws Exception {

        return tblCommonMngLogMapper.selectByPrimaryKey(logId);
    }

    /**
     * @客户经理扩展功能签约表-基础查询
     * @param tblCustMngExtendFuncSignKey 客户经理扩展功能签约表--主键实体
     * @return TblCustMngExtendFuncSign 客户经理扩展功能签约表
     * @throws Exception
     */
    public TblCustMngExtendFuncSign selectByPrimaryKeyTblCustMngExtendFuncSignMapper(TblCustMngExtendFuncSignKey tblCustMngExtendFuncSignKey) throws Exception {

        return tblCustMngExtendFuncSignMapper.selectByPrimaryKey(tblCustMngExtendFuncSignKey);
    }

    /**
     * @通用码值表-基础查询
     * @param tblCommonCodeValueKey 通用码值表--主键实体
     * @return TblCommonCodeValue 通用码值表
     * @throws Exception
     */
    public TblCommonCodeValue selectByPrimaryKeyTblCommonCodeValueMapper(TblCommonCodeValueKey tblCommonCodeValueKey) throws Exception {

        return tblCommonCodeValueMapper.selectByPrimaryKey(tblCommonCodeValueKey);
    }

    /**
     * @二维码跳转参数表-基础查询
     * @param jumpId 跳转ID
     * @return TblQrcodeJumpParam 二维码跳转参数表
     * @throws Exception
     */
    public TblQrcodeJumpParam selectByPrimaryKeyTblQrcodeJumpParamMapper(String jumpId) throws Exception {

        return tblQrcodeJumpParamMapper.selectByPrimaryKey(jumpId);
    }

}
