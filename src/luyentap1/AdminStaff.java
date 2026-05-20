package luyentap1;

public class AdminStaff extends Staff implements ICapability {
    private double bonus;

    public double getBonus() {
        return bonus;
    }
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public AdminStaff(String id, String name, double baseSalary, double bonus) {
        super(id, name,  baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return getBaseSalary()+ bonus;
    }
    @Override
    public void checkPerformance(){
        System.out.println("AdminStaff performance checked");
    }
    @Override
    public void displayInfo(){
        System.out.println("Name: " + getName());
        System.out.println("Role: AdminSatff");
        System.out.println("Total salary: "+ calculateTotalSalary());
    }

}
