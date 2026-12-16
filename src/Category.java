
public enum Category {

    FICTION,
    NON_FICTION,
    SCIENCE,
    HISTORY,
    TECHNOLOGY,
    BIOGRAPHY,
    OTHER;

    public static Category fromString(String text) {

        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Category cannot be empty."
            );
        }

        for (Category category : Category.values()) {

            if (category.name().equalsIgnoreCase(text.trim())) {
                return category;
            }
        }

        throw new IllegalArgumentException(
                "Unknown category: " + text
        );
    }
}
