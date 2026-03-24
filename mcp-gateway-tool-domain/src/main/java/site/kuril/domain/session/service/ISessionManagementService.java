package site.kuril.domain.session.service;

import site.kuril.domain.session.model.valobj.SessionConfigVO;

/**
 * 会话管理服务接口
 */
public interface ISessionManagementService {

    /**
     * 创建会话
     *
     * @param gatewayId 网关ID
     * @return 会话配置对象
     */
    SessionConfigVO createSession(String gatewayId);

    /**
     * 移除会话
     *
     * @param sessionId 会话ID
     */
    void removeSession(String sessionId);

    /**
     * 获取会话
     *
     * @param sessionId 会话ID
     * @return 会话配置对象，不存在或已失效返回null
     */
    SessionConfigVO getSession(String sessionId);

    /**
     * 关闭会话管理服务
     */
    void shutdown();

    /**
     * 会话消息服务接口
     */
    interface ISessionMessageService {

    }
}
