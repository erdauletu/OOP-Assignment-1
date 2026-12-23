public class Student {
    private final String name;
    private int bagSize;
    private boolean stored;

    public Student(String name, int bagSize) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("invalid name");
        }
        this.name = name.trim();
        setBagSize(bagSize);
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public void setBagSize(int size) {
        if (stored) {
            throw new IllegalArgumentException("take the bag first");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a bag must have 1-100 l");
        }
        bagSize = size;
    }

    void setStored(boolean value) {
        if (value && stored) {
            throw new IllegalArgumentException(name + " already has a locker");
        }
        stored = value;
    }
}
