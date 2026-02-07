
public class Person {
    private String name;
    private Education education;
    
    public Person(String personName, Education personEducation) {
        this.name = personName;
        this.education = personEducation;
    }
    
    public Education getEducation() {
        return this.education;
    }
    
    public String toString() {
        return this.name + ", " + this.education; 
    }
}
