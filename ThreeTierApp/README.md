# 学生基础信息管理（Java EE 三层架构示例）

本项目按照“分层设计”思想实现**学生基础信息（Student）的增、删、改、查（CRUD）**，
是《Java EE 三层架构程序设计示例》文档中“用户管理”示例的学生版本。

**主代码零第三方依赖**：Entity / Dao / Service / 界面层全部只使用 JDK 标准库；
唯一的外部依赖 JUnit 仅用于测试。

> **关于本模块的变更**：`ThreeTierApp` 原有的脚手架（`User` 示例与 Maven archetype 生成的
> `org.example.App` / `AppTest`）已被移除，替换为本套 Student 三层实现，
> 以对应设计文档 Project 视图中红框标注的 `ThreeTierApp` 目录位置。
> 详见文末“七、模块变更说明”。

---

## 一、三层架构与目录结构

### 1.1 分层调用关系

```
界面层（User Interface layer）  Application
            ↓  调用
业务逻辑层（Business Logic Layer）  IStudentService / StudentServiceImpl
            ↓  调用
数据访问层（Data access layer）  IStudentDao / StudentDaoImpl
            ↕
内存数据表（模拟数据库）  StudentDaoImpl.studentList
```

### 1.2 项目源码结构（与设计文档的 Project 视图一致）

```
ThreeTierApp/                              ← 设计文档 Project 视图对应的模块
├── src/
│   ├── main/java/usts/tp/cs2026/          ← 文档图中红框范围
│   │   ├── dao/
│   │   │   ├── impl/
│   │   │   │   └── StudentDaoImpl.java    (C) 基于内存 List 的实现
│   │   │   ├── IBaseDao.java              (I) 通用 CRUD 抽象接口（泛型）
│   │   │   └── IStudentDao.java           (I) 学生 Dao 接口（含 login）
│   │   ├── entity/
│   │   │   └── Student.java               (C) 学生实体类
│   │   ├── service/
│   │   │   ├── impl/
│   │   │   │   └── StudentServiceImpl.java (C) 业务实现 + 业务校验
│   │   │   ├── IBaseService.java          (I) 通用业务抽象接口
│   │   │   └── IStudentService.java       (I) 学生业务接口
│   │   ├── Application.java               (C) 界面层：显示与输入
│   │   └── Main.java                      (C) 程序入口：三层装配与业务循环
│   └── test/java/usts/tp/cs2026/service/impl/
│       └── StudentServiceImplTest.java        Service 层单元测试（10 个用例）
├── pom.xml                      Maven 构建文件（仅测试依赖 JUnit 4.13.1）
├── build.cmd                    编译脚本（免 Maven，直接用本机 JDK）
├── run.cmd                      运行脚本（入口类 Main；--demo 自动演示）
└── test.cmd                     测试脚本（JUnit 4）
```

> 文档图中界面层为 `Application.java`，其下方另有 `Main`。
> 本项目按此拆分为两个类：`Application` 只负责**显示与输入**，
> `Main` 负责**创建三层对象、依赖注入与业务循环**。

### 1.3 类图（对照文档类图）

