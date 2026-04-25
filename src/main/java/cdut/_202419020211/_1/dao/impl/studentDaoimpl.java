package cdut._202419020211._1.dao.impl;

import cdut._202419020211._1.dao.studentDao;
import cn.hutool.core.io.IoUtil;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;


@Component
public class studentDaoimpl implements studentDao {
    @Override
    public ArrayList<String> findAll() {
        // 从user_info.txt文件中读取所有学生信息
        InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream("user_info.txt");
        // 将每行数据转换为student对象并添加到students列表中
        if (inputStream == null) {
            return new ArrayList<>();
        }
        // 将每行数据转换为student对象并添加到students列表中
        return IoUtil.readLines(inputStream, StandardCharsets.UTF_8,new ArrayList<>());
    }
}
