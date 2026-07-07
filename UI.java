package ser322;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;


/** Application for the Book Database provides a simple ser322.UI through CLI(Command Line Interface).
 *  Application shall implement the insert, update, delete, and querying functionalities.
 */
public class UI {
    //Static variables for connection to the SQL Database
    private static Connection conn;
    private static Scanner scanner;

    /**
     *
     * @param args inputs necessary for jdbc connectivity.
     */
    public static void main(String[] args){
        //If the program is called without the necessary inputs then notify user and return.
        if (args.length <= 0){
            System.out.println("Please provide the required args when calling the program:\n"+
                    "args[0]: url, args[1]: user, args[2]: password, args[3]: driver.");
            return;
        }
        try {
            //Initialize Driver Vars.
            final String URL = args[0];
            final String USER = args[1];
            final String PASSWORD = args[2];
            Class.forName(args[3]);
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Connected to database.");


            int input = 0; //int value to store user input
            scanner = new Scanner(System.in); //New scanner for user input

            boolean active = true;
            //App's Main loop continues until user decides to exit.
            do {
                //Show menu options to the user
                System.out.println("Welcome to the Books Database");
                System.out.println("Menu Options:");
                System.out.println("1. Add");
                System.out.println("2. Update");
                System.out.println("3. Delete");
                System.out.println("4. Search");
                System.out.println("5. Exit Program");

                input = scanner.nextInt();
                scanner.nextLine();//clear buffer

                //Run program based on user input
                switch (input) {
                    case 1:
                        AddToDatabase.add(conn);
                        break;
                    case 2:
                        UpdateDatabase.update(conn);
                        break;
                    case 3:
                        DeleteFromDatabase.delete(conn);
                        break;
                    case 4:
                        SearchDatabase.search(conn);
                        break;
                    case 5:
                        active = false;
                        break;
                    default:
                        System.out.println("The option you have select is invalid.\n" +
                                "Please try again with the options present.");

                }
            } while (active);

        } catch (SQLException e) {
            System.err.println("There was an issue establishing a connection with the database." + e.getMessage());
            System.err.println(e.getSQLState());
        } catch (ClassNotFoundException e) {
            System.err.println("There was an issue with the driver presented.\n" +
                    "Please double check you have inserted the correct driver.");
        }catch (Exception e){
            System.err.println("Something bad occurred in Main()." + e.getMessage());
            e.printStackTrace();
        }finally {
            try {
                if (conn != null) conn.close();
                else if (scanner != null)scanner.close();
            } catch (SQLException e) {
                System.err.println("Something terrible occurred while establishing a connection with the database!"
                + "A leak might've occured.");
                System.err.println(e.getMessage());
            } catch (Exception e){
                System.err.println("Something terrible occurred in Main()!");
                e.printStackTrace();
            }
        }
    }
}
