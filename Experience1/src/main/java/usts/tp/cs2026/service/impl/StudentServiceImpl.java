package usts.tp.cs2026.service.impl;

import usts.tp.cs2026.dao.IStudentDao;
import usts.tp.cs2026.dao.impl.StudentDaoImpl;
import usts.tp.cs2026.entity.Student;
import usts.tp.cs2026.service.IStudentService;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * 学生业务逻辑层实现类。
 *
 * <p>持有 DAO 层接口属性（依赖注入）：默认注入基于 MyBatis 的
 * {@link StudentDaoImpl}，也可以通过 {@link #setStudentDao(IStudentDao)}
 * 换成任意实现（例如测试用的内存实现，或 MyBatis 生成的 Mapper 代理对象）。</p>
 *
 * <p>业务校验在调用 DAO 之前完成：学号/姓名必填、性别与状态取值合法、
 * 入学日期格式为 {@code yyyy-MM-dd}。</p>
 */
public class StudentServiceImpl implements IStudentService {

    /** 性别合法取值：1-男，0-女，9-未知 */
    private static final Set<String> SEX_SET =
            Collections.unmodifiableSet(new HashSet<>(Arrays.asList("0", "1", "9")));

    /** 状态合法取值：0-毕业，1-正常，2-休学，3-开除 */
    private static final Set<String> STATUS_SET =
            Collections.unmodifiableSet(new HashSet<>(Arrays.asList("0", "1", "2", "3")));

    /** 日期格式 yyyy-MM-dd */
    private static final Pattern DATE_PATTERN = Pattern.compile("\\d{4}-\\d{2}-\\d{2}");

    /** 数据访问层对象（依赖注入） */
    private IStudentDao studentDao = new StudentDaoImpl();

    public StudentServiceImpl() {
    }

    public StudentServiceImpl(IStudentDao studentDao) {
        this.studentDao = studentDao;
    }

    /**
     * 注入数据访问层对象（实验指导中的写法：字段 + setter）。
     */
    public void setStudentDao(IStudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public IStudentDao getStudentDao() {
        return studentDao;
    }

    @Override
    public List<Student> select(Student key) {
        List<Student> list = studentDao.select(key);
        return list == null ? Collections.<Student>emptyList() : list;
    }

    @Override
    public Student selectById(Integer id) {
        if (id == null) {
            System.out.println("[业务校验] 查询失败：id 不能为空");
            return null;
        }
        return studentDao.selectById(id);
    }

    @Override
    public int add(Student student) {
        if (!validate(student, false)) {
            return 0;
        }
        // 默认值处理
        if (isBlank(student.getSex())) {
            student.setSex("1");
        }
        if (isBlank(student.getStatus())) {
            student.setStatus("1");
        }
        if (isBlank(student.getCreateBy())) {
            student.setCreateBy("admin");
        }
        if (isBlank(student.getCreateTime())) {
            student.setCreateTime(LocalDate.now().toString());
        }
        return studentDao.insert(student);
    }

    @Override
    public int update(Student student) {
        if (student == null || student.getId() == null) {
            System.out.println("[业务校验] 修改失败：必须携带已存在的主键 id");
            return 0;
        }
        if (!validate(student, true)) {
            return 0;
        }
        if (isBlank(student.getCreateTime())) {
            student.setCreateTime(LocalDate.now().toString());
        }
        return studentDao.update(student);
    }

    @Override
    public int delete(Integer id) {
        if (id == null) {
            System.out.println("[业务校验] 删除失败：id 不能为空");
            return 0;
        }
        return studentDao.delete(id);
    }

    /**
     * 业务校验。
     *
     * @param student     待校验对象
     * @param isUpdate    true 表示修改场景（学号、姓名允许为空，表示不修改该项）
     * @return 校验通过返回 true
     */
    private boolean validate(Student student, boolean isUpdate) {
        if (student == null) {
            System.out.println("[业务校验] 参数不能为 null");
            return false;
        }
        if (!isUpdate) {
            if (isBlank(student.getStudentId())) {
                System.out.println("[业务校验] 新增失败：学号不能为空");
                return false;
            }
            if (isBlank(student.getName())) {
                System.out.println("[业务校验] 新增失败：姓名不能为空");
                return false;
            }
        }
        if (student.getStudentId() != null && student.getStudentId().length() > 16) {
            System.out.println("[业务校验] 学号长度不能超过 16 位");
            return false;
        }
        if (student.getName() != null && student.getName().length() > 20) {
            System.out.println("[业务校验] 姓名长度不能超过 20 个字符");
            return false;
        }
        if (!isBlank(student.getSex()) && !SEX_SET.contains(student.getSex())) {
            System.out.println("[业务校验] 性别取值非法，只能是 1-男 / 0-女 / 9-未知");
            return false;
        }
        if (!isBlank(student.getStatus()) && !STATUS_SET.contains(student.getStatus())) {
            System.out.println("[业务校验] 状态取值非法，只能是 0-毕业 / 1-正常 / 2-休学 / 3-开除");
            return false;
        }
        if (!isBlank(student.getTimeofEnrollment())
                && !DATE_PATTERN.matcher(student.getTimeofEnrollment()).matches()) {
            System.out.println("[业务校验] 入学时间格式应为 yyyy-MM-dd");
            return false;
        }
        return true;
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
