package usts.tp.cs2026;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.service.IStudentService;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

/**
 * 表示层（应用层）：学生(Student)信息管理系统的入口。
 *
 * <p>职责：显示菜单、读取键盘输入、调用业务逻辑层 {@link IStudentService}，
 * 并把结果以 JSON 格式输出。本层不含 SQL，也不直接接触 Dao 层。</p>
 *
 * <p>实验二的改动：Service 对象不再由本类 {@code new} 出来，而是向 Spring 容器
 * （{@code applicationContext.xml}）索取——对象的创建与依赖注入全部交给容器（IOC/DI）。</p>
 *
 * <p>运行方式：</p>
 * <ul>
 *   <li>直接运行 main → 进入交互式菜单；</li>
 *   <li>带参数 {@code --demo} → 自动演示「增 → 查 → 改 → 删」全流程。</li>
 * </ul>
 */
public class Application {

    private final IStudentService service;

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final String LINE = "============================================================";

    public Application(IStudentService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        configureUtf8Console();

        // 1、加载 Spring 配置文件，启动 IoC 容器
        ApplicationContext ctx = new ClassPathXmlApplicationContext("classpath:applicationContext.xml");

        // 2、从 Spring 容器获取 Service 层的 Bean（Bean 名见 @Service("studentService")）
        IStudentService service = ctx.getBean("studentService", IStudentService.class);

        Application app = new Application(service);
        if (args != null && args.length > 0 && "--demo".equalsIgnoreCase(args[0])) {
            app.demo();
        } else {
            app.menu();
        }
    }

    // ==================== 菜单循环 ====================

    private void menu() {
        printMenu();
        while (true) {
            System.out.print("请选择操作：");
            String choice = SCANNER.nextLine().trim();
            switch (choice) {
                case "1":
                    queryAll();
                    break;
                case "2":
                    queryByCondition();
                    break;
                case "3":
                    queryById();
                    break;
                case "4":
                    queryByStudentId();
                    break;
                case "5":
                    add();
                    break;
                case "6":
                    update();
                    break;
                case "7":
                    delete();
                    break;
                case "0":
                    System.out.println("已退出。");
                    return;
                default:
                    System.out.println("输入无效，请输入 0-7 之间的数字。");
            }
            System.out.println();
            printMenu();
        }
    }

    private void printMenu() {
        System.out.println(LINE);
        System.out.println("        学生(Student)信息管理系统 —— Spring + MyBatis 三层架构（实验二）");
        System.out.println(LINE);
        System.out.println("  1. 查询全部");
        System.out.println("  2. 多条件组合查询");
        System.out.println("  3. 按 id 查询");
        System.out.println("  4. 按学号查询");
        System.out.println("  5. 新增学生");
        System.out.println("  6. 修改学生");
        System.out.println("  7. 删除学生");
        System.out.println("  0. 退出");
        System.out.println(LINE);
    }

    // ==================== 1. 查询全部 ====================

    /**
     * 查询全部：把条件对象整个传 null 传给 Service / Mapper，
     * 动态 SQL 中没有任何一个 {@code <if>} 成立，就等价于不带 where 条件。
     */
    private void queryAll() {
        System.out.println("---- 查询全部 ----");
        printList(service.select(null), "查询结果");
    }

    // ==================== 2. 多条件组合查询 ====================

    /**
     * 组合条件的构造：每一项直接回车表示「不参与过滤」，
     * 填了值的项按 AND 组合，学号与姓名为模糊匹配。
     */
    private void queryByCondition() {
        System.out.println("---- 多条件组合查询（直接回车表示不按该条件过滤）----");
        Student key = new Student();
        key.setStudentId(readLine("学号（模糊）："));
        key.setName(readLine("姓名（模糊）："));
        key.setSex(readLine("性别（1-男，0-女，9-未知）："));
        key.setMajor(readLine("专业编码（如 1001）："));
        key.setSchool(readLine("学院编码（如 101）："));
        key.setStatus(readLine("状态（0-毕业，1-正常，2-休学，3-开除）："));
        key.setTimeofEnrollment(readLine("入学日期（yyyy-MM-dd）："));

        List<Student> list = service.select(key);
        printList(list, "查询结果");
    }

