package model;
import java.io.*;
import java.util.Random;
import java.util.Scanner;

public class Librarian {
    protected String LibName;
    protected String LibId;
    protected String Passkey;
    protected long Phone;
    protected String MainKey;

    public Librarian(String LibName,String LibId,String Passkey,long Phone,String MainKey){
        this.LibName = LibName;
        this.LibId = LibId;
        this.Passkey = Passkey;
        this.Phone = Phone;
        this.MainKey = MainKey;
    }
    static Random random = new Random();
    Scanner sc = new Scanner(System.in);


    //Getter
    public String getLibName(){
        return LibName;
    }

    public String getLibId(){
        return LibId;
    }

    public String getPasskey(){
        return Passkey;
    }

    public long getPhone(){
        return Phone;
    }

//Setter
    public void setLibName(String LibName){
        this.LibName = LibName;
    }

    public void setLibId(String LibId){
        this.LibId = LibId;
    }

    public void setPasskey(String Passkey){
        this.Passkey = Passkey;
    }

    public void setPhone(long Phone){
        this.Phone = Phone;
    }

    public String Master(){
        MainKey = "Tejas@123";
        return MainKey;
    }


// Add Librarian
    public void AddLibrarian(){

        System.out.print("Enter Librarian Name : ");
        LibName = sc.nextLine();

        System.out.print("Enter Pass Key : ");
        Passkey = sc.nextLine();

        System.out.print("Librarian Phone : ");
        Phone= sc.nextLong();

        String prefix;
        if (LibName.length() >= 2){
                prefix = LibName.substring(0,2).toUpperCase();
        }
        else{
            prefix = LibName.toUpperCase();
        }

        int number = 1000 + random.nextInt(9000);
        LibId = prefix + number;
    }


//Object to text file
    public void LibData(){
        try{
            File Folder = new File("Librarian Details");
            if(!Folder.exists()){
                Folder.mkdir();
            }

            FileWriter fw = new FileWriter("Librarian Details/"+LibId+".txt",true);
            fw.write("------------- Librarian Details ------------\n");
            fw.write("Librarian Name : "+LibName);
            fw.write("\nLibrarian ID : "+LibId);
            fw.write("\nPhone No : "+Phone);
            fw.write("\nPass Key : "+Passkey);
            fw.close();
        }
        catch(IOException e){
            System.out.println("Error : " +e.getMessage());
        }
    }

// File Reading
    public String ReadLibData(String ID){
    String SavedPasskey = "";
    
        try{
            FileReader reader = new FileReader("Librarian Details/"+ID+".txt");
            
            BufferedReader br = new BufferedReader(reader);
            String Line;

            while((Line = br.readLine()) != null){
                if(Line.startsWith("Pass Key : ")){
                    Passkey = Line.substring("Pass Key : ".length());
                    SavedPasskey = Passkey;
                }
                if(Line.startsWith("Librarian Name : ")){
                    LibName = Line.substring("Librarian Name : ".length());
                }
                if(Line.startsWith("Librarian ID : ")){
                    LibId = Line.substring("Librarian ID : ".length());
                }
            }
            br.close();
            
        }
        catch(IOException e){
            System.out.println("Incorrect ID or Password Plz... Try Again !");
            System.out.println("----------------------------------------------------------------------------");
        }
        return SavedPasskey;
    }
}
