public class StaticMethods {

    public static void main(String[] args) {
        System.out.println("main started");
        StaticMethods.m1();
        StaticMethods.m2(1);
        StaticMethods.m3();
        StaticMethods.m4(1);
        System.out.println("main Ended");
    }

    public static void m1(){
        System.out.println("static method without parameter and return type");
    }

    public static void m2(int i){
        System.out.println("static method with parameter and without return type");
    }

    public static int m3(){
        int i =0;
        System.out.println("static method without parameter and with return type");
        return i;
    }

    public static int m4(int i){
        int i1 = 0;
        System.out.println("static method with parameter and return type");
        return i1;
    }
}
