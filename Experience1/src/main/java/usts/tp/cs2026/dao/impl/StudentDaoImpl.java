package usts.tp.cs2026.dao.impl;

import org.apache.ibatis.session.SqlSession;
import usts.tp.cs2026.dao.IStudentDao;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.mapper.StudentMapper;
import usts.tp.cs2026.utils.MyBatisUtils;

import java.util.Collections;
import java.util.List;

/**
 * 学生数据访问层实现类 —— 数据持久化由 MyBatis 完成。
 *
 * <p>每个方法内部通过 {@link MyBatisUtils#getSqlSession()} 获取会话、
 * 取到 {@link StudentMapper} 的代理对象执行 SQL，写操作提交后关闭会话。</p>
 *
 * <p>说明：这里采用「每次调用开一个会话」的写法，避免把 Mapper 代理对象
 * 长期持有在会话关闭之后使用；实验指导中的 {@code TestService} 演示了另一种
 * 「会话常开 + 注入代理对象」的写法，两种都可以。</p>
 */
public class StudentDaoImpl implements IStudentDao {

    @Override
    public List<Student> select(Student key) {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            List<Student> list = session.getMapper(StudentMapper.class).select(key);
            return list == null ? Collections.<Student>emptyList() : list;
        }
    }

    @Override
    public Student selectById(Integer id) {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            return session.getMapper(StudentMapper.class).selectById(id);
        }
    }

    @Override
    public int insert(Student student) {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            int rows = session.getMapper(StudentMapper.class).insert(student);
            session.commit();
            return rows;
        }
    }

    @Override
    public int update(Student student) {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            int rows = session.getMapper(StudentMapper.class).update(student);
            session.commit();
            return rows;
        }
    }

    @Override
    public int delete(Integer id) {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            int rows = session.getMapper(StudentMapper.class).delete(id);
            session.commit();
            return rows;
        }
    }
}
