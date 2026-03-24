package site.kuril.domain.session.service.message.handler.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import site.kuril.domain.session.model.valobj.McpSchemaVO;
import site.kuril.domain.session.service.message.handler.IRequestHandler;

/**
 * 工具列表处理器
 */
@Slf4j
@Service("toolsListHandler")
public class ToolsListHandler implements IRequestHandler {

    @Override
    public McpSchemaVO.JSONRPCResponse handle(McpSchemaVO.JSONRPCRequest message) {
        log.info("处理工具列表请求，id: {}", message.id());
        // TODO: 实现工具列表查询逻辑
        return null;
    }

}