```
                 ┌──────────────────────────┐
   cs2026.entity │           Student        │
                 ├──────────────────────────┤
                 │ - id : Integer           │
                 │ - studentid : String     │
                 │ - name : String          │
                 │ - major : String         │
                 │ - sex : String           │
                 │ - school : String        │
                 │ - timeofEnrollment:Str   │
                 │ - image_url : String     │
                 │ - status : String        │
                 ├──────────────────────────┤
                 │ + setters/getters : void │
                 │ + toJson() : String      │
                 │ + toString() : String    │
                 └──────────────────────────┘

   cs2026.dao
   ┌──────────────────────────────┐
   │      <<interface>>           │
   │         IBaseDao             │
   ├──────────────────────────────┤
   │ + insert(obj : T) : int      │
   │ + delete(id : ID) : int      │
   │ + update(obj : T) : int      │
   │ + query(key : Key) : List    │
   │ + queryAll() : List          │
   │ + queryById(id : ID) : T     │
   │ + findById(id : ID) : T      │  ← default，别名，委托 queryById
   └──────────────────────────────┘
                  △
                  │ extends
   ┌──────────────────────────────┐        ┌────────────────────────────┐
   │      <<interface>>           │        │       StudentDaoImpl       │
   │        IStudentDao           │◁┄┄┄┄┄┄┄│────────────────────────────│
   ├──────────────────────────────┤ impl.  │ - studentList : List       │
   │ + login(student : Student):  │        │ + nextId() : Integer       │
   │                    Student   │        └────────────────────────────┘
   └──────────────────────────────┘

   cs2026.service
   ┌──────────────────────────────┐
   │      <<interface>>           │
   │        IBaseService          │
   ├──────────────────────────────┤
   │ + add(obj : T) : int         │
   │ + delete(id : ID) : int      │
   │ + update(obj : T) : int      │
   │ + query(key : Key) : List    │
   │ + queryAll() : List          │
   │ + queryById(id : ID) : T     │
   │ + findById(id : ID) : T      │  ← default，别名，委托 queryById
   └──────────────────────────────┘
                  △
                  │ extends
   ┌──────────────────────────────┐        ┌────────────────────────────┐
   │      <<interface>>           │        │     StudentServiceImpl     │
   │       IStudentService        │◁┄┄┄┄┄┄┄│────────────────────────────│
   ├──────────────────────────────┤ impl.  │ - studentDao : IStudentDao │
   │ + login(student : Student):  │        │ + setStudentDao(dao) : void│
   │                    Student   │        └────────────────────────────┘
   └──────────────────────────────┘
```

### 1.4 与文档类图的命名对照

文档以 User 为示例，本项目按作业要求改为 Student，对应关系如下：

| 文档（User 示例） | 本项目（Student 作业） |
| --- | --- |
| `User` | `Student` |
| `IBaseDao` / `IUserDao` | `IBaseDao` / `IStudentDao` |
| `UserDaoImpl` | `StudentDaoImpl` |
| `IBaseService` / `IUserService` | `IBaseService` / `IStudentService` |
| `UserServiceImpl` | `StudentServiceImpl` |
| `UserServiceImplTest` | `StudentServiceImplTest` |
| `findByName(name) : User` | `query(key : Student) : List`（支持按姓名等任意字段组合查询） |
| `register(user) : void` | `add(Student) : int`（返回受影响行数） |

> 说明：类图中 `IBaseDao` 的方法为 `insert / delete / update / queryAll / findById`。
> 由于作业原文（PDF 3.2 节）中使用 `queryById`，本项目**两个名字都提供**：
> `queryById` 为实现方法，`findById` 为 `default` 别名方法并委托给 `queryById`。
> 两种调用方式均可编译运行，兼顾类图与作业原文。

### 各层职责

| 层次 | 类 | 职责 |
| --- | --- | --- |
| 实体层 | `Student` | 只承载数据（字段 + getter/setter + toString/toJson），不含任何业务与访问代码 |
| Dao 层 | `IBaseDao<T,ID,Key>` | 定义与实体无关的通用持久化操作：`query / queryById / findById / queryAll / insert / delete / update` |
| Dao 层 | `IStudentDao` | 在通用接口上补充学生特有操作 `login()` |
| Dao 层 | `StudentDaoImpl` | 用内存 `List<Student>` 模拟数据库表，返回“受影响行数” |
| Service 层 | `IBaseService` / `IStudentService` | 对界面层暴露业务操作，接口命名用 `add`（对应 Dao 的 `insert`） |
| Service 层 | `StudentServiceImpl` | 持有 `IStudentDao` 属性（依赖注入），转发调用的同时做业务校验 |
| 界面层 | `Application` | 显示菜单、读取键盘输入、调用 Service、格式化输出结果 |
| 入口 | `Main` | 创建三层对象、完成依赖注入、驱动菜单循环 |

### 依赖方向与解耦

调用方向**自上而下单向**：界面层 → Service 层 → Dao 层。
界面层只认识 `IStudentService` 接口，Dao 对象通过 `setStudentDao()` 注入 Service，
因此把 `StudentDaoImpl` 换成 JDBC / MyBatis 实现时，**Service 层与界面层代码无需修改**。

---

## 二、Student 实体字段

