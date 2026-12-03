package usts.tp.cs2026.dao;

import usts.tp.cs2026.entity.Student;

/**
 * 学生 Dao 接口，在通用 {@link IBaseDao} 的基础上补充学生特有的数据访问操作。
 *
 * <p>泛型约定：实体对象为 {@link Student}，主键为 {@link Integer}，查询条件对象也为 {@link Student}。</p>
 */
public interface IStudentDao extends IBaseDao<Student, Integer, Student> {

    /**
     * 学生登录校验。
     *
     * <p>本示例中 Student 实体没有口令字段，因此约定：</p>
     * <ul>
     *   <li>“用户名”即学号（studentid）；</li>
     *   <li>“口令”即 status，仅当 status 等于 "1"（在读）时允许登录。</li>
     * </ul>
     *
     * @param student 携带登录信息（studentid、status）的 Student 对象
     * @return 学号存在且状态为“在读”时返回内存中的完整学生记录，否则返回 null
     */
    public Student login(Student student);
}
