package kcb.gradeapp;//Package

import java.util.Scanner; //This utility is allowing saving in the memory ofthe pc
public class GradeApp { //Class Name

    public static void main(String[] args) { //Main Method
        int x; //declayed xa as a varible of INTEGER data type
        x=10;
        Scanner S =new Scanner(System.in);
        System.out.println("Enter the BOT Marks");
        int BOT =S.nextInt();
        
        System.out.println("Enter the MOT Marks");
        int MOT =S.nextInt();
        
        System.out.println("Enter the EOT Marks");
        int EOT =S.nextInt();
        
        int total = BOT+MOT+EOT;
        
        System.out.println(total);

        
    }
}
