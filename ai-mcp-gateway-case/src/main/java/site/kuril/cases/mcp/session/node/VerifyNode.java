package site.kuril.cases.mcp.session.node;

import cn.bugstack.wrench.design.framework.tree.StrategyHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import site.kuril.cases.mcp.session.factory.DefaultMcpSessionFactory;

import javax.annotation.Resource;

/**
 * 验证节点 - 验证请求参数
 */
@Slf4j
@Service
public class VerifyNode extends AbstractMcpMessageSupport {

    @Resource
    private SessionNode sessionNode;

    @Override
    protected Flux<ServerSentEvent<String>> doApply(String requestParameter, DefaultMcpSessionFactory.DynamicContext dynamicContext) throws Exception {
        log.info("验证节点-VerifyNode:{}", requestParameter);
        
        // 验证请求参数
        if (requestParameter == null || requestParameter.isEmpty()) {
            throw new IllegalArgumentException("请求参数不能为空");
        }
        
        return router(requestParameter, dynamicContext);
    }

    @Override
    public StrategyHandler<String, DefaultMcpSessionFactory.DynamicContext, Flux<ServerSentEvent<String>>> get(String requestParameter, DefaultMcpSessionFactory.DynamicContext dynamicContext) throws Exception {
        return sessionNode;
    }

}
