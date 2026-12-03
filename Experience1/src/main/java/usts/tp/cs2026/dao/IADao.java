package usts.tp.cs2026.dao;

import usts.tp.cs2026.entity.A;

import java.util.List;

/**
 * 数据访问层接口
 */
public interface IADao {

    int addA(A a);

    int deleteA(Integer id);

    int updateA(A a);

    A getAById(Integer id);

    List<A> getAllA();
}
