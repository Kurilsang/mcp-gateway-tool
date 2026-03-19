package site.kuril.cases.mcp;

import org.springframework.http.codec.ServerSentEvent;
import reactor.core.publisher.Flux;

/**
 * MCP 会话服务接口
 */
public interface IMcpSessionService {

    /**
     * 创建 MCP 会话
     *
     * @param gatewayId 网关ID
     * @return SSE 流
     * @throws Exception 异常
     */
    Flux<ServerSentEvent<String>> createMcpSession(String gatewayId) throws Exception;

}
