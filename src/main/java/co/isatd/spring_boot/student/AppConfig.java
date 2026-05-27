package co.isatd.spring_boot.student;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


// configuration with java
@Configuration
public class AppConfig {

    @Bean("student1")
    public Student student(){
        return new Student();
    }
    @Bean("student2")
    public Student student2(){
        return new Student(1001,"kuku",",male");
    }



}
