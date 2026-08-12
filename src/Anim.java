class Animal {
    void sound(){
        System.out.println("Animal is making sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends Animal{
    void sound(){
        System.out.println("Cat meows");
    }
}
public class Anim{
    public static void main(String[] args){
        Cat a=new Cat();
        Animal a1=new Dog();
        a.sound();
        a1.sound();
    }
}
