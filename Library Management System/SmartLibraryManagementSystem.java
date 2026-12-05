/**
 * Smart Library Management System practical assignment.
 * The five data-structure tasks are demonstrated from main.
 */
public class SmartLibraryManagementSystem {

    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        public Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        @Override
        public String toString() {
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }

    // Node for the singly linked list used by Tasks 1 and 2.
    static class BookNode {
        Book data;
        BookNode next;

        public BookNode(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    // Node for the doubly linked list used by Task 3.
    static class HistoryNode {
        Book data;
        HistoryNode prev;
        HistoryNode next;

        public HistoryNode(Book data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // Task 1: remove duplicate book IDs in-place from a list sorted by bookId.
    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    // Task 2: recursively search titles, print every match, and return the count.
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }

        int matches = 0;
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            matches = 1;
        }
        return matches + searchByTitleRecursive(head.next, query);
    }

    // Task 3: browsing history maintained with a doubly linked list.
    static class ReadingHistory {
        private HistoryNode head;
        private HistoryNode tail;

        public void addHistory(Book book) {
            HistoryNode node = new HistoryNode(book);
            if (tail == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                node.prev = tail;
                tail = node;
            }
        }

        public boolean removeHistory(int bookId) {
            HistoryNode current = head;
            while (current != null && current.data.bookId != bookId) {
                current = current.next;
            }
            if (current == null) {
                return false;
            }

            if (current.prev == null) {
                head = current.next;
            } else {
                current.prev.next = current.next;
            }
            if (current.next == null) {
                tail = current.prev;
            } else {
                current.next.prev = current.prev;
            }
            return true;
        }

        public void displayForward() {
            System.out.print("History (Forward): ");
            HistoryNode current = head;
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }
            System.out.println();
        }

        public void displayBackward() {
            System.out.print("History (Backward): ");
            HistoryNode current = tail;
            while (current != null) {
                System.out.print(current.data);
                if (current.prev != null) {
                    System.out.print(" <-> ");
                }
                current = current.prev;
            }
            System.out.println();
        }
    }

    // Task 4: linked-list implementation of the return drop-box stack.
    static class ReturnStackNode {
        Book data;
        ReturnStackNode next;

        ReturnStackNode(Book data) {
            this.data = data;
        }
    }

    static class ReturnStack {
        private ReturnStackNode top;

        public void returnBook(Book book) {
            ReturnStackNode node = new ReturnStackNode(book);
            node.next = top;
            top = node;
        }

        public Book processReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }
            Book book = top.data;
            top = top.next;
            return book;
        }

        public Book peekTopReturn() {
            return top == null ? null : top.data;
        }
    }

    // Task 5: linked-list implementation of the reservation waitlist queue.
    static class WaitlistNode {
        String studentName;
        WaitlistNode next;

        WaitlistNode(String studentName) {
            this.studentName = studentName;
        }
    }

    static class ReservationQueue {
        private WaitlistNode front;
        private WaitlistNode rear;

        public void joinWaitlist(String studentName) {
            WaitlistNode node = new WaitlistNode(studentName);
            if (rear == null) {
                front = node;
                rear = node;
            } else {
                rear.next = node;
                rear = node;
            }
        }

        public String allocateBook() {
            if (front == null) {
                return null;
            }
            String studentName = front.studentName;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            return studentName;
        }

        public void displayWaitlist() {
            WaitlistNode current = front;
            while (current != null) {
                System.out.print(current.studentName);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }

    private static void displayCatalog(BookNode head) {
        System.out.print("Unique Catalog: ");
        BookNode current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Book[] books = {
            new Book(101, "Data Structures", "Mark", 400.0),
            new Book(101, "Data Structures", "Mark", 400.0),
            new Book(102, "Java Basics", "James", 300.0),
            new Book(103, "Python Guide", "Guido", 600.0),
            new Book(104, "Database Systems", "Raghu", 500.0),
            new Book(105, "Computer Networks", "Andrew", 700.0)
        };

        BookNode catalog = null;
        BookNode catalogTail = null;
        for (Book book : books) {
            BookNode node = new BookNode(book);
            if (catalog == null) {
                catalog = node;
            } else {
                catalogTail.next = node;
            }
            catalogTail = node;
        }

        catalog = removeDuplicates(catalog);
        displayCatalog(catalog);

        System.out.println("Recursive Search Results for 'data':");
        int matchCount = searchByTitleRecursive(catalog, "data");
        System.out.println("Total Matches Found: " + matchCount);

        ReadingHistory history = new ReadingHistory();
        history.addHistory(books[0]);
        history.addHistory(books[2]);
        history.addHistory(books[4]);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();

        ReturnStack returnStack = new ReturnStack();
        returnStack.returnBook(books[0]);
        returnStack.returnBook(books[3]);
        returnStack.returnBook(books[5]);
        System.out.println("Top of Drop-Box: " + returnStack.peekTopReturn());
        System.out.println("Processed Return: " + returnStack.processReturn());
        System.out.println("Next Top of Drop-Box: " + returnStack.peekTopReturn());

        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        System.out.print("Current Waitlist: ");
        waitlist.displayWaitlist();
    }
}
