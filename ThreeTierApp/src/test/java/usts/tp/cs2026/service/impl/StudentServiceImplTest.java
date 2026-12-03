package usts.tp.cs2026.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import usts.tp.cs2026.dao.IStudentDao;
import usts.tp.cs2026.dao.impl.StudentDaoImpl;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.service.IStudentService;

/**
 * Service 层单元测试：对学生基础信息的增、删、改、查与登录功能逐个验证。
 *
 * <p>测试方法与被测功能一一对应（query / findById / queryAll / add / delete / update / login），
 * 与参考测试文件 {@code UserServiceImplTest} 的结构保持一致。</p>
 */
public class StudentServiceImplTest {

    /** 业务逻辑层接口 */
    IStudentService service;

    /** 数据访问层接口 */
    IStudentDao dao;

    /** 每个测试方法执行前，重新装配 Dao 与 Service（并把 Dao 注入 Service） */
    @Before
    public void setUp() {
        dao = new StudentDaoImpl();
        service = new StudentServiceImpl();
        ((StudentServiceImpl) service).setStudentDao(dao);
    }

    /** 测试 1：按条件（姓名）查询 */
    @Test
    public void query() {
        System.out.println("query():");
        Student key = new Student();
        key.setName("张华");
        List<Student> result = service.query(key);
        System.out.println(result);
        assertNotNull("按姓名查询应返回结果列表", result);
        assertFalse("应当能查询到姓名为张华的学生", result.isEmpty());
        for (Student s : result) {
            assertEquals("查询结果的姓名必须与条件一致", "张华", s.getName());
        }
    }

    /** 测试 2：按主键查询 */
    @Test
    public void findById() {
        System.out.println("findById():");
        Student student = service.findById(201);
        System.out.println(student);
        assertNotNull("id = 201 的学生应当存在", student);
        assertEquals("主键应当一致", Integer.valueOf(201), student.getId());
    }

    /** 测试 3：查询全部 */
    @Test
    public void queryAll() {
        List<Student> all = service.queryAll();
        System.out.println(all);
        assertNotNull("queryAll() 不应返回 null", all);
        assertFalse("示例数据不应为空", all.isEmpty());
    }

    /** 测试 4：新增学生，并用 findById / queryAll 验证结果 */
    @Test
    public void add() {
        // 新建一个对象 Student
        Student student = new Student(null, "20230999", "测试新生", "1001", "1", "101",
                "2023-09-01", "d:\\upload\\20260909999999.jpg", "1");
        // 调用 service 的 add() 方法
        int rows = service.add(student);
        System.out.println("add() 受影响行数：" + rows);
        try {
            assertEquals("新增应当成功", 1, rows);
            assertNotNull("Dao 层应当自动分配主键", student.getId());

            // 用 findById 验证结果
            Student loaded = service.findById(student.getId());
            System.out.println(loaded);
            assertNotNull("新增后应当能按主键查询到", loaded);
            assertEquals("学号应当一致", "20230999", loaded.getStudentid());
            assertEquals("姓名应当一致", "测试新生", loaded.getName());

            // 用 queryAll() 验证结果
            assertTrue("queryAll() 中应当包含新增的记录",
                    containsId(service.queryAll(), student.getId()));
        } finally {
            // 清理，保证测试方法之间互不影响
            if (student.getId() != null) {
                service.delete(student.getId());
            }
        }
    }

    /** 新增时学号重复应当失败 */
    @Test
    public void addDuplicateStudentid() {
        Student dup = new Student(null, "20230101", "重名测试", "1001", "1", "101",
                "2020-09-01", "d:\\upload\\x.jpg", "1");
        assertEquals("学号已存在时新增应当失败并返回 0", 0, service.add(dup));
    }

    /** 测试 5：删除学生，再用 findById 验证是否删除 */
    @Test
    public void delete() {
        // 先确保待删除的记录存在，避免受其它测试方法执行顺序影响
        if (service.findById(202) == null) {
            service.add(new Student(202, "20230102", "李明", "1001", "1", "101",
                    "2020-09-01", "d:\\upload\\20260909123465.jpg", "1"));
        }
        System.out.println(service.findById(202));

        int rows = service.delete(202);
        System.out.println("delete() 受影响行数：" + rows);

        System.out.println(service.findById(202));
        try {
            assertEquals("删除应当成功", 1, rows);
            assertNull("删除后按主键应当查询不到", service.findById(202));
        } finally {
            // 恢复被删除的数据，保证测试方法之间互不影响
            service.add(new Student(202, "20230102", "李明", "1001", "1", "101",
                    "2020-09-01", "d:\\upload\\20260909123465.jpg", "1"));
        }
    }

    /** 测试 6：更新学生资料，再用 findById 验证 */
    @Test
    public void update() {
        // 先确保待更新的记录存在
        if (service.findById(203) == null) {
            service.add(new Student(203, "20230201", "王芳", "1002", "0", "102",
                    "2021-09-01", "d:\\upload\\20260909123466.jpg", "1"));
        }
        Student student = service.findById(203);
        System.out.println(student);

        student.setName("孙小圣");
        student.setMajor("1003");
        int rows = service.update(student);
        System.out.println("update() 受影响行数：" + rows);

        Student after = service.findById(203);
        System.out.println(after);
        assertEquals("更新应当成功", 1, rows);
        assertEquals("姓名应当被修改", "孙小圣", after.getName());
        assertEquals("专业应当被修改", "1003", after.getMajor());
    }

    /** 测试 7：登录（学号存在且状态为在读时成功） */
    @Test
    public void login() {
        // 根据学号和口令，新建对象 student
        Student student = new Student();
        student.setStudentid("20230101");
        student.setStatus(Student.STATUS_ACTIVE);

        // 调用 login()，返回一个 Student 类对象
        Student s = service.login(student);

        // 判断返回的对象是否为空？
        if (s != null) {
            System.out.println("successful");
            assertNotNull("登录成功时应当返回完整学生记录", s.getName());
        } else {
            System.out.println("fail.");
        }
        assertNotNull("学号 20230101 且状态在读，登录应当成功", s);
    }

    /** 学号不存在时登录应当失败 */
    @Test
    public void loginFail() {
        Student student = new Student();
        student.setStudentid("99999999");
        student.setStatus(Student.STATUS_ACTIVE);
        assertNull("不存在的学号登录应当失败", service.login(student));
    }

    /** 已离校（status = 0）的学生登录应当失败 */
    @Test
    public void loginInactive() {
        // id = 204 的示例数据 status 为 "0"（离校）
        Student student = new Student();
        student.setStudentid("20230202");
        student.setStatus(Student.STATUS_ACTIVE);
        assertNull("离校学生登录应当失败", service.login(student));
    }

    /** 工具方法：判断列表中是否包含指定主键的记录 */
    private boolean containsId(List<Student> list, Integer id) {
        if (list == null) {
            return false;
        }
        for (Student s : list) {
            if (id != null && id.equals(s.getId())) {
                return true;
            }
        }
        return false;
    }
}
