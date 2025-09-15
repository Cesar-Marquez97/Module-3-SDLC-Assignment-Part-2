import java.util.ArrayList;
import java.util.Scanner;

/**
 * Cesar Marquez
 * CEN 3024C - Software Development 1
 * September 15, 2025
 * Patrons.java
 * This application will have the patron class and the 4 methods.
 */

public class Patron {

    Scanner scan = new Scanner(System.in);

    //creating the necessary variable for patrons
    String[] check = new String[4];

    String ID;
    String name;
    String address;
    String fine;

    int confirmation;
    int counter = 1;
    float fineCheck;
    boolean exists;

    /**
     * method: addPatron
     * parameters: ArrayList, String
     * return: none
     * purpose: add a patron to the system. Also check for format & duplicate
     */
    public void addPatron(ArrayList<String> patrons, String input) {

        //Takes the user input and breaks it down into 4 strings
        check = input.split("-");
        ID = check[0];
        name = check[1];
        address = check[2];
        fine = check[3];

        /**
         * The following condition statement will check for:
         * If the user enter the correct format
         * Check for duplicates patrons
         * Check for unique ID
         */

        if(input.contains("$")){
            System.out.println("wrong format,the dollar sign ($) is not allow\n");
        }
        else if(!fine.contains("$")){
            fineCheck = Float.parseFloat(fine);

            if(fineCheck < 0 || fineCheck > 250) {
                System.out.println("Sorry, the fines can only from $0 to $250\n");
            }
        }
        else if(!input.contains("-")){
            System.out.println("wrong format, the separate dash (-) is missing\n");
        }
        else if(!ID.matches("\\d{7}") || ID.isBlank()){
            System.out.println("Sorry, new patron needs to have 7 digits\n");
        }
        else if(name.isBlank()){
            System.out.println("Sorry, new patron needs to have a name\n");
        }
        else if(address.isBlank()){
            System.out.println("Sorry, new patron needs to have an address\n");
        }
        else if(patrons.contains(input)){
            System.out.println("Sorry, Patron already exits\n");
        }
        else if (patrons.toString().contains(ID)) {
            System.out.println("Sorry,this unique ID already exits\n");
        }

        else{
            patrons.add(input);
            System.out.println();
            System.out.println("The patron:");
            System.out.println(input);
            System.out.println("was successfully added to the list");
            System.out.println("Update List");
            listOverview(patrons);
        }
    }

    /**
     * method: removePatron
     * parameters: ArrayList<String> & string
     * return: none
     * purpose: remove a patron to the system. Also check if the patrons exits.
     */
    public void removePatron(ArrayList<String> patrons ,String id) {

        System.out.println("Please confirm, is this ID: " + id + " correct?");
        System.out.println("1) Yes");
        System.out.println("2) No");
        System.out.print("enter your choice: ");
        confirmation = scan.nextInt();
        scan.nextLine();

        if(confirmation == 1){

            exists = false;
            for(int i = 0; i < patrons.size(); i++){

                if(id.matches("\\d{7}") && patrons.get(i).contains(id)){
                    System.out.println("The patron witht the ID: : " + id);
                    System.out.println("Was successfully removed");
                    patrons.remove(i);
                    System.out.println("Update List");
                    listOverview(patrons);
                    exists = true;
                }
            }

            if(!id.matches("\\d{7}")){
                System.out.println("Sorry, Patron needs to have 7 digits\n");
            }
            else if(!exists){
                System.out.println("Patron does not exits\n");
            }
        }
        else if (confirmation == 2) {
            System.out.println("No worries,taking you back to the main menu\n");
        }
        else{
            System.out.println("Sorry wrong option, taking you back to the main menu\n");
        }

    }

    /**
     * method: listOverview
     * parameters: ArrayList
     * return: none
     * purpose: display the current content in the arrayList
     */
    public void listOverview(ArrayList<String> patronsList) {

        System.out.println("#####################################################################");
        for (String s : patronsList) {
            System.out.println(counter + ") " + s);
            counter++;
        }
        counter = 1;
        System.out.println("#####################################################################");

    }

    /**
     * method: menu
     * parameters: none
     * return: none
     * purpose: display the LMS main menu
     */
    public void menu() {

        System.out.println("\nWhat would you like to select?");
        System.out.println("==============================");
        System.out.println("|1) Add Patron                |");
        System.out.println("|2) Remove Patron             |");
        System.out.println("|3) List Overview             |");
        System.out.println("|4) Exit Program              |");
        System.out.println("|==============================");
        System.out.print("Enter your choice: ");
    }



}



