package site.kuril.cases.mcp.session.node;

import cn.bugstack.wrench.design.framework.tree.StrategyHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import site.kuril.cases.mcp.session.factory.DefaultMcpSessionFactory;

import javax.annotation.Resource;

/**
 * 根节点 - 会话流程入口
 */
@Slf4j
@Service
public class RootNode extends AbstractMcpMessageSupport {

    @Resource
    private VerifyNode verifyNode;

    @Override
    protected Flux<ServerSentEvent<String>> doApply(String requestParameter, DefaultMcpSessionFactory.DynamicContext dynamicContext) throws Exception {
        log.info("进入根节点-RootNode:{}", requestParameter);
        
        // 根节点可以做一些初始化操作
        
        return router(requestParameter, dynamicContext);
    }

    @Override
    public StrategyHandler<String, DefaultMcpSessionFactory.DynamicContext, Flux<ServerSentEvent<String>>> get(String requestParameter, DefaultMcpSessionFactory.DynamicContext dynamicContext) throws Exception {
        return verifyNode;
    }

}
