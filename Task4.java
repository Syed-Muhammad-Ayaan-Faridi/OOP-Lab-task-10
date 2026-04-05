class Vehicle {
    private String vehicleName;
    private int engineCC;
    private String model;

    public Vehicle(String vehicleName, int engineCC, String model) {
        this.vehicleName = vehicleName;
        this.engineCC = engineCC;
        this.model = model;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public int getEngineCC() {
        return engineCC;
    }

    public void setEngineCC(int engineCC) {
        this.engineCC = engineCC;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void display() {
        class Owner {
            private String ownerName;
            private String CNIC;
            private String phoneNumber;

            public Owner(String ownerName, String CNIC, String phoneNumber) {
                this.ownerName = ownerName;
                this.CNIC = CNIC;
                this.phoneNumber = phoneNumber;
            }

            public String getOwnerName() {
                return ownerName;
            }

            public String getCNIC() {
                return CNIC;
            }

            public String getPhoneNumber() {
                return phoneNumber;
            }
        }

        Owner owner = new Owner("Default", "00000-0000000-0", "0000000000");

        System.out.println("Vehicle Name: " + vehicleName);
        System.out.println("Engine CC: " + engineCC);
        System.out.println("Model: " + model);
        System.out.println("Owner Name: " + owner.getOwnerName());
        System.out.println("CNIC: " + owner.getCNIC());
    }
}

public class Task4 {
    public static void main(String[] args) {

        Vehicle v = new Vehicle("Civic", 1800, "2022") {
            @Override
            public void display() {
                class Owner {
                    private String ownerName;
                    private String CNIC;
                    private String phoneNumber;

                    public Owner(String ownerName, String CNIC, String phoneNumber) {
                        this.ownerName = ownerName;
                        this.CNIC = CNIC;
                        this.phoneNumber = phoneNumber;
                    }

                    public String getOwnerName() {
                        return ownerName;
                    }

                    public String getCNIC() {
                        return CNIC;
                    }

                    public String getPhoneNumber() {
                        return phoneNumber;
                    }
                }

                Owner owner = new Owner("Ayaan", "42101-1234567-1", "03001234567");

                System.out.println("Vehicle Name: " + getVehicleName());
                System.out.println("Engine CC: " + getEngineCC());
                System.out.println("Model: " + getModel());
                System.out.println("Owner Name: " + owner.getOwnerName());
                System.out.println("CNIC: " + owner.getCNIC());
            }
        };

        v.display();
    }
}
