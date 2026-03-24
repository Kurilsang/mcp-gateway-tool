package site.kuril.domain.session.service.message.handler.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import site.kuril.domain.session.model.valobj.McpSchemaVO;
import site.kuril.domain.session.service.message.handler.IRequestHandler;

/**
 * 工具调用处理器
 */
@Slf4j
@Service("toolsCallHandler")
public class ToolsCallHandler implements IRequestHandler {

    @Override
    public McpSchemaVO.JSONRPCResponse handle(McpSchemaVO.JSONRPCRequest message) {
        log.info("处理工具调用请求，id: {}", message.id());
        // TODO: 实现工具调用逻辑
        return null;
    }

}
