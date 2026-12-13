package com.jecrc.servlet;

import com.jecrc.model.Student;
import com.jecrc.service.StudentService;

//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private StudentService studentService = new StudentService();

    // VIEW AND SEARCH
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        try {

            String idParam = request.getParameter("id");

            out.println("<html><head><title>Student Management</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head><body>");

            out.println("<h1>Student Management System</h1>");
            out.println("<a href='logout'>Logout</a>");

            // Search Form
            out.println("<h2>Search Student</h2>");
            out.println("<form method='get' action='students'>");
            out.println("<input type='number' name='id' placeholder='Student ID' required>");
            out.println("<button type='submit'>Search</button>");
            out.println("</form>");

            out.println("<a href='students'>View All Students</a>");

            if (idParam != null && !idParam.trim().isEmpty()) {

                Student student = studentService.getStudentById(
                        Integer.parseInt(idParam)
                );

                if (student == null) {
                    out.println("<p>Student not found!</p>");
                } else {
                    out.println("<h3>Search Result</h3>");
                    out.println("<p>ID: " + student.getId() + "</p>");
                    out.println("<p>Name: " + escape(student.getName()) + "</p>");
                    out.println("<p>Email: " + escape(student.getEmail()) + "</p>");
                    out.println("<p>Mobile: " + escape(student.getMobile()) + "</p>");
                    out.println("<p>Course: " + escape(student.getCourse()) + "</p>");
                    out.println("<p>Address: " + escape(student.getAddress()) + "</p>");
                }

            } else {

                // Add Student Form
                out.println("<h2>Add Student</h2>");

                out.println("<form method='post' action='students'>");
                out.println("<input type='hidden' name='action' value='add'>");

                out.println("<input name='name' placeholder='Name' required>");
                out.println("<input type='email' name='email' placeholder='Email' required>");
                out.println("<input name='mobile' placeholder='Mobile' required>");
                out.println("<input name='course' placeholder='Course' required>");
                out.println("<input name='address' placeholder='Address'>");

                out.println("<button type='submit'>Add Student</button>");
                out.println("</form>");

                // Display Students
                List<Student> students = studentService.getAllStudents();

                out.println("<h2>All Students</h2>");

                out.println("<table border='1'>");
                out.println("<tr><th>ID</th><th>Name</th><th>Email</th>");
                out.println("<th>Mobile</th><th>Course</th><th>Address</th><th>Actions</th></tr>");

                for (Student s : students) {

                    out.println("<tr>");

                    out.println("<td>" + s.getId() + "</td>");
                    out.println("<td>" + escape(s.getName()) + "</td>");
                    out.println("<td>" + escape(s.getEmail()) + "</td>");
                    out.println("<td>" + escape(s.getMobile()) + "</td>");
                    out.println("<td>" + escape(s.getCourse()) + "</td>");
                    out.println("<td>" + escape(s.getAddress()) + "</td>");

                    out.println("<td>");

                    // Update Form
                    out.println("<form method='post' action='students'>");
                    out.println("<input type='hidden' name='action' value='update'>");
                    out.println("<input type='hidden' name='id' value='" + s.getId() + "'>");

                    out.println("<input name='name' value='" + escape(s.getName()) + "' required>");
                    out.println("<input name='email' type='email' value='" + escape(s.getEmail()) + "' required>");
                    out.println("<input name='mobile' value='" + escape(s.getMobile()) + "' required>");
                    out.println("<input name='course' value='" + escape(s.getCourse()) + "' required>");
                    out.println("<input name='address' value='" + escape(s.getAddress()) + "'>");

                    out.println("<button type='submit'>Update</button>");
                    out.println("</form>");

                    // Delete Form
                    out.println("<form method='post' action='students'>");
                    out.println("<input type='hidden' name='action' value='delete'>");
                    out.println("<input type='hidden' name='id' value='" + s.getId() + "'>");
                    out.println("<button type='submit'>Delete</button>");
                    out.println("</form>");

                    out.println("</td>");
                    out.println("</tr>");
                }

                out.println("</table>");
            }

            out.println("</body></html>");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to process student request");
        }
    }

    // ADD, UPDATE AND DELETE
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("login.html");
            return;
        }

        try {

            String action = request.getParameter("action");

            if ("add".equals(action)) {

                Student student = new Student(
                        null,
                        request.getParameter("name"),
                        request.getParameter("email"),
                        request.getParameter("mobile"),
                        request.getParameter("course"),
                        request.getParameter("address")
                );

                studentService.createStudent(student);

            } else if ("update".equals(action)) {

                Student student = new Student(
                        Integer.parseInt(request.getParameter("id")),
                        request.getParameter("name"),
                        request.getParameter("email"),
                        request.getParameter("mobile"),
                        request.getParameter("course"),
                        request.getParameter("address")
                );

                studentService.updateStudent(student);

            } else if ("delete".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                studentService.deleteStudent(id);
            }

            response.sendRedirect("students");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Student operation failed");
        }
    }

    // Escape HTML special characters
    private String escape(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
