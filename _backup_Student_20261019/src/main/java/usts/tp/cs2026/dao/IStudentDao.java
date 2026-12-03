package usts.tp.cs2026.dao;

import usts.tp.cs2026.entity.Student;

import java.util.List;

/**
 * 学生数据访问层接口。
 *
 * <p>与实验指导中 {@code IADao} 的写法保持一致：查询条件用一个实体对象承载，
 * 非空字段作为等值（或模糊）条件组合查询。</p>
 */
public interface IStudentDao {

    /**
     * 按条件组合查询学生信息。
     *
     * @param key 查询条件对象；为 {@code null} 或字段全空表示查询全部
     * @return 学生列表（查不到返回空列表，不会返回 null）
     */
    List<Student> select(Student key);

    /**
     * 按主键查询单个学生。
     *
     * @param id 主键
     * @return 学生对象；不存在返回 {@code null}
     */
    Student selectById(Integer id);

    /**
     * 新增学生。
     *
     * @param student 待新增的学生（新增成功后 id 会被回填）
     * @return 受影响行数
     */
    int insert(Student student);

    /**
     * 按主键修改学生。
     *
     * @param student 携带主键的待修改对象（仅非空字段被更新）
     * @return 受影响行数
     */
    int update(Student student);

    /**
     * 按主键删除学生。
     *
     * @param id 主键
     * @return 受影响行数
     */
    int delete(Integer id);
}
