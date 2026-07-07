package ser322;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.Connection;

/**Utility Class to delete a tuple from the Book Database from ser322.UI.
 * @see UI
 */
public class DeleteFromDatabase{
    //Declare connectivity and I/O
    private static Scanner scanner;
    private static Connection conn;
    //Allows loop to continue.
    private static boolean active;

    private DeleteFromDatabase() {
        // Prevent instantiation of the utility class
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /** Delete an existing element from the database
     *
     */
    public static void delete(Connection connection) {
        active = true;
        while (active) {//active should be updated when a method successfully runs.
            try {
                //Initialize key variables
                conn = connection; //Get connectivity
                scanner = new Scanner(System.in);

                //Show menu options to user
                System.out.println("Which type of element would you like to delete in the database?");
                System.out.println("1. Book");
                System.out.println("2. Buyer");
                System.out.println("3. Publisher");
                System.out.println("4. Author");
                System.out.println("5. Genre");

                int input = 0; //int value to store user input
                input = scanner.nextInt();
                scanner.nextLine();//clear buffer

                switch (input) {
                    case 1:
                        deleteBook();
                        active = false;
                        break;
                    case 2:
                        deleteBuyer();
                        active = false;
                        break;
                    case 3:
                        deletePublisher();
                        active = false;
                        break;
                    case 4:
                        deleteAuthor();
                        active = false;
                        break;
                    case 5:
                        deleteGenre();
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


    /**Deletes a tuple from the Book Relation.
     *
     * @throws SQLException
     */
    private static void deleteBook() throws SQLException{
        System.out.println("Please enter the ISBN of the book you'd like to delete: ");
        int isbn = scanner.nextInt();
        scanner.nextLine();

        String sql = "DELETE FROM book WHERE ISBN = ?";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setInt(1, isbn);
        prep.executeUpdate();

        //Confirm that conn commits changes to database instance within server.
        //Print SUCCESS if commit is true.
        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }

        //No leaks!
        prep.close();
    }

    /**
     * Deletes a tuple from the Buyer Relation
     * @throws SQLException
     */
    private static void deleteBuyer() throws SQLException{
        System.out.println("Please enter the name of the buyer you'd like to delete: ");
        String name = scanner.nextLine();

        String sql = "DELETE FROM buyer WHERE Name = ?";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, name);
        prep.executeUpdate();

        //Confirm that conn commits changes to database instance within server.
        //Print SUCCESS if commit is true.
        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }

        //No leaks!
        prep.close();
    }

    /**
     * Deletes a tuple from the Publisher Relation
     * @throws SQLException
     */
    private static void deletePublisher() throws SQLException{
        System.out.println("Please enter the name of the publisher you'd like to delete: ");
        String name = scanner.nextLine();

        String sql = "DELETE FROM publisher WHERE Name = ?";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, name);
        prep.executeUpdate();

        //Confirm that conn commits changes to database instance within server.
        //Print SUCCESS if commit is true.
        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }

        //No leaks!
        prep.close();
    }

    /**
     * Deletes a tuple from the Author Relation
     * @throws SQLException
     */
    private static void deleteAuthor() throws SQLException{
        System.out.println("Please enter the name of the author you'd like to delete: ");
        String name = scanner.nextLine();

        String sql = "DELETE FROM author WHERE Name = ?";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, name);
        prep.executeUpdate();

        //Confirm that conn commits changes to database instance within server.
        //Print SUCCESS if commit is true.
        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }

        //No leaks!
        prep.close();
    }

    /**
     * Deletes a tuple from the Genre Relation
     * @throws SQLException
     */
    private static void deleteGenre() throws SQLException{
        System.out.println("Please enter the name of the genre you'd like to delete: ");
        String name = scanner.nextLine();

        String sql = "DELETE FROM genre WHERE Name = ?";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, name);
        prep.executeUpdate();

        //Confirm that conn commits changes to database instance within server.
        //Print SUCCESS if commit is true.
        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }

        //No leaks!
        prep.close();
    }
}
