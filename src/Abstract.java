import java.util.Scanner;
 abstract class NaseemShahBioGraphy{
     String FullName ;
     String DOB;
     String Career;

    abstract void BioGraphy(String FullName,String DOB, String Career);
}
class Bio extends NaseemShahBioGraphy{

     public void BioGraphy(String FullName,String DOB, String Career){
         System.out.println("Name: "+FullName);
         System.out.println("DOB: "+DOB);
         System.out.println("Career: "+Career);

     }
}
public class Abstract {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Player of Pakistan National Cricket Team.  ");
        int n = sc.nextInt();

        for (int i = 1; i<=n; i++){
            System.out.println("Cricketer No : " +i);
            String FullName = sc.nextLine();
            sc.nextLine();
        String DOB = sc.nextLine();
        String Career = sc.nextLine();


        Bio b = new Bio();
        b.BioGraphy(FullName,DOB,Career);
    }
    }
}
