package video5;

public class PerSon {
    private String name;
    private int age;
    private String gender;
    private String address;
    //Tao constructor
    public PerSon(String name, int age, String gender, String address) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
    }

    //Tao getter cho name
    public String getName() {
        return name;
    }
}
