package com.cn.lnrcc.utils.sm.tpay;

import java.io.File;
import java.io.FilenameFilter;

/**
 * 证书文件过滤器
 *
 */
public class CerFilter implements FilenameFilter {
    public boolean isCer(String name) {
        if (name.toLowerCase().endsWith(".cer")) {
            return true;
        } else {
            return false;
        }
    }
    public boolean accept(File dir, String name) {
        return isCer(name);
    }
}
