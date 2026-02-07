
public class Cat extends Animal implements NoiseCapable {
    
    public Cat(String name) {
        super(name);
    }
    public Cat() {
        super("Animal");
    }
    
    public void purr () {
        System.out.println(this.getName() + " purrs");
    }
    
    public void makeNoise() {
        purr();
    }
}
