package usts.tp.cs2026;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import usts.tp.cs2026.entity.A;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.service.IAService;
import usts.tp.cs2026.service.IStudentService;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.List;

/**
 * 实验二测试程序（对应实验指导第 7 条）。
 *
 * <p>演示三件事：</p>
 * <ol>
 *   <li>由 {@code ClassPathXmlApplicationContext} 加载 applicationContext.xml 启动 Spring 容器；</li>
 *   <li>用 {@code getBean(...)} 从容器里取 Dao 层与 Service 层的 Bean，
 *       验证「对象的创建与注入由 Spring 容器完成」；</li>
 *   <li>调用 Service 完成学生信息的增、删、改、查与多条件组合查询，
 *       查询结果用 JSON 格式输出（SqlSession 由 Spring 的 SqlSessionTemplate 管理，自动提交）。</li>
 * </ol>
 */
public class TestApp {

    private static final String LINE = "============================================================";

    public static void main(String[] args) {
        configureUtf8Console();

        // 1、加载 Spring 配置文件
        ApplicationContext ctx = new ClassPathXmlApplicationContext("classpath:applicationContext.xml");

        // 2、从 Spring 容器获取 Bean
        System.out.println(LINE);
        System.out.println(" Spring 容器已启动，容器中的 Bean 如下：");
        for (String name : ctx.getBeanDefinitionNames()) {
            System.out.println("   - " + name + "  ->  " + ctx.getType(name));
        }
        System.out.println(LINE);

        // ============================ 示例1 ============================
        // 实验指导中的示例：Dao 层 Bean aDao、Service 层 Bean aService
        System.out.println("\n========================== 示例1 ======================");
        IAService aService = (IAService) ctx.getBean("aService");
        System.out.println("aService 的实现类：" + aService.getClass().getName());
        List<A> aList = aService.select(null);
        System.out.println("查询 t_a 全部记录（" + aList.size() + " 条）：");
        System.out.println(JSON.toJSONString(aList, JSONWriter.Feature.PrettyFormat));

        // 直接取 Dao 层 Bean，验证它与 Service 中注入的是同一个对象
        Object aDao = ctx.getBean("aDao");
        System.out.println("Dao 层 Bean aDao 的类型：" + aDao.getClass().getName()
                + "（MyBatis 为 AMapper 生成的代理对象）");

        // ============================ 示例2 ============================
        // 学生信息管理：多条件组合查询 + 增、改、删
        System.out.println("\n========================== 示例2 ======================");
        IStudentService service = (IStudentService) ctx.getBean("studentService");
        System.out.println("studentService 的实现类：" + service.getClass().getName());

        // 【1】查询全部（条件对象传 null，等价于不带 where 条件）
        System.out.println("\n【1】查询全部学生");
        printList(service.select(null), "查询结果");

        // 【2】多条件组合查询：专业 = 1001
        System.out.println("\n【2】组合查询：专业编码 = 1001");
        Student key1 = new Student();
        key1.setMajor("1001");
        printList(service.select(key1), "组合查询结果");

        // 【3】多条件组合查询：姓名含「张」且性别 = 1（男）
        System.out.println("\n【3】组合查询：姓名含「张」且性别 = 1");
        Student key2 = new Student();
        key2.setName("张");
        key2.setSex("1");
        printList(service.select(key2), "组合查询结果");

        // 【4】多条件组合查询：学院 = 101 且状态 = 1（正常）
        System.out.println("\n【4】组合查询：学院编码 = 101 且状态 = 1");
        Student key3 = new Student();
        key3.setSchool("101");
        key3.setStatus("1");
        printList(service.select(key3), "组合查询结果");

        // 【5】按学号查询
        System.out.println("\n【5】按学号查询：20230101");
        System.out.println(toJson(service.selectByStudentId("20230101")));

        // 【6】新增
        System.out.println("\n【6】新增一条学生记录");
        Student student = new Student();
        student.setStudentId("20261999");
        student.setName("测试同学");
        student.setSex("1");
        student.setMajor("1001");
        student.setSchool("101");
        student.setTimeofEnrollment("2026-09-01");
        student.setStatus("1");
        student.setCreateBy("TestApp");
        student.setCreateTime(java.time.LocalDate.now().toString());
        int rows = service.add(student);
        System.out.println("新增" + (rows > 0 ? "成功" : "失败")
                + "，受影响行数 = " + rows + "，回填的主键 id = " + student.getId());
        System.out.println(toJson(student));

        if (rows > 0) {
            // 【7】按 id 查询刚插入的记录
            System.out.println("\n【7】按 id 查询刚插入的记录");
            System.out.println(toJson(service.selectById(student.getId())));

            // 【8】修改：状态改为 2（休学）
            System.out.println("\n【8】修改刚插入的记录：状态改为 2（休学）");
            Student upd = new Student();
            upd.setId(student.getId());
            upd.setStatus("2");
            upd.setCreateTime(java.time.LocalDate.now().toString());
            System.out.println("受影响行数 = " + service.update(upd));
            System.out.println("修改后：" + toJson(service.selectById(student.getId())));

            // 【9】删除
            System.out.println("\n【9】删除刚插入的记录");
            System.out.println("删除" + (service.delete(student.getId()) > 0 ? "成功" : "失败"));
            System.out.println("再次查询：" + toJson(service.selectById(student.getId())));
        }

        System.out.println("\n" + LINE);
        System.out.println(" 测试结束。");
        System.out.println(LINE);
    }

    // ==================== 输出工具 ====================

    /** 列表以 JSON 格式输出 */
    private static void printList(List<Student> list, String title) {
        System.out.println("---- " + title + "：共 " + (list == null ? 0 : list.size()) + " 条 ----");
        if (list != null && !list.isEmpty()) {
            System.out.println(JSON.toJSONString(list, JSONWriter.Feature.PrettyFormat));
        }
    }

    /** 单个对象转 JSON 字符串 */
    private static String toJson(Object obj) {
        return obj == null ? "null" : JSON.toJSONString(obj, JSONWriter.Feature.PrettyFormat);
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
