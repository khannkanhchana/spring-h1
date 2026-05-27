package co.isatd.spring_boot.coffee;


import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CoffeeRepository {
    private final ArrayList<Coffee> coffees= new ArrayList<>(){{

        add(new Coffee("P001", "coffee1", 2.5, true));
        add(new Coffee("P002", "coffee2", 2.6, false));
        add(new Coffee("P003", "coffee3", 2.7, true));
    }};
    public List<Coffee> getAllCoffees(){
        return coffees;
    }

}
