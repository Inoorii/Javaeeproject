package usts.tp.cs2026.entity;

/**
 * 实体类 A，对应数据库表 a
 * 字段：id、name（如实验要求其他字段，在此对应修改即可）
 */
public class A {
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
        return "A{id=" + id + ", name='" + name + "'}";
    }
}
