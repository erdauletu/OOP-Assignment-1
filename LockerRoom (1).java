public class LockerRoom {
    private final Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        lockers = new Locker[capacity];
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    private Locker find(String name) {
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (!locker.isFree() && locker.getOwner().getName().equals(name)) {
                return locker;
            }
        }
        return null;
    }

    public int where(String name) {
        Locker locker = find(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        return locker.getNumber();
    }

    public String put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("invalid student");
        }
        String name = student.getName();
        if (find(name) != null) {
            throw new IllegalArgumentException(name + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            // Keep the first locker when sizes are equal.
            if (locker.isFree() && locker.getSize() >= student.getBagSize()
                    && (best == null || locker.getSize() < best.getSize())) {
                best = locker;
            }
        }
        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + name);
        }
        best.put(student);
        return name + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)";
    }

    public String take(String name) {
        int number = where(name);
        lockers[number - 1].take();
        return name + " took the bag from locker " + number;
    }

    public String status(boolean report) {
        StringBuilder result = new StringBuilder();
        int occupied = 0;
        long free = 0, used = 0, bags = 0;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            result.append(locker);
            if (locker.isFree()) {
                free += locker.getSize();
            } else {
                occupied++;
                used += locker.getSize();
                bags += locker.getOwner().getBagSize();
                if (report) {
                    result.append(", empty ").append(locker.getEmptySpace()).append(" l");
                }
            }
            result.append("\n");
        }
        if (report) {
            result.append("Occupied lockers: " + occupied + " of " + count + "\n");
            result.append("Free volume: " + free + " l\n");
            result.append("Occupied volume: " + used + " l (bags " + bags
                    + " l, empty " + (used - bags) + " l)");
        }
        return result.toString().trim();
    }
}
