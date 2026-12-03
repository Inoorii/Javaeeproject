package usts.tp.cs2026.entity;

import com.alibaba.fastjson2.JSON;

import java.io.Serializable;

/**
 * 学生信息实体类，对应数据库表 t_student。
 *
 * <p>字段与 t_student 的列一一对应；重写 {@link #toString()} 输出 JSON，
 * 以满足实验要求「查询结果要求使用 JSON 格式数据输出」。</p>
 *
 * @see <a href="file:sql/studentinfo.sql">建表脚本 sql/studentinfo.sql</a>
 */
public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    /** id（主键，自增） */
    private Integer id;

    /** 学号 student_id */
    private String studentId;

    /** 学生姓名 name */
    private String name;

    /** 性别 sex：1-男，0-女，9-未知 */
    private String sex;

    /** 专业（编码）major */
    private String major;

    /** 所在学院（编码）school */
    private String school;

    /** 入学时间 timeofEnrollment（yyyy-MM-dd） */
    private String timeofEnrollment;

    /** 状态 status：0-毕业，1-正常，2-休学，3-开除 */
    private String status;

    /** 创建者 create_by */
    private String createBy;

    /** 创建或修改日期 create_time（yyyy-MM-dd） */
    private String createTime;

    public Student() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public String getTimeofEnrollment() {
        return timeofEnrollment;
    }

    public void setTimeofEnrollment(String timeofEnrollment) {
        this.timeofEnrollment = timeofEnrollment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    /**
     * 以 JSON 格式输出本对象（实验要求：查询结果用 JSON 输出）。
     */
    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
