package usts.tp.cs2026.mapper;

import org.springframework.stereotype.Repository;
import usts.tp.cs2026.dao.IADao;

/**
 * Mapper 接口：继承 Dao 层接口 {@link IADao}。
 *
 * <p>方法本身不写实现，由 resources/mapper/AMapper.xml 中的同名语句绑定。
 * MyBatis 会依据 namespace 为它生成代理对象，该代理对象既是一个 Mapper，也是一个 IADao。</p>
 *
 * <p>实验二：{@code @Repository("aDao")} 把它标注为 Dao 层 Bean，Bean 名为 aDao；
 * applicationContext.xml 中的 MapperScannerConfigurer 扫描到本接口后，
 * 会生成代理实现并以 aDao 为名注册进 Spring 容器，不再需要手工 new ADaoImpl()。</p>
 */
@Repository("aDao")
public interface AMapper extends IADao {
}
