public class LibraryIterator implements MyIterator<Book> {
    private Library library;
    private int position = 0;

    public LibraryIterator(Library library) {
        this.library = library;
    }

    @Override
    public boolean hasNext() {
        return position < library.size();
    }

    @Override
    public Book next() {
        return library.getBookAt(position++);  // Возвращаем книгу и увеличиваем после этого индекс
    }
}
