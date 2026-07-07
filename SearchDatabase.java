package ser322;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

/** Utility Class to SEARCH the Book Database from UI.
 *  Important: Do NOT close System.in here. We intentionally do not call scanner.close().
 *  @see UI
 */
public class SearchDatabase {

    // Connectivity and I/O
    private static Connection conn;
    private static Scanner scanner;
    private static boolean active;

    private SearchDatabase() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /** Entry point for the Search submenu. */
    public static void search(Connection connection) {
        active = true;
        try {
            conn = connection;
            // Reuse one Scanner on System.in; DO NOT CLOSE IT here.
            scanner = new Scanner(System.in);

            while (active) {
                System.out.println("What would you like to SEARCH?");
                System.out.println("1. Book");
                System.out.println("2. Buyer");
                System.out.println("3. Publisher");
                System.out.println("4. Author");
                System.out.println("5. Genre");
                System.out.println("6. Back to Main Menu");

                if (!scanner.hasNextInt()) {
                    // If input stream is closed or not an int
                    System.out.println("Invalid input. Returning to main menu.");
                    break;
                }
                int input = scanner.nextInt();
                scanner.nextLine(); // consume trailing newline

                try {
                    switch (input) {
                        case 1: searchBook(); break;
                        case 2: searchBuyer(); break;
                        case 3: searchPublisher(); break;
                        case 4: searchAuthor(); break;
                        case 5: searchGenre(); break;
                        case 6: active = false; break;
                        default: System.out.println("Invalid menu input. Please try again.");
                    }
                } catch (SQLException sqle) {
                    System.err.println("Search failed: " + sqle.getMessage());
                    sqle.printStackTrace();
                }
            }
        } catch (Exception e) {
            System.err.println("Uh Oh, Something went wrong while Searching. " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ===================== BOOK =====================
    private static void searchBook() throws SQLException {
        System.out.println("Search Book by: 1) Title  2) ISBN");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int how = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (how == 1) {
            System.out.println("Enter book title (partial match allowed): ");
            String title = scanner.nextLine();

            String sql = "SELECT ISBN, Title, Published_Date, Available_Copies, Publisher_Name " +
                         "FROM book WHERE Title LIKE ? ORDER BY Title";
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setString(1, "%" + title + "%");
            ResultSet rs = prep.executeQuery();
            int count = 0;
            while (rs.next()) {
                System.out.println("ISBN: " + rs.getString("ISBN") +
                        ", Title: " + rs.getString("Title") +
                        ", Published: " + rs.getDate("Published_Date") +
                        ", Copies: " + rs.getInt("Available_Copies") +
                        ", Publisher: " + rs.getString("Publisher_Name"));
                count++;
            }
            if (count == 0) System.out.println("No books matched your search.");
            rs.close();
            prep.close();
        } else if (how == 2) {
            System.out.println("Enter ISBN (exact): ");
            String raw = scanner.nextLine(); // bind as string for safety

            String sql = "SELECT ISBN, Title, Published_Date, Available_Copies, Publisher_Name " +
                         "FROM book WHERE ISBN = ?";
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setString(1, raw);
            ResultSet rs = prep.executeQuery();
            int count = 0;
            while (rs.next()) {
                System.out.println("ISBN: " + rs.getString("ISBN") +
                        ", Title: " + rs.getString("Title") +
                        ", Published: " + rs.getDate("Published_Date") +
                        ", Copies: " + rs.getInt("Available_Copies") +
                        ", Publisher: " + rs.getString("Publisher_Name"));
                count++;
            }
            if (count == 0) System.out.println("No book matched that ISBN.");
            rs.close();
            prep.close();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    // ===================== BUYER =====================
    private static void searchBuyer() throws SQLException {
        System.out.println("Search Buyer by: 1) Name  2) Card_Number");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int how = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (how == 1) {
            System.out.println("Enter name (partial match allowed): ");
            String name = scanner.nextLine();
            String sql = "SELECT Card_Number, Name, Address FROM buyer WHERE Name LIKE ? ORDER BY Name";
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setString(1, "%" + name + "%");
            ResultSet rs = prep.executeQuery();
            int count = 0;
            while (rs.next()) {
                System.out.println("Card_Number: " + rs.getInt("Card_Number") +
                        ", Name: " + rs.getString("Name") +
                        ", Address: " + rs.getString("Address"));
                count++;
            }
            if (count == 0) System.out.println("No buyers matched your search.");
            rs.close();
            prep.close();
        } else if (how == 2) {
            System.out.println("Enter Card_Number (exact): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid number.");
                scanner.nextLine();
                return;
            }
            int card = scanner.nextInt();
            scanner.nextLine();

            String sql = "SELECT Card_Number, Name, Address FROM buyer WHERE Card_Number = ?";
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setInt(1, card);
            ResultSet rs = prep.executeQuery();
            int count = 0;
            while (rs.next()) {
                System.out.println("Card_Number: " + rs.getInt("Card_Number") +
                        ", Name: " + rs.getString("Name") +
                        ", Address: " + rs.getString("Address"));
                count++;
            }
            if (count == 0) System.out.println("No buyer matched that card number.");
            rs.close();
            prep.close();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    // ===================== PUBLISHER =====================
    private static void searchPublisher() throws SQLException {
        System.out.println("Enter publisher name (partial match allowed): ");
        String name = scanner.nextLine();
        String sql = "SELECT Name, Address FROM publisher WHERE Name LIKE ? ORDER BY Name";
        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, "%" + name + "%");
        ResultSet rs = prep.executeQuery();
        int count = 0;
        while (rs.next()) {
            System.out.println("Name: " + rs.getString("Name") +
                    ", Address: " + rs.getString("Address"));
            count++;
        }
        if (count == 0) System.out.println("No publishers matched your search.");
        rs.close();
        prep.close();
    }

    // ===================== AUTHOR =====================
    private static void searchAuthor() throws SQLException {
        System.out.println("Enter author name (partial match allowed): ");
        String name = scanner.nextLine();
        String sql = "SELECT Name, Date_Of_Birth FROM author WHERE Name LIKE ? ORDER BY Name";
        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, "%" + name + "%");
        ResultSet rs = prep.executeQuery();
        int count = 0;
        while (rs.next()) {
            System.out.println("Name: " + rs.getString("Name") +
                    ", DOB: " + rs.getDate("Date_Of_Birth"));
            count++;
        }
        if (count == 0) System.out.println("No authors matched your search.");
        rs.close();
        prep.close();
    }

    // ===================== GENRE =====================
    private static void searchGenre() throws SQLException {
        System.out.println("Enter genre name (partial match allowed): ");
        String name = scanner.nextLine();
        String sql = "SELECT Name FROM genre WHERE Name LIKE ? ORDER BY Name";
        PreparedStatement prep = conn.prepareStatement(sql);
        prep.setString(1, "%" + name + "%");
        ResultSet rs = prep.executeQuery();
        int count = 0;
        while (rs.next()) {
            System.out.println("Name: " + rs.getString("Name"));
            count++;
        }
        if (count == 0) System.out.println("No genres matched your search.");
        rs.close();
        prep.close();
    }
}
