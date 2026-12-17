class Box<T> {
    private var item: T? = null

    fun put(item: T) {
        this.item = item
    }

    fun get(): T? = item

    fun isEmpty(): Boolean = item == null
}

fun main() {
    val intBox = Box<Int>()
    println("intBox пуст? ${intBox.isEmpty()}")   // true
    intBox.put(42)
    println("intBox пуст? ${intBox.isEmpty()}")   // false
    println("Значение: ${intBox.get()}")          // 42

    val strBox = Box<String>()
    strBox.put("Привет, мир!")
    println("strBox: ${strBox.get()}")            // Привет, мир!

    data class Person(val name: String, val age: Int)
    val personBox = Box<Person>()
    personBox.put(Person("Иван", 25))
    println("personBox: ${personBox.get()}")      // Person(name=Иван, age=25)

    val emptyBox = Box<Double>()
    println("emptyBox пуст? ${emptyBox.isEmpty()}") // true
    println("emptyBox.get() = ${emptyBox.get()}")   // null
}