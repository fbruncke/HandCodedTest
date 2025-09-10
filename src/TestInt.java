public class TestInt {



    public static void main(String[] args) {
        int a = 10;
        changeA(a);
        System.out.println("Value of a is: " + a);
    }

    private static void changeA(int a) {
        System.out.println("Parameter a: " + a);
        a = 20;
        System.out.println("changed a: " + a);
    }


}
