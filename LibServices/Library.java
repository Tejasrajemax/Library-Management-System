package LibServices;
import java.util.*;
import model.*;

public class Library{
    static Random random = new Random();
    Student Stu = new Student(null, 0, null, 0, 0, 0);
    public static long GenEnroll(){
        return 10000000L + (long) (random.nextDouble()*90000000L);
    }

    public static String SGenPasskey(String Name){
        String prefix;
        if (Name.length() >= 2){
                prefix = Name.substring(0,2).toUpperCase();
        }
        else{
            prefix = Name.toUpperCase();
        }

        int number = 1000 + random.nextInt(9000);
        return prefix + number;
    }

    public static String BGenID(String BName){
        String prefix;
        if (BName.length() >= 2){
                prefix = BName.substring(0,2).toUpperCase();
        }
        else{
            prefix = BName.toUpperCase();
        }

        int number = 1000 + random.nextInt(9000);
        return prefix + number;
    }

    public static String LGenID(String LibName){
        
        String prefix;
        if (LibName.length() >= 2){
                prefix = LibName.substring(0,2).toUpperCase();
        }
        else{
            prefix = LibName.toUpperCase();
        }

        int number = 1000 + random.nextInt(9000);
        return prefix + number;
    }
}



