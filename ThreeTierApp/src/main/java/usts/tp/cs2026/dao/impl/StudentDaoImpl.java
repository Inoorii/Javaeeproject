package usts.tp.cs2026.dao.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import usts.tp.cs2026.dao.IStudentDao;
import usts.tp.cs2026.entity.Student;

/**
 * {@link IStudentDao} 的基于内存 List 的实现类（模拟数据库表）。
 *
 * <p>数据保存在静态内存集合 {@link #studentList} 中：进程运行期间所有修改（增/删/改）
 * 只对本次运行有效，程序重启后会重新初始化为默认的示例记录。
 * 如需换成真实数据库，只需另写一个实现了 {@link IStudentDao} 的类（如使用 JDBC），
 * Service 层与界面层无需改动，这正是分层设计带来“低耦合、易替换”的好处。</p>
 *
 * <p>约定：内存操作模拟数据库的“受影响行数”，成功返回 1，失败
 * （对象为 null、主键不存在、插入时主键重复等）返回 0。</p>
 */
public class StudentDaoImpl implements IStudentDao {

    /** 内存中的学生数据表（模拟数据库表 student） */
    private static final List<Student> studentList = new ArrayList<Student>();

    /** 初始化示例数据，与作业给出的 JSON 示例一致（每次 new StudentDaoImpl() 时执行一次） */
    {
        if (studentList.isEmpty()) {
            studentList.add(new Student(201, "20230101", "张华", "1001", "1", "101",
                    "2020-09-01", "d:\\upload\\20260909123464.jpg", "1"));
            studentList.add(new Student(202, "20230102", "李明", "1001", "1", "101",
                    "2020-09-01", "d:\\upload\\20260909123465.jpg", "1"));
            studentList.add(new Student(203, "20230201", "王芳", "1002", "0", "102",
                    "2021-09-01", "d:\\upload\\20260909123466.jpg", "1"));
            studentList.add(new Student(204, "20230202", "陈静", "1002", "0", "102",
                    "2021-09-01", "d:\\upload\\20260909123467.jpg", "0"));
        }
    }

    @Override
    public Student login(Student student) {
        if (student == null || student.getStudentid() == null) {
            return null;
        }
        for (Student s : studentList) {
            if (student.getStudentid().equals(s.getStudentid())
                    && Student.STATUS_ACTIVE.equals(s.getStatus())) {
                // 返回内存中保存的完整学生记录
                return s;
            }
        }
        return null;
    }

    @Override
    public List<Student> query(Student key) {
        if (key == null) {
            return queryAll();
        }
        List<Student> result = new ArrayList<Student>();
        for (Student s : studentList) {
            if (match(key, s)) {
                result.add(s);
            }
        }
        return result;
    }

    /**
     * 条件匹配：把 key 中“非 null、非空串的字段”作为等值条件，
     * key 中为 null 或空串的字段表示不限条件（通配）。
     */
    private boolean match(Student key, Student s) {
        if (key.getId() != null && !key.getId().equals(s.getId())) {
            return false;
        }
        if (isNotBlank(key.getStudentid()) && !key.getStudentid().equals(s.getStudentid())) {
            return false;
        }
        if (isNotBlank(key.getName()) && !key.getName().equals(s.getName())) {
            return false;
        }
        if (isNotBlank(key.getMajor()) && !key.getMajor().equals(s.getMajor())) {
            return false;
        }
        if (isNotBlank(key.getSex()) && !key.getSex().equals(s.getSex())) {
            return false;
        }
        if (isNotBlank(key.getSchool()) && !key.getSchool().equals(s.getSchool())) {
            return false;
        }
        if (isNotBlank(key.getTimeofEnrollment())
                && !key.getTimeofEnrollment().equals(s.getTimeofEnrollment())) {
            return false;
        }
        if (isNotBlank(key.getImage_url()) && !key.getImage_url().equals(s.getImage_url())) {
            return false;
        }
        if (isNotBlank(key.getStatus()) && !key.getStatus().equals(s.getStatus())) {
            return false;
        }
        return true;
    }

    private static boolean isNotBlank(String value) {
        return value != null && value.trim().length() > 0;
    }

    @Override
    public Student queryById(Integer id) {
        if (id == null) {
            return null;
        }
        for (Student s : studentList) {
            if (id.equals(s.getId())) {
                return s;
            }
        }
        return null;
    }

    @Override
    public List<Student> queryAll() {
        // 返回副本，避免调用方直接修改内部数据表
        return new ArrayList<Student>(studentList);
    }

    @Override
    public int insert(Student obj) {
        if (obj == null) {
            return 0;
        }
        // 主键为空时自动分配一个不冲突的主键；主键重复则拒绝插入
        if (obj.getId() == null) {
            obj.setId(nextId());
        } else if (queryById(obj.getId()) != null) {
            return 0;
        }
        // 学号必须唯一（模拟数据库唯一约束）
        if (isNotBlank(obj.getStudentid()) && existsStudentid(obj.getStudentid(), null)) {
            return 0;
        }
        studentList.add(obj);
        return 1;
    }

    @Override
    public int delete(Integer id) {
        if (id == null) {
            return 0;
        }
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            if (id.equals(it.next().getId())) {
                it.remove();
                return 1;
            }
        }
        return 0;
    }

    @Override
    public int update(Student obj) {
        if (obj == null || obj.getId() == null) {
            return 0;
        }
        for (int i = 0; i < studentList.size(); i++) {
            if (obj.getId().equals(studentList.get(i).getId())) {
                // 修改后的学号不能与其它记录冲突
                if (isNotBlank(obj.getStudentid())
                        && existsStudentid(obj.getStudentid(), obj.getId())) {
                    return 0;
                }
                // 用新对象整体替换原记录
                studentList.set(i, obj);
                return 1;
            }
        }
        return 0;
    }

    /** 判断某个学号是否已被其它记录占用（excludeId 为需要排除的当前记录主键） */
    private boolean existsStudentid(String studentid, Integer excludeId) {
        for (Student s : studentList) {
            if (studentid.equals(s.getStudentid())
                    && (excludeId == null || !excludeId.equals(s.getId()))) {
                return true;
            }
        }
        return false;
    }

    /** 生成下一个可用的主键：当前最大 id + 1 */
    private Integer nextId() {
        int max = 0;
        for (Student s : studentList) {
            if (s.getId() != null && s.getId() > max) {
                max = s.getId();
            }
        }
        return max + 1;
    }
}
