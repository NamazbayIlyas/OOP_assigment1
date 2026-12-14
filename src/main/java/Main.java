

public class Main {
    public static void main(String[] args) {

        Locker[] lockers = {
                new Locker(1,10);
                new Locker(2,20);
                new Locker(3,20);
                new Locker(4,30);
                new Locker(5,50);
                new Locker(6,80);
        };

        for(Locker locker: lockers) {
            System.out.println(locker.number);

        }

    }
}
