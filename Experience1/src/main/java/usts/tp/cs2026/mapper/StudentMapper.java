package usts.tp.cs2026.mapper;

import usts.tp.cs2026.dao.IStudentDao;

/**
 * MyBatis Mapper 接口。
 *
 * <p>与实验指导一致：Mapper 接口直接继承 DAO 接口，因此 MyBatis 为
 * {@code StudentMapper} 生成的代理对象同时也是一个 {@link IStudentDao}，
 * 可以直接注入到 Service 层中使用。</p>
 *
 * <p><b>注意：</b>本接口中每个方法名都必须在 {@code resources/mapper/StudentMapper.xml}
 * 中有同名 {@code <select|insert|update|delete id="...">}，否则调用时会抛
 * {@code org.apache.ibatis.binding.BindingException}。</p>
 */
public interface StudentMapper extends IStudentDao {
}
