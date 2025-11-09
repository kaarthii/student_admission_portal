package com.edumanage.bean;

import com.edumanage.dao.StudentDAO;
import com.edumanage.model.Student;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("studentBean")
@SessionScoped
public class StudentBean implements Serializable {

    private Student currentStudent;
    private StudentDAO studentDAO;
    private List<Student> studentList;

    @PostConstruct
    public void init() {
        studentDAO = new StudentDAO();
        currentStudent = new Student();
    }

    public String prepareRegistration() {
        this.currentStudent = new Student();
        return "register";
    }

    public String registerStudent() {
        studentDAO.saveOrUpdate(currentStudent);
        studentList = studentDAO.getAllStudents();
        return "success";
    }

    public String editStudent(Student student) {
        this.currentStudent = student;
        return "register";
    }

    public void deleteStudent(Long id) {
        studentDAO.deleteStudent(id);
        studentList = studentDAO.getAllStudents();
    }

    public Student getCurrentStudent() { return currentStudent; }
    public void setCurrentStudent(Student currentStudent) { this.currentStudent = currentStudent; }
    public List<Student> getStudentList() {
        if (studentList == null) {
            studentList = studentDAO.getAllStudents();
        }
        return studentList;
    }
}
