package usts.tp.cs2026.service;

import java.util.List;

/**
 * Service（业务逻辑层）的抽象接口，定义业务层的基本操作。
 *
 * <p>业务层对外提供与 Dao 层同名但语义更完整的操作：界面层只依赖本接口，
 * 不直接接触 Dao 层，从而实现层与层之间的解耦。</p>
 *
 * @param <T>   实体对象类型
 * @param <ID>  主键 id 类型
 * @param <Key> 数据查询条件对象类型
 */
public interface IBaseService<T, ID, Key> {

    /** 按查询条件对象查询，返回满足条件的实体列表 */
    public List<T> query(Key key);

    /** 按主键查询单个实体，不存在时返回 null */
    public T queryById(ID id);

    /**
     * 按主键查询单个实体（别名方法），不存在时返回 null。
     * <p>等价于 {@link #queryById(Object)}，兼容示例文档中的命名。</p>
     */
    public default T findById(ID id) {
        return queryById(id);
    }

    /** 查询全部实体 */
    public List<T> queryAll();

    /** 新增一条记录，返回受影响的行数（成功 1，失败 0） */
    public int add(T obj);

    /** 按主键删除一条记录，返回受影响的行数（成功 1，失败 0） */
    public int delete(ID id);

    /** 修改一条记录，返回受影响的行数（成功 1，失败 0） */
    public int update(T obj);
}
