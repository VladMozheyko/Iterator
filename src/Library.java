public class Library implements BookCollection{

    private Book[] books;
    private int size = 0 ;

    public Library(int capacity) {
        books = new Book[capacity];
    }

    public void addBook(Book book){
        if(size < books.length){
            books[size] = book;
            size++;
        }
    }

    public Book getBookAt(int index){
        return books[index];
    }

    public int size(){
        return size;
    }
    @Override
    public MyIterator<Book> createIterator() {
        return new LibraryIterator(this);
    }
}