    // ==================== 2. 按 id 查询 ====================

    private void queryById() {
        Integer id = readInt("请输入要查询的 id：");
        if (id == null) {
            System.out.println("id 不能为空。");
            return;
        }
        Student student = service.selectById(id);
        System.out.println("---- 按 id 查询结果 ----");
        System.out.println(student == null ? "未找到 id = " + id + " 的记录。" : toJson(student));
    }

    // ==================== 3. 按学号查询 ====================

    private void queryByStudentId() {
        String studentId = readLine("请输入学号：");
        if (studentId == null) {
            System.out.println("学号不能为空。");
            return;
        }
        Student student = service.selectByStudentId(studentId);
        System.out.println("---- 按学号查询结果 ----");
        System.out.println(student == null ? "未找到学号 = " + studentId + " 的记录。" : toJson(student));
    }

    // ==================== 4. 新增 ====================

    private void add() {
        System.out.println("---- 新增学生 ----");
        Student student = new Student();
        student.setStudentId(readLine("学号："));
        student.setName(readLine("姓名："));
        student.setSex(readLine("性别（1-男，0-女，9-未知）："));
        student.setMajor(readLine("专业编码："));
        student.setSchool(readLine("学院编码："));
        student.setTimeofEnrollment(readLine("入学日期（yyyy-MM-dd）："));
        student.setStatus(readLine("状态（0-毕业，1-正常，2-休学，3-开除）："));
        student.setCreateBy(readLine("创建者："));

        if (student.getStudentId() == null || student.getName() == null) {
            System.out.println("学号与姓名为必填项，新增失败。");
            return;
        }
        if (student.getCreateTime() == null) {
            student.setCreateTime(today());
        }

        int rows = service.add(student);
        if (rows > 0) {
            System.out.println("新增成功，受影响行数 = " + rows + "，生成的主键 id = " + student.getId());
            System.out.println(toJson(student));
        } else {
            System.out.println("新增失败。");
        }
    }

    // ==================== 5. 修改 ====================

    /**
     * 局部修改：先按 id 取出原记录，回车跳过某一项即表示不修改该字段。
     */
    private void update() {
        System.out.println("---- 修改学生 ----");
        Integer id = readInt("要修改的 id：");
        if (id == null) {
            System.out.println("id 不能为空。");
            return;
        }
        Student exist = service.selectById(id);
        if (exist == null) {
            System.out.println("未找到 id = " + id + " 的记录，无法修改。");
            return;
        }
        System.out.println("修改前：" + toJson(exist));
        System.out.println("（直接回车表示不修改该字段）");

        Student student = new Student();
        student.setId(id);
        student.setStudentId(readLine("学号："));
        student.setName(readLine("姓名："));
        student.setSex(readLine("性别："));
        student.setMajor(readLine("专业编码："));
        student.setSchool(readLine("学院编码："));
        student.setTimeofEnrollment(readLine("入学日期："));
        student.setStatus(readLine("状态："));
        student.setCreateBy(readLine("创建者："));
        student.setCreateTime(today());

        System.out.println("受影响行数 = " + service.update(student));
        System.out.println("修改后：" + toJson(service.selectById(id)));
    }

    // ==================== 6. 删除 ====================

    private void delete() {
        Integer id = readInt("请输入要删除的 id：");
        if (id == null) {
            System.out.println("id 不能为空。");
            return;
        }
        Student exist = service.selectById(id);
        if (exist == null) {
            System.out.println("未找到 id = " + id + " 的记录，无需删除。");
            return;
        }
        System.out.println("待删除记录：" + toJson(exist));
        if (!"y".equalsIgnoreCase(readLine("确认删除？(y/n)："))) {
            System.out.println("已取消删除。");
            return;
        }
        System.out.println("删除" + (service.delete(id) > 0 ? "成功。" : "失败。"));
    }

