package site.kuril.cases.mcp.session.node;

import cn.bugstack.wrench.design.framework.tree.StrategyHandler;
import com.alibaba.fastjson2.JSON;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import site.kuril.cases.mcp.session.factory.DefaultMcpSessionFactory;
import site.kuril.domain.session.model.valobj.SessionConfigVO;

import java.util.HashMap;
import java.util.Map;

/**
 * 结束节点 - 返回结果
 */
@Slf4j
@Service
public class EndNode extends AbstractMcpMessageSupport {

    @Override
    protected Flux<ServerSentEvent<String>> doApply(String requestParameter, DefaultMcpSessionFactory.DynamicContext dynamicContext) throws Exception {
        log.info("结束节点-EndNode:{}", requestParameter);

        SessionConfigVO sessionConfigVO = dynamicContext.getSessionConfigVO();
        
        // 构建返回数据
        Map<String, String> responseData = new HashMap<>();
        if (sessionConfigVO != null) {
            // 构建消息处理的访问地址
            String messageUrl = "/" + requestParameter + "/mcp/message?sessionId=" + sessionConfigVO.getSessionId();
            responseData.put("messageUrl", messageUrl);
            responseData.put("sessionId", sessionConfigVO.getSessionId());
        }
        
        // 返回 SSE 流
        return Flux.just(
                ServerSentEvent.<String>builder()
                        .event("endpoint")
                        .data(JSON.toJSONString(responseData))
                        .build()
        );
    }

    @Override
    public StrategyHandler<String, DefaultMcpSessionFactory.DynamicContext, Flux<ServerSentEvent<String>>> get(String requestParameter, DefaultMcpSessionFactory.DynamicContext dynamicContext) throws Exception {
        // 结束节点，返回 null
        return null;
    }

}
