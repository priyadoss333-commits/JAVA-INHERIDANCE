class LibraryItem {
    int id;
    String title;
    int year;

    static int totalItems = 0;

    LibraryItem() {
        id = 0;
        title = "Not Assigned";
        year = 0;
        totalItems++;
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        totalItems++;
    }

    LibraryItem(LibraryItem item) {
        id = item.id;
        title = item.title;
        year = item.year;
        totalItems++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    double lateFee(int days) {
        return days * 2.0;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year, String author,
                  int pages, int edition, boolean isRestricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    double lateFee(int days) {
        return -1;
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }

    Magazine(int id, String title, int year, int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine m) {
        super(m);
        issueNumber = m.issueNumber;
        publisher = m.publisher;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    double lateFee(int days) {
        return days * 1.0;
    }
}

class Main {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Programming", 2025, "James", 500);
        ReferenceBook r1 = new ReferenceBook(
            102, "Computer Science", 2024, "Robert", 800, 2, true);
        Magazine m1 = new Magazine(
            103, "Technology Today", 2026, 10, "ABC Publications");
        Book b2 = new Book(b1);

        LibraryItem[] items = {b1, r1, m1, b2};

        System.out.println("LIBRARY MANAGEMENT SYSTEM");

        for (LibraryItem item : items) {
            System.out.println("\\n----------------------");
            item.display();

            double fee = item.lateFee(5);

            if (fee == -1) {
                System.out.println("Borrowing: Not Allowed");
                System.out.println("Late Fee: Not Applicable");
            } else {
                System.out.println("Late Fee for 5 Days: Rs." + fee);
            }
        }

        System.out.println("\\nTotal Library Items Created: " + LibraryItem.totalItems);
    }
}
