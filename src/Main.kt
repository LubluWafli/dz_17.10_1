import java.util.Scanner
val scanner = Scanner(System.`in`)
fun main() {
    var bookList = ArrayList<Book>()

    while (true) {
        clear()
        print(
            "Выберите, что хотите сделать:\n" +
                    "1. Добавить книгу\n" +
                    "2. Удалить книгу.\n" +
                    "3. Поиск по названию.\n" +
                    "4. Печать всех книг.\n" +
                    "5.Получить средний рейтинг.\n"
        )

        when (scanner.nextInt()) {
            1 -> addBook(bookList)
            2 -> deleteBook(bookList)
            3 -> findBook(bookList)
            4 -> printAll(bookList)
            5 -> getAverageRating(bookList)
        }
        print(bookList.isEmpty())

    }
}
class Book(var title: String, var author: String, initialRating: Int)
{
    var rating: Int = 0
        set(value) {
            field = value.coerceIn(0, 5)
        }

    init {
        rating = initialRating
    }

    constructor() : this("", "", 0) {
    }

    fun printInfo()
    {
        print("\n\n")
        print("Название книги: $title \nАвтор книги $author \nРейтинг: $rating\n")
    }

}
fun clear()
{
    print("\n\n\n\n\n\n\n\n\n\n\n")
}

fun addBook(list: ArrayList<Book>)
{
    clear()
    list.add(Book())
    list.last().apply {
        print("Введите название книги:")
        this.title = scanner.next()
        print("Введите автора книги:")
        this.author = scanner.next()
        print("Введите рейтинг книги:")
        this.rating = scanner.nextInt() }
    clear()
}

fun deleteBook(list: ArrayList<Book>)
{
    clear()
    list.let {
        print("Введите индекс книги, которую хотите удалить (начинается с 0)")
        list.removeAt(scanner.nextInt())
    }
}

fun findBook(list: ArrayList<Book>)
{
    clear()
    print("Введите название для поиска:")
    val findName = scanner.next()
    val book: Book? =  list.find { it.title == findName }
    if (book == null)
    {
        print("Поиск не удался, попробуйте еще раз")
        Thread.sleep(2000L)
    }
    else
    {
        book.printInfo()
        Thread.sleep(2000L)
    }
}

fun printAll(list: ArrayList<Book>)
{
    clear()
    list.run { forEach {it.printInfo()}}
    Thread.sleep(5000L)
}

fun getAverageRating(list: ArrayList<Book>)
{
    clear()
    var averageRating: Double = 0.0
    with(list) {
        forEach {averageRating += it.rating}
    }
    averageRating /= list.size
    println("Средний рейтинг всех книг: $averageRating\n")
    Thread.sleep(3000L)
}
