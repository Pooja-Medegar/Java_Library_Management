class Animal1{
    void sound(){
        System.out.println("Sound of Animal");
    }
}

class Dog1 extends Animal1{
    @Override
    void sound(){
        System.out.println("Sound of Dog");
    }
}

public class Prgm6 {
    public static void main(String[] args) {
        Animal1 a = new Dog1();
        a.sound();
    }
}
