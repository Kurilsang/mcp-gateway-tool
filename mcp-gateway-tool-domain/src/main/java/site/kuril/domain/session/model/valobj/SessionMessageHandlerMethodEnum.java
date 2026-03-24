package site.kuril.domain.session.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 会话消息处理方法枚举
 */
@Getter
@AllArgsConstructor
public enum SessionMessageHandlerMethodEnum {

    INITIALIZE("initialize", "initializeHandler", "初始化"),
    TOOLS_LIST("tools/list", "toolsListHandler", "工具列表"),
    TOOLS_CALL("tools/call", "toolsCallHandler", "工具调用"),
    RESOURCES_LIST("resources/list", "resourcesListHandler", "资源列表"),
    ;

    private final String method;
    private final String handlerName;
    private final String desc;

    /**
     * 根据方法名获取枚举
     *
     * @param method 方法名
     * @return 枚举
     */
    public static SessionMessageHandlerMethodEnum getByMethod(String method) {
        for (SessionMessageHandlerMethodEnum value : SessionMessageHandlerMethodEnum.values()) {
            if (value.getMethod().equals(method)) {
                return value;
            }
        }
        return null;
    }

}
