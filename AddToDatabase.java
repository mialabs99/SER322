package ser322;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.sql.Connection;

/**Utility Class to Add a tuple in the Book Database from ser322.UI.
 * @see UI
 */
//TODO: Add relationship methods
public class AddToDatabase{
    private static Scanner scanner;
    private static boolean active;
    private static Connection conn;

    private AddToDatabase() {
        // Prevent instantiation of the utility class
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /** Add a new element to the database
     *
     */
    public static void add(Connection connection){
        active = true;
        while(active){//active should be updated when a method successfully runs.
            try {
                conn = connection;
                scanner = new Scanner(System.in);
                //Show menu options to user
                System.out.println("Which type of element/relationship would you like to add to the database?");
                System.out.println("1. Book");
                System.out.println("2. Buyer");
                System.out.println("3. Publisher");
                System.out.println("4. Author");
                System.out.println("5. Genre");
                System.out.println("6. Book Sold");
                System.out.println("7. Author Wrote");
                System.out.println("8. Books Genre");

                int input = 0; //int value to store user input
                input = scanner.nextInt();
                scanner.nextLine();//clear buffer

                switch (input) {
                    //Add book
                    case 1:
                        addBook();
                        active = false;
                        break;
                    //Add buyer
                    case 2:
                        addBuyer();
                        active = false;
                        break;
                    case 3:
                        addPublisher();
                        active = false;
                        break;
                    case 4:
                        addAuthor();
                        active = false;
                        break;
                    case 5:
                        addGenre();
                        active = false;
                        break;
                    case 6:
                        addBuys();
                        active = false;
                        break;
                    case 7:
                        addWrites();
                        active = false;
                        break;
                    case 8:
                        addBook_Genre();
                        active = false;
                        break;
                    default://User input is outside the scope of the menu options
                        System.out.println("Invalid menu input. Please try again.");
                        return;

                }
            }catch(SQLException e){
                e.printStackTrace();
            }
//            finally {
//                scanner.close();
//            }
        }
    }

    /**Helper method to add a book to the database
     *@throws SQLException
     */
    private static void addBook() throws SQLException{
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.println("Please enter the book ISBN: ");
        int isbn = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Please enter the book title: ");
        String title = scanner.nextLine();

        System.out.println("Use the following format for the date: yyyy-MM-dd\n" + "Please enter the date it was published: ");
        String pubDate = scanner.nextLine();
        //Convert user input into date usable by SQL Database
        LocalDate localDate = LocalDate.parse(pubDate, formatter);
        Date sqlDate = Date.valueOf(localDate);

        System.out.println("Please enter the number of available copies: ");
        int numCopies = scanner.nextInt();
        scanner.nextLine();//clear buffer

        System.out.println("Please enter the name of the publisher: ");
        String pubName = scanner.nextLine();

        String sql = "INSERT INTO book\n" +
                "VALUES (?, ?, ?, ?, ?);";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setInt(1, isbn);
        prep.setString(2, title);
        prep.setDate(3, sqlDate);
        prep.setInt(4, numCopies);
        prep.setString(5, pubName);
        //execute the sql insert query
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

    /** Helper method to add a buyer to the database.
     *@throws SQLException
     */

    private static void addBuyer() throws SQLException{
        System.out.println("Reminder: When entering an input press <Enter> to allow the program to process.");

        System.out.println("Please enter the Name of the Buyer: ");
        final String name = scanner.nextLine();
        System.out.println("Please enter the address of the Buyer: ");
        final String address = scanner.nextLine();
        System.out.println("Please enter the Card_Number: ");
        final int card_number = scanner.nextInt();

        String sql = "INSERT INTO BUYER SET (Card_Number, Name, Address)" +
                " VAlUES (?, ?, ?)Card_Number = ?,";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setInt(1, card_number);
        prep.setString(2, name);
        prep.setString(3, address);
        prep.executeUpdate();

        prep.close();

    }

    /** Helper method to add a publisher to the database
     *@throws SQLException
     */
    private static void addPublisher() throws SQLException{
        System.out.println("Please enter the name of the publisher: ");
        String pubName = scanner.nextLine();
        System.out.println("Please enter the address of the publisher: ");
        String pubAddress = scanner.nextLine();

        String sql = "INSERT INTO publisher(Name, Address)" +
                "VALUES(?, ?)";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, pubName);
        prep.setString(2, pubAddress);
        prep.executeUpdate();

        prep.close();
    }

    /** Helper method to add an author to the database
     *@throws SQLException
     */
    private static void addAuthor() throws SQLException{
        System.out.println("Please enter the name of the author: ");
        String name = scanner.nextLine();
        System.out.println("Please enter the author's date of birth: ");
        String dob = scanner.nextLine();

        String sql = "INSERT INTO author(Name, Date_Of_Birth) " +
                "VALUES(?, ?)";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, name);
        prep.setString(2, dob);
        prep.executeUpdate();

        prep.close();
    }

    /** Helper method to add a genre to the database
     *@throws SQLException
     */
    private static void addGenre() throws SQLException{
        System.out.println("Please enter the name of the genre: ");
        String name = scanner.nextLine();

        String sql = "INSERT INTO genre(Name) " +
                "VALUES(?)";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1,name);
        prep.executeUpdate();


        prep.close();
    }

    /** Helper method to add what customer bought what book to the database
     *@throws SQLException
     */
    private static void addBuys() throws SQLException {
        System.out.println("Please enter the buyer's card number: ");
        int card_number = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Please enter the book ISBN: ");
        int isbn = scanner.nextInt();
        scanner.nextLine();

        String sql = "INSERT INTO buys\n" +
                "VALUES (?, ?);";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setInt(1, card_number);
        prep.setInt(2, isbn);
        prep.executeUpdate();

        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }
        prep.close();
    }

    /** Helper method to add what author wrote what book to the database
     *@throws SQLException
     */
    private static void addWrites() throws SQLException {
        System.out.println("Please enter the name of the author: ");
        String name = scanner.nextLine();

        System.out.println("Please enter the book ISBN: ");
        int isbn = scanner.nextInt();
        scanner.nextLine();

        String sql = "INSERT INTO writes\n " +
                "VALUES (?, ?);";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, name);
        prep.setInt(2, isbn);
        prep.executeUpdate();

        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }
        prep.close();
    }

    /** Helper method to add a genre of a book to the database
     *@throws SQLException
     */
    private static void addBook_Genre() throws SQLException {
        System.out.println("Please enter the name of the genre: ");
        String name = scanner.nextLine();

        System.out.println("Please enter the book ISBN: ");
        int isbn = scanner.nextInt();
        scanner.nextLine();

        String sql = "INSERT INTO book_genre(Genre_Name, Book_ISBN) " +
                "VALUES (?, ?)";

        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, name);
        prep.setInt(2, isbn);
        prep.executeUpdate();

        if (conn.getAutoCommit()) System.out.println("SUCCESS");
        else {
            conn.commit();
            System.out.println("SUCCESS");
        }
        prep.close();
    }
}
