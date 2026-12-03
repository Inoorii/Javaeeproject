package usts.tp.cs2026.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import usts.tp.cs2026.entity.User;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Controller
public class HelloWorldController {

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String index(HttpServletRequest request, HttpServletResponse response) {
        //处理代码写在此处。调用Model。
        request.setAttribute("name", "吴浩言");
        request.setAttribute("studentNo", "2430107115");
        request.setAttribute("college", "电子与信息工程学院");
        request.setAttribute("department", "计算机工程系");
        request.setAttribute("course", "Java EE开发技术基础");
        request.setAttribute("experiment", "Maven及SpringMVC项目构建");
        System.out.println("index() is called.");
        return "index";
    }

    @RequestMapping("/selectUser")
    public String selectById(HttpServletRequest request) {
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        System.out.println("ID= " + id);
        System.out.println("Name= " + name);
        return "success";
    }

    // 绑定到POJO类
    @RequestMapping("/selectUser2")
    public String selectById2(User user) {
        int id = user.getId();
        String name = user.getName();
        String password = user.getPassword();
        System.out.println("ID= " + id);
        System.out.println("Name= " + name);
        System.out.println("Password= " + password);
        return "success";
    }
}
