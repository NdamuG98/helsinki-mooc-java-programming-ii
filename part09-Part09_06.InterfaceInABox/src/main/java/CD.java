
public class CD implements Packable {
    private String artist;
    private String name;
    private int year;
    private double weight;
    
    public CD(String artistName, String cdName, int year) {
        this.artist = artistName;
        this.name = cdName;
        this.weight = 0.1;
        this.year = year;
    }
    
    public double weight() {
        return this.weight;
    }
    
    public String toString() {
        return this.artist + ": " + this.name + " (" + this.year +")";
    }
}
