
package application;

import java.util.Random;

public class TemperatureSensor implements Sensor {
    private boolean sensorState;
    
    public TemperatureSensor() {
        this.sensorState = false;
    }
    
    // check the state of the sensor
    public boolean isOn() {
        return this.sensorState;
    }
    
    // switch on the sensors
    public void setOn() {
        this.sensorState = true;
        return;
    }   
    
    // switch off the sensor
    public void setOff() {
        this.sensorState = false;
        return;
    }
    
    // read the temperature on the sensor???
    public int read() {
        
        if (this.sensorState == false) {
            throw new IllegalStateException();
        }
        return new Random().nextInt(61) - 30;
    }
}