| 字段 | 类型 | 含义 | 示例 |
| --- | --- | --- | --- |
| `id` | `Integer` | 主键 | `201` |
| `studentid` | `String` | 学号 | `20230101` |
| `name` | `String` | 姓名 | `张华` |
| `major` | `String` | 专业 | `1001` |
| `sex` | `String` | 性别（`1` 男 / `0` 女） | `1` |
| `school` | `String` | 所在学院 | `101` |
| `timeofEnrollment` | `String` | 入学日期 `yyyy-MM-dd` | `2020-09-01` |
| `image_url` | `String` | 个人照片路径 | `d:\upload\20260909123464.jpg` |
| `status` | `String` | 状态（`1` 在读 / `0` 离校） | `1` |

`Student.toJson()` 输出的 JSON 与作业示例数据完全对应：

```json
{
  "id": "201",
  "studentid": "20230101",
  "name": "张华",
  "major": "1001",
  "sex": "1",
  "school": "101",
  "timeofEnrollment": "2020-09-01",
  "image_url": "d:\\upload\\20260909123464.jpg",
  "status": "1"
}
```

---

## 三、主要功能

| 功能 | 界面层方法 | Service 方法 | Dao 方法 |
| --- | --- | --- | --- |
| 按条件（姓名等）查询 | `query(Student)` | `query(Student)` | `query(Student)` |
| 按主键查询 | `findById(int)` | `findById(Integer)` | `findById(Integer)` |
| 查询全部 | `queryAll()` | `queryAll()` | `queryAll()` |
| 新增 | `add(Student)` | `add(Student)` | `insert(Student)` |
| 修改 | `update(Student)` | `update(Student)` | `update(Student)` |
| 删除 | `delete(Integer)` | `delete(Integer)` | `delete(Integer)` |
| 登录 | `login(Student)` | `login(Student)` | `login(Student)` |

### 关键约定

- **返回值**：增删改返回“受影响行数”，成功 `1`、失败 `0`；查询返回对象或列表，查不到返回 `null`/空列表。
- **主键自动分配**：`insert` 时若 `id` 为空，由 Dao 层取“当前最大 id + 1”自动分配。
- **唯一性**：`id` 与 `studentid` 均不允许重复，重复时新增/修改返回 `0`。
- **条件查询语义**：`query(key)` 中 `key` 的非空字段作为等值条件，为空（null 或空串）的字段表示不限条件。
- **登录约定**：`Student` 实体没有口令字段，故约定“用户名 = 学号（studentid）”，“口令 = status”，
  仅当该学号存在且状态为 `1`（在读）时登录成功。
- **业务校验**：`StudentServiceImpl` 校验学号/姓名非空、入学日期须匹配 `yyyy-MM-dd`、修改时必须携带已存在的主键。

---

## 四、编译与运行

### 方式一：使用脚本（推荐，无需安装 Maven）

```bat
cd E:\code\JavaEEProject\ThreeTierApp

build.cmd              :: 编译主代码 + 测试代码
run.cmd --demo         :: 运行自动演示（无需键盘输入，依次演示登录+增删改查）
run.cmd                :: 运行交互式菜单程序
test.cmd               :: 运行 JUnit 单元测试
```

> 脚本使用 `%USERPROFILE%\.m2\repository` 下的 `junit-4.13.1.jar` 与 `hamcrest-core-1.3.jar`。
> 若路径不同，请修改 `build.cmd` / `test.cmd` 顶部的 `JUNIT_JAR`、`HAMCREST_JAR` 变量。

### 方式二：使用 Maven

`ThreeTierApp` 已注册到上级 `JavaEEProject` 的 `<modules>` 中：

```bat
cd E:\code\JavaEEProject
mvn -pl ThreeTierApp test        :: 编译并运行单元测试
mvn -pl ThreeTierApp exec:java -Dexec.mainClass=usts.tp.cs2026.Main
```

### 方式三：直接用 IDEA

用 IDEA 打开 `E:\code\JavaEEProject`（Maven 项目会自动导入 `ThreeTierApp` 模块），
在入口类 `Main.java` 上右键运行 `main()` 即可；
在 `Application.java` 上运行 `main()` 效果相同（内部委托给 `Main.main()`）；
运行 `StudentServiceImplTest` 可执行单元测试。

---

## 五、测试结果

```
JUnit version 4.13.1
Time: 0.024
OK (10 tests)
```

