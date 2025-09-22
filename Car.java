class Car {
    private String id;
    private String model;
    private double price;
    private Employee assignedEmployee;

    public Car(String id, String model, double price) {
        this.id = id;
        this.model = model;
        this.price = price;
    }

    public String getId() {
        return id;
    }
    public String getModel() {
        return model;
    }
    public double getPrice() {
        return price;
    }

    public void assignEmployee(Employee e) {
        this.assignedEmployee = e;
    }
    public Employee getAssignedEmployee() {
        return assignedEmployee;
    }

   /* @Override
    public String toString() {
        return model + " - $" + price;
    }*/
}

