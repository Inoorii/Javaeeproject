package usts.tp.cs2026.dao;

import java.util.List;

/**
 * Dao（数据访问层）的抽象接口，定义持久层的基本操作：增、删、改、查。
 *
 * <p>本接口与具体实体无关，通过泛型支持任意实体对象，
 * 从而保证数据访问层的可复用性与可替换性（内存 List、关系数据库、文件均可作为其实现）。</p>
 *
 * @param <T>   泛型处理的实体对象
 * @param <ID>  表或实体对象的 id（主键）类型
 * @param <Key> 数据查询条件对象
 */
public interface IBaseDao<T, ID, Key> {

    /** 按查询条件对象查询，返回满足条件的实体列表 */
    public List<T> query(Key key);

    /** 按主键查询单个实体，不存在时返回 null */
    public T queryById(ID id);

    /**
     * 按主键查询单个实体（别名方法），不存在时返回 null。
     *
     * <p>等价于 {@link #queryById(Object)}，仅为兼容示例文档中使用的命名，
     * 默认实现直接委托给 queryById，因此子类只需实现 queryById 即可。</p>
     */
    public default T findById(ID id) {
        return queryById(id);
    }

    /** 查询全部实体 */
    public List<T> queryAll();

    /** 新增一条记录，返回受影响的行数（成功 1，失败 0） */
    public int insert(T obj);

    /** 按主键删除一条记录，返回受影响的行数（成功 1，失败 0） */
    public int delete(ID id);

    /** 修改一条记录，返回受影响的行数（成功 1，失败 0） */
    public int update(T obj);
}
