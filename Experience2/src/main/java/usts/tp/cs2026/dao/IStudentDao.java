package usts.tp.cs2026.dao;

import usts.tp.cs2026.entity.Student;

import java.util.List;

/**
 * 学生信息的数据访问层接口（Dao 层）。
 *
 * <p>{@code select(Student key)} 为多条件组合查询：入参对象的哪些字段有值，就按哪些字段过滤；
 * 全部为空时等价于查询全部。学号与姓名支持模糊匹配。</p>
 */
public interface IStudentDao {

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
