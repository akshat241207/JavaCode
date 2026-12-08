class Book {
    String author;
    String title;
    String isbn;
    static int totalBooks;
    boolean isBorrowed;

    static{
        totalBooks = 0;
    }
    {
        totalBooks++;
    }

    Book(String author,String title,String isbn){
        this.author = author;
        this.isbn = isbn;
        this.title = title;
    }

    Book(String isbn){
        this(isbn,"unknown","unknown");
    }

    static int getTotalNoOfBooks(){
        return totalBooks;
    }

    void BorrowedBook(){
        if(isBorrowed){
            System.out.println("Book is already borrowed");
        }
        else{
            this.isBorrowed = true;
            System.out.println("enjoy :"+this.title);
        }
    }

    void returnBook(){
        if(isBorrowed){
            this.isBorrowed = false;
            System.out.println("hope you enjoyed please leave the review");
        }
        else{
            System.out.println("this book is already in the library");
        }
    }

    public static void main(String[] args) {
        Book design = new Book("1","Design","Author");
        Book myBook = new Book("2");
        System.out.println(Book.getTotalNoOfBooks());
        design.BorrowedBook();
        myBook.BorrowedBook();
        design.returnBook();
        myBook.returnBook();
        myBook.returnBook();

    }

}
