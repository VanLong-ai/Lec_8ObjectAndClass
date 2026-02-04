package This;

public class student2 {

    int id;
    String name;

    student2(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String args[]) {
        student2 e1 = new student2(111, "karan");
        student2 e2 = new student2(222, "tom");
        e1.display();
        e2.display();
    }
}
