
package application;

public class StandardSensor implements Sensor {
    
    private int value;
    
    public StandardSensor(int input) {
        this.value = input;
    }
    
    // check the state of the sensor
    public boolean isOn() {
        return true;
    }
    
    // switch on the sensors
    public void setOn() {
        return;
    }   
    
    // switch off the sensor
    public void setOff() {
        return;
    }
    
    // read the temperature on the sensor???
    public int read() {
        return this.value;
    }
}
