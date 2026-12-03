package usts.tp.cs2026.entity;

/**
 * 实体层：学生基础信息实体类（Student）。
 *
 * <p>对应数据库/内存数据表中的一条学生记录，字段与作业要求一一对应：</p>
 * <table border="1">
 *   <caption>字段说明</caption>
 *   <tr><th>字段</th><th>类型</th><th>含义</th><th>示例</th></tr>
 *   <tr><td>id</td><td>Integer</td><td>主键，唯一标识一条记录</td><td>201</td></tr>
 *   <tr><td>studentid</td><td>String</td><td>学号</td><td>20230101</td></tr>
 *   <tr><td>name</td><td>String</td><td>姓名</td><td>张华</td></tr>
 *   <tr><td>major</td><td>String</td><td>专业（专业代码）</td><td>1001</td></tr>
 *   <tr><td>sex</td><td>String</td><td>性别（"1"男 / "0"女）</td><td>1</td></tr>
 *   <tr><td>school</td><td>String</td><td>所在学院（学院代码）</td><td>101</td></tr>
 *   <tr><td>timeofEnrollment</td><td>String</td><td>入学日期（yyyy-MM-dd）</td><td>2020-09-01</td></tr>
 *   <tr><td>image_url</td><td>String</td><td>个人照片路径</td><td>{@code d:/upload/20260909123464.jpg}</td></tr>
 *   <tr><td>status</td><td>String</td><td>状态（"1"在读 / "0"离校）</td><td>1</td></tr>
 * </table>
 *
 * <p>本类只负责“承载数据”，不包含任何业务逻辑与数据库访问代码，
 * 以保证实体层与其他层的低耦合。</p>
 */
public class Student {

    /** 状态常量：1 —— 在读 / 有效 */
    public static final String STATUS_ACTIVE = "1";

    /** 状态常量：0 —— 离校 / 停用 */
    public static final String STATUS_INACTIVE = "0";

    /** 性别常量：1 —— 男 */
    public static final String SEX_MALE = "1";

    /** 性别常量：0 —— 女 */
    public static final String SEX_FEMALE = "0";

    /** 主键 id，唯一标识一条学生记录 */
    private Integer id;

    /** 学号 */
    private String studentid;

    /** 姓名 */
    private String name;

    /** 专业 */
    private String major;

    /** 性别："1" 表示男，"0" 表示女 */
    private String sex;

    /** 所在学院 */
    private String school;

    /** 入学日期，格式 yyyy-MM-dd */
    private String timeofEnrollment;

    /** 个人照片的存储路径（文件路径或 URL） */
    private String image_url;

    /** 状态："1" 在读，"0" 离校 */
    private String status;

    /** 无参构造方法：供界面层“先创建空对象、再逐项赋值”使用 */
    public Student() {
    }

    /**
     * 全部字段的构造方法。
     *
     * @param id                 主键 id
     * @param studentid          学号
     * @param name               姓名
     * @param major              专业
     * @param sex                性别（"1"男 / "0"女）
     * @param school             所在学院
     * @param timeofEnrollment   入学日期（yyyy-MM-dd）
     * @param image_url          个人照片路径
     * @param status             状态（"1"在读 / "0"离校）
     */
    public Student(Integer id, String studentid, String name, String major, String sex,
                   String school, String timeofEnrollment, String image_url, String status) {
        this.id = id;
        this.studentid = studentid;
        this.name = name;
        this.major = major;
        this.sex = sex;
        this.school = school;
        this.timeofEnrollment = timeofEnrollment;
        this.image_url = image_url;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStudentid() {
        return studentid;
    }

    public void setStudentid(String studentid) {
        this.studentid = studentid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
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

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /** 性别中文描述，仅供界面层显示使用 */
    public String getSexText() {
        return SEX_MALE.equals(sex) ? "男" : (SEX_FEMALE.equals(sex) ? "女" : "未知");
    }

    /** 状态中文描述，仅供界面层显示使用 */
    public String getStatusText() {
        return STATUS_ACTIVE.equals(status) ? "在读" : (STATUS_INACTIVE.equals(status) ? "离校" : "未知");
    }

    /**
     * 输出为 JSON 文本，字段顺序与作业示例数据一致，便于直接对照检查。
     */
    public String toJson() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"id\": ").append(id == null ? "null" : "\"" + id + "\"").append(",\n");
        sb.append("  \"studentid\": ").append(quote(studentid)).append(",\n");
        sb.append("  \"name\": ").append(quote(name)).append(",\n");
        sb.append("  \"major\": ").append(quote(major)).append(",\n");
        sb.append("  \"sex\": ").append(quote(sex)).append(",\n");
        sb.append("  \"school\": ").append(quote(school)).append(",\n");
        sb.append("  \"timeofEnrollment\": ").append(quote(timeofEnrollment)).append(",\n");
        sb.append("  \"image_url\": ").append(quote(image_url)).append(",\n");
        sb.append("  \"status\": ").append(quote(status)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /** 把字符串包装为 JSON 字符串字面量，并转义反斜杠、双引号等特殊字符 */
    private static String quote(String value) {
        if (value == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '\\':
                    sb.append("\\\\");
                    break;
                case '"':
                    sb.append("\\\"");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\t':
                    sb.append("\\t");
                    break;
                default:
                    sb.append(c);
            }
        }
        return sb.append('"').toString();
    }

    @Override
    public String toString() {
        return "Student{id=" + id
                + ", studentid='" + studentid + '\''
                + ", name='" + name + '\''
                + ", major='" + major + '\''
                + ", sex='" + sex + '\''
                + ", school='" + school + '\''
                + ", timeofEnrollment='" + timeofEnrollment + '\''
                + ", image_url='" + image_url + '\''
                + ", status='" + status + '\''
                + '}';
    }
}
