package Optionals;

import java.util.Optional;

public class Ex5 {
    public static void main(String[] args) {
        //Uso de filter
        Integer year =2026;
        Optional<Integer> yearOpt= Optional.of(year);
        boolean is2026=yearOpt.filter(y->y==2026).isPresent();
    }
}
