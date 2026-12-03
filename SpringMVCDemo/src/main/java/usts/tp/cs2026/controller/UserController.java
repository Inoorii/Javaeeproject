package usts.tp.cs2026.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import usts.tp.cs2026.dao.UserDao;
import usts.tp.cs2026.entity.PageResult;
import usts.tp.cs2026.entity.User;
import usts.tp.cs2026.entity.UserQuery;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserDao userDao;

    @GetMapping("/")
    public User getDefault() {
        return userDao.findDefault();
    }

    @PostMapping("/add")
    public User add(@RequestBody User user) {
        return userDao.add(user);
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody User user) {
        Map<String, Object> result = new HashMap<String, Object>();
        result.put("success", userDao.update(user));
        result.put("user", user);
        return result;
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable int id) {
        Map<String, Object> result = new HashMap<String, Object>();
        result.put("success", userDao.delete(id));
        result.put("id", id);
        return result;
    }

    @PostMapping("/find")
    public PageResult<User> find(@RequestBody UserQuery query) {
        return userDao.query(query);
    }
}
