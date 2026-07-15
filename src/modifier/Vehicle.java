package modifier;

public class Vehicle {
    public String color;
    public String brand;
    private int fuelLevel;
    private String engineStatus;


    public Vehicle(String color, String brand, int fuelLevel, String engineStatus ){
        this.color=color;
        this.brand=brand;
        this.fuelLevel=fuelLevel;
        this.engineStatus="off";
    }

    public int getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(int fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    public String getEngineStatus() {
        return engineStatus;
    }

    public void setEngineStatus(String engineStatus) {
        this.engineStatus = engineStatus;
    }

    public void stratEngine(){
        if(fuelLevel>0){

            setEngineStatus("running");
        }
        else{
            System.out.println("error");
        }

    }
    public void refuel(int amount){

            fuelLevel = fuelLevel + amount;

    }
}
class Mainn{
    public static void main (String[] args){
        Vehicle v = new Vehicle("black","TATA",-100,"onn");
        System.out.println(v.color+v.brand+v.getFuelLevel()+v.getEngineStatus());
        v.stratEngine();
        v.refuel(-100);
        v.stratEngine();
        System.out.println( v.getFuelLevel());
        System.out.println( v.getEngineStatus());
    }

}
