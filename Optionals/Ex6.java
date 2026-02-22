package Optionals;

import java.util.Optional;

public class Ex6 {
    public static void main(String[] args) {
        Player p1 = new Player("Juan","Striker",23);
        boolean isAdult= Optional.of(p1).map(Player::getAge)
        .map(age->age>=18).orElse(false);
    }
}


class Player{
    private String name;
    private String  position;
    private int age;

    public Player (String name,String position,int age){
        this.name=name;
        this.position=position;
        this.age=age;
    }
    public String getName() {
        return name;
    }
    public String getPosition() {
        return position;
    }
    public int getAge() {
        return age;
    }

    
}
