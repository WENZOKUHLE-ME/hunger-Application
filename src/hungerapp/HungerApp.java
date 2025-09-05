/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerapp;
import java. util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class HungerApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Hey, what is your name?");
        String name = scanner.nextLine();
        
        System.out.println("Hi" + name + "Whats your fav meal?");
        String favMeal = scanner.nextLine();
        
        //Priming input => gains us entry inside the loop 
        System.out.println(name +" are you hungry ? ");
        String hungry = scanner.nextLine().toLowerCase();
        
        
        while (hungry.equals("yes")){
           System.out.println("You can take a bite of " + favMeal);
           
            System.out.println(name +"are you still hungry ?");
            hungry = scanner.nextLine().toLowerCase();
        
        }
        System.out.println("You are now full.");
    }
    
}
