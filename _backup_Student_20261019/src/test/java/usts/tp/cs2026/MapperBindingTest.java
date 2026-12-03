package usts.tp.cs2026;

import org.apache.ibatis.session.SqlSessionFactory;
import org.junit.Test;
import usts.tp.cs2026.mapper.AMapper;
import usts.tp.cs2026.mapper.StudentMapper;
import usts.tp.cs2026.utils.MyBatisUtils;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * MyBatis 配置与 Mapper 绑定校验（不需要连接数据库）。
 *
 * <p>覆盖两类最容易出错的问题：</p>
 * <ol>
 *   <li>Mapper 接口的方法在映射文件里没有同名语句 —— 运行时会抛
 *       {@code BindingException}（实验指导示例中 selectById / findById 名字不一致就是这个问题）；</li>
 *   <li>映射文件语法错误、resultMap 引用不到 —— 构建 SqlSessionFactory 时就会失败。</li>
 * </ol>
 */
public class MapperBindingTest {

    @Test
    public void studentMapperMethodsAreBound() {
        assertAllMethodsBound(StudentMapper.class);
    }

    @Test
    public void aMapperMethodsAreBound() {
        assertAllMethodsBound(AMapper.class);
    }

    /**
     * 校验 Mapper 接口中每个方法在 Configuration 中都有对应的已解析语句。
     */
    private void assertAllMethodsBound(Class<?> mapperClass) {
        SqlSessionFactory factory = MyBatisUtils.getSqlSessionFactory();
        assertNotNull("SqlSessionFactory 初始化失败", factory);

        List<String> missing = new ArrayList<>();
        for (Method method : mapperClass.getMethods()) {
            if (method.getDeclaringClass() == Object.class
                    || method.isDefault()
                    || Modifier.isStatic(method.getModifiers())
                    || method.isBridge()) {
                continue;
            }
            String statementId = mapperClass.getName() + "." + method.getName();
            if (!factory.getConfiguration().hasStatement(statementId, true)) {
                missing.add(statementId);
            } else {
                assertNotNull("语句 " + statementId + " 未解析出 SQL",
                        factory.getConfiguration().getMappedStatement(statementId).getSqlSource());
            }
        }
        assertTrue("以下 Mapper 方法在映射文件中找不到对应语句：" + missing, missing.isEmpty());
    }
}
