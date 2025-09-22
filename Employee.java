class Employee extends Person {
    private String position;

    public Employee(String id, String name, String position) {
        super(id, name);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    @Override
    public String getDetails() {
        return "Employee: " + getName() + " (" + position + ")";
    }
}

