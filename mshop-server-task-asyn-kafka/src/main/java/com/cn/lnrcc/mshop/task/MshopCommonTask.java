package com.cn.lnrcc.mshop.task;

import com.cn.lnrcc.framework.task.BaseTask;

public class MshopCommonTask extends BaseTask {
	protected void preHandle() throws Exception {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement log = stackTrace[1];
        String className = log.getClassName();
        String classId = className.substring(className.lastIndexOf("."));
        String methodId = log.getMethodName();
        super.preHandle(classId, methodId);
	}
}
