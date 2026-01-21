package com.cn.lnrcc.mshop.filter;

import javax.servlet.annotation.WebFilter;

import org.apache.dubbo.rpc.Invocation;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.Result;
import org.apache.dubbo.rpc.RpcException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.framework.filter.BaseProviderFilter;

@Component
@WebFilter
public class ProviderFilter extends BaseProviderFilter {

    private final static Logger logger = LoggerFactory.getLogger(ProviderFilter.class);

    /**
     * @return 
     * @微服务提供者过滤器
     */
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        return super.invoke(invoker, invocation);
    }
}
