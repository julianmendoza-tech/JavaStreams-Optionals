package Optionals;

import java.lang.foreign.Linker.Option;
import java.nio.file.OpenOption;
import java.util.Optional;

public class Ex1 {
    public static void main(String[] args) {
        String name=null;
        //Esto no genera una excepcion
        Optional<String> nameOpt= Optional.ofNullable(name);
        if(nameOpt.isPresent()){
            System.out.println("PRESENT");
        }
        else{
            System.out.println("NOT PRESENT");
        }
        //ESto si genera una excepción
        Optional<String> nameOpt2=Optional.of(name);
    }
}
