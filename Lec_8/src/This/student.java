package This;

public class student {

    int id;
    String name;

    student() {
        System.out.println("default constructor is invoked");
    }

    student(int id, String name) {
        this();
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String args[]) {
        student s1 = new student(111, "karan");
        student s2 = new student(222, "tom");
        s1.display();
        s2.display();
    }
}
