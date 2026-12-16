
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TitleSorter implements BookSorter {

    @Override
    public List<Book> sort(List<Book> books) {

        List<Book> sortedBooks = new ArrayList<>(books);

        sortedBooks.sort(
                Comparator.comparing(
                        Book::getTitle,
                        String.CASE_INSENSITIVE_ORDER
                )
        );

        return sortedBooks;
    }

    @Override
    public String getName() {
        return "Title (A-Z)";
    }
}
