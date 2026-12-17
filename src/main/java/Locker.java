public class Locker {
    private int number;
    private int size;
    private Student owner;

    public String getOwner() {
        return null;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Locker(int number, int size) {
       if (size >= 1 && size <= 100) {
           this.number = number;
           this.size = size;
           this.owner = null;
       }
       else {
           System.out.println("Error: a locker size must be 1-100");
       }
    }

   public boolean isFree(){
        if (owner == null) {
            return true;
        }
        else {
            return false;
        }
    }

    public void put(Student student) {

    }

    public void take() {

    }

    public int getEmptySpace() {
        return 1;
    }

}
