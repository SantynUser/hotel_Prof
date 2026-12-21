import java.util.Scanner;

public class Main {
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            }
            sc.nextLine();
            System.out.println("Введите целое число.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Room[] rooms = {
                new Room(101, "Standard", 50.0, true),
                new Room(102, "Standard", 55.0, true),
                new Room(103, "Standard", 60.0, true),
                new Room(104, "Standard", 65.0, true),
                new Room(201, "Deluxe", 100.0, true),
                new Room(202, "Deluxe", 110.0, true),
                new Room(203, "Deluxe", 120.0, true),
                new Room(301, "VIP", 200.0, true),
                new Room(302, "VIP", 220.0, true),
                new Room(303, "VIP", 250.0, true)
        };

        int g = 1;
        while (true) {
            Guest guest = new Guest();

            while (true) {
                System.out.print("Введите имя: ");
                String name = sc.nextLine();
                int age = readInt(sc, "Введите возраст: ");

                if (!guest.setName(name)) {
                    System.out.println("Имя не может быть пустым. Введите заново.");
                    continue;
                }
                if (!guest.setAge(age)) {
                    System.out.println("Некорректный возраст (нужно от 18 до 120). Введите заново.");
                    continue;
                }
                break;
            }

            boolean hasFreeRoom = false;
            System.out.println("Список номеров:");
            for (int i = 0; i < rooms.length; i++) {
                System.out.println((i + 1) + ". " + rooms[i].getInfo() + " - " + rooms[i].getPrice() + "/ночь");
                if (rooms[i].isFree()) {
                    hasFreeRoom = true;
                }
            }

            if (!hasFreeRoom) {
                System.out.println("Свободных номеров больше нет.");
                break;
            }

            int choice = readInt(sc, "Выберите номер (1-" + rooms.length + "): ");
            if (choice < 1 || choice > rooms.length) {
                System.out.println("Неверный номер выбора.");
                continue;
            }

            Room chosen = rooms[choice - 1];
            if (!chosen.isFree()) {
                System.out.println("Этот номер уже занят.");
                continue;
            }

            int nights = readInt(sc, "Сколько ночей: ");
            if (nights <= 0) {
                System.out.println("Количество ночей должно быть больше 0.");
                continue;
            }

            chosen.occupy();

            double sum = chosen.calcTotal(nights);
            if (chosen.getType().equals("VIP")) {
                guest.makeVip();
                sum = sum - sum * guest.getDiscount();
            }

            Booking booking = new Booking("B-" + g, nights, false);
            booking.pay();
            g++;

            System.out.println("Гость: " + guest.getName());
            System.out.println("Номер: " + chosen.getInfo());
            System.out.println("Сумма аренды: " + sum);
            System.out.println("Статус: " + booking.getStatus());
            System.out.println("Всего комнат: " + Room.getRoomCount());
        }
    }
}