package usts.tp.cs2026.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import usts.tp.cs2026.dao.IStudentDao;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.service.IStudentService;

import java.util.List;

/**
 * 学生信息的业务逻辑层实现类：调用 Dao 层完成业务。
 *
 * <p>实验二：{@code @Service("studentService")} 把本类标注为 Service 层 Bean；
 * Dao 不再手工 new，而是由 Spring 容器用 {@code @Autowired} 自动注入——
 * 注入的是 MapperScannerConfigurer 为 {@code StudentMapper} 生成的代理对象
 * （Bean 名 studentDao，类型 IStudentDao）。
 * 这就是控制反转（IOC）与依赖注入（DI）：对象的创建与装配全部交给容器。</p>
 */
@Service("studentService")
public class StudentServiceImpl implements IStudentService {

    /**
     * 自动注入：被注入的 Bean 名为 studentDao，与当前类的属性名同名。
     * 实验一中的 {@code new StudentDaoImpl()} 已不再需要。
     */
    @Autowired
    private IStudentDao studentDao;

    /** 保留 setter，便于用 XML 或单元测试手工替换实现 */
    public void setStudentDao(IStudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public List<Student> select(Student key) {
        return studentDao.select(key);
    }

    @Override
    public Student selectById(Integer id) {
        return studentDao.selectById(id);
    }

    @Override
    public Student selectByStudentId(String studentId) {
        return studentDao.selectByStudentId(studentId);
    }

    @Override
    public int add(Student student) {
        return studentDao.add(student);
    }

    @Override
    public int update(Student student) {
        return studentDao.update(student);
    }

    @Override
    public int delete(Integer id) {
        return studentDao.delete(id);
    }
}
