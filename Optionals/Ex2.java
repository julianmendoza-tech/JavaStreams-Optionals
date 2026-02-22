package Optionals;

import java.util.Optional;

public class Ex2 {
    public static void main(String[] args) {
        //Uso de lambdas con ifPresent
        Optional<String> optName =Optional.of("GLOBANT");
        optName.ifPresent(name->System.out.println(name));
        
    }
    
}
