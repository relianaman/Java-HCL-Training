package com.jecrc.service;

import com.jecrc.model.Student;
import com.jecrc.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    // Add Student
    public void createStudent(Student student) throws Exception {

        String sql = "INSERT INTO students(name, email, mobile, course, address) VALUES(?,?,?,?,?)";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, student.getName());
        ps.setString(2, student.getEmail());
        ps.setString(3, student.getMobile());
        ps.setString(4, student.getCourse());
        ps.setString(5, student.getAddress());

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    // View All Students
    public List<Student> getAllStudents() throws Exception {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("mobile"),
                    rs.getString("course"),
                    rs.getString("address")
            );

            students.add(student);
        }

        rs.close();
        st.close();
        con.close();

        return students;
    }

    // Search Student
    public Student getStudentById(int id) throws Exception {

        String sql = "SELECT * FROM students WHERE id=?";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        Student student = null;

        if (rs.next()) {

            student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("mobile"),
                    rs.getString("course"),
                    rs.getString("address")
            );
        }

        rs.close();
        ps.close();
        con.close();

        return student;
    }

    // Update Student
    public void updateStudent(Student student) throws Exception {

        String sql = "UPDATE students SET name=?, email=?, mobile=?, course=?, address=? WHERE id=?";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, student.getName());
        ps.setString(2, student.getEmail());
        ps.setString(3, student.getMobile());
        ps.setString(4, student.getCourse());
        ps.setString(5, student.getAddress());
        ps.setInt(6, student.getId());

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    // Delete Student
    public void deleteStudent(int id) throws Exception {

        String sql = "DELETE FROM students WHERE id=?";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}
