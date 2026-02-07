package application;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.List;

public class AverageSensor implements Sensor {
    private List<Sensor> averageSensor;
    private List<Integer> readingList;
    
    public AverageSensor() {
        this.readingList = new ArrayList<>();
        this.averageSensor = new ArrayList<>();
    }
    
    public void addSensor(Sensor newSensor) {
        this.averageSensor.add(newSensor);
    }
    
    // check the state of the sensor
    public boolean isOn() {
        for (Sensor sensor: this.averageSensor) {
            if (!sensor.isOn()) {
                return false;
            }
        }
        return true;
    }
    
    // switch on the sensors
    public void setOn() {
        for(Sensor sensor: this.averageSensor) {
            sensor.setOn();
        }
        return;
    }   
    
    // switch off the sensor
    public void setOff() {
        
        for(Sensor sensor: this.averageSensor) {
            sensor.setOff();
        }
        return;
    }
    
    // read the temperature on the sensor???
    public int read() {
        if (!this.isOn()) {
            throw new IllegalStateException();
        } else {
        int avg = this.averageSensor.stream().
                map(s -> s.read()).reduce(0, (prev, curr) -> prev + curr) / 
                this.averageSensor
                .size();
        this.readingList.add(avg);
        return avg;
        }
    }
     
    public List<Integer> readings() {
        return this.readingList;
    }
}
