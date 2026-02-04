package MethodOverLoading.Number;

public class TypePromotionofmatchingfound {

    public void display(int a) {
        System.out.println("Integer: " + a);
    }

    public void display(double a) {
        System.out.println("Double: " + a);
    }

    public static void main(String[] args) {
        TypePromotionofmatchingfound obj = new TypePromotionofmatchingfound();
        obj.display(5);
        obj.display(5.0);
        obj.display(5L);

    }
}
