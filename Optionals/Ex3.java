package Optionals;

import java.util.Optional;

public class Ex3 {
    public static void main(String[] args) {
        String nullName=null;
        //Uso de or Else
        //Si el valor esta presente se devuelve este, de lo contrario se devuelve
        //el pasado por defecto
        String name=Optional.ofNullable(nullName).orElse("GLOBANT");
        System.out.println(name);
    }
}
