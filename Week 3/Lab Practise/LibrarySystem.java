public class LibrarySystem {
    public static void main(String[] args) {
        // 📚 Create an array of books
        Book[] books = new Book[3];
        books[0] = new Book("The Hobbit", "J.R.R. Tolkien");
        books[1] = new Book("1984", "George Orwell");
        books[2] = new Book("To Kill a Mockingbird", "Harper Lee");

        // 👤 Create an array of members
        Member[] members = new Member[2];
        members[0] = new Member("Alice");
        members[1] = new Member("Bob");

        // 🔁 Borrow books
        members[0].borrowBook(books[0]); // Alice borrows "The Hobbit"
        members[0].borrowBook(books[1]); // Alice borrows "1984"
        members[1].borrowBook(books[1]); // Bob tries to borrow "1984" again (already issued)

        // 📄 Display all books
        for (Book b : books) {
            b.displayBookInfo();
        }

        // 🔁 Return a book
        members[0].returnBook("B001", books); // Alice returns "The Hobbit"

        // 🔁 Bob tries again
        members[1].borrowBook(books[0]); // Bob borrows "The Hobbit"

        // 👤 Display member info
        for (Member m : members) {
            m.displayMemberInfo();
        }

        // 📊 Show static stats
        System.out.println("Total books in library: " + Book.getTotalBooks());
        System.out.println("Books currently available: " + Book.getAvailableBooks());
    }
}

// =======================
// 📘 Book Class
// =======================
class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    private static int totalBooks = 0;
    private static int availableBooks = 0;
    private static int idCounter = 1;

    public Book(String title, String author) {
        this.bookId = generateBookId();
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        totalBooks++;
        availableBooks++;
    }

    private static String generateBookId() {
        return "B" + String.format("%03d", idCounter++);
    }

    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            availableBooks--;
            System.out.println(title + " has been issued.");
        } else {
            System.out.println(title + " is already issued.");
        }
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            availableBooks++;
            System.out.println(title + " has been returned.");
        }
    }

    public void displayBookInfo() {
        System.out.println("Book ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Available: " + (isAvailable ? "Yes" : "No"));
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getBookId() {
        return bookId;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public static int getAvailableBooks() {
        return availableBooks;
    }

    public String getTitle() {
        return title;
    }
}

// =======================
// 👤 Member Class
// =======================
class Member {
    private String memberId;
    private String memberName;
    private String[] booksIssued;
    private int bookCount;

    private static int idCounter = 1;

    public Member(String memberName) {
        this.memberId = generateMemberId();
        this.memberName = memberName;
        this.booksIssued = new String[5]; // Max 5 books per member
        this.bookCount = 0;
    }

    private static String generateMemberId() {
        return "M" + String.format("%03d", idCounter++);
    }

    public void borrowBook(Book book) {
        if (bookCount >= booksIssued.length) {
            System.out.println(memberName + " has reached the limit of issued books.");
            return;
        }

        if (book.isAvailable()) {
            book.issueBook();
            booksIssued[bookCount++] = book.getBookId();
            System.out.println(memberName + " borrowed \"" + book.getTitle() + "\"");
        } else {
            System.out.println(book.getTitle() + " is currently not available.");
        }
    }

    public void returnBook(String bookId, Book[] books) {
        boolean found = false;
        for (int i = 0; i < bookCount; i++) {
            if (booksIssued[i].equals(bookId)) {
                // Shift array elements
                for (int j = i; j < bookCount - 1; j++) {
                    booksIssued[j] = booksIssued[j + 1];
                }
                booksIssued[--bookCount] = null;
                found = true;
                break;
            }
        }

        if (found) {
            for (Book b : books) {
                if (b.getBookId().equals(bookId)) {
                    b.returnBook();
                    System.out.println(memberName + " returned \"" + b.getTitle() + "\"");
                    return;
                }
            }
        } else {
            System.out.println("Book ID " + bookId + " not found in " + memberName + "'s issued list.");
        }
    }

    public void displayMemberInfo() {
        System.out.println("Member ID: " + memberId + " | Name: " + memberName);
        System.out.print("Books Issued: ");
        if (bookCount == 0) {
            System.out.println("None");
        } else {
            for (int i = 0; i < bookCount; i++) {
                System.out.print(booksIssued[i] + " ");
            }
            System.out.println();
        }
        System.out.println("----------------------------------");
    }
}
