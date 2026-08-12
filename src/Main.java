public class Main {
    static{
      System.out.println("hello,,,,");
    }
    void show(){
        System.out.println("I am non static method");
        disp();
    }
    static void disp(){
       // Main m1=new Main();
        System.out.println("I am static method");
        disp();

    }
    public static void main(String[] args){
        Main m=new Main();
//        m.show();
        m.disp();
        System.out.println("hello");
    }
}
