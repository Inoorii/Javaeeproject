package usts.tp.cs2026.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import usts.tp.cs2026.dao.IADao;
import usts.tp.cs2026.entity.A;
import usts.tp.cs2026.service.IAService;

import java.util.List;

/**
 * 业务逻辑层实现类：调用 Dao 层完成业务（当前业务是直接透传）。
 *
 * <p>实验二：{@code @Service("aService")} 标注为 Service 层 Bean，
 * Dao 由 Spring 容器用 {@code @Autowired} 自动注入——注入的是
 * MapperScannerConfigurer 为 AMapper 生成的代理对象（Bean 名 aDao）。</p>
 */
@Service("aService")
public class AServiceImpl implements IAService {

    /**
     * 自动注入，被注入 Bean 为 aDao，与当前类的属性名 aDao 同名。
     */
    @Autowired
    private IADao aDao;

    /** 保留 setter，便于用 XML 或单元测试手工替换实现 */
    public void setADao(IADao aDao) {
        this.aDao = aDao;
    }

    @Override
    public List<A> select(A key) {
        return aDao.select(key);
    }

    @Override
    public A selectById(Integer id) {
        return aDao.selectById(id);
    }

    @Override
    public int add(A a) {
        return aDao.add(a);
    }

    @Override
    public int update(A a) {
        return aDao.update(a);
    }

    @Override
    public int delete(Integer id) {
        return aDao.delete(id);
    }
}
