package model;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import LibServices.Library;
import java.time.*;
import java.time.temporal.ChronoUnit;

public class Student{
    protected String Name;
    protected long Enrollment;
    protected String Passkey;
    protected double Balance;
    protected long Phone;
    protected int NBIssue;

    public Student(String Name, long Enrollment, String Passkey, double Balance,long Phone,int NBIssue){
        this.Name = Name;
        this.Enrollment = Enrollment;
        this.Passkey = Passkey;
        this.Balance=Balance;
        this.Phone = Phone;
        this.NBIssue = NBIssue;
    }
Scanner sc = new Scanner(System.in);

// Getter
    public String getName(){
        return Name;
    }

    public long getPhone(){
        return Phone;
    }

    public int getNBIssue(){
        return NBIssue;
    }

    public long getEnrollment(){
        return Enrollment;
    }

//Setter
    public void setName(String Name){
        this.Name = Name;
    }

    public void setPhone(long Phone){
        this.Phone = Phone;
    }

    public void setNBIssue(int NBIssue){
        this.NBIssue = NBIssue;
    }

    public void setEnrollmemt(int Enrollment){
        this.Enrollment = Enrollment;
    }


// Add Student
    public void AddStudent(){

        
        System.out.print("Enter Student Name : ");
        Name = sc.nextLine();

        System.out.print("Student Phone : ");
        Phone= sc.nextLong();

        Enrollment = Library.GenEnroll();

        Passkey = Library.SGenPasskey(Name);
        System.out.println(Name + Enrollment + Passkey);

        sc.nextLine();
    }

    public void StudentData(){

        try{

            File Folder =
                new File("Student Details");

            if(!Folder.exists()){
                Folder.mkdir();
            }

            FileWriter fw =
                new FileWriter(
                    "Student Details/" + Enrollment + ".txt"
                );

            BufferedWriter bw =
                new BufferedWriter(fw);

            bw.write("------------Students Details-------------");
            bw.newLine();

            bw.write("Student Name : " + Name);
            bw.newLine();

            bw.write("Student Enrollment : " + Enrollment);
            bw.newLine();

            bw.write("Student Phone Number : " + Phone);
            bw.newLine();

            bw.write("Student Passkey : " + Passkey);
            bw.newLine();

            bw.write("Number of Books Issued : " + NBIssue);
            bw.newLine();

            bw.write("Library Dues Late Fine : " + Balance);
            bw.newLine();

            bw.close();

        }
        catch(IOException e){
            System.out.println("Error : " + e.getMessage());
        }
    }


    public void DisplayStud(){

        System.out.println("-------------------------------------------");
        System.out.println("-------------Student Details---------------");
        System.out.println("Student Name : " + Name);
        System.out.println("Student Enrollment : " + Enrollment);
        System.out.println("Student Phone Number : " + Phone);
        System.out.println("Number of Books Issued : " + NBIssue);
        System.out.println("Library Late Fine : " + Balance);
        System.out.println("-------------------------------------------");
    }


// Book Issue
    public Boolean SBIssue(){
        if(Balance >= 20){

        System.out.println("Late Fine : Rs " + Balance);
        return false;
    }
    if(NBIssue >= 4){

        System.out.println("Already Having 4 Books");
        return false;
    }
    NBIssue++;
    System.out.println("Book Issued");
    return true;
    }



// Book Submission
    public void RBIssue(){
        NBIssue --;
    }

