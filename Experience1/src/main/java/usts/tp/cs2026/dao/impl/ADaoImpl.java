package usts.tp.cs2026.dao.impl;

import org.apache.ibatis.session.SqlSession;
import usts.tp.cs2026.dao.IADao;
import usts.tp.cs2026.entity.A;
import usts.tp.cs2026.mapper.AMapper;
import usts.tp.cs2026.utils.MyBatisUtils;

import java.util.List;

/**
 * 数据访问层实现类：通过 MyBatis 的 Mapper 代理操作数据库
 */
public class ADaoImpl implements IADao {

    @Override
    public int addA(A a) {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            AMapper mapper = session.getMapper(AMapper.class);
            int rows = mapper.insert(a);
            session.commit();
            return rows;
        }
    }

    @Override
    public int deleteA(Integer id) {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            AMapper mapper = session.getMapper(AMapper.class);
            int rows = mapper.deleteById(id);
            session.commit();
            return rows;
        }
    }

    @Override
    public int updateA(A a) {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            AMapper mapper = session.getMapper(AMapper.class);
            int rows = mapper.update(a);
            session.commit();
            return rows;
        }
    }

    @Override
    public A getAById(Integer id) {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            AMapper mapper = session.getMapper(AMapper.class);
            return mapper.selectById(id);
        }
    }

    @Override
    public List<A> getAllA() {
        try (SqlSession session = MyBatisUtils.getSqlSession()) {
            AMapper mapper = session.getMapper(AMapper.class);
            return mapper.selectAll();
        }
    }
}
