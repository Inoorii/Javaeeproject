package usts.tp.cs2026;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Scanner;

import usts.tp.cs2026.dao.IStudentDao;
import usts.tp.cs2026.dao.impl.StudentDaoImpl;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.service.IStudentService;
import usts.tp.cs2026.service.impl.StudentServiceImpl;


public class Main {


    private static boolean consoleConfigured = false;


    public static void main(String[] args) {
        configureUtf8Console();
        Scanner in = new Scanner(new InputStreamReader(System.in, Charset.forName("UTF-8")));

        // 1、创建界面对象，并完成三层装配
        Application app = new Application();
        StudentServiceImpl studentService = assemble(app);

        if (args.length > 0 && "--demo".equals(args[0])) {
            app.demo();
            return;
        }

        // 2、业务应用开始
        // 2.1 第一步，执行登录功能，成功后才可以执行其他操作。
        System.out.println("====== 请完成系统登录 ======");
        boolean isLogin = false;
        while (!isLogin) {
            System.out.print("请输入登录的学号（输入 0 退出）： ");
            String studentid = in.nextLine().trim();
            if ("0".equals(studentid)) {
                System.out.println("系统正在退出中 ......");
                return;
            }
            System.out.print("请输入登录口令（在读学生请输入 1）： ");
            String status = in.nextLine().trim();

            Student user = new Student();
            user.setStudentid(studentid);
            user.setStatus(status);
            isLogin = app.login(user) != null;   // 是否登录成功？
        }

        // 2.2 第二步，业务应用开始：循环显示菜单并执行用户选择的功能
        boolean running = true;
        while (running) {
            int menuSelect = Application.menu(in);
            List<Student> students;
            Student newStudent;
            String name;
            switch (menuSelect) {
                case 0:
                    System.out.println("系统正在退出中 ......");
                    running = false;
                    break;
                case 1:
                    System.out.println("执行功能： 1-- 查询（按姓名） ");
                    System.out.print("请输入待查询的学生姓名： ");
                    name = in.nextLine().trim();
                    Student key = new Student();
                    key.setName(name);
                    app.query(key);
                    break;
                case 2:
                    System.out.println("执行功能： 2-- 查询（按 ID） ");
                    System.out.print("请输入待查询的学生 ID： ");
                    int id = in.nextInt();
                    in.nextLine();
                    app.findById(id);
                    break;
                case 3:
                    System.out.println("执行功能： 3-- 查询所有学生 ");
                    app.queryAll();
                    break;
                case 4:
                    System.out.println("执行功能： 4-- 新增学生 ");
                    // 调用 input() 输入新学生资料，创建新学生对象，再调用 add() 新增
                    newStudent = app.input(in, false);
                    app.add(newStudent);
                    break;
                case 5:
                    System.out.println("执行功能： 5-- 更新学生资料 ");
                    // 处理过程：
                    // 1、输入待更新学生的 id
                    // 2、查询并显示该学生原有资料
                    // 3、输入新资料
                    // 4、更新
                    System.out.print("请输入学生 ID： ");
                    String strId = in.nextLine().trim();
                    Integer updateId;
                    try {
                        updateId = Integer.valueOf(strId);
                    } catch (NumberFormatException e) {
                        System.out.println("id 不是合法整数，操作取消。");
                        break;
                    }
                    if (studentService.findById(updateId) == null) {
                        System.out.println("更新失败！【id = " + updateId + " 的学生不存在】");
                        break;
                    }
                    newStudent = app.input(in, true);
                    newStudent.setId(updateId);
                    app.update(newStudent);
                    break;
                case 6:
                    System.out.println("执行功能： 6-- 删除学生 ");
                    // 1、输入待删除学生姓名；
                    // 2、查找并显示学生资料供确认；
                    // 3、如用户确认，则删除资料；
                    System.out.print("请输入学生姓名： ");
                    name = in.nextLine().trim();
                    Student condition = new Student();
                    condition.setName(name);
                    students = studentService.query(condition);
                    if (students == null || students.isEmpty()) {
                        System.out.println("删除失败！【未找到姓名为 " + name + " 的学生】");
                        break;
                    }
                    System.out.println("待删除的学生资料： ");
                    app.printTable(students);
                    System.out.print("真的要删除该学生？ ");
                    String answer = in.nextLine();
                    if (answer.trim().length() > 0
                            && (answer.trim().charAt(0) == 'Y' || answer.trim().charAt(0) == 'y')) {
                        app.delete(students.get(0).getId());
                    } else {
                        System.out.println("已取消删除。");
                    }
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * 三层装配：创建 Dao 对象与 Service 对象，并完成依赖注入。
     *
     * <p>装配顺序（自下而上）：Dao 对象 → Service 对象（注入 Dao）→ 界面对象（注入 Service）。</p>
     *
     * @param app 界面层对象，装配完成后其 service 属性被注入
     * @return 装配好的业务逻辑层对象，供调用方按需使用
     */
    public static StudentServiceImpl assemble(Application app) {
        // 1.1 创建数据访问层对象（Dao 对象）
        IStudentDao studentDao = new StudentDaoImpl();
        // 1.2 创建业务层对象（Service 对象），并注入 Dao 对象属性
        StudentServiceImpl studentService = new StudentServiceImpl();
        studentService.setStudentDao(studentDao);
        // 1.3 把业务层对象注入界面对象
        app.setService(studentService);
        return studentService;
    }

    /**
     * 把标准输出/错误流切换为 UTF-8，避免 Windows 控制台出现中文乱码。
     * 重复调用只生效一次。
     */
    public static void configureUtf8Console() {
        if (consoleConfigured) {
            return;
        }
        consoleConfigured = true;
        try {
            System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, "UTF-8"));
            System.setErr(new PrintStream(new FileOutputStream(FileDescriptor.err), true, "UTF-8"));
        } catch (Exception e) {
            // 切换失败时沿用默认输出，不影响程序运行
            System.out.println("警告：控制台编码切换为 UTF-8 失败，中文可能显示异常。");
        }
    }

    /** 备用：以指定编码包装控制台输入流 */
    @SuppressWarnings("unused")
    private static Scanner utf8Scanner(InputStream in) {
        return new Scanner(new InputStreamReader(in, Charset.forName("UTF-8")));
    }
}
