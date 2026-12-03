package usts.tp.cs2026.service.impl;

import usts.tp.cs2026.dao.IADao;
import usts.tp.cs2026.dao.impl.ADaoImpl;
import usts.tp.cs2026.entity.A;
import usts.tp.cs2026.service.IAService;

import java.util.List;

/**
 * 业务逻辑层实现类：调用 DAO 层完成业务（当前业务就是简单透传）
 */
public class AServiceImpl implements IAService {

    private final IADao aDao = new ADaoImpl();

    @Override
    public int addA(A a) {
        return aDao.addA(a);
    }

    @Override
    public int deleteA(Integer id) {
        return aDao.deleteA(id);
    }

    @Override
    public int updateA(A a) {
        return aDao.updateA(a);
    }

    @Override
    public A getAById(Integer id) {
        return aDao.getAById(id);
    }

    @Override
    public List<A> getAllA() {
        return aDao.getAllA();
    }
}
