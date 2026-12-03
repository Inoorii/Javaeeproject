package usts.tp.cs2026.dao;

import org.springframework.stereotype.Repository;
import usts.tp.cs2026.entity.PageResult;
import usts.tp.cs2026.entity.User;
import usts.tp.cs2026.entity.UserQuery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class UserDao {

    private final List<User> users = Collections.synchronizedList(new ArrayList<User>());

    private final AtomicInteger idGenerator = new AtomicInteger(100);

    public UserDao() {
        users.add(create(101, "张三", "zhangsan", "123456", "1"));
        users.add(create(102, "李四", "lisi", "123456", "0"));
        users.add(create(103, "王五", "wangwu", "123456", "1"));
        users.add(create(104, "赵六", "zhaoliu", "123456", "0"));
        users.add(create(105, "张三丰", "zhangsanfeng", "123456", "1"));
    }

    private User create(int id, String realname, String name, String password, String sex) {
        User user = new User();
        user.setId(id);
        user.setRealname(realname);
        user.setName(name);
        user.setPassword(password);
        user.setSex(sex);
        idGenerator.set(Math.max(idGenerator.get(), id));
        return user;
    }

    public User findDefault() {
        return users.isEmpty() ? null : users.get(0);
    }

    public User findById(int id) {
        synchronized (users) {
            for (User user : users) {
                if (user.getId() == id) {
                    return user;
                }
            }
        }
        return null;
    }

    public User add(User user) {
        user.setId(idGenerator.incrementAndGet());
        users.add(user);
        return user;
    }

    public boolean update(User user) {
        synchronized (users) {
            for (int i = 0; i < users.size(); i++) {
                if (users.get(i).getId() == user.getId()) {
                    users.set(i, user);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean delete(int id) {
        synchronized (users) {
            return users.removeIf(user -> user.getId() == id);
        }
    }

    public PageResult<User> query(UserQuery query) {
        String name = query.getName();
        String sex = query.getSex();

        List<User> matched = new ArrayList<User>();
        synchronized (users) {
            for (User user : users) {
                boolean hitName = name == null || name.trim().isEmpty()
                        || (user.getName() != null && user.getName().contains(name))
                        || (user.getRealname() != null && user.getRealname().contains(name));
                boolean hitSex = sex == null || sex.trim().isEmpty() || sex.equals(user.getSex());
                if (hitName && hitSex) {
                    matched.add(user);
                }
            }
        }

        int pageNum = Math.max(query.getPageNum(), 1);
        int pageSize = Math.max(query.getPageSize(), 1);
        int from = (pageNum - 1) * pageSize;
        int to = Math.min(from + pageSize, matched.size());

        List<User> page = from >= matched.size()
                ? new ArrayList<User>()
                : new ArrayList<User>(matched.subList(from, to));

        return new PageResult<User>(matched.size(), page);
    }
}
