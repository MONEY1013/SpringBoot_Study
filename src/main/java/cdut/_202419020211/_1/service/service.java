package cdut._202419020211._1.service;

import cdut._202419020211._1.pojo.student;

import java.util.ArrayList;

public interface service {
    // 处理从studentDao中获取的所有学生信息
    ArrayList<student> findAll();
}
