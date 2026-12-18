public class Main {
    public static void main(String[] args) {
        LockerRoom room = new LockerRoom(6);

        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        room.put(new Student("Aliya", 15));
        room.put(new Student("Dias", 25));
        room.put(new Student("Timur", 90));
        room.put(new Student("Aliya", 5));
        room.put(new Student("Erlan", 120));

        room.take("Aliya");
        room.take("Bob");

        room.status();
    }
}