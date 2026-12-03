package usts.tp.cs2026.mapper;

import usts.tp.cs2026.entity.A;

import java.util.List;

/**
 * Mapper 接口，与 resources/mapper/AMapper.xml 中的 namespace 一一对应
 */
public interface AMapper {

    int insert(A a);

    int deleteById(Integer id);

    int update(A a);

    A selectById(Integer id);

    List<A> selectAll();
}
