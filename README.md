# MyBatis-Plus 代码生成器 (demo-codegen)

本项目提供了一个基于 MyBatis-Plus `FastAutoGenerator` 的交互式代码生成器模块。它可以根据数据库表结构，快速生成符合项目规范的 Controller、Service、Mapper、Entity 和 XML 文件。

## 前置条件

1.  **JDK 版本**: Java 17+
2.  **数据库**: 本地 MySQL 数据库已启动 (默认: localhost:3306)
3.  **数据库配置**: 确保 `CodeGenerator.java` 中的数据库连接信息（URL、用户名、密码）正确，且目标数据库存在。

## 如何使用

1.  打开 `src/main/java/com/dowson/codegen/CodeGenerator.java` 文件。
2.  检查并修改 `main` 方法中的数据库配置（如果需要）：
    ```java
    String url = "jdbc:mysql://localhost:3306/你的数据库名?...";
    String username = "root";
    String password = "你的密码";
    ```
3.  运行 `main` 方法。
4.  在控制台（Console）中按照提示输入信息：

    *   **请输入模块名称 (Please enter the module name)**:
        *   输入你要生成代码的目标模块文件夹名称。
        *   例如: `demo-server` 或 `locks-demo`。
        
    *   **请输入父包名 (Please enter the parent package)**:
        *   输入生成的 Java 代码的基础包路径。
        *   例如: `com.dowson.demo.server`。
        
    *   **请输入表名 (Please enter the table name(s))**:
        *   输入数据库中存在的表名，多个表用逗号分隔。
        *   例如: `sys_user,t_order`。

## 生成产物

代码将自动生成到指定模块的 `src/main/java` 和 `src/main/resources` 目录下，包含：

*   **Entity**: 实体类 (包含 `@Data`, `@TableName` 等 Lombok 和 MP 注解)。
*   **Mapper**: Mapper 接口。
*   **Mapper XML**: 对应的 XML 映射文件 (位于 `resources/mapper` 下)。
*   **Service**: 服务接口 (继承 `IService`)。
*   **ServiceImpl**: 服务实现类 (继承 `ServiceImpl`)。
*   **Controller**: 控制器类 (REST 风格 `@RestController`)。

## 注意事项

*   **路径**: 生成器默认假设你是从项目根目录运行，会自动拼接模块路径。
*   **覆盖**: 如果文件已存在，MyBatis-Plus 生成器默认行为通常是**覆盖**或**跳过**，请在运行前确认代码状态。
*   **表前缀**: 代码中默认配置了过滤 `t_` 和 `sys_` 前缀 (`.addTablePrefix("t_", "sys_")`)，生成类名时会自动去除这些前缀（例如 `t_order` -> `Order`）。如果不需要，请在代码中修改。
