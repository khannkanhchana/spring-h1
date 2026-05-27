package co.isatd.spring_boot.coffee;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CoffeeConfig {
    @Bean("coffee1")

    public Coffee coffee1(){
        return new Coffee();
    }
    @Bean("coffee2")
    public Coffee coffee2(){
        return new Coffee("P001", "coffee", 2.2, true);
    }
    @Bean("coffee3")
    public Coffee coffee3(){
        return new Coffee();
    }
}
