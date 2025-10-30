package controller;

import entity.Classes;
import entity.Student;
import entity.User;
import service.ClassesService;
import service.StudentService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "StudentController", value = "/students")
public class StudentController extends HttpServlet {

    private final StudentService studentService = new StudentService();
    private final ClassesService classesService = new ClassesService();

    private User auth(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(true);
        User user = (User) session.getAttribute("user");
        return user;
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = this.auth(req, resp);
        if (user == null) {
            resp.sendRedirect("/users?action=login");
            return;
        }
        String action = req.getParameter("action");
        if (action == null) action = "";
        switch (action) {
            case "home":
                showHome(req, resp);
                break;
            case "add":
                showFormAdd(req, resp);
                break;
            case "edit":
                showFormEdit(req, resp);
                break;
            case "delete":
                showFormDelete(req, resp);
                break;
            default:
                showNotFoundErrors(req, resp);
        }

    }

    private void showFormDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("students/delete.jsp");
        int idDelete = Integer.parseInt(req.getParameter("idDelete"));
        Student studentDelete = this.studentService.findById(idDelete);
        req.setAttribute("studentDelete", studentDelete);
        dispatcher.forward(req, resp);
    }

    private void showFormEdit(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("students/edit.jsp");
        int idEdit = Integer.parseInt(req.getParameter("idEdit"));
        Student studentEdit = this.studentService.findById(idEdit);
        req.setAttribute("studentEdit", studentEdit);
        dispatcher.forward(req, resp);
    }


    private void showNotFoundErrors(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("errors/notFound.jsp");
        dispatcher.forward(req, resp);
    }

    private void showFormAdd(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("students/add.jsp");
        List<Classes> classes = this.classesService.findAll();
        req.setAttribute("classes", classes);
        dispatcher.forward(req, resp);
    }

    private void showHome(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = auth(req, resp);
        String searchData = req.getParameter("search");
        List<Student> students = studentService.findAll(searchData);
        System.out.println(searchData);
        RequestDispatcher dispatcher = req.getRequestDispatcher("students/home.jsp");
        req.setAttribute("currentUser", user);
        req.setAttribute("students", students);
        dispatcher.forward(req, resp);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = this.auth(req, resp);
        if (user == null) {
            resp.sendRedirect("/users?action=login");
            return;
        }
        String action = req.getParameter("action");
        if (action == null) action = "";
        switch (action) {
            case "add":
                add(req, resp);
                break;
            case "edit":
                edit(req, resp);
                break;
            case "delete":
                delete(req, resp);
                break;
            default:
                showNotFoundErrors(req, resp);
        }
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        System.out.println("delete id: " + id);
        this.studentService.delete(id);
        resp.sendRedirect("/students?action=home");
    }

    private void edit(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        int age = Integer.parseInt(req.getParameter("age"));
        String image = req.getParameter("image");
        Student newStudent = new Student(id, name, age, image);
        this.studentService.edit(id, newStudent);
        resp.sendRedirect("/students?action=home");
    }

    private void add(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        int age = Integer.parseInt(req.getParameter("age"));
        String image = req.getParameter("image");
        int classId = Integer.parseInt(req.getParameter("classId"));
        Classes classes = new Classes(classId);
        Student student = new Student(name, age, image, classes);
        this.studentService.add(student);
        resp.sendRedirect("/students?action=home");
    }
}
