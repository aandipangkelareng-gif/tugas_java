public class Manager extends Employee {

    public Manager(String name) {
        super(name);
    }

    @Override
    public double calculateBonus() {
        return 1500.0;
    }
}
