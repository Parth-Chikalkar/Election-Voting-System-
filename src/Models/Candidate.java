package Models;

public class Candidate {
    private String name ;
    private String party;
    private int age;

    public Candidate(String name , String party , int age){
        this.name = name;
        this.party =party;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getParty() {
        return party;
    }
}
