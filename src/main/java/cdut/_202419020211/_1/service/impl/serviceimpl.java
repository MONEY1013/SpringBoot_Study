package cdut._202419020211._1.service.impl;

import cdut._202419020211._1.dao.studentDao;
import cdut._202419020211._1.pojo.student;
import cdut._202419020211._1.service.service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class serviceimpl implements service {

    private final studentDao studentDao;
    @Autowired
    public serviceimpl(studentDao studentDao) {
        this.studentDao = studentDao;
    }
    @Override
    public ArrayList<student> findAll() {
        List<String> lines = studentDao.findAll();
        ArrayList<student> students = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            student student = new student(Integer.parseInt(parts[0]),
                    parts[1],
                    Integer.parseInt(parts[2]),
                    parts[3],
                    parts[4],
                    parts[5]);
            students.add(student);
        }
        return students;
    }
}
