
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class BookManager {

    private ArrayList<Book> books;
    private int nextId;
    private DatabaseManager databaseManager;

    public BookManager() {

        databaseManager = new DatabaseManager();
        books = new ArrayList<>();

        try {
            books.addAll(databaseManager.getAllBooks());

            nextId = 1;

            for (Book book : books) {
                if (book.getId() >= nextId) {
                    nextId = book.getId() + 1;
                }
            }

        } catch (SQLException e) {
            databaseManager.close();

            throw new IllegalStateException(
                    "Could not load books from database: "
                            + e.getMessage(), e
            );
        }
    }


    public Book addBook(String title, String author, int pages,
                        Category category, boolean read, int rating) {

        Book book = new Book(
                nextId, title, author, pages, category, read, rating
        );

        try {
            databaseManager.insertBook(book);
            books.add(book);
            nextId++;

            return book;

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Could not save the book: " + e.getMessage(), e
            );
        }
    }


    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }


    public List<Book> search(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException(
                    "Search keyword cannot be empty."
            );
        }

        String searchText = keyword.trim().toLowerCase();
        List<Book> results = new ArrayList<>();

        for (Book book : books) {

            if (book.getTitle().toLowerCase().contains(searchText)
                    || book.getAuthor().toLowerCase().contains(searchText)) {

                results.add(book);
            }
        }

        return results;
    }


    public boolean deleteById(int id) {

        Book book = findById(id);

        if (book == null) {
            return false;
        }

        try {
            if (databaseManager.deleteBook(id)) {
                books.remove(book);
                return true;
            }

            return false;

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Could not delete the book: " + e.getMessage(), e
            );
        }
    }


    public boolean lendBook(int id, String borrower) {

        Book book = findById(id);

        if (book == null) {
            return false;
        }

        book.lendTo(borrower);

        try {
            if (!databaseManager.updateBorrower(id, borrower)) {
                book.returnBook();
                return false;
            }
            return true;

        } catch (SQLException e) {
            book.returnBook();

            throw new IllegalStateException(
                    "Could not update the database: " + e.getMessage(), e
            );
        }
    }


    public boolean returnBook(int id) {

        Book book = findById(id);

        if (book == null) {
            return false;
        }

        String previousBorrower = book.getBorrower();

        book.returnBook();

        try {
            if (!databaseManager.updateBorrower(id, null)) {
                book.lendTo(previousBorrower);
                return false;
            }
            return true;

        } catch (SQLException e) {
            book.lendTo(previousBorrower);

            throw new IllegalStateException(
                    "Could not update the database: " + e.getMessage(), e
            );
        }
    }


    public List<Book> getLentBooks() {

        List<Book> lentBooks = new ArrayList<>();

        for (Book book : books) {
            if (book.isLent()) {
                lentBooks.add(book);
            }
        }

        return lentBooks;
    }


    public Map<Category, Integer> countPerCategory() {

        Map<Category, Integer> counts =
                new EnumMap<>(Category.class);

        for (Category category : Category.values()) {
            counts.put(category, 0);
        }

        for (Book book : books) {

            Category category = book.getCategory();

            counts.put(
                    category,
                    counts.get(category) + 1
            );
        }

        return counts;
    }


    public Book getHighestRatedBook() {

        Book highestRated = null;

        for (Book book : books) {

            if (book.getRating() > 0) {

                if (highestRated == null
                        || book.getRating() > highestRated.getRating()) {

                    highestRated = book;
                }
            }
        }

        return highestRated;
    }


    public List<Book> getSorted(BookSorter sorter) {

        if (sorter == null) {
            throw new IllegalArgumentException(
                    "Sorter cannot be null."
            );
        }

        return sorter.sort(getAllBooks());
    }


    private Book findById(int id) {

        for (Book book : books) {

            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }


    public void close() {
        databaseManager.close();
    }
}
