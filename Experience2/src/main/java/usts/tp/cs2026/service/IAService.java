package usts.tp.cs2026.service;

import usts.tp.cs2026.entity.A;

import java.util.List;

/**
 * 业务逻辑层接口（Service 层）。
 *
 * <p>命名按实验指导：实体 A 对应 IAService，实现类为
 * {@link usts.tp.cs2026.service.impl.AServiceImpl}。</p>
 */
public interface IAService {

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
