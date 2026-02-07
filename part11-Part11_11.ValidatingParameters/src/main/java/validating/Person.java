package validating;

public class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        
        if (name == null) {
            throw new IllegalArgumentException("no name was provided, please "
                    + "provide name");
        }

        if (name.length() > 40) {
            throw new IllegalArgumentException();            
        }
        
        if (name.isEmpty()) {
            throw new IllegalArgumentException();            
        }
        
        
        
        

        
        if (0 > age || age > 120) {
            throw new IllegalArgumentException("please enter a valid age"
                    + "between 0 and 120");
        }
        
        this.name = name;
        this.age = age;
        
        
        
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
