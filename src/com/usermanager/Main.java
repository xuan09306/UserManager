package com.usermanager;

import com.usermanager.dao.UserDAO;
import com.usermanager.model.User;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static UserDAO userDAO = new UserDAO();

    public static void main(String[] args) {
        System.out.println("=== 用户管理系统（完整CRUD+分页）===");

        while (true) {
            showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": addUser(); break;
                case "2": deleteUser(); break;
                case "3": updateUser(); break;
                case "4": showAllUsers(); break;
                case "5": login(); break;
                case "6": showUserById(); break;
                case "7": showUsersByPage(); break;
                case "0":
                    System.out.println("谢谢使用，再见！");
                    return;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }

    // 显示菜单
    private static void showMenu() {
        System.out.println("\n============ 主菜单 ============");
        System.out.println("1. 添加用户");
        System.out.println("2. 删除用户");
        System.out.println("3. 修改用户");
        System.out.println("4. 查看所有用户");
        System.out.println("5. 用户登录");
        System.out.println("6. 根据ID查询用户");
        System.out.println("7. 分页查询用户");
        System.out.println("0. 退出系统");
        System.out.print("请选择操作：");
    }

    // 1. 添加用户
    private static void addUser() {
        System.out.println("\n--- 添加用户 ---");

        User user = new User();

        System.out.print("用户名：");
        user.setUsername(scanner.nextLine());

        System.out.print("密码：");
        user.setPassword(scanner.nextLine());

        System.out.print("邮箱：");
        user.setEmail(scanner.nextLine());

        System.out.print("年龄：");
        user.setAge(Integer.parseInt(scanner.nextLine()));

        System.out.print("性别（男/女/未知）：");
        user.setGender(scanner.nextLine());

        System.out.print("电话：");
        user.setPhone(scanner.nextLine());

        System.out.print("地址：");
        user.setAddress(scanner.nextLine());

        boolean success = userDAO.addUser(user);
        System.out.println(success ? "✅ 添加成功！" : "❌ 添加失败！");
    }

    // 2. 删除用户
    private static void deleteUser() {
        System.out.println("\n--- 删除用户 ---");

        System.out.print("请输入要删除的用户ID：");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("确定要删除吗？(y/n)：");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            boolean success = userDAO.deleteUser(id);
            System.out.println(success ? "✅ 删除成功！" : "❌ 删除失败，用户不存在！");
        } else {
            System.out.println("已取消删除");
        }
    }

    // 3. 修改用户
    private static void updateUser() {
        System.out.println("\n--- 修改用户信息 ---");

        System.out.print("请输入要修改的用户ID：");
        int id = Integer.parseInt(scanner.nextLine());

        User user = userDAO.getUserById(id);
        if (user == null) {
            System.out.println("❌ 用户不存在！");
            return;
        }

        System.out.println("当前信息：用户名=" + user.getUsername() + ", 邮箱=" + user.getEmail());
        System.out.println("请输入新信息（直接回车保持原值）：");

        System.out.print("新用户名：");
        String username = scanner.nextLine();
        if (!username.isEmpty()) user.setUsername(username);

        System.out.print("新邮箱：");
        String email = scanner.nextLine();
        if (!email.isEmpty()) user.setEmail(email);

        System.out.print("新年龄：");
        String ageStr = scanner.nextLine();
        if (!ageStr.isEmpty()) user.setAge(Integer.parseInt(ageStr));

        System.out.print("新性别：");
        String gender = scanner.nextLine();
        if (!gender.isEmpty()) user.setGender(gender);

        System.out.print("新电话：");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) user.setPhone(phone);

        System.out.print("新地址：");
        String address = scanner.nextLine();
        if (!address.isEmpty()) user.setAddress(address);

        boolean success = userDAO.updateUser(user);
        System.out.println(success ? "✅ 修改成功！" : "❌ 修改失败！");
    }

    // 4. 查看所有用户
    private static void showAllUsers() {
        System.out.println("\n--- 所有用户列表 ---");

        List<User> users = userDAO.getAllUsers();

        if (users.isEmpty()) {
            System.out.println("暂无用户数据");
            return;
        }

        printUserTable(users);
    }

    // 5. 用户登录
    private static void login() {
        System.out.println("\n--- 用户登录 ---");

        System.out.print("用户名：");
        String username = scanner.nextLine();

        System.out.print("密码：");
        String password = scanner.nextLine();

        User user = userDAO.login(username, password);

        if (user != null) {
            System.out.println("✅ 登录成功！");
            System.out.println("欢迎你，" + user.getUsername());
            System.out.println("邮箱：" + user.getEmail());
            System.out.println("电话：" + user.getPhone());
        } else {
            System.out.println("❌ 登录失败，用户名或密码错误！");
        }
    }

    // 6. 根据ID查询用户
    private static void showUserById() {
        System.out.println("\n--- 根据ID查询用户 ---");

        System.out.print("请输入用户ID：");
        int id = Integer.parseInt(scanner.nextLine());

        User user = userDAO.getUserById(id);

        if (user != null) {
            System.out.println("\n用户信息：");
            System.out.println("ID：" + user.getId());
            System.out.println("用户名：" + user.getUsername());
            System.out.println("邮箱：" + user.getEmail());
            System.out.println("年龄：" + user.getAge());
            System.out.println("性别：" + user.getGender());
            System.out.println("电话：" + user.getPhone());
            System.out.println("地址：" + user.getAddress());
            System.out.println("注册时间：" + user.getCreateTime());
            System.out.println("状态：" + (user.getStatus() == 1 ? "正常" : "禁用"));
        } else {
            System.out.println("❌ 用户不存在！");
        }
    }

    // 7. 分页查询用户
    private static void showUsersByPage() {
        System.out.println("\n--- 分页查询用户 ---");

        System.out.print("请输入页码（从1开始）：");
        int page = Integer.parseInt(scanner.nextLine());

        System.out.print("请输入每页大小：");
        int pageSize = Integer.parseInt(scanner.nextLine());

        List<User> users = userDAO.getUsersByPage(page, pageSize);

        if (users.isEmpty()) {
            System.out.println("该页没有数据");
            return;
        }

        System.out.println("\n=== 第" + page + "页，每页" + pageSize + "条 ===");
        printUserTable(users);
    }

    // 辅助方法：打印用户表格
    private static void printUserTable(List<User> users) {
        System.out.println("\nID\t用户名\t年龄\t性别\t邮箱\t\t\t电话");
        System.out.println("====================================================================");

        for (User user : users) {
            System.out.printf("%d\t%-8s\t%d\t%s\t%-20s\t%s\n",
                    user.getId(),
                    user.getUsername(),
                    user.getAge(),
                    user.getGender(),
                    user.getEmail(),
                    user.getPhone());
        }

        System.out.println("共 " + users.size() + " 条记录");
    }
}
