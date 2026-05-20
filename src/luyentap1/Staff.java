package luyentap1;

public abstract class Staff {
    private String id;
    private String name;
    private double baseSalary;

    public Staff(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract double calculateTotalSalary();

    public void displayInfo(){
        System.out.println("Staff ID: " + id);
        System.out.println("Staff name: " + name);
        System.out.println("Staff base salary: " + baseSalary);
    }

}
