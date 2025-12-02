public class Staff extends Employee {

    public Staff(String name) {
        super(name);
    }

    @Override
    public double calculateBonus() {
        return 250.0;
    }
}
