package library;

public abstract class LibraryItem {

    private final String id;
    private String title;
    private boolean borrowed;
    private static int totalItemsCreated = 0;
    private static int nextNumber = 1;

    public LibraryItem(String title) {
        setTitle(title);
        id = "ITEM-" + nextNumber++;
        borrowed = false;
        totalItemsCreated++;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid title");
        }
        this.title = title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public static int getTotalItemsCreated() {
        return totalItemsCreated;
    }

    public void markBorrowed() {
        borrowed = true;
    }

    public void markReturned() {
        borrowed = false;
    }

    public void displayInfo() {
        System.out.println(getId() + " | " + getTitle()
                + " | " + getType()
                + " | loan: " + getLoanPeriodDays() + " days"
                + " | " + (isBorrowed() ? "OUT" : "available"));
    }

    public abstract int getLoanPeriodDays();

    public abstract String getType();
}