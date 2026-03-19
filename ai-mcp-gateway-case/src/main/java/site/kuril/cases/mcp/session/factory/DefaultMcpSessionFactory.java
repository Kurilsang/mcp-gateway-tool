package site.kuril.cases.mcp.session.factory;

import cn.bugstack.wrench.design.framework.tree.StrategyHandler;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import site.kuril.cases.mcp.session.node.RootNode;
import site.kuril.domain.session.model.valobj.SessionConfigVO;

import javax.annotation.Resource;

/**
 * 默认 MCP 会话工厂
 */
@Slf4j
@Service
public class DefaultMcpSessionFactory {

    @Resource
    private RootNode rootNode;

    /**
     * 获取策略处理器
     */
    public StrategyHandler<String, DynamicContext, Flux<ServerSentEvent<String>>> strategyHandler() {
        return rootNode;
    }

    /**
     * 动态上下文
     */
    @Data
    public static class DynamicContext {
        /**
         * 会话配置
         */
        private SessionConfigVO sessionConfigVO;
    }

}
