package Family1;

public class Member {
    private String name;
    private String relation;
    private int birthYear;
    
    public Member(String name, String rel, int year) {
        this.name = name;
        this.relation = rel;
        this.birthYear = year;
}
    public String getName() { return name; }
    public String getRelation() { return relation; }
    public int getAge(int year) {
       return year - birthYear;
}
}