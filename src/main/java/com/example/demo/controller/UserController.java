package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * @Author J
 * @Date 12/30/2025  5:53 PM
 * @Version 1.0
 */

@Controller
public class UserController {
    @Autowired
    private UserRepository userRepository;

//    // 1. 首页
//    @GetMapping("/")
//    public String index() {
//        return "index"; // 对应 index.html
//    }

    // 在 UserController.java 中修改 index 方法
    @GetMapping("/")
    public String index(Model model) {
        // 统计数据库里有多少人
        long userCount = userRepository.count();
        model.addAttribute("userCount", userCount);
        return "index";
    }

    // 2. 关于页
    @GetMapping("/about")
    public String about() {
        return "about"; // 对应 about.html
    }

    // 3. 用户列表页
//    @GetMapping("/users")
//    public String listUsers(Model model) {
//        model.addAttribute("users", userRepository.findAll());
//        return "user-list"; // 对应 user-list.html
//    }

    // 4. 新增用户页 (显示表单)
    @GetMapping("/users/new")
    public String showAddForm(Model model) {
        model.addAttribute("user", new User());
        return "user-form"; // 对应 user-form.html
    }

    // 处理表单提交
    @PostMapping("/users/save")
    public String saveUser(@ModelAttribute User user) {
        userRepository.save(user);
        return "redirect:/users"; // 保存后重定向回列表页
    }

    // 修改 /users 接口
    @GetMapping("/users")
    public String listUsers(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            // 如果有关键词，就搜名字
            model.addAttribute("users", userRepository.findByNameContaining(keyword));
            model.addAttribute("keyword", keyword); // 把关键词传回页面，以便保留在输入框里
        } else {
            // 否则查所有
            model.addAttribute("users", userRepository.findAll());
        }
        return "user-list";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/users"; // 删完回列表
    }

    @GetMapping("/users/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid user Id:" + id));
        model.addAttribute("user", user);
        return "user-form"; // 复用之前的表单页面！
    }
}
