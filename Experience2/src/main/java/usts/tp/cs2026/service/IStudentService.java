package usts.tp.cs2026.service;

import usts.tp.cs2026.entity.Student;

import java.util.List;

/**
 * 学生信息的业务逻辑层接口（Service 层）。
 */
public interface IStudentService {

    /** 多条件组合查询 */
    List<Student> select(Student key);

    /** 按主键 id 查询 */
    Student selectById(Integer id);

    /** 按学号查询 */
    Student selectByStudentId(String studentId);

    /** 新增 */
    int add(Student student);

    /** 修改 */
    int update(Student student);

    /** 删除 */
    int delete(Integer id);
}
