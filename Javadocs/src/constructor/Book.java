package constructor;

public class Book {

    String title,author;
    double price;

    public Book(){
        title = "The Crocs";
        author = "Arun";
        price = 500;
    }

    public Book (String title,String author,double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

}

class Main2{
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("The knight","Yees",100);

        System.out.println(b1.title+" "+b1.author+" "+b1.price);
        System.out.println(b2.title+" "+b2.author+" "+b2.price);
    }
}
//* Create a `Book` class with fields: `title`, `author`, `price`.
//        * Provide:
//
//        * A default constructor** (set dummy values).
//        * A parameterized constructor** (set custom values).
//        * In `main()`, create 2 books using both constructors and print details.