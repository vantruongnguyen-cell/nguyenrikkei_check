package luyentap1;

public class Lecturer extends Staff implements ICapability {
    private int teachingHours;

    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }

    public Lecturer(String id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
        return getBaseSalary() + (teachingHours * 200000);
    }
    @Override
    public void checkPerformance(){
        System.out.println("Lecturer performance check");
    }
    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Role: Lecturer");
        System.out.println("Total salary: " + calculateTotalSalary());
    }
}
