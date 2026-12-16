
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    private static final String DATABASE_URL =
            "jdbc:sqlite:booktracker.db";

    private Connection connection;

    public DatabaseManager() {
        try {
            connection = DriverManager.getConnection(DATABASE_URL);
            createTable();

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Could not connect to the database: " + e.getMessage(), e
            );
        }
    }


    private void createTable() throws SQLException {

        String sql = """
                CREATE TABLE IF NOT EXISTS books (
                    id INTEGER PRIMARY KEY,
                    title TEXT NOT NULL,
                    author TEXT NOT NULL,
                    pages INTEGER NOT NULL,
                    category TEXT NOT NULL,
                    is_read INTEGER NOT NULL,
                    rating INTEGER NOT NULL,
                    borrower TEXT
                )
                """;

        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }


    public void insertBook(Book book) throws SQLException {

        String sql = """
                INSERT INTO books
                (id, title, author, pages, category, is_read, rating, borrower)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, book.getId());
            statement.setString(2, book.getTitle());
            statement.setString(3, book.getAuthor());
            statement.setInt(4, book.getPages());
            statement.setString(5, book.getCategory().name());
            statement.setInt(6, book.isRead() ? 1 : 0);
            statement.setInt(7, book.getRating());
            statement.setString(8, book.getBorrower());

            statement.executeUpdate();
        }
    }


    public List<Book> getAllBooks() throws SQLException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM books ORDER BY id";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {

                Book book = new Book(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getInt("pages"),
                        Category.fromString(
                                resultSet.getString("category")
                        ),
                        resultSet.getInt("is_read") == 1,
                        resultSet.getInt("rating")
                );

                String borrower = resultSet.getString("borrower");

                if (borrower != null) {
                    book.lendTo(borrower);
                }

                books.add(book);
            }
        }

        return books;
    }


    public boolean deleteBook(int id) throws SQLException {

        String sql = "DELETE FROM books WHERE id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;
        }
    }


    public boolean updateBorrower(int id, String borrower)
            throws SQLException {

        String sql = "UPDATE books SET borrower = ? WHERE id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, borrower);
            statement.setInt(2, id);

            return statement.executeUpdate() > 0;
        }
    }


    public void close() {

        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }

        } catch (SQLException e) {
            System.out.println(
                    "Database closing error: " + e.getMessage()
            );
        }
    }
}
