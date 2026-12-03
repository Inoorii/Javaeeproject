package usts.tp.cs2026.service.impl;

import java.util.List;

import usts.tp.cs2026.dao.IStudentDao;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.service.IStudentService;

/**
 * 业务逻辑层接口 {@link IStudentService} 的具体实现。
 *
 * <p>通过 {@link IStudentDao} 类型的属性 studentDao，实现对具体数据存储对象
 * （如内存 List 类对象、数据库）的操作。Dao 对象由外部注入
 * （见 {@link #setStudentDao(IStudentDao)}），以便替换为不同的存储实现或在测试中注入替身。</p>
 *
 * <p>本层在转发 Dao 调用之外，还负责基本的业务校验，例如：
 * 主键必须存在、学号不能为空、入学日期格式必须为 yyyy-MM-dd 等。</p>
 */
public class StudentServiceImpl implements IStudentService {

    /** 数据访问层对象（依赖注入） */
    private IStudentDao studentDao;

    /** 无参构造方法：配合 setStudentDao() 完成依赖注入 */
    public StudentServiceImpl() {
    }

    /** 构造方法注入：一步完成 Dao 对象的装配 */
    public StudentServiceImpl(IStudentDao studentDao) {
        this.studentDao = studentDao;
    }

    /**
     * 注入数据访问层对象。
     *
     * @param studentDao 实现了 {@link IStudentDao} 的数据访问对象
     */
    public void setStudentDao(IStudentDao studentDao) {
        this.studentDao = studentDao;
    }

    /** 获取当前注入的数据访问层对象 */
    public IStudentDao getStudentDao() {
        return studentDao;
    }

    @Override
    public List<Student> query(Student key) {
        if (studentDao == null) {
            return null;
        }
        // 无条件或条件全空时返回全部记录
        if (key == null) {
            return studentDao.queryAll();
        }
        return studentDao.query(key);
    }

    @Override
    public Student queryById(Integer id) {
        if (studentDao == null || id == null) {
            return null;
        }
        return studentDao.queryById(id);
    }

    @Override
    public List<Student> queryAll() {
        if (studentDao == null) {
            return null;
        }
        return studentDao.queryAll();
    }

    @Override
    public int add(Student student) {
        if (studentDao == null || !isValid(student, false)) {
            return 0;
        }
        return studentDao.insert(student);
    }

    @Override
    public int delete(Integer id) {
        if (studentDao == null || id == null) {
            return 0;
        }
        // 业务校验：记录不存在时直接返回失败
        if (studentDao.queryById(id) == null) {
            return 0;
        }
        return studentDao.delete(id);
    }

    @Override
    public int update(Student student) {
        // 修改时必须携带主键，且记录必须已存在
        if (studentDao == null || !isValid(student, true)) {
            return 0;
        }
        if (studentDao.queryById(student.getId()) == null) {
            return 0;
        }
        return studentDao.update(student);
    }

    @Override
    public Student login(Student student) {
        if (studentDao == null) {
            return null;
        }
        return studentDao.login(student);
    }

    /**
     * 业务校验：新增时允许主键为空（由 Dao 层自动分配），修改时必须携带主键。
     *
     * @param student  待校验的学生对象
     * @param needId   是否必须携带主键
     * @return 校验通过返回 true
     */
    private boolean isValid(Student student, boolean needId) {
        if (student == null) {
            return false;
        }
        if (needId && student.getId() == null) {
            return false;
        }
        if (isBlank(student.getStudentid())) {
            return false;
        }
        if (isBlank(student.getName())) {
            return false;
        }
        // 入学日期若填写，则必须是 yyyy-MM-dd 格式
        String date = student.getTimeofEnrollment();
        if (!isBlank(date) && !date.trim().matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }
        return true;
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().length() == 0;
    }
}
