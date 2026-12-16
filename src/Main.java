
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private final BookManager manager;
    private final Scanner scanner;

    public Main() {
        manager = new BookManager();
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {

        Main app = null;

        try {
            app = new Main();
            app.run();

        } catch (IllegalStateException e) {
            System.out.println("Application error: " + e.getMessage());

        } finally {
            if (app != null) {
                app.manager.close();
                app.scanner.close();
            }
        }
    }


    public void run() {

        boolean running = true;

        while (running) {

            showMenu();

            int choice = readInt("Choose an option: ");

            switch (choice) {

                case 1 -> addBookFlow();
                case 2 -> listFlow();
                case 3 -> searchFlow();
                case 4 -> deleteFlow();
                case 5 -> lendFlow();
                case 6 -> returnFlow();
                case 7 -> categorySummaryFlow();
                case 8 -> highestRatedFlow();

                case 0 -> {
                    System.out.println(">> Goodbye!");
                    running = false;
                }

                default -> System.out.println(
                        ">> Invalid input. Please enter a number between 0 and 8."
                );
            }
        }
    }


    private void showMenu() {

        System.out.println();
        System.out.println("========== BOOK TRACKER ==========");
        System.out.println(" 1. Add a book");
        System.out.println(" 2. List books (sorted)");
        System.out.println(" 3. Search by title/author");
        System.out.println(" 4. Delete a book");
        System.out.println(" 5. Lend a book");
        System.out.println(" 6. Return a book");
        System.out.println(" 7. Summary: books per category");
        System.out.println(" 8. Summary: highest-rated book");
        System.out.println(" 0. Exit");
        System.out.println("==================================");
    }


    private void addBookFlow() {

        System.out.println("\n--- Add a Book ---");

        try {
            System.out.print("Title: ");
            String title = scanner.nextLine();

            System.out.print("Author: ");
            String author = scanner.nextLine();

            int pages = readIntInRange("Pages (1-10000): ", 1, 10000);

            Category category;

            while (true) {

                System.out.print("Category (FICTION, NON_FICTION, SCIENCE, HISTORY, TECHNOLOGY, BIOGRAPHY, OTHER): ");

                try {
                    category = Category.fromString(scanner.nextLine());
                    break;

                } catch (IllegalArgumentException e) {
                    System.out.println(">> Error: " + e.getMessage());
                    System.out.println(">> Please enter a valid category.");
                }
            }

            boolean read = readYesNo("Have you read it? (y/n): ");

            int rating = 0;

            if (read) {
                rating = readIntInRange("Rating (1-5): ", 1, 5);
            }

            Book book = manager.addBook(
                    title, author, pages, category, read, rating
            );

            System.out.println(
                    ">> Book added with ID " + book.getId() + "."
            );

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }


    private void listFlow() {

        System.out.println("\n--- List Books ---");

        if (manager.getAllBooks().isEmpty()) {
            System.out.println(">> No books found.");
            return;
        }

        System.out.println("1. Sort by title (A-Z)");
        System.out.println("2. Sort by rating (Highest First)");

        int choice = readIntInRange("Choose sorting method: ", 1, 2);

        BookSorter sorter;

        if (choice == 1) {
            sorter = new TitleSorter();
        } else {
            sorter = new RatingSorter();
        }

        List<Book> sortedBooks = manager.getSorted(sorter);

        System.out.println("\nSorting method: " + sorter.getName());
        System.out.println("----------------------------------");

        for (Book book : sortedBooks) {
            System.out.println(book);
        }
    }


    private void searchFlow() {

        System.out.println("\n--- Search Books ---");

        try {
            System.out.print("Enter title or author keyword: ");
            String keyword = scanner.nextLine();

            List<Book> results = manager.search(keyword);

            if (results.isEmpty()) {
                System.out.println(">> No matching books found.");
            } else {
                System.out.println(">> Search results:");

                for (Book book : results) {
                    System.out.println(book);
                }
            }

        } catch (IllegalArgumentException e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }


    private void deleteFlow() {

        System.out.println("\n--- Delete a Book ---");

        int id = readInt("Book ID: ");

        try {
            if (manager.deleteById(id)) {
                System.out.println(">> Book deleted successfully.");
            } else {
                System.out.println(">> Error: Book ID not found.");
            }

        } catch (IllegalStateException e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }


    private void lendFlow() {

        System.out.println("\n--- Lend a Book ---");

        int id = readInt("Book ID: ");

        System.out.print("Borrower name: ");
        String borrower = scanner.nextLine();

        try {
            if (manager.lendBook(id, borrower)) {
                System.out.println(
                        ">> Book is now lent to " + borrower.trim() + "."
                );
            } else {
                System.out.println(">> Error: Book ID not found.");
            }

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }


    private void returnFlow() {

        System.out.println("\n--- Return a Book ---");

        int id = readInt("Book ID: ");

        try {
            if (manager.returnBook(id)) {
                System.out.println(">> Book returned successfully.");
            } else {
                System.out.println(">> Error: Book ID not found.");
            }

        } catch (IllegalStateException e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }


    private void categorySummaryFlow() {

        System.out.println("\n--- Books Per Category ---");

        Map<Category, Integer> counts = manager.countPerCategory();

        for (Category category : Category.values()) {
            System.out.println(category + ": " + counts.get(category));
        }
    }


    private void highestRatedFlow() {

        System.out.println("\n--- Highest-Rated Book ---");

        Book book = manager.getHighestRatedBook();

        if (book == null) {
            System.out.println(">> No rated books found.");
        } else {
            System.out.println(
                    ">> Highest rated: "
                            + book.getTitle()
                            + " by "
                            + book.getAuthor()
                            + " (" + book.getRating() + "/5)"
            );
        }
    }


    private int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println(
                        ">> Invalid input. Please enter a number."
                );
            }
        }
    }


    private int readIntInRange(String prompt, int min, int max) {

        while (true) {

            int number = readInt(prompt);

            if (number >= min && number <= max) {
                return number;
            }

            System.out.println(
                    ">> Please enter a number between "
                            + min + " and " + max + "."
            );
        }
    }


    private boolean readYesNo(String prompt) {

        while (true) {

            System.out.print(prompt);

            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("y")) {
                return true;
            }

            if (answer.equalsIgnoreCase("n")) {
                return false;
            }

            System.out.println(
                    ">> Invalid input. Please enter y or n."
            );
        }
    }
}
