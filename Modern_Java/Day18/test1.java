
public class test1 {
    public static void main(String[] args) {

        College c1 = new College("SKIT", "Jagatpura");

        Student s1 = new Student(22, "Naman", c1);
        
        c1.name = "JECRC University";
        c1.address = "Sitapura";
        
        College c2 = s1.showCollege();
        c2.name = "ABC College";
        System.out.println(s1.showCollege().name);
        
        System.out.println(s1.showName() + "'s age is " + s1.showAge() + " & his college is " + s1.showCollege().name + ", " + s1.showCollege().address);
    }
}


// Immutable class & object
final class Student {

    private final int age;  // immutable data type declartion
    private final String name;  // immutable data type declartion
    private final College college;  // immutable data type declartion

    public Student(int age, String name, College college) {
        this.age = age;
        this.name = name;
        // this.college = college;
        this.college = new College(college.name, college.address);
    }

    public int showAge() {
        return this.age;
    }

    public String showName() {
        return this.name;
    }

    public College showCollege() {
        // return this.college;
        return new College(this.college.name, this.college.address);
    }
}


class College {
    String name;
    String address;
    
    College(String name, String address) {
        this.name = name;
        this.address = address;
    }
}