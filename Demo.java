class Book {
    String title;
    int price;
    int pages;

    public Book(String title, int price, int pages) {
        this.title = title;
        this.price = price;
        this.pages = pages;
    }

    public void printBook() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("Pages: " + pages);
    }

    @Override
    public String toString() {
        return title + " (₹" + price + ", " + pages + " pages)";
    }
}

class Author {
    String name;
    int age;
    int authorID;
    Book book;

    public Author(String name, int age, int authorID, Book book) {
        this.name = name;
        this.age = age;
        this.authorID = authorID;
        this.book = book;
    }

    public void printAuthorInfo() {
        System.out.println("Author Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Author ID: " + authorID);
        System.out.println("Book Details: " + book);
    }
}

public class Demo {
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", 500, 350);
        Author a1 = new Author("Amit Sharma", 40, 101, b1);

        a1.printAuthorInfo();

        System.out.println("\nBook Details (separately):");
        b1.printBook();
    }
}
