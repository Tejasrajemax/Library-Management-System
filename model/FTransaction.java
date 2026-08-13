package model;
import java.time.*;
import java.io.*;


public class FTransaction {
    protected String Receipt;
    protected double Amount;
    protected double TAmount;

    public FTransaction(String Receipt,double Amount,double TAmount){
        this.Receipt = Receipt;
        this.Amount = Amount;
        this.TAmount = TAmount;
    }

    
    public void AllFine(String Receipt,double Amount,String ID,long Enroll){
        LocalDate date = LocalDate.now();
        try{
            TAmount = TAmount + Amount;
            File Folder =
                new File("Fine Amount List");

            if(!Folder.exists()){
                Folder.mkdir();
            }
            FileWriter fw = new FileWriter("Fine Amount List/"+"All_Transaction.txt",true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("Collected On : "+date);
            bw.newLine();
            bw.write("Librarian ID : "+ ID+" | Student Enrollment : "+Enroll +" | Receipt No. : "+Receipt+ " | Amount : "+Amount);
            bw.newLine();
            bw.write("----------------------------------\n");
        
            bw.write("Total Fine Collected : "+TAmount);
            bw.newLine();
            bw.write("----------------------------------------------------------------------------------------------------------------------------------\n");
            bw.close();
        }

        catch(IOException e){
            System.out.println("Error : " +e.getMessage());
        }
    }
    

    // public void ReceiptList(String Receipt){
    //     try{
    //         File Folder =
    //             new File("Fine Amount List");

    //         if(!Folder.exists()){
    //             Folder.mkdir();
    //         }

    //         FileWriter fw = new FileWriter("Fine Amount List/"+"ReceiptList.txt",true);
    //         BufferedWriter bw = new BufferedWriter(fw);
    //         bw.write("Receipt No. : "+Receipt);
    //         bw.newLine();
    //         bw.close();
    //     }
    //     catch(IOException e){
    //         System.out.println("Error : "+e.getMessage());
    //     }
    // }

}
