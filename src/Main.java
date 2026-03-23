public static void processLibraryItem(LibraryItem item) {
    System.out.println("Processing Item:");

    item.getItemDetails();

    if (item instanceof Loanable) {
        Loanable loanItem = (Loanable) item;
        loanItem.checkout();
        loanItem.returnItem();
    } else {
        System.out.println("This item is not loanable.");
    }

    System.out.println();
}
void main() {
    Book book = new Book("The Alchemest", "Paul Coeltho", 1993);
    Magazine magazine = new Magazine("National Geographic", "Science", 2022);
    DVD dvd = new DVD("Inception", 148, 2010);
    processLibraryItem(book);
    processLibraryItem(magazine);
    processLibraryItem(dvd);
}
