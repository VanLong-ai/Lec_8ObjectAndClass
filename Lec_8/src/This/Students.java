package This;

public class Students {

    int id;
    String name;

    Students(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String args[]) {
        Students s1 = new Students(111, "karan");
        Students s2 = new Students(222, "tom");
        s1.display();
        s2.display();
    }
}