10 个用例覆盖：条件查询、按 id 查询、查询全部、新增、学号重复拦截、删除、修改、
登录成功、学号不存在登录失败、离校学生登录失败。

测试方法内部的增删操作会在 `finally` 中还原数据，因此**用例之间互不影响、与执行顺序无关**。

---

## 六、注意事项

1. **中文乱码**：JDK 18 起 `System.out` 默认使用系统编码，`run.cmd` / `test.cmd` 已显式加上
   `-Dstdout.encoding=UTF-8`，`Main.configureUtf8Console()` 也会把输出流切换为 UTF-8。
   若仍乱码，请先执行 `chcp 65001`（脚本已内置）。
2. **数据仅存于内存**：示例数据在 `StudentDaoImpl` 的静态 `List` 中，程序重启后恢复初始 4 条记录，
   这是为聚焦分层设计而做的简化；替换为 JDBC 实现即可持久化。
3. **`\u` 注释陷阱**：Java 会在词法分析前处理 Unicode 转义，因此**注释中也不能出现裸的 `\u`**
   （例如 Windows 路径 `d:\upload\...` 写在 Javadoc 里会导致编译报错“非法的 Unicode 转义”）。
   本项目在该场景统一改用 `/` 书写路径示例。
4. **编译输出目录**：`build.cmd` 输出到 `build\`（已加入 `.gitignore`），
   Maven / IDEA 则输出到 `target\classes`，两者互不影响；提交作业时无需包含二者。

---

## 七、模块变更说明

为把实现放入文档 Project 视图标注的 `ThreeTierApp` 目录，并避免与新实现冲突，
本模块原有无用内容已按“替换”方式处理：

### 已删除

| 文件 | 原用途 | 删除原因 |
| --- | --- | --- |
| `src/main/java/org/example/App.java` | Maven archetype 生成的 `Hello World!` | 示例代码，与作业无关 |
| `src/test/java/org/example/AppTest.java` | archetype 生成的 JUnit 3 测试 | 示例代码，与作业无关 |
| `src/main/java/usts/tp/cs2026/entity/User.java` | User 示例实体 | 被 `Student` 替换 |
| `src/main/java/usts/tp/cs2026/dao/IUserDao.java` | User 示例 Dao 接口 | 被 `IStudentDao` 替换 |
| `src/main/java/usts/tp/cs2026/dao/UserDaoImpl.java` | User 示例 Dao 实现 | 被 `dao/impl/StudentDaoImpl` 替换（原位置也不符合 `impl` 分包约定） |
| `src/main/java/usts/tp/cs2026/dao/impl/UserDaoImpl.java` | 空壳类（无任何代码） | 冗余文件 |
| `src/main/java/usts/tp/cs2026/service/IUserService.java` | User 示例 Service 接口 | 被 `IStudentService` 替换 |
| `src/main/java/usts/tp/cs2026/dao/IBaseDao.java` | 通用 Dao 接口（原版） | 由新版覆盖（新增 `findById` 别名方法） |
| `src/main/java/usts/tp/cs2026/service/IBaseService.java` | 通用 Service 接口（原版） | 由新版覆盖（新增 `findById` 别名方法） |
| `target/` | 旧编译产物（含 `org/example/App.class`） | 避免残留已删除类的 `.class` |

### 已新增 / 更新

| 文件 | 说明 |
| --- | --- |
| `entity/Student.java` | 学生实体（9 个字段） |
| `dao/IStudentDao.java`、`dao/impl/StudentDaoImpl.java` | 学生 Dao 接口与内存实现 |
| `service/IStudentService.java`、`service/impl/StudentServiceImpl.java` | 学生业务接口与实现 |
| `Application.java`、`Main.java` | 界面层与程序入口 |
| `src/test/.../StudentServiceImplTest.java` | Service 层单元测试（10 个用例） |
| `pom.xml` | 移除 `org.example` 描述，JUnit 改为 4.13.1（原 3.8.1，不支持 `@Test`/`@Before` 注解），补充编译级别与 UTF-8 |
| `build.cmd`、`run.cmd`、`test.cmd` | 免 Maven 的编译/运行/测试脚本 |

> 若日后仍需 User 示例，可从上级 `JavaEEProject` 的 Git 历史中找回。
