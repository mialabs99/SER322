package ser322;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;



/**Utility Class to Update the Book Database from ser322.UI.
 * @see UI
 */
public class UpdateDatabase {
    //Declare key variables for connectivity and I/O
    static Connection conn;
    static Scanner scanner;
    static boolean active;

    private UpdateDatabase() {
        // Prevent instantiation of the utility class
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**Update an existing element within the database
     * @param connection Get connection to database
     */ //I've Commented-out the Author
    public static void update(Connection connection){
        active = true;
        while (active) {//active should be updated when a method successfully runs.
            try {
                //Initialize key variables
                conn = connection; //Get connectivity
                scanner = new Scanner(System.in);

                //Show menu options to user
                System.out.println("Which type of element would you like to update in the database?");
                System.out.println("1. Book");
                System.out.println("2. Buyer");
                System.out.println("3. Publisher");
                System.out.println("4. Author");
                System.out.println("5. Genre");

                int input = 0; //int value to store user input
                input = scanner.nextInt();
                scanner.nextLine();

                //Each method shall set active = false upon successful completion.
                switch (input) {
                    case 1:
                        updateBook();
                        active = false;
                        break;
                    case 2:
                        updateBuyer();
                        active = false;
                        break;
                    case 3:
                        updatePublisher();
                        active = false;
                        break;
                    case 4:
                        updateAuthor();
                        active = false;
                        break;
                    case 5:
                        updateGenre();
                        active = false;
                        break;
                    default://User input is outside the scope of the menu options
                        System.out.println("Invalid menu input. Please try again.");
                        break;
                }
            }catch(SQLException e){
                System.err.println("Uh Oh, Something went wrong while Updating." + e.getMessage());
                e.printStackTrace();
            }catch (Exception e){
                System.err.println("Uh Oh, Something went wrong while Updating." + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    /**
     * Helper method to update a book in the database
     */
    private static void updateBook() throws SQLException{

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            //Get User input vars.
            System.out.println("Please enter the ISBN of the book you would like to update: ");
            int isbn = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Please enter the new Title of the book: ");
            String title = scanner.nextLine();

            System.out.println("Use the following format for the date: yyyy-MM-dd\n" +
                    "Please enter the new date it was published: ");
            String pubDate = scanner.nextLine();
            //Convert user input into date usable by SQL Database
            LocalDate localDate = LocalDate.parse(pubDate, formatter);
            Date sqlDate = Date.valueOf(localDate);

            System.out.println("Please enter the new number of available copies: ");
            int numCopies = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Please enter the new name of the publisher: ");
            String pubName = scanner.nextLine();
            //update
            String sql = "UPDATE book SET Title = ?, Published_Date = ?, Available_Copies = ?," +
                    "Publisher_Name = ? WHERE ISBN = ?";

            //Contact server to update
            PreparedStatement prep = conn.prepareStatement(sql);

            prep.setString(1, title);
            prep.setDate(2, sqlDate);
            prep.setInt(3, numCopies);
            prep.setString(4, pubName);
            prep.setInt(5, isbn);
            prep.executeUpdate();

            //Confirm that conn commits changes to database instance within server.
            //Print SUCCESS if commit is true.
            if (conn.getAutoCommit()) System.out.println("SUCCESS");
            else {
                conn.commit();
                System.out.println("SUCCESS");
            }

            //Close prepared statement. Don't Leak!
            prep.close();
    }

    /**
     * Helper method to update a buyer in the database
     */
    private static void updateBuyer() throws SQLException{
        //Get User input vars.
        System.out.println("Please enter the Card_Number of the Buyer you would like to update: ");
        int card_number = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Please enter the new name of the Buyer: ");
        String name = scanner.nextLine();
        System.out.println("Please enter the new address of the Buyer: ");
        String address = scanner.nextLine();

        //update satement
        String sql = "UPDATE buyer SET Name = ?, Address = ?" +
                "WHERE Card_Number = ?";
        PreparedStatement prep = conn.prepareStatement(sql);

        prep.setString(1, name);
        prep.setString(2, address);
        prep.setInt(3, card_number);
        prep.executeUpdate();

        //Confirm that conn commits changes to database instance within server.
        //Print SUCCESS if commit is true.
        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }

        //Close prepared statement. Don't Leak!
        prep.close();

    }

    /**
     * Helper method to update a publisher in the database
     */
    private static void updatePublisher() throws SQLException {
        //Get User input vars.
        System.out.println("Please enter the name of the Publisher you wish to update: ");
        String name = scanner.nextLine();
        System.out.println("Please enter the new address of the Publisher: ");
        String address = scanner.nextLine();

        //update statement
        String sql = "UPDATE publisher SET Address = ?" +
                "WHERE Name = ?";
        PreparedStatement prep = conn.prepareStatement(sql);

        prep.setString(1, address);
        prep.setString(2, name);
        prep.executeUpdate();

        //Confirm that conn commits changes to database instance within server.
        //Print SUCCESS if commit is true.
        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }

        //Close prepared statement. Don't Leak!
        prep.close();
    }

    /**
     * Helper method to update an author in the database
     */
    private static void updateAuthor() throws SQLException{
        //Get User input vars.
        System.out.println("Please enter the name of the Publisher you wish to update: ");
        String name = scanner.nextLine();
        System.out.println("Please enter the new address of the Publisher: ");
        String address = scanner.nextLine();

        //update statement
        String sql = "UPDATE publisher SET Address = ?" +
                "WHERE Name = ?";
        PreparedStatement prep = conn.prepareStatement(sql);

        prep.setString(1, address);
        prep.setString(2, name);
        prep.executeUpdate();


        //Confirm that conn commits changes to database instance within server.
        //Print SUCCESS if commit is true.
        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }

        //Close prepared statement. Don't Leak!
        prep.close();
    }

    /**
     * Helper method to update a genre in the database
     */
    private static void updateGenre() throws SQLException{
        //Get User input vars.
        System.out.println("Please enter the name of the Publisher you wish to update: ");
        String name = scanner.nextLine();
        System.out.println("Please enter the new address of the Publisher: ");
        String address = scanner.nextLine();

        //update satement
        String sql = "UPDATE publisher SET Address = ?" +
                "WHERE Name = ?";
        PreparedStatement prep = conn.prepareStatement(sql);

        prep.setString(1, address);
        prep.setString(2, name);
        prep.executeUpdate();

        //Confirm that conn commits changes to database instance within server.
        //Print SUCCESS if commit is true.
        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }

        //Close prepared statement. Don't Leak!
        prep.close();
    }
}
