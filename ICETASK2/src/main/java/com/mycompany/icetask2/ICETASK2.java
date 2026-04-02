package com.mycompany.icetask2;
import java.util.Scanner;

public class ICETASK2 {

    public static void main(String[] args) 
    {
        String name, surname; //Initialising variables
        int age; //Initialling age
        Scanner scan = new Scanner(System.in); //Intialising the scanner 
        
        System.out.println("Please enter your first name"); //Display for the user to enter their first name
        name = scan.next(); //Allowing the user to input their details so it can be scanned by the scanner
        
        System.out.println("Please enter your surname"); //Display asking user to enter their surname
        surname = scan.next(); //Allowing user to enter their details so that it can be scanned by the scanner 
        
        System.out.println("Please eneter your age"); //Display asking user to enter their age
        age = scan.nextInt(); //Allowing the user to enter their age so the scanner can scan it 
        CheckIdentity(name, surname, age); //Calling the method to check the users information
    }
    
    public static boolean CheckIdentity(String inN, String inS, int inA)
    {
        boolean check; //initialing the boolean
        if (inN.equals("Jack") && inS.equals("Khoza") && inA == 25) //Check the users details
        {
            check = true; //if the details the user gives matches the given details then it is true
            System.out.println("This is Jack");
        }
        else //else is used if the details are not true
        {
            System.out.println("This is not Jack"); //output if the users details are false
            check = false; //if users details are false then check will be false
        }
        return check; //returning the check
    }
}

