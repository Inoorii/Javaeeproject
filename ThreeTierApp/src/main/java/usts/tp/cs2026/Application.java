package usts.tp.cs2026;

import java.util.List;
import java.util.Scanner;

import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.service.IStudentService;

/**
 * 界面层（表示层）。
 *
 * <p>职责：负责人机交互——显示菜单、读取用户输入、调用业务逻辑层 {@link IStudentService}，
 * 并展示业务层返回的结果。本层不包含任何数据访问代码，也不直接接触 Dao 层。</p>
 *
 * <p>三层对象的创建与装配、以及主业务循环由入口类 {@link Main} 负责。</p>
 */
public class Application {

    /** 业务逻辑层接口（依赖注入） */
    private IStudentService service = null;

    /**
     * 注入业务逻辑层对象。
     *
     * @param service 实现了 {@link IStudentService} 的业务对象
     */
    public void setService(IStudentService service) {
        this.service = service;
    }

    /** 获取当前注入的业务逻辑层对象 */
    public IStudentService getService() {
        return service;
    }

    // ==================== 业务逻辑功能 1：查询（按条件） ====================

    /**
     * 按条件查询学生，并逐条输出查询结果。
     *
     * @param student 查询条件对象，为 null 或字段全空表示查询全部
     * @return 查询到的记录条数
     */
    public int query(Student student) {
        System.out.println("---- query() 查询学生 ----");
        List<Student> studentList = service.query(student);
        if (studentList != null && !studentList.isEmpty()) {
            System.out.println("查询结果为： " + studentList.size() + " 条记录 .");
            printTable(studentList);
        } else {
            System.out.println("查询失败！【学生不存在】");
        }
        return studentList == null ? 0 : studentList.size();
    }

    // ==================== 业务逻辑功能 2：按主键查询 ====================

    /** 按主键 id 查询单个学生并输出，返回查询到的对象（不存在时为 null） */
    public Student findById(int id) {
        System.out.println("---- findById(" + id + ") 查询学生 ----");
        Student student = service.findById(id);
        if (student != null) {
            System.out.println("查询结果为： ");
            System.out.println(student.toJson());
        } else {
            System.out.println("查询失败！【id = " + id + " 的学生不存在】");
        }
        return student;
    }

    // ==================== 业务逻辑功能 3：查询全部 ====================

    /** 查询并输出全部学生记录 */
    public List<Student> queryAll() {
        System.out.println("---- queryAll() 查询所有学生 ----");
        List<Student> studentList = service.queryAll();
        if (studentList == null || studentList.isEmpty()) {
            System.out.println("当前没有学生记录。");
            return studentList;
        }
        System.out.println("共 " + studentList.size() + " 条学生记录：");
        printTable(studentList);
        return studentList;
    }

    // ==================== 业务逻辑功能 4：新增 ====================

    /**
     * 新增一名学生。
     *
     * @param student 待新增的学生对象
     * @return 新增成功返回 true
     */
    public boolean add(Student student) {
        System.out.println("---- add() 新增学生 ----");
        int rows = service.add(student);
        if (rows > 0) {
            System.out.println("新增成功！已写入 " + rows + " 条记录，id = " + student.getId());
            return true;
        }
        System.out.println("新增失败！【学号/姓名为空、日期格式错误或学号重复】");
        return false;
    }

    // ==================== 业务逻辑功能 5：更新 ====================

    /**
     * 更新学生资料。
     *
     * <p>处理过程：1、按 id 查询原有资料并显示；2、接收新资料；3、调用业务层更新。</p>
     *
     * @param student 携带 id 与全部新资料的学生对象
     * @return 更新成功返回 true
     */
    public boolean update(Student student) {
        System.out.println("---- update() 更新学生资料 ----");
        if (student == null || student.getId() == null) {
            System.out.println("更新失败！【必须提供学生 id】");
            return false;
        }
        Student old = service.findById(student.getId());
        if (old == null) {
            System.out.println("更新失败！【id = " + student.getId() + " 的学生不存在】");
            return false;
        }
        System.out.println("原有资料： ");
        System.out.println(old.toJson());

        int rows = service.update(student);
        if (rows > 0) {
            System.out.println("更新成功！更新后资料： ");
            System.out.println(service.findById(student.getId()).toJson());
            return true;
        }
        System.out.println("更新失败！【学号重复或数据非法】");
        return false;
    }

    // ==================== 业务逻辑功能 6：删除 ====================

    /**
     * 按主键删除学生。
     *
     * @param id 待删除记录的主键
     * @return 删除成功返回 true
     */
    public boolean delete(Integer id) {
        System.out.println("---- delete(" + id + ") 删除学生 ----");
        int rows = service.delete(id);
        if (rows > 0) {
            System.out.println("删除成功！已删除 id = " + id + " 的记录。");
            return true;
        }
        System.out.println("删除失败！【id = " + id + " 的学生不存在】");
        return false;
    }

    // ==================== 业务逻辑功能 7：登录 ====================

    /**
     * 学生登录。
     *
     * @param u 携带学号（studentid）与状态（status）的 Student 对象
     * @return 登录成功返回完整学生记录，失败返回 null
     */
    public Student login(Student u) {
        Student student = service.login(u);
        if (student != null) {
            System.out.println("登录成功 ! 欢迎 " + student.getName()
                    + "（学号：" + student.getStudentid() + "）");
        } else {
            System.out.println("登录失败，学号不存在或该生已离校！");
        }
        return student;
    }

    // ==================== 显示辅助方法 ====================

