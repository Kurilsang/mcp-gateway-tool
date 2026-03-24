package site.kuril.domain.session.service;

import site.kuril.domain.session.model.valobj.McpSchemaVO;

/**
 * 会话消息服务接口
 */
public interface ISessionMessageService {

    /**
     * 处理消息
     *
     * @param gatewayId 网关ID
     * @param sessionId 会话ID
     * @param request   请求对象
     * @return 响应对象
     */
    McpSchemaVO.JSONRPCResponse handleMessage(String gatewayId, String sessionId, McpSchemaVO.JSONRPCRequest request);

    /**
     * 处理Handler消息
     *
     * @param request 请求对象
     * @return 响应对象
     */
    McpSchemaVO.JSONRPCResponse processHandlerMessage(McpSchemaVO.JSONRPCRequest request);

}
