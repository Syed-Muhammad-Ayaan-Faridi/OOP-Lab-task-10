class Car {
    private String carName;
    private String carType;

    public Car(String carName, String carType) {
        this.carName = carName;
        this.carType = carType;
    }

    private String getCarName() {
        return carName;
    }

    class Engine {
        private String engineType;

        public void setEngine() {
            if (carType.equals("4T")) {
                if (getCarName().equalsIgnoreCase("Mehran")) {
                    engineType = "small";
                } else {
                    engineType = "large";
                }
            } else {
                engineType = "Bigger";
            }
        }

        public String getEngineType() {
            return engineType;
        }
    }
}

public class Task3 {
    public static void main(String[] args) {
        
        Car car = new Car("Mehran", "4T");
        Car.Engine engine = car.new Engine();
        engine.setEngine();
        System.out.println("Engine Type: " + engine.getEngineType());
    }
}
