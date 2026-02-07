
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class Employees {
    private List<Person> employeeList;
    
    public Employees() {
        this.employeeList = new ArrayList<>();
    }
    
    public void add(Person personToAdd) {
        this.employeeList.add(personToAdd);
    }
    
    public void add(List<Person> peopleToAdd) {
        peopleToAdd.stream().forEach(person -> this.employeeList.add(person));
    }
    
    public void print() {
        Iterator<Person> iterator = this.employeeList.iterator();
        
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        
    }
    
    public void print(Education education) {
        Iterator<Person> iterator = this.employeeList.iterator();
        
        while (iterator.hasNext()) {
            Person person = iterator.next();
            if (person.getEducation() == education) {
                System.out.println(person);
            }
        }
    } 
    
    public void fire(Education education) {
        Iterator<Person> iterator = this.employeeList.iterator();
        
        while (iterator.hasNext()) {
            if (iterator.next().getEducation() == education) {
                iterator.remove();
            }
        }
    }
}
