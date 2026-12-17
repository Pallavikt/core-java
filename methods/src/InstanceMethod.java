public class InstanceMethod {

    static public void main(String... args) {
        System.out.println("Main Started");

        InstanceMethod instanceMethod = new InstanceMethod();
        instanceMethod.m1();
        instanceMethod.m2(1);
        instanceMethod.m3();
        instanceMethod.m4(1);

        System.out.println("Main Ended");
    }

    public void m1(){
        System.out.println("M1 Started");

        System.out.println("instance method without parameter and return type");

        System.out.println("M1 Ended");
    }

    public void m2(int i){
        System.out.println("m2 started");
        System.out.println("instance method with parameter and without return type");
        System.out.println("m2 Ended");
    }

    public boolean m3(){
        System.out.println("m3 started");
        boolean m3 = false;
        System.out.println("instance method without parameter and with return type");
        System.out.println("m3 Ended");

        return m3;
    }

    public int m4(int i){
        System.out.println("m4 started");
        int i1 = 0;
        System.out.println("instance method with parameter and return type");
        System.out.println("m4 Ended");
        return i1;
    }
}
