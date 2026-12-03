<%@ page contentType="text/html; charset=utf-8" %>
<html>
<head>
    <title>Test</title>
</head>
<body>
    <a href="./selectUser?id=201&name=张华">点我查询测试</a><br>
<hr>
    <form action="./selectUser" method="post">
        ID<input type="text" name="id"/><br>
        Name<input type="text" name="name"/> <br>
        Password<input type="password" name="password" /><br>
        <input type="submit" value="提交">
    </form>
<hr>
    <h2>Test 2</h2>
    <a href="./selectUser2?id=201&name=张华">点我查询测试</a><br>
<hr>
    <form action="./selectUser2" method="post">
        ID<input type="text" name="id"/><br>
        Name<input type="text" name="name"/> <br>
        Password<input type="password" name="password" /><br>
        <input type="submit" value="提交">
    </form>
</body>
</html>
