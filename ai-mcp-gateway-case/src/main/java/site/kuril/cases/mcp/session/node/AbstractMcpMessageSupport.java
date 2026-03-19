package site.kuril.cases.mcp.session.node;

import cn.bugstack.wrench.design.framework.tree.AbstractStrategyRouter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.codec.ServerSentEvent;
import reactor.core.publisher.Flux;
import site.kuril.cases.mcp.session.factory.DefaultMcpSessionFactory;
import site.kuril.domain.session.service.ISessionManagementService;

import javax.annotation.Resource;

/**
 * MCP 消息处理抽象支撑类
 */
@Slf4j
public abstract class AbstractMcpMessageSupport extends AbstractStrategyRouter<String, DefaultMcpSessionFactory.DynamicContext, Flux<ServerSentEvent<String>>> {

    @Resource
    protected ISessionManagementService sessionManagementService;

    @Override
    public Flux<ServerSentEvent<String>> apply(String requestParameter, DefaultMcpSessionFactory.DynamicContext dynamicContext) throws Exception {
        try {
            return doApply(requestParameter, dynamicContext);
        } catch (Exception e) {
            log.error("处理 MCP 消息异常: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * 子类实现具体的处理逻辑
     */
    protected abstract Flux<ServerSentEvent<String>> doApply(String requestParameter, DefaultMcpSessionFactory.DynamicContext dynamicContext) throws Exception;

}
