package usts.tp.cs2026.entity;

import com.alibaba.fastjson2.JSON;

/**
 * 实体类 A，对应数据库表 t_a。
 *
 * <p>字段：id、name。重写 {@link #toString()} 输出 JSON，
 * 以满足实验要求「查询结果要求使用 JSON 格式数据输出」。</p>
 */
public class A {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private String name;

    public A() {
    }

    public A(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
