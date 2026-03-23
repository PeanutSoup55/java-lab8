class Book extends LibraryItem implements Loanable {
    private String author;
    private boolean isAvailable = true;

    public Book(String title, String author, int year) {
        super(title, year);
        this.author = author;
    }

    @Override
    public void getItemDetails() {
        System.out.println("Book: " + title + " by " + author + ", Year: " + year + ", Available: " + isAvailable);
    }

    @Override
    public void checkout() {
        isAvailable = false;
        System.out.println("Book '" + title + "' checked out.");
    }

    @Override
    public void returnItem() {
        isAvailable = true;
        System.out.println("Book '" + title + "' returned.");
    }
}