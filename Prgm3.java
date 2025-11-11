

    class Animal{
      void eat(){
          System.out.println("eat");
      }
    }

    class Cat extends Animal{
        void eat(){
          System.out.println("cat eats");
        }
    }

    class Dog extends Animal{
        void eat(){
            System.out.println("dog eats");
        }
    }
    class Doberman extends Dog{
        void eat(){
            System.out.println("doberman eats");
        }
    }

    class Lab extends Dog{
    void eat(){
        System.out.println("lab eats");
    }
    }


    public class Prgm3 {
    public static void main(String[] args) {
        Animal a1 = new Cat();
        a1.eat();
        Animal a2 = new Dog();
        a2.eat();
        Dog d1 = new Doberman();
        d1.eat();
        Dog d2 = new Lab();
        d2.eat();
    }
}
