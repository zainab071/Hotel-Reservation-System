import java.util.Scanner;
class NaseemShahInfo{
    String FullName ;
    String DateOfBirth;
    String Career;

    //Constructor
    NaseemShahInfo(String FullName, String DateOfBirth,String Career){
        this.FullName = FullName ;
        this.DateOfBirth = DateOfBirth;
        this.Career = Career;
    }

    public void displayData(){
        System.out.println("FullName: "+FullName);
        System.out.println("DateOfBirth: "+DateOfBirth);
        System.out.println("Career: "+Career);

    }


}
class Information extends NaseemShahInfo{
//child constructor
    Information( String FullName, String  DateOfBirth,String  Career){

        super(FullName, DateOfBirth, Career);

    }

    public void data(){

        super.displayData();
    }
}


public class PRactice {
    public static void main(String [] args) {
        Scanner sc = new Scanner (System.in );
        //Enter Data
        String FullName = sc.nextLine();

        String DateOfBirth = sc.nextLine();

        String Career = sc.nextLine();


    // create an object
        NaseemShahInfo  s = new NaseemShahInfo(FullName,DateOfBirth, Career);
        s.displayData();

        sc.close();

    }

}
