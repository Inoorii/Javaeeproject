package usts.tp.cs2026.entity;

public class User {

    /** id */
    private int id;

    /** 真实用户名 */
    private String realname;

    /** 用户名 */
    private String name;

    /** 密码 */
    private String password;

    /** 性别 1-男 0-女 */
    private String sex;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRealname() {
        return realname;
    }

    public void setRealname(String realname) {
        this.realname = realname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }
}
