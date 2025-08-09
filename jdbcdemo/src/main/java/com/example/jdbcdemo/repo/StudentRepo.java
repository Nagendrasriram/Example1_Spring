package com.example.jdbcdemo.repo;

import com.example.jdbcdemo.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepo {
    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }
    public void save(Student s)
    {
        String sql = "insert into Student (roll, name, marks) values (?,?,?)";
        int row = jdbc.update(sql,s.getRoll(),s.getName(),s.getMarks());
        System.out.println(row + "Effect");

    }
}
