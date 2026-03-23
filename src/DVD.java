class DVD extends LibraryItem implements Loanable {
    private int duration;
    private boolean isAvailable = true;

    public DVD(String title, int duration, int year) {
        super(title, year);
        this.duration = duration;
    }

    @Override
    public void getItemDetails() {
        System.out.println("DVD: " + title + ", Year: " + year + ", Duration: " + duration + " mins, Available: " + isAvailable);
    }

    @Override
    public void checkout() {
        isAvailable = false;
        System.out.println("DVD '" + title + "' checked out.");
    }

    @Override
    public void returnItem() {
        isAvailable = true;
        System.out.println("DVD '" + title + "' returned.");
    }
}