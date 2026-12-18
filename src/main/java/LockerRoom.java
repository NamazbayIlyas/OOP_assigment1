public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (size < 1 || size > 100) {
            System.out.println("Error: a locker size must be 1-100");
            return;
        }
        if (count >= lockers.length) {
            System.out.println("Error: no space for more lockers");
            return;
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public void put(Student student) {
        int bag = student.getBagSize();
        String name = student.getName();

        if (bag < 1 || bag > 100) {
            System.out.println("Error: a bag must have 1-100 l");
            return;
        }

        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                System.out.println("Error: " + name + " already has a locker");
                return;
            }
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree() && lockers[i].getSize() >= bag) {
                if (best == null || lockers[i].getSize() < best.getSize()) {
                    best = lockers[i];
                }
            }
        }

        if (best == null) {
            System.out.println("Error: no free locker for " + name);
            return;
        }

        best.put(student);
        System.out.println(name + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)");
    }

    public void take(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                int num = lockers[i].getNumber();
                lockers[i].take();
                System.out.println(name + " took the bag from locker " + num);
                return;
            }
        }
        System.out.println("Error: " + name + " has no locker");
    }

    public void where(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                System.out.println(name + ": locker " + lockers[i].getNumber());
                return;
            }
        }
        System.out.println("Error: " + name + " has no locker");
    }

    public void status() {
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): free");
            } else {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): "
                        + l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l");
            }
        }
    }

    public void report() {
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): free");
                freeVolume += l.getSize();
            } else {
                occupied++;
                int bag = l.getOwner().getBagSize();
                int empty = l.getEmptySpace();
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): "
                        + l.getOwner().getName() + ", bag " + bag + " l, empty " + empty + " l");
                occupiedVolume += l.getSize();
                bagsVolume += bag;
                emptyVolume += empty;
            }
        }

        System.out.println("Occupied lockers: " + occupied + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty " + emptyVolume + " l)");
    }
}