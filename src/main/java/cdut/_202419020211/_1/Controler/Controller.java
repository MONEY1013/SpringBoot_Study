package cdut._202419020211._1.Controler;

import cdut._202419020211._1.pojo.student;
import cdut._202419020211._1.service.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class Controller {

    @Autowired
    private service service;
    @RequestMapping("/students")
    public ArrayList<student> findAll() {
        return service.findAll();
    }
}
