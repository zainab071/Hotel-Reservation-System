import java.util.Scanner;
// how to create Class
class Student{
    int RollNo ;
    String FirstName;
    String LastName;
    String Program;
    String Semester;

    // how  to create method
    public void StudentInfo() {
        System.out.println("\nStudent Enrolled Successfully!");
        System.out.println("Roll No : " + RollNo);
        System.out.println("Full Name : " + FirstName);
        System.out.println("Last Name : " + LastName);
        System.out.println("Program : " + Program);
        System.out.println("Semester : " + Semester);
    }




}

public class PolyMorphism{
    public static void main(String [] args){
       Scanner sc  =new Scanner(System.in) ;

       //Take input
        System.out.println("How many student do  you want to enroll? ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i =1; i<=n; i++) {

            System.out.println("Enter student Info : " + i);


            // how to create Object;
            Student s1 = new Student();

            System.out.println("Roll No: ");
            s1.RollNo = sc.nextInt();

            System.out.println("FullName: ");
            s1.FirstName= sc.nextLine();
            sc.nextLine();

            System.out.println("LastName: ");
            s1.LastName = sc.nextLine();

            System.out.println("Program : ");
            s1.Program = sc.nextLine();

            System.out.println("Semester: ");
            s1.Semester = sc.nextLine();

            // call function
            s1.StudentInfo();
        }

     sc.close();




    }


}



