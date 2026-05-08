package mysys.entity;

public class Teacher {
    private int id;
    private String name;
    private String pass;
    private double score;

    public Teacher(int id, String name, String pass, double score) {
        this.id = id;
        this.name = name;
        this.pass = pass;
        this.score = score;
    }

    public Teacher() {

    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPass() {
        return pass;
    }

    public double getScore() {
        return score;
    }
}
