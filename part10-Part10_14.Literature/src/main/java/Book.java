

public class Book {
    private String title;
    private int ageRecommendation;
    
    public Book(String bookTitle, int bookAgeRecommendation) {
        this.title = bookTitle;
        this.ageRecommendation = bookAgeRecommendation;
    }
    
    public String toString() {
        return this.title + "(recommended for " + this.ageRecommendation + 
                " year-olds or older)";
    }
    
    public int getAgeRecommendationAge() {
        return this.ageRecommendation;
    }
    
    public String getBookTitle() {
        return this.title;
    }
}
