# 代码风格规范

## 核心原则

1. **禁止使用伪代码**
   - 所有代码必须是可以直接运行的真实代码
   - 不允许使用 `// TODO: 实现具体逻辑` 这样的占位符
   - 不允许使用 `// ... 其他代码` 这样的省略
   - 每个方法都必须有完整的实现

2. **完整实现**
   - 接口必须有对应的实现类
   - 方法必须有完整的业务逻辑
   - 异常处理必须完整
   - 依赖注入必须配置完整

3. **不要过度简化**
   - 保留必要的错误处理
   - 保留必要的日志记录
   - 保留必要的参数校验
   - 保留必要的业务逻辑

4. **代码质量**
   - 遵循 DDD（领域驱动设计）架构规范
   - 遵循 SOLID 原则
   - 使用合适的设计模式
   - 代码必须符合 Java 编码规范

5. **注释要求**
   - 类和接口必须有 JavaDoc 注释
   - 复杂方法必须有注释说明
   - 关键业务逻辑必须有注释
   - 注释使用中文

## 示例

### 错误示例（伪代码）
```java
public class UserService {
    public User getUser(Long id) {
        // TODO: 实现获取用户逻辑
        return null;
    }
}
```

### 正确示例（完整实现）
```java
/**
 * 用户服务实现类
 */
public class UserService implements IUserService {
    
    private final IUserRepository userRepository;
    
    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    @Override
    public User getUser(Long id) {
        if (id == null || id <= 0) {
            throw new AppException(ResponseCode.ILLEGAL_PARAMETER.getCode(), "用户ID不能为空");
        }
        
        User user = userRepository.queryUserById(id);
        if (user == null) {
            throw new AppException(ResponseCode.USER_NOT_FOUND.getCode(), "用户不存在");
        }
        
        return user;
    }
}
```
