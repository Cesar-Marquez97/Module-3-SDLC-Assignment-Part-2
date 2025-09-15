import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Cesar Marquez
 * CEN 3024C - Software Development 1
 * September 15, 2025
 * Main.java
 * This application is for the LMS Project.
 * It will have the UI and the user will be able to interact with the program.
 */

public class Main {

    public static void main(String[] args) {

        Patron patron = new Patron();

        ArrayList<String> patronsList = new ArrayList<>();

        //scanner for main
        Scanner sc = new Scanner(System.in);

        //creating the necessary variable for main
        int choice;
        String userFile;
        boolean exits = false;

        System.out.println("=====================================");
        System.out.println("|     Library Management System     |");
        System.out.println("=====================================");

        do{

            System.out.print("Please enter the your file: ");
            userFile = sc.nextLine();

            Path path = Paths.get(userFile);
            //try and catch for file opening if it works
            try{

                BufferedReader br = Files.newBufferedReader(path);
                String line;

                System.out.println();
                System.out.println("File: " + userFile+ " was successfully found\n");

                //Getting the data from the file and storing into the ArrayList
                while ((line = br.readLine()) != null) {
                    patronsList.add(line);
                }
                br.close();

                if(patronsList.isEmpty()) {
                    System.out.println("==================================");
                    System.out.println("The content of your file is empty ");
                    System.out.println("==================================");
                    exits = true;
                }
                else{
                    System.out.println("=========================");
                    System.out.println("The content of this file");
                    System.out.println("=========================");
                    patron.listOverview(patronsList);
                    exits = true;
                }

            } catch (IOException e) {
                System.out.println("File not found please try again.");
            }
        }while(exits == false);


        /**
         * This exit-controlled loop will have the UI
         * Will display the menu with the four options
         * Option 4 will exit & update the user file.
         */

        do{

            patron.menu();
            choice = sc.nextInt();
            sc.nextLine();

            if(choice <= 0 || choice > 4){

                System.out.println("Invalid choice.");
                System.out.println("Valid input option: 1 , 2 , 3 or 4");
            }

            else if(choice == 1){

                //The following condition statement will call the addPatron method

                System.out.println("=================");
                System.out.println("Add Patron Option");
                System.out.println("=================");
                System.out.println("To add a new patron in the system, this is the format:");
                System.out.println("7-digit ID-Name-Address-Over due fine ranging from 0 to 250");
                System.out.println("Example:");
                System.out.println("1234567-Cesar Marquez-1800 South Kirkman Road Orlando, FL 32811-20.25");
                System.out.println();

                System.out.println("Current List:");
                patron.listOverview(patronsList);
                System.out.println("Enter new patron in the system:");
                String input = sc.nextLine();

                if(input.isBlank()){
                    System.out.println("Wrong input, Each patron needs to have a unique 7-digit number, name, address, and overdue fine amount, ranging anywhere from $0 to $250.");
                    System.out.println("Please try again\n");
                }
                else{
                    patron.addPatron(patronsList, input);
                }
            }
            else if(choice == 2){

                //The following condition statement will call the removePatron method

                if(patronsList.isEmpty()){
                    System.out.println("====================");
                    System.out.println("Remove Patron Option");
                    System.out.println("====================");
                    System.out.println();

                    System.out.println("There is no data in the system.");
                    System.out.println("Cannot remove any patrons in the system.");

                }
                else{
                    System.out.println("====================");
                    System.out.println("Remove Patron Option");
                    System.out.println("====================");
                    System.out.println();

                    System.out.println("Current List:");
                    patron.listOverview(patronsList);
                    System.out.println("which one would you like to remove?");
                    System.out.print("Enter patrons ID number: ");
                    String id = sc.nextLine();

                    if(id.isBlank()){
                        System.out.println("Wrong input, Each patron needs to have a unique 7-digit number");
                        System.out.println("Please try again\n");
                    }
                    else{
                        patron.removePatron(patronsList, id);
                    }
                }

            }
            else if(choice == 3){

                //The following condition statement will call the listOverview method
                System.out.println();
                System.out.println("====================");
                System.out.println("List Overview Option");
                System.out.println("====================");
                patron.listOverview(patronsList);
            }

            else{

                /**
                 * Option 4: User exit the program.
                 * The user file will be updated with all the changes.
                 */

               try {

                   System.out.println("===================");
                   System.out.println("Exit Program Option");
                   System.out.println("===================");

                  //Updating the user file with the new data.
                   Path exitPath = Paths.get(userFile);
                   Files.write(exitPath, patronsList);

                   System.out.println("File: " + userFile + " has been successfully updated with the following patrons:");
                   patron.listOverview(patronsList);
                   System.out.println("Thank you for using LMS program ");
                   System.out.println("Have a nice day!");
               }
               catch (IOException e) {
                   System.out.println("===================");
                   System.out.println("Exit Program Option");
                   System.out.println("===================");
                   System.out.println("Sorry, unable to write to file");
                   System.out.println("Retry the program again");
                   e.printStackTrace();
               }

            }

        }while(choice != 4);

        //closing scanner
        sc.close();
    }

}
