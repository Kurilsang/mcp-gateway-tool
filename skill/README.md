# Skill 技能库

本目录包含项目开发过程中需要遵循的各种技能规范和指导原则。

## 技能列表

### 1. 回复风格规范 (response-style.md)
**适用场景：** 所有与用户的交互回复

**核心要求：**
- 使用中文回复
- 新增接口时必须明确通知
- 清晰说明变更内容

**何时加载：** 默认始终加载

---

### 2. 代码风格规范 (code-style.md)
**适用场景：** 所有代码编写和修改

**核心要求：**
- 禁止使用伪代码
- 完整实现所有功能
- 不要过度简化
- 遵循 DDD 架构规范

**何时加载：** 涉及代码编写时加载

---

## 使用说明

### 如何添加新的 Skill

1. 在 `skill` 目录下创建新的 `.md` 文件
2. 文件命名使用小写字母和连字符，如：`database-design.md`
3. 在本 README.md 中添加对应的索引条目
4. 说明适用场景和核心要求

### Skill 文件结构建议

```markdown
# Skill 标题

## 核心原则
列出主要原则

## 详细说明
具体的规范和要求

## 示例
提供正确和错误的示例对比
```

## 加载策略

- **默认加载：** response-style.md（所有场景）
- **按需加载：** 根据任务类型自动判断加载相应的 skill
  - 代码编写 → code-style.md
  - 数据库设计 → database-design.md（待添加）
  - API 设计 → api-design.md（待添加）

## 待添加的 Skill

- [ ] database-design.md - 数据库设计规范
- [ ] api-design.md - API 接口设计规范
- [ ] test-standard.md - 测试编写规范
- [ ] architecture-guide.md - 架构设计指南
