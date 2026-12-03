package usts.tp.cs2026.utils;

import org.apache.ibatis.session.SqlSession;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.mapper.StudentMapper;
import usts.tp.cs2026.service.IStudentService;
import usts.tp.cs2026.service.impl.StudentServiceImpl;

import java.util.List;

/**
 * Service 层测试：演示「把 MyBatis 的 Mapper 代理对象注入 Service」的写法。
 *
 * <p>因为 {@link StudentMapper} 继承了 {@code IStudentDao}，MyBatis 为它生成的
 * 代理对象本身就是一个 Dao 实现，可以直接通过 setStudentDao() 注入业务层。</p>
 *
 * <p><b>注意：</b>这种方式下会话由调用方统一管理——查完要 {@code close()}，
 * 写操作（增/删/改）必须调用 {@code sqlSession.commit()} 才会真正落库。</p>
 */
public class TestService {

    public static void main(String[] args) {
        // 1. 创建 Service 对象
        IStudentService service = new StudentServiceImpl();

        // 2. 创建 Dao 对象
        // 2.1 获取 SqlSession
        SqlSession sqlSession = MyBatisUtils.getSqlSession();
        try {
            // 2.2 获取 Mapper 代理对象
            StudentMapper studentMapper = sqlSession.getMapper(StudentMapper.class);

            // 3. 将 Dao 对象（Mapper 代理对象）赋给 Service
            ((StudentServiceImpl) service).setStudentDao(studentMapper);

            // 4. 执行 Service 查询
            System.out.println("---- 查询全部（Service -> Mapper 代理）----");
            List<Student> list = service.select(null);
            for (Student s : list) {
                System.out.println(s);
            }

            // 5. 多条件组合查询：姓名含「张」
            System.out.println("---- 条件查询：姓名模糊匹配「张」----");
            Student key = new Student();
            key.setName("张");
            for (Student s : service.select(key)) {
                System.out.println(s);
            }

            // 6. 新增（注意：共用一个会话，需要手动提交）
            System.out.println("---- 新增（提交后生效）----");
            Student student = new Student();
            student.setStudentId("20260002");
            student.setName("TestService新增");
            student.setSex("0");
            student.setMajor("1002");
            student.setSchool("102");
            student.setTimeofEnrollment("2026-09-01");
            System.out.println("受影响行数 = " + service.add(student) + "，新主键 = " + student.getId());
            sqlSession.commit();
            System.out.println("提交后查询：" + service.selectById(student.getId()));

            // 7. 删除，恢复数据
            System.out.println("---- 删除 ----");
            System.out.println("受影响行数 = " + service.delete(student.getId()));
            sqlSession.commit();
        } finally {
            sqlSession.close();
        }
    }
}
