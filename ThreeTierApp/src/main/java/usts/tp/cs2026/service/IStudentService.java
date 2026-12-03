package usts.tp.cs2026.service;

import usts.tp.cs2026.entity.Student;

/**
 * 学生 Service 接口，用于处理对 {@link Student} 类对象的业务操作。
 *
 * <p>泛型约定：实体对象为 {@link Student}，主键为 {@link Integer}，查询条件对象也为 {@link Student}。</p>
 */
public interface IStudentService extends IBaseService<Student, Integer, Student> {

    /** 学生登录 */
    public Student login(Student student);
}
