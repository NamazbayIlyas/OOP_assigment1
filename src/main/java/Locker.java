public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        this.number = number;
        if (size < 1 || size > 100) {
            System.out.println("Error: a locker size must be 1-100");
            this.size = 0;
        } else {
            this.size = size;
        }
        this.owner = null;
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
        if (student == null) {
            return;
        }
        if (size < 1 || size > 100) {
            return;
        }
        if (!isFree() || student.getBagSize() > size) {
            return;
        }
        this.owner = student;
    }

    public void take() {
        this.owner = null;
    }

    public int getEmptySpace() {
        if (owner == null) {
            return 0;
        }
        return size - owner.getBagSize();
    }
}