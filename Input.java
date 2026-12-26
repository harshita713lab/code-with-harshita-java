import java.util.*;
public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //take input as name 

        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Your name is: " + name);

        /*other Input type*/

        int RollNo = sc.nextInt();
        float marks = sc.nextFloat();
        double marksinDouble = sc.nextDouble();
        char grade = sc.next().charAt(0);
        long StudentIdNumber = sc.nextLong();

        System.out.println("here is your name: " + name + " RollNo: " + RollNo + " Marks: " + marks + " Marks in Double: " + marksinDouble + " Grade: " + grade + " Student id Number: " + StudentIdNumber);





        


        
    }
    
}
