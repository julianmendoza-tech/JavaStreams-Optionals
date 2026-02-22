package Optionals;

import java.util.Optional;

public class Ex4 {
    public static void main(String[] args) {
        //Uso de get() para recuperar el valor envuelto
        Optional<String> opt = Optional.of("Globant");
        String name=opt.get();
        var clase = opt.getClass();
        System.out.println(name);
        System.out.println(clase);
    }
}
