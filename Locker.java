public class Locker {
    private final int number;
    private final int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("invalid locker number");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (!isFree() || student == null || student.getBagSize() > size) {
            throw new IllegalArgumentException("cannot store this bag");
        }
        student.setStored(true);
        owner = student;
    }

    public void take() {
        if (isFree()) {
            throw new IllegalArgumentException("locker is empty");
        }
        owner.setStored(false);
        owner = null;
    }

    public int getEmptySpace() {
        return isFree() ? size : size - owner.getBagSize();
    }

    public String toString() {
        String label = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return label + "free";
        }
        return label + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }
}
