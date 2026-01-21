package com.cn.lnrcc.mshop.main;

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataTransService;
import com.cn.lnrcc.mshop.dock.esb.bss.MshopDockEsbBSSS0130006Interface;
import com.cn.lnrcc.mshop.dock.esb.cfts.MshopDockEsbCFTSC0220023Interface;
import com.cn.lnrcc.mshop.dock.esb.cfts.MshopDockEsbCFTSC0230020Interface;
import com.cn.lnrcc.mshop.dock.esb.cfts.MshopDockEsbCFTSG0120015Interface;
import com.cn.lnrcc.mshop.dock.esb.ostp.MshopDockEsbOSTPM0120010Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.cssp.MshopDockInsideDirectcEncrypCsspE14Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.cssp.MshopDockInsideDirectcEncrypCsspE21Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.ibis.MshopDockInsideDirectcIbisOcrEngineInterface;
import com.cn.lnrcc.mshop.dock.inside.directc.ibis.MshopDockInsideDirectcIbisOcrInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 包洪利
 * @金信微金融客户小程序远程银行服务类
 * @测试专用 - 本地备份文件导入测试库接口
 */
@RestController
@RequestMapping(value = "/app/cust/applet/remote/bank/test")
public class MshopCustTestController extends BaseMshopController {

    @Autowired
    MshopDbaMobileBuryptDataTransService mshopDbaMobileBuryptDataTransService;

    @RequestMapping(value = "/callback", method = RequestMethod.GET)
    public String callUserApply(@RequestParam String bakDate) throws Exception {
        boolean b = mshopDbaMobileBuryptDataTransService.reInsertUserVisitAmountTblInfo(bakDate);
        return b ? "✅ 数据导入成功！备份日期："+bakDate : "❌ 数据导入失败！备份日期："+bakDate;
    }
}