package model;
import java.io.*;

import java.util.*;
import LibServices.Library;
import java.time.*;

public class Book {
    private String BookId;
    private String BName;
    private String Author;
    private int TotalBook;
    private int AvalBook;
    private String StudentId;
    private LocalDate date;
    
    public Book(String BookId,String BName,String Author,int TotalBook,int AvalBook,String StudentId){
        this.BookId = BookId;
        this.BName = BName;
        this.Author = Author;
        this.TotalBook = TotalBook;
        this.AvalBook = AvalBook;
        this.StudentId = StudentId;
        this.date = LocalDate.now();
    }
Scanner sc = new Scanner(System.in);

//Getter
    public String getBName(){
        return BName;
    }

    public String getAuthor(){
        return Author;
    }

    public int getTotalBook(){
        return TotalBook;
    }

    public int getAvalBook(){
        return AvalBook;
    }

    public String getStudentId(){
        return StudentId;
    }

//Setter

    public void setBName(String BName){
        this.BName = BName;
    }

    public void setAuthor(String Author){
        this.Author = Author;
    }

    public void setTotalBook(int TotalBook){
        this.TotalBook = TotalBook;
    }

    public void setAvalBook(int AvalBook){
        this.AvalBook = AvalBook;
    }

    public void setStudentId(String StudentId){
        this.StudentId = StudentId;
    }

// Add Books
    public void AddBook(){
        
        
        System.out.print("Book Name : ");
        BName = sc.nextLine();

        System.out.print("Author Name : ");
        Author = sc.nextLine();

        System.out.print("Total Books : ");
        TotalBook = sc.nextInt();

        AvalBook = TotalBook;

        BookId = Library.BGenID(BName);

        sc.nextLine();

    }

    public void SaveBook(){
        try{
            File Folder = new File("Books Details");
            if(!Folder.exists()){
                Folder.mkdir();
            }

            FileWriter fw = new FileWriter("Books Details/" + BookId+".txt");
            fw.write("---------------------------------------------------------------------------------------------------------\n");
            fw.write("Book ID : "+ BookId + "\nBook Name : "+ BName +"\nAuthor : " + Author + "\nTotal Books : " + TotalBook + "\nAvailable Books : "+ AvalBook);
            fw.write("\n---------------------------------------------------------------------------------------------------------\n");
            fw.close();
        }
        catch(IOException e){
            System.out.println("Error : "+ e.getMessage());
        }
    }

//Book Issue

    public boolean CheckAval(Student Obj3){
    if(AvalBook > 0){
        System.out.println("1 Aval Book : "+AvalBook);
        if(Obj3.SBIssue()){
            AvalBook--;
            System.out.println("2 Aval Book : "+AvalBook);
            return true;
        }
    }
    else{
        System.out.println("Sorry No Books Available....");
        
    }
    return false;
}

//Book Submit
    public void Submit(){
        AvalBook++;
    }

    public void DisplayBook(){
        System.out.println("----------------------------------------");
        System.out.println("-------------Book Details---------------");
        System.out.println("Book ID : " +BookId);
        System.out.println("Book Name : " +BName);
        System.out.println("Author : " +Author);
        System.out.println("Books Available : "+AvalBook);
        System.out.println("Total Books : "+TotalBook );
        System.out.println("----------------------------------------");
    }

    public void Booksfile(String Status ,String ID,long Enrollment,String CheckBook){
        try{
            File Folder = new File("Books Details");
            if(!Folder.exists()){
                Folder.mkdir();
            }

            FileWriter fw = new FileWriter("Books Details/" + CheckBook+".txt",true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(""+date);
            bw.newLine();
            bw.write("Book ID : "+ BookId + "\nBook Name : "+ BName +" | Status : "+ Status +  " | Librarian ID : "+ID +" | Student Enrollment : "+Enrollment);
            bw.newLine();
            bw.write("---------------------------------------------------------------------------------------------------------\n");
            bw.close();
        }
        catch(IOException e){
            System.out.println("Error : "+ e.getMessage());
        }
    }

    public void UpdateBook(String CheckBook) {

        try {

            File file =
                new File("Books Details/" + CheckBook + ".txt");

            BufferedReader br =
                new BufferedReader(new FileReader(file));

            StringBuilder content = new StringBuilder();

            String Line;

            while ((Line = br.readLine()) != null) {

                if (Line.startsWith("Available Books : ")) {

                    Line = "Available Books : " + AvalBook;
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

    public void ReadBookData(String CheckBook) {

        try {

            FileReader reader =
                new FileReader("Books Details/" + CheckBook + ".txt");

            BufferedReader br =
                new BufferedReader(reader);

            String Line;

            boolean bookSection = false;

            while ((Line = br.readLine()) != null) {

                // First separator = beginning of book information
                if (Line.startsWith("---------------------------------------------------------------------------------------------------------")) {

                    if (!bookSection) {

                        bookSection = true;
                        continue;
                    }

                    // Second separator = end of book information
                    break;
                }

                if (!bookSection) {
                    continue;
                }

                if (Line.startsWith("Book ID : ")) {

                    BookId =
                        Line.substring("Book ID : ".length()).trim();
                }

                else if (Line.startsWith("Book Name : ")) {

                    BName =
                        Line.substring("Book Name : ".length()).trim();
                }

                else if (Line.startsWith("Author : ")) {

                    Author =
                        Line.substring("Author : ".length()).trim();
                }

                else if (Line.startsWith("Total Books : ")) {

                    TotalBook =
                        Integer.parseInt(
                            Line.substring("Total Books : ".length()).trim()
                        );
                }

                else if (Line.startsWith("Available Books : ")) {

                    AvalBook =
                        Integer.parseInt(
                            Line.substring("Available Books : ".length()).trim()
                        );
                }
            }

            br.close();

        }
        catch (IOException e) {

            System.out.println(
                "This Book Not Available in Library or Incorrect Book ID Plz..... Try Again !"
            );

            System.out.println(
                "----------------------------------------------------------------------------"
            );
        }
    }


// All Books Issued or Return Details Updated

    public void AllBookData(String Status ,String ID,long Enrollment){
        try {
            FileWriter fw = new FileWriter("Daily Books Status.txt",true);
            fw.write("\n----------------------------------------------------\n");
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(""+ date);
            bw.write("\nBook ID : "+BookId);
            bw.write(" | Book Name : "+BName);
            bw.write(" | Transaction Type : " +Status);
            bw.write(" | Librarian ID : "+ID);
            bw.write(" | Student ID : "+Enrollment);
            bw.write("\n----------------------------------------------------\n");
            bw.close();
        }
        catch(IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}


