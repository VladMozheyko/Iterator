//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    /*

    Паттерн "Итератор"
    1) Создать интерфейс для итерирования
    2) Создать структуру, которую нужно будет перебирать(итерировать)
    3) Создаем контракт на создание итератора под наш тип
    4) Делаем реализацию итератора
    5) В итерации проверяем, что у нас есть следующий элеменнт, если он есть получаем его и увеличиваем счетчик элементов

    ДЗ
    1) Вдумчиво переписать реализацию
    2) Сделать свою структуру
    3) Сделать под нее итератор
    4) Пройтись итератором по структуре

     */
    public static void main(String[] args) {
        Library library = new Library(5);
        library.addBook(new Book("Effective Java"));
        library.addBook(new Book("Head first design patterns"));
        library.addBook(new Book("Thinking in Java"));

        MyIterator<Book> iterator = library.createIterator();

        while (iterator.hasNext()){
            Book book = iterator.next();
            System.out.println(book.getTitle());
        }
    }
}