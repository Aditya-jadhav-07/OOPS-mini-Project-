import java.util.*;
class LibraryUser{
    private int userid;
    private String userName;
    private String userType;
    public int StudentFine=5;
       public  int FacultyFine=3;
       public int Fine;
    LibraryUser(int userid, String userName, String userType){
        this.userid=userid;
        this.userName=userName;
        this.userType=userType;
    }

    public void setuserid(int userid){
        this.userid=userid;
    }

    public int getuserid(){
        return userid;
    }

    public void setuserName(String userName){
        this.userName=userName;
    }

    public String getuserName(){
        return userName;
    }

    public void setuserType(String userType){
        this.userType=userType;
    }

    public String getuserType(){
        return userType;
    }

    public void displayuserDetails(){
        System.out.println(getuserid()+"\t"+getuserName()+"\t"+getuserType());
    }

    public void CalculateFine(){
        int Charges=0;
        System.out.println("Enter the Number Of Days:");
        Scanner xyz=new Scanner(System.in);
        int NumeberOfDays=xyz.nextInt();
        Fine = NumeberOfDays * Charges;
    }
    public int  FineDetail(){
        return Fine;
    }
}

class StudentUser extends LibraryUser{
    StudentUser(int userid,String userName,String userType){
        super(userid,userName,userType);
    }

    public void displayStudentDetails(){
        System.out.println(getuserid()+" \t"+getuserName()+"\t"+getuserType());
    }
    public void CalculateFine(){
        System.out.println("Enter the Number Of Days:");
        Scanner xyz=new Scanner(System.in);
        int NumberOfDays=xyz.nextInt();
         Fine =NumberOfDays*StudentFine;
         this.Fine=Fine;
    }

    public int FineDetail(){
        return Fine;
    }
}

class FacultyUser extends LibraryUser{
FacultyUser(int userid,String userName, String userType){
    super(userid,userName,userType);
}

 public void CalculateFine(){
        System.out.println("Enter the Number Of Days:");
        Scanner xyz=new Scanner(System.in);
        int NumberOfDays=xyz.nextInt();
         Fine =NumberOfDays*FacultyFine;
         this.Fine=Fine;
    }

    public int FineDetail(){
       return this.Fine;
    }
}

public class Slot2{
public static void main(String x[]){
    Scanner xyz=new Scanner(System.in);
    System.out.println("How Many User You Needs To Be Create:");
    int NumberofUser=xyz.nextInt();//5
    System.out.println("NumberOf User Out of this How Many Users You Wanted to Be StudentType:");
    int StudentTypeUser=xyz.nextInt();//3
    int FacultyTypeUser=NumberofUser-StudentTypeUser;

    if(StudentTypeUser+FacultyTypeUser<=NumberofUser){
        StudentUser [] Student=new StudentUser[StudentTypeUser];
        System.out.println("Enter the Details Of StudentUser:");
        for(int i=0;i<StudentTypeUser;i++){
           System.out.println("Enter the userid:");
           int userid=xyz.nextInt();
            xyz.nextLine();
           System.out.println("Enter the userName:");
           String userName=xyz.nextLine();
           System.out.println("Enter the userType:");
           String userType=xyz.nextLine();

            Student[i]=new StudentUser(userid,userName,userType);
            Student[i].setuserid(userid);
            Student[i].setuserName(userName);
            Student[i].setuserType(userType);
            Student[i].CalculateFine();
        }

        System.out.println("\n");
        System.out.println("Enter the Details of the Faculty User:");
        
         FacultyUser[] Faculty=new FacultyUser[FacultyTypeUser];
        for(int i=0;i<FacultyTypeUser;i++){
            System.out.println("Enter the userid:");
           int userid=xyz.nextInt();
            xyz.nextLine();
           System.out.println("Enter the userName:");
           String userName=xyz.nextLine();
           System.out.println("Enter the userType:");
           String userType=xyz.nextLine();

            Faculty[i]=new FacultyUser(userid,userName,userType);
            Faculty[i].setuserid(userid);
            Faculty[i].setuserName(userName);
            Faculty[i].setuserType(userType);
            Faculty[i].CalculateFine();
        }
        System.out.println("Details of Student User:");
        for(int i=0;i<StudentTypeUser;i++){
            System.out.println(Student[i].getuserid()+"\t"+Student[i].getuserName()+"\t"+Student[i].getuserType()+"\t"+Student[i].FineDetail());
        }
        System.out.println("\n");
        System.out.println("Details of Faculty User:");
        for(int i=0;i<FacultyTypeUser;i++){
            System.out.println(Faculty[i].getuserid()+"\t"+Faculty[i].getuserName()+"\t"+Faculty[i].getuserType()+"\t"+Faculty[i].FineDetail());
        }
    }    
}
}