package Models;

public class Voter {
    private String name;
    private int age;
    private int id;

    public Voter(String name , int age, int id ){
        this.name = name;
        this.age = age;
        this.id =id;
    }
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getAge() {
        return age;
    }
}
