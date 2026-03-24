package site.kuril.domain.session.service.message.handler.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import site.kuril.domain.session.model.valobj.McpSchemaVO;
import site.kuril.domain.session.service.message.handler.IRequestHandler;

/**
 * 资源列表处理器
 */
@Slf4j
@Service("resourcesListHandler")
public class ResourcesListHandler implements IRequestHandler {

    @Override
    public McpSchemaVO.JSONRPCResponse handle(McpSchemaVO.JSONRPCRequest message) {
        log.info("处理资源列表请求，id: {}", message.id());
        // TODO: 实现资源列表查询逻辑
        return null;
    }

}