    /** 以表格形式输出学生记录列表 */
    public void printTable(List<Student> list) {
        String format = "%-6s %-12s %-10s %-8s %-6s %-8s %-16s %-34s %-6s%n";
        System.out.printf(format, "id", "学号", "姓名", "专业", "性别", "学院", "入学日期", "照片路径", "状态");
        printSeparator();
        for (Student s : list) {
            System.out.printf(format,
                    s.getId(),
                    s.getStudentid(),
                    s.getName(),
                    s.getMajor(),
                    s.getSexText(),
                    s.getSchool(),
                    s.getTimeofEnrollment(),
                    s.getImage_url(),
                    s.getStatusText());
        }
    }

    private static void printSeparator() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 108; i++) {
            sb.append('-');
        }
        System.out.println(sb.toString());
    }

    /** 输出一条学生记录的 JSON 形式 */
    public void printJson(Student student) {
        System.out.println(student == null ? "null" : student.toJson());
    }

    // ==================== 界面层：菜单与输入 ====================

    /** 显示主菜单并等待用户选择，返回用户选择的功能号 [0-6] */
    public static int menu(Scanner in) {
        int select;
        do {
            System.out.println("================ 学生基础信息管理子系统 ==============");
            System.out.println("\t 1-- 查询（按姓名）  \t 2-- 查询（按 ID） ");
            System.out.println("\t 3-- 查询（所有学生）  \t 4-- 新增学生 ");
            System.out.println("\t 5-- 更新学生资料   \t 6-- 删除学生 ");
            System.out.println("\t 0-- 退出 ");
            System.out.print("请选择 [0-6]:");
            select = in.nextInt();
            in.nextLine();
            if (!(select >= 0 && select <= 6)) {
                System.out.println("输入错误，请重新输入，要求在 [0--6]!");
            }
        } while (!(select >= 0 && select <= 6));
        return select;
    }

    /**
     * 通过键盘输入一名学生的资料。
     *
     * @param in     UTF-8 输入流
     * @param update true 表示修改资料（不输入 id，沿用原有 id）；false 表示新增
     * @return 由输入内容构造的 Student 对象
     */
    public Student input(Scanner in, boolean update) {
        System.out.println("请输入学生信息： ");
        Integer id = null;
        if (!update) {
            System.out.print("id（直接回车则由系统自动分配）： ");
            String strId = in.nextLine().trim();
            if (strId.length() > 0) {
                try {
                    id = Integer.valueOf(strId);
                } catch (NumberFormatException e) {
                    System.out.println("id 不是合法整数，将由系统自动分配。");
                }
            }
        }
        System.out.print("学号： ");
        String studentid = in.nextLine().trim();
        System.out.print("姓名： ");
        String name = in.nextLine().trim();
        System.out.print("专业： ");
        String major = in.nextLine().trim();
        System.out.print("性别（1-男 / 0-女）： ");
        String sex = in.nextLine().trim();
        System.out.print("所在学院： ");
        String school = in.nextLine().trim();
        System.out.print("入学日期（yyyy-MM-dd）： ");
        String timeofEnrollment = in.nextLine().trim();
        System.out.print("个人照片路径： ");
        String imageUrl = in.nextLine().trim();
        System.out.print("状态（1-在读 / 0-离校）： ");
        String status = in.nextLine().trim();

        return new Student(id, studentid, name, major, sex, school,
                timeofEnrollment, imageUrl, status);
    }

    // ==================== 自动演示 ====================

    /**
     * 非交互式自动演示：依次执行登录与增、删、改、查全部功能。
     *
     * <p>由 {@link Main#main(String[])} 在带 {@code --demo} 参数时调用，
     * 便于在没有键盘输入的环境下快速验证三层调用链是否通畅。</p>
     */
    public void demo() {
        System.out.println("================ 三层架构学生信息管理 —— 自动演示 ================");
        System.out.println("\n【0】登录验证");
        Student loginUser = new Student();
        loginUser.setStudentid("20230101");
        loginUser.setStatus(Student.STATUS_ACTIVE);
        login(loginUser);

        System.out.println("\n【1】查询全部学生（初始示例数据）");
        queryAll();

        System.out.println("\n【2】按 id 查询：findById(201)");
        findById(201);

        System.out.println("\n【3】按姓名查询：query(\"王芳\")");
        Student key = new Student();
        key.setName("王芳");
        query(key);

        System.out.println("\n【4】新增学生");
        Student newStudent = new Student(null, "20230301", "赵敏", "1003", "0", "103",
                "2022-09-01", "d:\\upload\\20260909123468.jpg", "1");
        add(newStudent);

        System.out.println("\n【5】回查刚新增的学生（验证新增成功）");
        findById(newStudent.getId());

        System.out.println("\n【6】更新学生资料（赵敏 → 赵云舒，学院 103 → 104）");
        Student updated = new Student(newStudent.getId(), "20230301", "赵云舒", "1003", "0", "104",
                "2022-09-01", "d:\\upload\\20260909123468.jpg", "1");
        update(updated);

        System.out.println("\n【7】删除学生（删除 id = " + newStudent.getId() + "）");
        delete(newStudent.getId());

        System.out.println("\n【8】删除后回查（验证已删除）");
        findById(newStudent.getId());

        System.out.println("\n【9】最终全部学生记录");
        queryAll();

        System.out.println("\n================ 演示结束 ================");
    }

    /**
     * 便捷入口：直接运行 {@link Application} 时，等价于运行 {@link Main#main(String[])}。
     *
     * @param args 命令行参数，含义同 {@link Main#main(String[])}
     */
    public static void main(String[] args) {
        Main.main(args);
    }
}
