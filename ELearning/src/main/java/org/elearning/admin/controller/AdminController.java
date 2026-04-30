package org.elearning.admin.controller;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


@Controller
public class AdminController {

    // show login page
    @RequestMapping("/adminlogin")
    public String loginPage() {
        return "AdminLogin";
    }

    // handle login
    @RequestMapping(value="/dashboard", method=RequestMethod.POST)
    public String dashboard(HttpServletRequest request, HttpSession session) {

        String user = request.getParameter("user");
        String pass = request.getParameter("pass");

        // simple login (temporary)
        if(user.equals("admin") && pass.equals("admin")) {
            session.setAttribute("username", user);
            return "AdminMaster";
        } else {
            return "AdminLogin";
        }
    }
   
}