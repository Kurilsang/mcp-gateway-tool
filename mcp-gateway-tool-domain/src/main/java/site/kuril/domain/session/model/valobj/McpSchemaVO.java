package site.kuril.domain.session.model.valobj;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * MCP Schema 值对象
 */
public final class McpSchemaVO {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * JSON-RPC 2.0 Message Types
     */
    public sealed interface JSONRPCMessage permits JSONRPCRequest, JSONRPCResponse {
        String jsonrpc();
    }

    /**
     * 请求对象
     *
     * @param jsonrpc 协议版本 2.0
     * @param method  请求方法；initialize、tools/list、tools/call、resources/list
     * @param id      请求ID
     * @param params  请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record JSONRPCRequest(@JsonProperty("jsonrpc") String jsonrpc,
                                 @JsonProperty("method") String method,
                                 @JsonProperty("id") Object id,
                                 @JsonProperty("params") Object params
    ) implements JSONRPCMessage {
    }

    /**
     * 响应对象
     *
     * @param jsonrpc 协议版本 2.0
     * @param id      请求ID
     * @param result  响应结果
     * @param error   异常结果
     */
    @JsonInclude(JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record JSONRPCResponse(
            @JsonProperty("jsonrpc") String jsonrpc,
            @JsonProperty("id") Object id,
            @JsonProperty("result") Object result,
            @JsonProperty("error") JSONRPCError error
    ) implements JSONRPCMessage {
        @JsonInclude(JsonInclude.Include.NON_ABSENT)
        @JsonIgnoreProperties(ignoreUnknown = true)
        public record JSONRPCError(
                @JsonProperty("code") int code,
                @JsonProperty("message") String message,
                @JsonProperty("data") Object data) {
        }
    }

    /**
     * 反序列化JSON-RPC消息
     *
     * @param json JSON字符串
     * @return JSON-RPC消息对象
     * @throws JsonProcessingException 解析异常
     */
    public static JSONRPCMessage deserializeJsonRpcMessage(String json) throws JsonProcessingException {
        JsonNode rootNode = objectMapper.readTree(json);
        
        // 判断是请求还是响应：请求包含method字段，响应包含result或error字段
        if (rootNode.has("method")) {
            return objectMapper.readValue(json, JSONRPCRequest.class);
        } else {
            return objectMapper.readValue(json, JSONRPCResponse.class);
        }
    }
}
