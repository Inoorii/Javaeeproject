package usts.tp.cs2026.utils;

import org.apache.ibatis.session.SqlSession;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.mapper.StudentMapper;

import java.util.List;

/**
 * Dao 层测试：不经过 Service，直接用 SqlSession 取 Mapper 代理对象执行 SQL。
 *
 */
public class TestDao {

    public static void main(String[] args) {
        // 1. 获取 SqlSession
        SqlSession sqlSession = MyBatisUtils.getSqlSession();
        try {
            // 2. 获取 Mapper 代理对象
            StudentMapper studentMapper = sqlSession.getMapper(StudentMapper.class);

            // 3. 查询全部（条件传 null）
            System.out.println("---- 查询全部 ----");
            List<Student> list = studentMapper.select(null);
            for (Student s : list) {
                System.out.println(s);
            }

            // 4. 新增一条，并提交事务
            System.out.println("---- 新增 ----");
            Student student = new Student();
            student.setStudentId("20260001");
            student.setName("TestDao新增");
            student.setSex("1");
            student.setMajor("1001");
            student.setSchool("101");
            student.setTimeofEnrollment("2026-09-01");
            student.setStatus("1");
            student.setCreateBy("TestDao");
            student.setCreateTime("2026-10-15");
            System.out.println("受影响行数 = " + studentMapper.insert(student) + "，新主键 = " + student.getId());
            sqlSession.commit();

            // 5. 按 id 查询刚插入的记录
            System.out.println("---- 按 id 查询 ----");
            System.out.println(studentMapper.selectById(student.getId()));

            // 6. 删除刚插入的记录，保持数据干净
            System.out.println("---- 删除 ----");
            System.out.println("受影响行数 = " + studentMapper.delete(student.getId()));
            sqlSession.commit();
        } finally {
            // 7. 关闭会话
            sqlSession.close();
        }
    }
}
