
import java.util.HashMap;

public class Program {

    public static void main(String[] args) {
        // Test your program here!
    }
    
public static void printValues(HashMap<String,Book> hashmap) {
    // print all the values in the hashmap given as a parameter using 
    // the toString method
    for(Book book: hashmap.values()) {
        System.out.println(book);
    }
}

public static void printValueIfNameContains(HashMap<String,Book> hashmap, 
        String text) {
    // print books whose name contains a given string
    for(Book book: hashmap.values()) {
        if(book.getName().contains(text)) {
            System.out.println(book);
        }
    }
}

}
       