public class BookDetails {
    String title;
    String author;
    String price;


    void setDetails(String t, String a, String p) {
        title = t;
        author = a;
        price = p;
    }

    void displayDetails() {
        System.out.println(" Book title: " + title);
        System.out.println(" Author : " + author);
        System.out.println(" Price : $" + price);
    }

    public static void main(String[] args) {

        BookDetails book1 = new BookDetails();
        BookDetails book2 = new BookDetails();

        book1.setDetails("Oops", "xyz", "500");
        book2.setDetails("SQL", "abc", "1000");

        System.out.println("Book Details:");
        book1. displayDetails();
        book2. displayDetails();

    }
}
