<%@ page contentType="text/html; charset=utf-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>个人信息 - SpringMVC</title>
    <style>
        body {
            font-family: "Microsoft YaHei", Arial, sans-serif;
            background: #f5f6f8;
            margin: 0;
            padding: 48px 16px;
            color: #222;
        }
        .card {
            max-width: 560px;
            margin: 0 auto;
            background: #fff;
            border: 1px solid #e3e5e8;
            border-radius: 10px;
            padding: 32px 36px;
        }
        h2 {
            margin: 0 0 6px;
            font-size: 20px;
            font-weight: 600;
        }
        .sub {
            margin: 0 0 24px;
            font-size: 13px;
            color: #888;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            font-size: 14px;
        }
        th, td {
            text-align: left;
            padding: 10px 0;
            border-bottom: 1px solid #eee;
            vertical-align: top;
        }
        th {
            width: 96px;
            color: #666;
            font-weight: normal;
        }
        .foot {
            margin-top: 24px;
            font-size: 12px;
            color: #aaa;
        }
    </style>
</head>
<body>
<div class="card">
    <h2>学生信息</h2>
    <p class="sub">SpringMVC 项目运行成功，以下数据由 Controller 写入 request 域后由 JSP 读取。</p>
    <table>
        <tr>
            <th>姓　　名</th>
            <td>${name}</td>
        </tr>
        <tr>
            <th>学　　号</th>
            <td>${studentNo}</td>
        </tr>
        <tr>
            <th>学　　院</th>
            <td>${college}</td>
        </tr>
        <tr>
            <th>系　　别</th>
            <td>${department}</td>
        </tr>
        <tr>
            <th>课　　程</th>
            <td>${course}</td>
        </tr>
        <tr>
            <th>实验内容</th>
            <td>${experiment}</td>
        </tr>
    </table>
    <p class="foot">index() is called —— 详见 IDEA 运行控制台</p>
</div>
</body>
</html>
