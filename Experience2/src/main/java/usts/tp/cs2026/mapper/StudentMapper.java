package usts.tp.cs2026.mapper;

import org.springframework.stereotype.Repository;
import usts.tp.cs2026.dao.IStudentDao;

/**
 * Mapper 接口：继承 Dao 层接口 {@link IStudentDao}。
 *
 * <p>方法实现由 resources/mapper/StudentMapper.xml 中的同名语句绑定。</p>
 *
 * <p>实验二：{@code @Repository("studentDao")} 把它标注为 Dao 层 Bean，Bean 名为 studentDao；
 * 由 MapperScannerConfigurer 扫描后生成代理实现并注册进 Spring 容器，
 * Service 层用 {@code @Autowired} 按类型注入即可。</p>
 */
@Repository("studentDao")
public interface StudentMapper extends IStudentDao {
}
