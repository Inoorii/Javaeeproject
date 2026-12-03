package usts.tp.cs2026.utils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.service.IStudentService;
import usts.tp.cs2026.service.impl.StudentServiceImpl;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;


public class Application {

    /** 业务逻辑层接口（依赖注入） */
    private final IStudentService service;

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final String LINE = "============================================================";

    public Application() {
        this(new StudentServiceImpl());
    }

    /**
     *
     *
     * @param service 实现了 {@link IStudentService} 的业务对象
     */
    public Application(IStudentService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        configureUtf8Console();
        Application app = new Application();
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
                    queryByCondition();
                    break;
                case "2":
                    queryById();
                    break;
                case "3":
                    add();
                    break;
                case "4":
                    update();
                    break;
                case "5":
                    delete();
                    break;
                case "6":
                    printList(service.select(null), "查询全部");
                    break;
                case "0":
                    System.out.println("已退出。");
                    return;
                default:
                    System.out.println("输入无效，请输入 0-6 之间的数字。");
            }
            System.out.println();
            printMenu();
        }
    }

    private void printMenu() {
        System.out.println(LINE);
        System.out.println("          学生信息管理系统（三层架构 + MyBatis）");
        System.out.println(LINE);
        System.out.println("  1. 多条件组合查询（按 id / 学号 / 姓名 / 性别 / 专业 / 学院 / 状态）");
        System.out.println("  2. 按 id 精确查询");
        System.out.println("  3. 新增学生");
        System.out.println("  4. 修改学生");
        System.out.println("  5. 删除学生");
        System.out.println("  6. 查询全部");
        System.out.println("  0. 退出");
        System.out.println(LINE);
    }

    // ==================== 功能 1：多条件组合查询 ====================

    /**
     * 按条件组合查询：回车表示该条件不限。
     */
    public void queryByCondition() {
        Student key = new Student();
        System.out.println("---- 多条件组合查询（直接回车表示不限该条件）----");
        Integer id = readInt("id：");
        if (id != null) {
            key.setId(id);
        }
        key.setStudentId(readLine("学号："));
        key.setName(readLine("姓名（支持模糊匹配）："));
        key.setSex(readLine("性别（1-男/0-女/9-未知）："));
        key.setMajor(readLine("专业编码："));
        key.setSchool(readLine("学院编码："));
        key.setStatus(readLine("状态（0-毕业/1-正常/2-休学/3-开除）："));
        printList(service.select(key), "条件查询");
    }

    // ==================== 功能 2：按 id 查询 ====================

    public void queryById() {
        Integer id = readInt("请输入要查询的 id：");
        if (id == null) {
            System.out.println("id 不能为空。");
            return;
        }
        Student student = service.selectById(id);
        System.out.println("---- 按 id 查询结果 ----");
        if (student == null) {
            System.out.println("未找到 id = " + id + " 的学生。");
        } else {
            System.out.println(toJson(student));
        }
    }

    // ==================== 功能 3：新增 ====================

    public void add() {
        System.out.println("---- 新增学生 ----");
        Student student = new Student();
        student.setStudentId(readLine("学号（必填）："));
        student.setName(readLine("姓名（必填）："));
        student.setSex(readLine("性别（1-男/0-女/9-未知，回车默认 1）："));
        student.setMajor(readLine("专业编码："));
        student.setSchool(readLine("学院编码："));
        student.setTimeofEnrollment(readLine("入学时间（yyyy-MM-dd）："));
        student.setStatus(readLine("状态（0-毕业/1-正常/2-休学/3-开除，回车默认 1）："));
        student.setCreateBy(readLine("创建者（回车默认 admin）："));

        int rows = service.add(student);
        if (rows > 0) {
            System.out.println("新增成功，受影响行数 = " + rows + "，生成的主键 id = " + student.getId());
            System.out.println(toJson(student));
        } else {
            System.out.println("新增失败（请检查上面提示的校验信息）。");
        }
    }

    // ==================== 功能 4：修改 ====================

    public void update() {
        System.out.println("---- 修改学生（直接回车表示不修改该字段）----");
        Integer id = readInt("要修改的 id：");
        if (id == null) {
            System.out.println("id 不能为空。");
            return;
        }
        Student exist = service.selectById(id);
        if (exist == null) {
            System.out.println("未找到 id = " + id + " 的学生，无法修改。");
            return;
        }
        System.out.println("修改前：" + toJson(exist));

        Student student = new Student();
        student.setId(id);
        student.setStudentId(readLine("学号："));
        student.setName(readLine("姓名："));
        student.setSex(readLine("性别（1-男/0-女/9-未知）："));
        student.setMajor(readLine("专业编码："));
        student.setSchool(readLine("学院编码："));
        student.setTimeofEnrollment(readLine("入学时间（yyyy-MM-dd）："));
        student.setStatus(readLine("状态（0-毕业/1-正常/2-休学/3-开除）："));

        int rows = service.update(student);
        if (rows > 0) {
            System.out.println("修改成功，受影响行数 = " + rows);
            System.out.println("修改后：" + toJson(service.selectById(id)));
        } else {
            System.out.println("修改失败（请检查上面提示的校验信息）。");
        }
    }

    // ==================== 功能 5：删除 ====================

    public void delete() {
        Integer id = readInt("请输入要删除的 id：");
        if (id == null) {
            System.out.println("id 不能为空。");
            return;
        }
        Student exist = service.selectById(id);
        if (exist == null) {
            System.out.println("未找到 id = " + id + " 的学生，无需删除。");
            return;
        }
        System.out.println("待删除记录：" + toJson(exist));
        String confirm = readLine("确认删除？(y/n)：");
        if (!"y".equalsIgnoreCase(confirm)) {
            System.out.println("已取消删除。");
            return;
        }
        System.out.println("删除" + (service.delete(id) > 0 ? "成功。" : "失败。"));
    }



    /**
     * 自动。
     */
    public void demo() {
        System.out.println(LINE);
        System.out.println("           学生信息管理系统 —— 自动演示（--demo）");
        System.out.println(LINE);

        System.out.println("\n【1】查询全部");
        printList(service.select(null), "查询全部");

        System.out.println("\n【2】多条件组合查询：姓名含「张」且状态正常");
        Student key = new Student();
        key.setName("张");
        key.setStatus("1");
        printList(service.select(key), "条件查询");

        System.out.println("\n【3】按 id 精确查询：id = 1");
        System.out.println(toJson(service.selectById(1)));

        System.out.println("\n【4】新增一个学生");
        Student student = new Student();
        student.setStudentId("20269999");
        student.setName("演示学生");
        student.setSex("1");
        student.setMajor("1001");
        student.setSchool("101");
        student.setTimeofEnrollment("2026-09-01");
        int rows = service.add(student);
        System.out.println("新增" + (rows > 0 ? "成功" : "失败") + "，受影响行数 = " + rows + "，新主键 = " + student.getId());

        if (rows > 0) {
            System.out.println("\n【5】修改刚新增的记录：姓名改为「演示学生-已修改」");
            Student upd = new Student();
            upd.setId(student.getId());
            upd.setName("演示学生-已修改");
            System.out.println("受影响行数 = " + service.update(upd));
            System.out.println("修改后重新查询：" + toJson(service.selectById(student.getId())));

            System.out.println("\n【6】删除刚新增的记录");
            System.out.println("删除" + (service.delete(student.getId()) > 0 ? "成功" : "失败")
                    + "，再次查询结果：" + toJson(service.selectById(student.getId())));
        }

        System.out.println("\n【7】校验演示：新增一个缺学号的记录");
        Student bad = new Student();
        bad.setName("缺学号");
        System.out.println("受影响行数 = " + service.add(bad) + "（0 表示被业务校验拦截）");
        System.out.println("\n演示结束。");
    }
    // ==================== 工具方法 ====================

    /** 打印列表并以 JSON 格式输出 */
    private void printList(List<Student> list, String title) {
        System.out.println("---- " + title + "：共 " + (list == null ? 0 : list.size()) + " 条 ----");
        if (list != null && !list.isEmpty()) {
            System.out.println(JSON.toJSONString(list, JSONWriter.Feature.PrettyFormat));
        }
    }

    /** 单个对象转 JSON 字符串 */
    private String toJson(Object obj) {
        return JSON.toJSONString(obj, JSONWriter.Feature.PrettyFormat);
    }

    /** 读一行，回车返回 null（表示不设置该条件） */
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

    /**
     * 把控制台输出流切成 UTF-8，避免 Windows 控制台中文乱码。
     * （JDK 18 起 System.out 默认跟随系统编码，显式设置更稳妥。）
     */
    private static void configureUtf8Console() {
        try {
            PrintStream out = new PrintStream(new FileOutputStream(FileDescriptor.out), true, "UTF-8");
            System.setOut(out);
        } catch (Exception e) {
            // 设置失败不影响主流程，忽略
        }
    }
}
