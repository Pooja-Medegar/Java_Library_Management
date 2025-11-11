import java.util.Scanner;

public class Prgm1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the city: ");
        String a= sc.next();

         if(a.equals("bijapur")){
             System.out.println("helloo");
        } else if (a.equals("dharwad")) {
             System.out.println("byee");
         }else if (a.equals("belagvi")) {
             System.out.println("hiii");
         }else if (a.equals("hubli")){
             System.out.println("welcome");
         }

    }
}
