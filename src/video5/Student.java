package video5;

public class Student {
    private int id;
    private String name;
    private String homeTown;
    private float score;

    public Student(String name, String homeTown) {
        this.name = name;
        this.homeTown = homeTown;
        this.score = (float)0;
    }

    public void setScore(float score){
        if(this.score < 0){
            System.out.println("Điểm không hợp lệ");
        } else {
            this.score = score;
        }
    }

    public void plusScore(float score){
        this.score = this.score + score;
    }
}
