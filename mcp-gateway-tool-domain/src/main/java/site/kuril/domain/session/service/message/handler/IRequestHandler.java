package site.kuril.domain.session.service.message.handler;

import site.kuril.domain.session.model.valobj.McpSchemaVO;

/**
 * 请求处理器接口
 */
public interface IRequestHandler {

    /**
     * 处理请求
     *
     * @param message 请求消息
     * @return 响应消息
     */
    McpSchemaVO.JSONRPCResponse handle(McpSchemaVO.JSONRPCRequest message);

}
