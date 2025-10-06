# Outage Dispatch Workflow - Design Patterns Implementation

## 项目概述

这个项目实现了一个电力公司的停电调度工作流系统，展示了四种设计模式的综合应用：

1. **Template Method Pattern** - 定义固定的工作流步骤
2. **Strategy Pattern** - 实现不同的调度策略
3. **Factory Pattern** - 管理策略选择和创建
4. **Decorator Pattern** - 添加横切关注点（监控、重试）

## 设计模式详解

### 1. Template Method Pattern (模板方法模式)

**位置**: `OutageWorkflowTemplate.java`

**作用**: 定义停电处理的固定流程步骤

```java
public final void startOutageWorkflow(OutageEvent outageEvent) {
    checkOutageEvent(outageEvent);      // 1. 验证输入
    computePriority(outageEvent);       // 2. 计算优先级
    pickStrategy(outageEvent);          // 3. 选择并执行策略
    notifyStakeholders(outageEvent);    // 4. 通知相关方
    saveData(outageEvent);              // 5. 保存数据
}
```

**Pair Programming 讲解**:

- 模板方法模式确保所有停电事件都按照相同的步骤处理
- 抽象方法（hook methods）允许子类自定义具体实现
- `final` 关键字防止子类改变算法结构

### 2. Strategy Pattern (策略模式)

**位置**: `DispatchStrategy.java` 及其实现类

**作用**: 根据停电类型选择不同的调度策略

**具体策略**:

- `UrbanCriticalStrategy` - 城市关键客户停电
- `RuralStormStrategy` - 农村风暴停电
- `StandardStrategy` - 标准停电处理

**Pair Programming 讲解**:

- 策略模式让系统能够根据停电特征动态选择处理方式
- 每个策略封装了特定的业务逻辑
- 易于扩展新的策略类型

### 3. Factory Pattern (工厂模式)

**位置**: `DispatchStrategyFactory.java`

**作用**: 封装策略选择和装饰器应用的逻辑

```java
public DispatchStrategy createStrategy(OutageEvent outageEvent) {
    DispatchStrategy baseStrategy = selectStrategy(outageEvent);
    DispatchStrategy retryStrategy = new RetryDecorator(baseStrategy);
    DispatchStrategy telemetryStrategy = new TelemetryDecorator(retryStrategy);
    return telemetryStrategy;
}
```

**Pair Programming 讲解**:

- 工厂模式隐藏了复杂的对象创建逻辑
- 客户端只需要传入事件，工厂负责选择合适的策略
- 装饰器的应用也在工厂中统一管理

### 4. Decorator Pattern (装饰器模式)

**位置**: `TelemetryDecorator.java`, `RetryDecorator.java`

**作用**: 为策略添加横切关注点，不修改原有代码

**装饰器链**:

```
Base Strategy -> Retry Decorator -> Telemetry Decorator
```

**Pair Programming 讲解**:

- 装饰器模式允许动态添加功能
- 每个装饰器包装一个策略，形成链式结构
- 监控和重试功能与业务逻辑完全分离

## 系统架构

```
OutageEvent -> OutageWorkflowFactory -> ScadaWorkflow (Template Method)
    ↓
DispatchStrategyFactory -> Strategy Selection -> Decorator Chain
    ↓
UrbanCriticalStrategy / RuralStormStrategy / StandardStrategy
    ↓
RetryDecorator -> TelemetryDecorator
```

## 关键特性

### 1. 优先级计算

- 关键客户: +2
- 严重风暴: +2
- 中等风暴: +1
- 城市馈线: +1
- SCADA 来源: +1

### 2. 策略选择逻辑

- 城市关键客户 → UrbanCriticalStrategy
- 农村风暴 → RuralStormStrategy
- 其他情况 → StandardStrategy

### 3. 装饰器功能

- **TelemetryDecorator**: 记录执行时间、成功率等监控数据
- **RetryDecorator**: 失败时自动重试（默认 3 次）

### 4. 通知机制

- 高优先级 (≥4): 立即短信+邮件
- 中优先级 (≥2): 邮件通知
- 低优先级: 日志记录

## 测试演示

项目包含完整的测试用例，演示了三种不同的停电场景：

1. **城市关键停电** - 高优先级，影响 500 客户
2. **农村风暴停电** - 风暴级别 8，影响 150 客户
3. **标准停电** - 常规维护，影响 50 客户

## 扩展性

### 添加新策略

1. 实现 `DispatchStrategy` 接口
2. 添加 `@Component` 注解
3. 在 `canHandle()` 方法中定义选择条件

### 添加新装饰器

1. 实现 `DispatchStrategy` 接口
2. 在构造函数中接收被装饰的策略
3. 在工厂中应用装饰器

### 添加新工作流

1. 继承 `OutageWorkflowTemplate`
2. 添加 `@WorkflowType` 注解
3. 实现抽象方法

## 运行方式

```bash
# 运行测试
mvn test

# 运行应用程序
mvn spring-boot:run
```

## 总结

这个项目成功展示了四种设计模式的协同工作：

- **Template Method** 确保流程一致性
- **Strategy** 提供灵活的算法选择
- **Factory** 简化对象创建
- **Decorator** 添加横切功能

通过这种设计，系统具有高度的可扩展性和可维护性，同时保持了代码的清晰性和业务逻辑的分离。
