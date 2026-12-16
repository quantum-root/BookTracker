
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RatingSorter implements BookSorter {

    @Override
    public List<Book> sort(List<Book> books) {

        List<Book> sortedBooks = new ArrayList<>(books);

        sortedBooks.sort(
                Comparator.comparingInt(Book::getRating)
                        .reversed()
                        .thenComparing(
                                Book::getTitle,
                                String.CASE_INSENSITIVE_ORDER
                        )
        );

        return sortedBooks;
    }

    @Override
    public String getName() {
        return "Rating (Highest First)";
    }
}
