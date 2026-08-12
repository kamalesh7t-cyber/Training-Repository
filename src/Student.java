import java.util.*;
class Student {
    String name;
    int sal;
    Student(String name,int sal) {
        this.name=name;
        this.sal=sal;
    }
    //Student(int salary){
      //  this.sal=sal;
    //}
    public static void main(String[] args)
    {
        Student[] students={new Student("mari",13000),new Student("nithish",12123),new Student("kamal",13452)};
        //Student[] salary={new Student(),new Student(),new Student(13452)};
        int avg=0;
        for(Student s:students){
            System.out.println(s.name +" :"+s.sal);
            avg+=s.sal;
        }
        System.out.println("avg :"+(avg/3));
    }
}
