import java.util.Scanner;

public class Main {
    private static LockerRoom standardRoom() {
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int size : sizes) {
            room.addLocker(size);
        }
        return room;
    }

    private static LockerRoom day(String id) {
        if (!id.matches("[0-9]{6}")) {
            throw new IllegalArgumentException("enter six digits");
        }
        LockerRoom room = standardRoom();
        for (int i = 0; i < 6; i++) {
            int digit = id.charAt(i) - '0';
            command(room, "put S" + (i + 1) + " " + ((digit + 1) * 5));
        }
        command(room, "take S2");
        command(room, "take S5");
        command(room, "put S7 40");
        command(room, "put S8 15");
        command(room, "report");
        return room;
    }

    private static void command(LockerRoom room, String line) {
        String[] w = line.split("\\s+");
        try {
            if (w[0].equals("put") && w.length == 3) {
                Student student = new Student(w[1], Integer.parseInt(w[2]));
                System.out.println(room.put(student));
            } else if (w[0].equals("take") && w.length == 2) {
                System.out.println(room.take(w[1]));
            } else if (w[0].equals("where") && w.length == 2) {
                System.out.println(w[1] + ": locker " + room.where(w[1]));
            } else if (line.equals("status") || line.equals("report")) {
                System.out.println(room.status(line.equals("report")));
            } else {
                System.out.println("Error: invalid command");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: enter a whole number");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LockerRoom room = standardRoom();
        while (input.hasNextLine()) {
            String line = input.nextLine().trim();
            if (line.equals("exit")) {
                break;
            }
            if (line.isEmpty()) {
                continue;
            }
            try {
                if (line.matches("[+-]?[0-9]+")) {
                    int n = Integer.parseInt(line);
                    if (n < 1 || !input.hasNextLine()) {
                        throw new IllegalArgumentException("invalid locker count or missing sizes");
                    }
                    String[] sizes = input.nextLine().trim().split("\\s+");
                    if (sizes.length != n) {
                        throw new IllegalArgumentException("wrong number of sizes");
                    }
                    LockerRoom next = new LockerRoom(n);
                    for (String size : sizes) {
                        next.addLocker(Integer.parseInt(size));
                    }
                    room = next;
                    System.out.println(room.status(false));
                } else if (line.startsWith("day ")) {
                    room = day(line.substring(4).trim());
                } else {
                    command(room, line);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: enter a whole number");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
