package kh.edu.cstad.program;

public class mianApplication {

    // to declare public access modifier
    public static void publicMessage(String message){
        System.out.println(message);
    }

    // To declare private modifier
    private static void privateMessage(String message){
        System.out.println(message);
    }

    // To declare default modifier
    static void defaultMessage(String message){
        System.out.println(message);
    }

    // to declare protected modifier
    protected static void protectedMessage(String message){
        System.out.println(message);
    }
// ================================================================================

    private static int sum(int x, int y){
//        System.out.println("Int Sum is ");
        return x + y;
    }

    private static double sum(double x, double y){
//        System.out.println("double Sum is ");
        return x + y;
    }

    private static int sum(int x, int y, int z){
//        System.out.println("Int Sum print 3 values is ");
        return x + y + z;
    }

    private static double sum(double x, double y, double z){
//        System.out.println("Double Sum print 3 values is ");
        return x + y + z;
    }


    // Here is main function to call other function
    public static void main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("this is to call private modifier");

        // print int 2 values
        double result1 = sum(32,34);
        System.out.print(" = " + result1);

        // print double 2 values
        double result2 = sum(32.6,34.4);
        System.out.print(" = " + result2);

        // print int 3 values
        double result3 = sum(32,34,5);
        System.out.print(" = " + result3);

        // print double 3 values
        double result4 = sum(32.4,34.4,5);
        System.out.print(" = " + result4);
    }


}

