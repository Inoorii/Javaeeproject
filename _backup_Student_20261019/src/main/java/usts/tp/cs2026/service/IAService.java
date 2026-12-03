package usts.tp.cs2026.service;

import usts.tp.cs2026.entity.A;

import java.util.List;

/**
 * 业务逻辑层接口
 */
public interface IAService {

    int addA(A a);

    int deleteA(Integer id);

    int updateA(A a);

    A getAById(Integer id);

    List<A> getAllA();
}
