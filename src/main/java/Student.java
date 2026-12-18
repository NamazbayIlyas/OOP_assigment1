public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        this.name = name;
        if (bagSize < 1 || bagSize > 100) {
            System.out.println("Error: a bag must have 1-100 l");
            this.bagSize = 0;
        } else {
            this.bagSize = bagSize;
        }
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public void setBagSize(int bagSize) {
        if (bagSize < 1 || bagSize > 100) {
            System.out.println("Error: a bag must have 1-100 l");
            return;
        }
        this.bagSize = bagSize;
    }
}