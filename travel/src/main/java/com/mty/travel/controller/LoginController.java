package com.mty.travel.controller;


import com.mty.travel.entity.Admin;
import com.mty.travel.entity.User;
import com.mty.travel.service.AdminService;
import com.mty.travel.service.UserService;
import com.mty.travel.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * 系统操作控制器
 */
@RestController
public class LoginController {

	// 依赖注入
	@Autowired
	private AdminService adminService;
	@Autowired
	private UserService userService;

	/**
	 * 管理员登录
	 */
	@RequestMapping(value = "/")
	public String gologin() {
		return "login";
	}

	/**
	 * 登录
	 */
	@PostMapping("adminLogin")
	public Result adminLogin(@RequestBody HashMap<String, String> map,HttpSession session) {
		if(map.get("type").equals("01")){
			Admin admin = new Admin();
			admin.setUsername(map.get("username"));
			admin.setPassword(map.get("password"));
			List<Admin> admins = adminService.queryCondition(admin);
			if (admins != null && admins.size()>0) {
				session.setAttribute("userInfo", admins.get(0));
				session.setAttribute("type", "01");
				return Result.success("登录成功", admins.get(0));
			}
		}else{
			User user = new User();
			user.setUsername(map.get("username"));
			user.setPassword(map.get("password"));
			List<User> leaders = userService.queryCondition(user);
			if (leaders != null && leaders.size()>0) {
				session.setAttribute("userInfo", leaders.get(0));
				session.setAttribute("type", "02");
				return Result.success("登录成功", leaders.get(0));
			}
		}
		return Result.error("用户名或密码错误");
	}

	/**
	 * 用户登录
	 */
	@PostMapping("login")
	public Result login(@RequestBody HashMap<String, String> map,HttpSession session) {
		User user = new User();
		user.setUsername(map.get("username"));
		user.setPassword(map.get("password"));
		List<User> villagers = userService.queryCondition(user);
		if (villagers != null && villagers.size()>0) {
			session.setAttribute("userInfo", villagers.get(0));
			session.setAttribute("type", "02");
			return Result.success("登录成功", villagers.get(0));
		}else{
			return Result.error("用户名或密码错误");
		}
	}


	@PostMapping("logout")
	public Result logout(@RequestBody HashMap<String, String> map,HttpSession session) {
		session.invalidate();
		return Result.success("登录成功");
	}

	/**
	 * 用户注册
	 */
	@PostMapping("register")
	public Result register(@RequestBody HashMap<String, String> map) {
		if (!map.get("password").equals(map.get("repassword")))
			return Result.error("请输入两次相同密码");
		User user = new User();
		String username = map.get("username");
		String password = map.get("password");
		user.setUsername(username);
		user.setPassword(password);
		List<User> villagers = userService.queryCondition(new User());
		for(int i=0;i<villagers.size();i++){
			if(user.getUsername().equals(villagers.get(i).getUsername())){
				return Result.error("用户名已注册，请重试！");
			}
		}
		Date date = new Date();
		user.setCreateTime(date);
		userService.insert(user);
		return Result.success("注册成功");
	}
}
