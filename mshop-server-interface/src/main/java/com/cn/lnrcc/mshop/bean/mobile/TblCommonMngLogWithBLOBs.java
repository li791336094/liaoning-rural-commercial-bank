package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--通用管理日志表--数据块实体
 * @author 包洪利
 * @date 2023-02-20 14:31:54
 */
public class TblCommonMngLogWithBLOBs extends TblCommonMngLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 变更内容 Json格式即可 */
    private String changeContent = null;

	/**
	 * @return 变更内容 Json格式即可
	 */
	public String getChangeContent() {
		return this.changeContent;
	}

	/**
	 * @param 变更内容 Json格式即可
	 */
	public void setChangeContent(String changeContent) {
		this.changeContent = changeContent;
	}

}
