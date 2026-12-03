package usts.tp.cs2026;

import org.apache.ibatis.session.SqlSessionFactory;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import usts.tp.cs2026.mapper.AMapper;
import usts.tp.cs2026.mapper.StudentMapper;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Spring + MyBatis 整合配置校验。
 *
 * <p>覆盖三类最容易出错的问题：</p>
 * <ol>
 *   <li>Spring 容器能否正常启动（数据源、SqlSessionFactory、Mapper 扫描器配置是否正确）；</li>
 *   <li>Mapper 接口的方法在映射文件里有没有同名语句 —— 否则运行时抛 BindingException；</li>
 *   <li>Service 层 Bean 里的 Dao 是否被成功注入（@Autowired 是否生效）。</li>
 * </ol>
 *
 * <p>实验二：SqlSessionFactory 由 Spring 容器的 {@code sqlSessionFactory} Bean 提供，
 * 不再使用 MyBatisUtils 手工构建。</p>
 */
class MapperBindingTest {

    private static ApplicationContext ctx;
    private static SqlSessionFactory factory;

    /** 懒加载 Spring 容器，多个测试方法共用一次 */
    private static synchronized ApplicationContext context() {
        if (ctx == null) {
            ctx = new ClassPathXmlApplicationContext("classpath:applicationContext.xml");
        }
        return ctx;
    }

    private static synchronized SqlSessionFactory sqlSessionFactory() {
        if (factory == null) {
            factory = context().getBean("sqlSessionFactory", SqlSessionFactory.class);
        }
        return factory;
    }

    @Test
    void springContextStartsAndBeansExist() {
        assertNotNull(context().getBean("dataSource"), "dataSource Bean 未创建");
        assertNotNull(sqlSessionFactory(), "sqlSessionFactory Bean 未创建");
        assertNotNull(context().getBean("aDao"), "Dao 层 Bean aDao 未创建（Mapper 扫描失败？）");
        assertNotNull(context().getBean("studentDao"), "Dao 层 Bean studentDao 未创建（Mapper 扫描失败？）");
        assertNotNull(context().getBean("aService"), "Service 层 Bean aService 未创建");
        assertNotNull(context().getBean("studentService"), "Service 层 Bean studentService 未创建");
    }

    @Test
    void aMapperMethodsAreBound() {
        assertAllMethodsBound(AMapper.class);
    }

    @Test
    void studentMapperMethodsAreBound() {
        assertAllMethodsBound(StudentMapper.class);
    }

    private void assertAllMethodsBound(Class<?> mapperInterface) {
        SqlSessionFactory f = sqlSessionFactory();
        assertNotNull(f, "SqlSessionFactory 初始化失败");

        List<String> missing = new ArrayList<>();
        for (Method method : mapperInterface.getMethods()) {
            if (method.getDeclaringClass() == Object.class
                    || method.isDefault()
                    || Modifier.isStatic(method.getModifiers())
                    || method.isBridge()) {
                continue;
            }
            String statementId = mapperInterface.getName() + "." + method.getName();
            if (!f.getConfiguration().hasStatement(statementId, true)) {
                missing.add(statementId);
            } else {
                assertNotNull(f.getConfiguration().getMappedStatement(statementId).getSqlSource(),
                        "语句 " + statementId + " 未解析出 SQL");
            }
        }
        assertTrue(missing.isEmpty(), "以下 Mapper 方法在映射文件中找不到对应语句：" + missing);
    }
}
