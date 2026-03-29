// Derived class
class Encyclopedia extends Book {
    private String edition;
    private int numberOfPages;

    // Setters
    public void setEdition(String edition) {
        this.edition = edition;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    // Overriding method
    @Override
    public void printInfo() {
        super.printInfo(); // call base class method
        System.out.println("   Edition: " + edition);
        System.out.println("   Number of Pages: " + numberOfPages);
    }
}