
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Collections;

public class Hand implements Comparable<Hand>{
    private List<Card> playerHand;
    
    public Hand() {
        this.playerHand = new ArrayList();
    }
    
    public void add(Card card) {
        this.playerHand.add(card);
    }
    
    public void print() {
        this.playerHand.stream().forEach(hand -> System.out.println(hand));
    }
    
    public void sort() {
        this.playerHand = this.playerHand.stream().sorted()
                .collect(Collectors.toList());
    }
    
    public List<Card> getHand() {
        return this.playerHand;
    }
    
    public int compareTo(Hand comparedHand) {
        int thisHandSum = this.playerHand.stream()
                .mapToInt(Card::getValue).sum();
        
        int comparedHandSum = comparedHand.getHand().stream().
                mapToInt(Card::getValue).sum();
        
        return thisHandSum - comparedHandSum;
    }
    
    public void sortBySuit() {
        BySuitInValueOrder bySuit = new BySuitInValueOrder();
        
        Collections.sort(this.playerHand, bySuit.compare());
    }
    
    
}
