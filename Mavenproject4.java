/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject4;

import java.util.Scanner;

/**
 *
 * @author tebogo nkosi
 */
public class Mavenproject4 {

    public static void main(String[] args) {
        
    //Declarations
    String firstName;
    String lastName;
    String userName = null;
    String passWord = null;
    String phoneNum;
    String username;
    String password;
    boolean isValid = false;
        
    //first and last name
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter first name: ");
    firstName = scanner.nextLine();
            
    System.out.print("Enter last name: ");
    lastName = scanner.nextLine();
           
    //Creating a username
    while(!isValid){
        System.out.print("Enter your username: ");
        userName = scanner.nextLine();
                
        if(userName.contains("_") && userName.length() <= 5){
            isValid = true;
            System.out.println("Username successfully captured.");
            }
            else{
                System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            }
            }
            
    //Creating a password
    isValid = false;
    
    while(!isValid){
        System.out.print("Enter your password: ");
        passWord = scanner.nextLine();
                
        boolean hasUppercase = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
                
                
        for (int i = 0; i < passWord.length(); i++){
            char ch = passWord.charAt(i);                    
            if(Character.isUpperCase(ch)){
                hasUppercase = true;
            }
            if(Character.isDigit(ch)){
                hasNumber = true;
            }
            if(!Character.isLetterOrDigit(ch)){
                hasSpecial = true;
            }
            }
                
        if (passWord.length() >= 8 && hasUppercase && hasNumber && hasSpecial){
            isValid = true;
            System.out.println("Password susccessfully captured.");
            }
        else{
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        }
        }
            
    //phone Number
    String regex = "\\+27\\d{9}";
    
    isValid = false;
    
    while(!isValid){
        
        System.out.print("Enter your phone number with country code +27: ");
        phoneNum = scanner.nextLine();
                
        if(phoneNum.matches(regex) && phoneNum.contains("+27") && phoneNum.length() <= 12){
            isValid = true;
            System.out.println("Cell phone number successfully added.");
        }
        else{
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }
        }
            
    //Login
    isValid = false;
           
    while(!isValid){
        System.out.println("LOGIN");
                
        System.out.print("Enter your username: ");
        username = scanner.nextLine();
                
        System.out.print("Enter your password: ");
        password = scanner.nextLine();
                
        if(username.equals(userName) && password.equals(passWord)){
            isValid = true;
            System.out.println("Welcome " + firstName + " " + lastName + " " + "it is great to you again.");
        }
        else{
            System.out.println("Username or password incorrect, please try again.");
        }
        }         
    }
}