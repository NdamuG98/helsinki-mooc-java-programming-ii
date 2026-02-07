
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> bookList = new ArrayList<>();
        
        
        while (true) {
            System.out.println("Input the name of the book, empty stops: ");
            
            String bookTitleInput = scanner.nextLine();
            
            if (bookTitleInput.isBlank()) {
                break;
            }
            
            System.out.println("Input the age recommendation: ");
            String ageRecommendationInput = scanner.nextLine();
            
            int ageRecommendation = Integer.valueOf(ageRecommendationInput);
            bookList.add(new Book(bookTitleInput, ageRecommendation));
            
        }
        
        System.out.println(bookList.size() + " books in total.");
        System.out.println("");
        
        System.out.println("Books:");
        Comparator<Book> comparator = Comparator
                .comparing(Book::getAgeRecommendationAge)
                .thenComparing(Book::getBookTitle);
        
        
                    
        
        Collections.sort(bookList, comparator);
        bookList.stream().forEach(b -> System.out.println(b));
        
        

    }

}
