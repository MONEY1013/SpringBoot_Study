package cdut._202419020211._1.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class student {
    Integer id;
    String name;
    Integer age;
    String gender;
    String address;
    String enrollmentDate;
}
