package site.kuril.cases.mcp.session;

import cn.bugstack.wrench.design.framework.tree.StrategyHandler;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import site.kuril.cases.mcp.IMcpSessionService;
import site.kuril.cases.mcp.session.factory.DefaultMcpSessionFactory;

import javax.annotation.Resource;

/**
 * MCP 消息服务实现
 */
@Service
public class McpMessageService implements IMcpSessionService {

    @Resource
    private DefaultMcpSessionFactory defaultMcpSessionFactory;

    @Override
    public Flux<ServerSentEvent<String>> createMcpSession(String gatewayId) throws Exception {
        
        StrategyHandler<String, DefaultMcpSessionFactory.DynamicContext, Flux<ServerSentEvent<String>>> strategyHandler = defaultMcpSessionFactory.strategyHandler();
        
        return strategyHandler.apply(gatewayId, new DefaultMcpSessionFactory.DynamicContext());
    }

}
