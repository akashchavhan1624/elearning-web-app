package org.elearning.admin.controller;

import org.springframework.web.bind.annotation.RequestMethod;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.elearning.admin.model.*;
import org.elearning.admin.service.*;
import org.elearning.website.dao.LoginDao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    CourseService courseService;

    @Autowired
    ChapterService chapterService;

    @Autowired
    TopicService topicService;

    @Autowired
    AssignmentService assignmentService;

    @Autowired
    LoginDao loginDao;

    // ================= REGISTER =================
    @RequestMapping({"/RegisterUser", "/newUser"})
    public String newUser() {
        return "NewUser";
    }

    @RequestMapping("/SaveUser")
    public String saveUser(UserProfileModel userProfileModel, Model model) {

        boolean isInserted = userService.isAddUser(userProfileModel);

        if (isInserted) {
            model.addAttribute("msg", "New User Added Successfully ✅");
        } else {
            model.addAttribute("msg", "User Registration Failed ❌");
        }

        return "UserLogin";
    }

    // ================= LOGIN =================
    @RequestMapping(value="/user_profile", method=RequestMethod.POST)
    public String userLogin(HttpServletRequest request, HttpSession session, Model model) {

        String username = request.getParameter("u_user");
        String password = request.getParameter("u_pass");

        boolean isValid = loginDao.isValidUser(username, password);

        if(isValid) {
            session.setAttribute("u_username", username);
            return "redirect:/UserDashboard";
        }

        model.addAttribute("msg", "Invalid Username or Password ❌");
        return "UserLogin";
    }

    @RequestMapping("/login")
    public String loginPage() {
        return "UserLogin";
    }

    @RequestMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // ================= DASHBOARD =================
    @RequestMapping("/UserDashboard")
    public String dashboard(HttpSession session) {

        if(session.getAttribute("u_username") == null) {
            return "redirect:/login";
        }

        return "UserDashboard";
    }

    // ================= COURSES =================
    @RequestMapping("/AllCourses")
    public String allCourses(Model model, HttpSession session) {  // ✅ added session check

        if(session.getAttribute("u_username") == null) {
            return "redirect:/login";
        }

        List<CourseModel> list = courseService.getAllCourses();
        model.addAttribute("courseList", list);

        return "AllCourses";
    }

    @RequestMapping("/UserCourses")
    public String myCourses(Model model, HttpSession session) {

        String userName = (String) session.getAttribute("u_username");

        if(userName == null) {
            return "redirect:/login";
        }

        List<CourseModel> list = courseService.getMyCourses(userName);
        model.addAttribute("courseList", list);

        return "MyCourses";
    }

    // ================= BUY COURSE =================
    @RequestMapping("/BuyCourse")
    public String buyCourse(HttpServletRequest request, Model model, HttpSession session) {  // ✅ Model instead of Map

        if(session.getAttribute("u_username") == null) {
            return "redirect:/login";
        }

        int courseId = Integer.parseInt(request.getParameter("courseId"));

        List<CourseModel> list = courseService.getCourseRecordById(courseId);
        model.addAttribute("courseList", list);

        return "BuyCourse";
    }

    @RequestMapping("/AddMyCourse")
    public String addMyCourse(String courseId, Model model, HttpSession session) {  // ✅ Model instead of Map

        String userName = (String) session.getAttribute("u_username");

        if(userName == null) {
            return "redirect:/login";
        }

        int id = Integer.parseInt(courseId);

        boolean isInserted = userService.isBuyCourse(id, userName);

        if(isInserted) {
            model.addAttribute("msg", "Course Added Successfully ✅");
            List<CourseModel> list = courseService.getMyCourses(userName);
            model.addAttribute("courseList", list);
            return "MyCourses";
        } else {
            model.addAttribute("msg", "Course Buying Failed ❌");
            List<CourseModel> list = courseService.getAllCoursesExceptMyCourse(userName);
            model.addAttribute("courseList", list);
            return "AllCourses";
        }
    }

    // ================= VIEW MY COURSE =================
    @RequestMapping("/ViewMyCourse")
    public String viewMyCourse(String courseId, Model model, HttpSession session) {  // ✅ fixed method name

        if(session.getAttribute("u_username") == null) {
            return "redirect:/login";
        }

        int id = Integer.parseInt(courseId);

        List<ChapterModel> chapters = chapterService.getChaptersByCourseId(id);
        model.addAttribute("chapters", chapters);  // ✅ Model instead of Map

        return "ViewMyCourse";
    }

    // ================= AJAX TOPIC =================
    @RequestMapping("/getChapterWiseTopicListForAssignView")
    @ResponseBody
    public String getChapterWiseTopicListForAssignView(HttpServletRequest request) {

        String chapterName = request.getParameter("cname");

        List<TopicModel> list = topicService.getTopicListByChpaterName(chapterName);

        Iterator<TopicModel> iterator = list.iterator();

        String tabledata = "<table class='table table-bordered table-striped'>"
                + "<thead><tr><th>Topic Id</th><th>Topic Name</th>"
                + "<th>View Assignments</th></tr></thead><tbody>";

        if(iterator.hasNext()) {
            while(iterator.hasNext()) {
                TopicModel topicModel = iterator.next();
                int topicId = topicModel.getTopicId();
                String topicName = topicModel.getTopicName();

                tabledata += "<tr><td>" + topicId + "</td><td>" + topicName
                        + "</td><td><a href='ViewMyCourseDetail?topicId=" + topicId
                        + "' class='btn btn-primary btn-xs'>View Assignments</a></td></tr>";
            }
        } else {
            tabledata += "<tr><td colspan='3' class='text-center'>No Topics Found</td></tr>";
        }

        tabledata += "</tbody></table>";

        return tabledata;
    }

    // ================= ASSIGNMENT =================
    @RequestMapping("/ViewMyCourseDetail")
    public String viewMyCourseDetail(HttpServletRequest request, Model model, HttpSession session) {  // ✅ added session check

        if(session.getAttribute("u_username") == null) {
            return "redirect:/login";
        }

        int topicId = Integer.parseInt(request.getParameter("topicId"));

        List<AssignmentModel> listAssignment = assignmentService.getAllAssignmentByTopicId(topicId);
        model.addAttribute("listAssignment", listAssignment);  // ✅ Model instead of Map

        return "ViewMyCourseDetail";
    }

    @RequestMapping("/ViewMyAssignment")
    public String viewMyAssignment(HttpServletRequest request, Model model, HttpSession session) {  // ✅ added session check

        if(session.getAttribute("u_username") == null) {
            return "redirect:/login";
        }

        int assignmentId = Integer.parseInt(request.getParameter("id"));

        String videoUrl = assignmentService.getVideoUrlByAssignmentId(assignmentId);
        model.addAttribute("videoUrl", videoUrl);  // ✅ Model instead of Map

        return "ViewMyAssignment";
    }

    // ================= STATIC PAGES =================
    @RequestMapping("/HomePage")
    public String home() {
        return "HomePage";
    }

    @RequestMapping("/About")
    public String about() {
        return "AboutUs";
    }

    @RequestMapping("/Contact")
    public String contact() {
        return "ContactUs";
    }

    @RequestMapping("/RequestDemo")
    public String demo() {
        return "RequestDemo";
    }

    // ================= FORM HANDLERS =================
    @RequestMapping(value="/sendContact", method=RequestMethod.POST)
    public String sendContact(HttpServletRequest request) {
        System.out.println("Contact: " + request.getParameter("name"));
        return "ContactUs";
    }

    @RequestMapping(value="/submitDemo", method=RequestMethod.POST)
    public String submitDemo(HttpServletRequest request) {
        System.out.println("Demo Request: " + request.getParameter("name"));
        return "RequestDemo";
    }
}