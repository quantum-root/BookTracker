
public class Book {

    private int id;
    private String title;
    private String author;
    private int pages;
    private Category category;
    private boolean read;
    private int rating;
    private String borrower;

    public Book(int id, String title, String author, int pages,
                Category category, boolean read, int rating) {

        if (id <= 0) {
            throw new IllegalArgumentException("Book ID must be positive.");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }

        if (pages < 1 || pages > 10000) {
            throw new IllegalArgumentException(
                    "Page count must be between 1 and 10000."
            );
        }

        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null.");
        }

        if (read && (rating < 1 || rating > 5)) {
            throw new IllegalArgumentException(
                    "A read book must have a rating between 1 and 5."
            );
        }

        if (!read && rating != 0) {
            throw new IllegalArgumentException(
                    "An unread book must have a rating of 0."
            );
        }

        this.id = id;
        this.title = title.trim();
        this.author = author.trim();
        this.pages = pages;
        this.category = category;
        this.read = read;
        this.rating = rating;
        this.borrower = null;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isRead() {
        return read;
    }

    public int getRating() {
        return rating;
    }

    public String getBorrower() {
        return borrower;
    }

    public boolean isLent() {
        return borrower != null;
    }

    public void lendTo(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Borrower name cannot be empty."
            );
        }

        if (isLent()) {
            throw new IllegalStateException(
                    "This book is already lent to " + borrower + "."
            );
        }

        borrower = name.trim();
    }

    public void returnBook() {
        if (!isLent()) {
            throw new IllegalStateException(
                    "This book is not currently lent."
            );
        }

        borrower = null;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Title: " + title +
                " | Author: " + author +
                " | Pages: " + pages +
                " | Category: " + category +
                " | Read: " + (read ? "Yes" : "No") +
                " | Rating: " + rating + "/5" +
                " | Borrower: " +
                (isLent() ? borrower : "On shelf");
    }
}