    // ==================== 自动演示（--demo） ====================

    /**
     * 自动演示一遍「多条件组合查询 → 增 → 查 → 改 → 删」，输出均为 JSON 格式，便于报告截图。
     */
    public void demo() {
        System.out.println(LINE);
        System.out.println("      学生信息管理系统 —— 自动演示（--demo，Spring 容器托管）");
        System.out.println(LINE);

        System.out.println("\n【1】查询全部");
        printList(service.select(null), "查询结果");

        System.out.println("\n【2】多条件组合查询：专业 = 1001");
        Student key = new Student();
        key.setMajor("1001");
        printList(service.select(key), "组合查询结果");

        System.out.println("\n【3】多条件组合查询：姓名含「张」且性别 = 1");
        Student key2 = new Student();
        key2.setName("张");
        key2.setSex("1");
        printList(service.select(key2), "组合查询结果");

        System.out.println("\n【4】新增一条学生记录");
        Student student = new Student();
        student.setStudentId("20261888");
        student.setName("演示同学");
        student.setSex("1");
        student.setMajor("1001");
        student.setSchool("101");
        student.setTimeofEnrollment("2026-09-01");
        student.setStatus("1");
        student.setCreateBy("admin");
        student.setCreateTime(today());
        int rows = service.add(student);
        System.out.println("新增" + (rows > 0 ? "成功" : "失败") + "，受影响行数 = " + rows + "，新主键 = " + student.getId());

        if (rows > 0) {
            System.out.println("\n【5】按 id 查询刚插入的记录");
            System.out.println(toJson(service.selectById(student.getId())));

            System.out.println("\n【6】修改刚插入的记录：状态改为 2（休学）");
            Student upd = new Student();
            upd.setId(student.getId());
            upd.setStatus("2");
            upd.setCreateTime(today());
            System.out.println("受影响行数 = " + service.update(upd));
            System.out.println("修改后：" + toJson(service.selectById(student.getId())));

            System.out.println("\n【7】删除刚插入的记录");
            System.out.println("删除" + (service.delete(student.getId()) > 0 ? "成功" : "失败")
                    + "，再次查询结果：" + toJson(service.selectById(student.getId())));
        }

        System.out.println("\n演示结束。");
    }

    // ==================== 工具方法 ====================

    /** 打印列表，JSON 格式输出 */
    private void printList(List<Student> list, String title) {
        System.out.println("---- " + title + "：共 " + (list == null ? 0 : list.size()) + " 条 ----");
        if (list != null && !list.isEmpty()) {
            System.out.println(JSON.toJSONString(list, JSONWriter.Feature.PrettyFormat));
        }
    }

    /** 单个对象转 JSON 字符串 */
    private String toJson(Object obj) {
        return obj == null ? "null" : JSON.toJSONString(obj, JSONWriter.Feature.PrettyFormat);
    }

    /** 读一行，回车返回 null */
    private String readLine(String prompt) {
        System.out.print(prompt);
        String s = SCANNER.nextLine().trim();
        return s.isEmpty() ? null : s;
    }

    /** 读一个整数，非法或回车返回 null */
    private Integer readInt(String prompt) {
        System.out.print(prompt);
        String s = SCANNER.nextLine().trim();
        if (s.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(s);
        } catch (NumberFormatException e) {
            System.out.println("不是合法的整数，已按「未填写」处理。");
            return null;
        }
    }

    /** 当前日期，yyyy-MM-dd */
    private String today() {
        return java.time.LocalDate.now().toString();
    }

    /** 把控制台输出流切成 UTF-8，避免 Windows 控制台中文乱码 */
    private static void configureUtf8Console() {
        try {
            PrintStream out = new PrintStream(new FileOutputStream(FileDescriptor.out), true, "UTF-8");
            System.setOut(out);
        } catch (Exception e) {
            // 设置失败不影响主流程
        }
    }
}
