package usts.tp.cs2026.dao;

import usts.tp.cs2026.entity.A;

import java.util.List;

/**
 * 数据访问层接口（Dao 层）。
 *
 * <p>命名按实验指导：待处理实体为 A 时，Dao 层接口为 IADao，
 * 实现类为 {@link usts.tp.cs2026.dao.impl.ADaoImpl}。</p>
 *
 * <p>{@code select(A key)} 为多条件组合查询：入参对象的哪些字段有值，就按哪些字段过滤；
 * 全部为空时等价于查询全部。</p>
 */
public interface IADao {

    /** 多条件组合查询 */
    List<A> select(A key);

    /** 按主键 id 查询 */
    A selectById(Integer id);

    /** 新增 */
    int add(A a);

    /** 修改 */
    int update(A a);

    /** 删除 */
    int delete(Integer id);
}
