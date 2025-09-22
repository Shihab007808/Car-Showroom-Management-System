import java.util.ArrayList;


class Showroom {
    private ArrayList<Car> cars = new ArrayList<>();
    private ArrayList<Employee> employees = new ArrayList<>();

    public void addCar(Car c) {
        cars.add(c);
    }
    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public ArrayList<Car> getCars() {
        return cars;
    }
    public ArrayList<Employee> getEmployees() {
        return employees;
    }
}