    public String ReadStuData(long Enroll){

        String SavedPass = "";

        try{

            FileReader reader =
                new FileReader("Student Details/" + Enroll + ".txt");

            BufferedReader br =
                new BufferedReader(reader);

            String Line;

            while((Line = br.readLine()) != null){

                if(Line.startsWith("Student Passkey : ")){

                    Passkey =
                        Line.substring(
                            "Student Passkey : ".length()
                        ).trim();

                    SavedPass = Passkey;
                }

                else if(Line.startsWith("Student Name : ")){

                    Name =
                        Line.substring(
                            "Student Name : ".length()
                        ).trim();
                }

                else if(Line.startsWith("Student Enrollment : ")){

                    Enrollment =
                        Long.parseLong(
                            Line.substring(
                                "Student Enrollment : ".length()
                            ).trim()
                        );
                }

                else if(Line.startsWith("Library Dues Late Fine : ")){

                    Balance =
                        Double.parseDouble(
                            Line.substring(
                                "Library Dues Late Fine : ".length()
                            ).trim()
                        );
                }

                else if(Line.startsWith("Number of Books Issued : ")){

                    NBIssue =
                        Integer.parseInt(
                            Line.substring(
                                "Number of Books Issued : ".length()
                            ).trim()
                        );
                }

                else if(Line.startsWith("Student Phone Number : ")){

                    Phone =
                        Long.parseLong(
                            Line.substring(
                                "Student Phone Number : ".length()
                            ).trim()
                        );
                }
            }

            br.close();

        }
        catch(IOException e){

            System.out.println(
                "Incorrect Enrollment or Password Plz... Try Again !"
            );

            System.out.println(
                "----------------------------------------------------------------------------"
            );
        }

        return SavedPass;
    }

    public void UpdateStudent(long Enroll) {

        try {

            File file =
                new File("Student Details/" + Enroll + ".txt");

            BufferedReader br =
                new BufferedReader(new FileReader(file));

            StringBuilder content = new StringBuilder();

            String Line;

            while ((Line = br.readLine()) != null) {

                if (Line.startsWith("Number of Books Issued : ")) {

                    Line = "Number of Books Issued : " + NBIssue;
                }

                if (Line.startsWith("Library Dues Late Fine : ")) {

                    Line = "Library Dues Late Fine : " + Balance;
                }

                content.append(Line);
                content.append(System.lineSeparator());
            }

            br.close();

            FileWriter fw =
                new FileWriter(file, false);

            BufferedWriter bw =
                new BufferedWriter(fw);

            bw.write(content.toString());

            bw.close();

        }
        catch(IOException e) {

            System.out.println("Error : " + e.getMessage());
        }
    }


    public void StudentBUpdate(String Status ,String ID, long Enroll, String CheckBook, String BName){
        LocalDate date = LocalDate.now();
        try {
            FileWriter fw = new FileWriter("Student Details/"+Enroll+".txt",true);
            fw.write("\n----------------------------------------------------\n");
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(""+date);
            bw.write("\nBook ID : "+CheckBook);
            bw.write(" | Book Name : "+BName);
            bw.write(" | Transaction Type : " +Status);
            bw.write(" | Librarian ID : "+ID);
            bw.write(" | Student ID : "+Enroll);
            bw.write("\n----------------------------------------------------\n");
            bw.close();
        }
        catch(IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }

    public LocalDate CheckToFine(long Enroll, String CheckBook){
        try{
            File file = new File("Student Details/"+Enroll+".txt");
            BufferedReader br = new BufferedReader(new FileReader(file));
            ArrayList<String> Info = new ArrayList<>();
            String Line ;

            // Read the all information and store in ArrayList
            while ((Line = br.readLine()) != null){
                Info.add(Line);
            }
            br.close();

            // Start Searching the data or info from the array from bottom
            for(int i = Info.size()-1 ; i >= 0; i--){
                Line = Info.get(i);

                //Check the Book ID and Transaction Type Issue
                if(Line.contains("Book ID : "+CheckBook)) {
                    if(Line.contains("Transaction Type : Issue")){

                    // Pick the date which present above the Transaction
                        String DateLine = Info.get(i-1).trim();

                        //Extract Exact Date [0] this is the part of [0] → "2026-08-10 ",[1] → " 15:30:20" and trim used to remove space after date
                        String DateString = DateLine.split("\\|")[0].trim();

                        LocalDate Issuedate = LocalDate.parse(DateString);
                        
                        return Issuedate;
                    }
                    System.out.println("Book Not Issued");
                    break;
                }
            }
        }
        catch(IOException e){
            System.out.println("Student File could not Read");
            System.out.println("Error : "+e.getMessage());
        }
        return null;
    }

    public void FineCal(LocalDate Issuedate){
        // calculate No. of days Between Day of Issue and return
        long Days = ChronoUnit.DAYS.between(Issuedate,LocalDate.now());

        int DaysFine = (int)Days-15;
        if(DaysFine > 0){
            double Fine = 5 * DaysFine;
            Balance = Balance + Fine;
        }
    }

    public void FCollect(double Amount){
        Balance = Balance - Amount;
    }
}

