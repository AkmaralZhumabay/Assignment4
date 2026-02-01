package model;
import interfaces.Schedulable;
import interfaces.Printable;

public class Course extends BaseEntity implements Schedulable, Printable {
    private int credits;

    public Course(int id, String name, int credits) {
        super(id, name);
        this.credits = credits;
    }

    @Override
    public String getType() { return "Course"; }

    @Override
    public String getDetails() {
        return getName() + " - " + credits + " credits";
    }

    @Override
    public int getWeeklyHours() {
        return credits * 2;
    }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    @Override
    public String toPrintString() {
        return getDetails() + " (" + getWeeklyHours() + " hrs/week)";
    }
}