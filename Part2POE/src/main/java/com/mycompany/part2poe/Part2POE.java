/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.part2poe;

import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author AGOBOKOE DINGAAN ST10522785
 */
public class Part2POE {
    
    private int numberOfMessages;
    private String receiver;
    private String message;
    private  String MessageID;
    private String MessageHash;
        
   
   
       private static int totalMessageSent = 0;
    private static final Scanner input = new Scanner(System.in);
        
           
    //DCLARATION 
    public Part2POE (int numberOfMessages, String receiver, String message) {
      
    this.numberOfMessages = numberOfMessages;
    this.receiver = receiver;
    this.message = message;

    this.MessageID = generateMessageID();
    this.MessageHash = createMessageHash();       
   }
    
    public static void main(String[] args) {
         Random rand = new Random(); 
        
//WELCOME MESSAGE
        System.out.println("Welcome to QuickChat.");   
    }
 
    
//MENU CHOICE
        private static int getMenuChoice(){
         
            int choice =  0;
         while (true){
             try{
                 choice = Integer.parseInt(input.nextLine());
                 if (choice >= 1 && choice <= 3){
                     return choice ;
                 }else{
                     System.out.print("Please choose 1, 2 or 3: ");
                 }
             }catch (NumberFormatException e) {
                 System.out.print("Invalid input. Please enter 1 , 2 or 3: ");
             }
         }
                 
        }
    // GENERATING MESSAGE ID
    private String generateMessageID(){
     Random rand = new Random();
         //Generates values between 1000000L and 999999L
         long num = 1000000000L + (long) (rand.nextDouble() * 9000000000L);
         return String.valueOf(num);
    }
    //CHECHING MESSAGE IDS
         public boolean CheckMessageID() {
             return MessageID != null && MessageID.length() ==10;
         }      
         
   //CHECHKING RECIEVERS PHONENUMBER
         public String checkreceiversPhoneNumber() {
              if (receiver != null && receiver.matches("^\\+27\\d{9}$")) {
             return "Phone number correctly entered. ";
         }else{
                 return "Phone number incorrectly entered or you have not entered international code. Please try again and  enter the numbers in the correct format.";
                 }
         }
        
         //CHECKING  LENGTH OF MESSAGES
         public boolean CheckLenghthOfMesaage() {
              return message != null && message.length() <= 250;
         }
         
         public final String createMessageHash() {
             if (message == null || message.trim().isEmpty()){
                 return MessageID.substring(0,2) + ":" + numberOfMessages + ":";
             }
             String[] words = message.trim().split("\\s+");
             String firstword = words[0].replaceAll("[^a-zA-Z]", "").toUpperCase();
             String lastword = words[words.length - 1].replaceAll("[^a-zA-Z]", "").toUpperCase();
             
             return MessageID.substring(0, 2)
                     + "+"
                     +numberOfMessages 
                     +  ":" 
                     + firstword 
                     + lastword;
         }
       
         //MESSAGE OPTIONS
         public String sentMessages(int choice, int totalMessageSent ) {
             switch(choice) {
                 case 1 -> {
                     totalMessageSent++;
                     return "Message Sent Successfully.";
                 }

                 case 2 -> {
                     return " # to delete message.";
                 }
                 case 3 -> {
                     return "Your message has been stored.";
                 }
                 case 4 -> {
                     return "Show recent messages.";
                 }
                 case 5 -> {
                 System.exit(0);
                 return "Exiting the application. ";
                 }
                 default -> {
                     return "Invalid Option. Please choose 1 , 2 ,3 ,4 or 5,";
                 }    
             }  
             
         }
     
         //Message format
       public String PrintMesages () {
           System.out.println("\n----Send Messages ---");
           return "Message ID: " + MessageID + "\nHash: " + MessageHash + "\nMessage: " + message + "\nReceiver: " + receiver;
       }
       
       //MESSAGE COUNT 
       private ArrayList<String> messages = new ArrayList<>();
       public void totalMessagesSent( int count) {
           for (int i =1; i <= count; i++) {
           System.out.print("Enter message " + i + ": ");
           String message = input.nextLine();
           messages.add(message);
           }
           System.out.println( count + "messages saved successfully.\n");
       }  
    }
    
       
       

    

            

