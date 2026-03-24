package site.kuril.domain.session.service.message;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import site.kuril.domain.session.model.valobj.McpSchemaVO;
import site.kuril.domain.session.model.valobj.SessionMessageHandlerMethodEnum;
import site.kuril.domain.session.service.ISessionMessageService;
import site.kuril.domain.session.service.message.handler.IRequestHandler;
import site.kuril.types.enums.ResponseCode;
import site.kuril.types.exception.AppException;

import java.util.Map;

/**
 * 会话消息服务实现
 */
@Slf4j
@Service
public class SessionMessageService implements ISessionMessageService {

    @Resource
    private Map<String, IRequestHandler> requestHandlerMap;

    @Override
    public McpSchemaVO.JSONRPCResponse handleMessage(String gatewayId, String sessionId, McpSchemaVO.JSONRPCRequest request) {
        log.info("处理消息 - gatewayId:{} sessionId:{} method:{}", gatewayId, sessionId, request.method());
        // TODO: 实现会话验证、权限校验等逻辑
        return processHandlerMessage(request);
    }

    @Override
    public McpSchemaVO.JSONRPCResponse processHandlerMessage(McpSchemaVO.JSONRPCRequest request) {
        String method = request.method();
        log.info("开始处理请求，方法: {}", method);

        SessionMessageHandlerMethodEnum sessionMessageHandlerMethodEnum = SessionMessageHandlerMethodEnum.getByMethod(method);
        if (null == sessionMessageHandlerMethodEnum) {
            throw new AppException(ResponseCode.METHOD_NOT_FOUND.getCode(), ResponseCode.METHOD_NOT_FOUND.getInfo());
        }

        String handlerName = sessionMessageHandlerMethodEnum.getHandlerName();
        IRequestHandler requestHandler = requestHandlerMap.get(handlerName);

        if (null == requestHandler) {
            throw new AppException(ResponseCode.METHOD_NOT_FOUND.getCode(), ResponseCode.METHOD_NOT_FOUND.getInfo());
        }

        // 使用枚举策略模式处理请求
        return requestHandler.handle(request);
    }

}
