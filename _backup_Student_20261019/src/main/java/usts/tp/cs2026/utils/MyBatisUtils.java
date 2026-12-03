package usts.tp.cs2026.utils;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;

/**
 * MyBatis 工具类：单例 SqlSessionFactory，统一获取/释放 SqlSession
 */
public class MyBatisUtils {

    private static final SqlSessionFactory sqlSessionFactory;

    static {
        try {
            String resource = "mybatis-config.xml";
            InputStream inputStream = Resources.getResourceAsStream(resource);
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        } catch (IOException e) {
            throw new ExceptionInInitializerError("初始化 MyBatis 失败: " + e.getMessage());
        }
    }

    private MyBatisUtils() {
    }

    /**
     * 获取一个新的 SqlSession（调用方用完需关闭，建议 try-with-resources）
     */
    public static SqlSession getSqlSession() {
        return sqlSessionFactory.openSession();
    }

    /**
     * 获取 SqlSessionFactory 单例。
     *
     * <p>供需要直接访问 MyBatis 配置对象的场景使用（例如校验 Mapper 方法
     * 与映射文件中语句 id 的对应关系）。</p>
     */
    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }
}
