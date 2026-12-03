package usts.tp.cs2026.service;

import usts.tp.cs2026.entity.Student;

import java.util.List;

/**
 * 学生业务逻辑层接口。
 *
 * <p>方法名与 DAO 层刻意区分：DAO 用 {@code insert}，对外业务用 {@code add}，
 * 便于在实现类中加入业务校验（学号非空、性别取值合法等）。</p>
 */
public interface IStudentService {

    /**
     * 多条件组合查询。
     *
     * @param key 查询条件；为 null 表示查询全部
     * @return 学生列表
     */
    List<Student> select(Student key);

    /**
     * 按主键查询。
     *
     * @param id 主键
     * @return 学生对象，不存在返回 null
     */
    Student selectById(Integer id);

    /**
     * 新增学生（含业务校验）。
     *
     * @param student 待新增学生
     * @return 受影响行数；校验不通过返回 0
     */
    int add(Student student);

    /**
     * 修改学生（含业务校验）。
     *
     * @param student 携带主键的待修改学生
     * @return 受影响行数；校验不通过返回 0
     */
    int update(Student student);

    /**
     * 按主键删除。
     *
     * @param id 主键
     * @return 受影响行数
     */
    int delete(Integer id);
}
