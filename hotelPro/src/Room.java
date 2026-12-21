public class Room {
    private static int roomCount = 0;

    private int number;
    private String type;
    private double price;
    private boolean free;

    public Room() {
        this.number = 101;
        this.type = "Standard";
        this.price = 50.0;
        this.free = true;
        roomCount++;
    }

    public Room(int number, String type, double price, boolean free) {
        this.number = number > 0 ? number : 101;
        this.type = (type != null && !type.isEmpty()) ? type : "Standard";
        this.price = price > 0 ? price : 50.0;
        this.free = free;
        roomCount++;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        if (number > 0) {
            this.number = number;
        }
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type != null && !type.isEmpty()) {
            this.type = type;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public boolean isFree() {
        return free;
    }

    public void setFree(boolean free) {
        this.free = free;
    }

    public int getFloor() {
        return number / 100;
    }

    public String getInfo() {
        String text = number + " (этаж " + getFloor() + ") - " + type;
        if (type.equals("VIP")) {
            text = text + " |VIP";
        }
        if (free) {
            text = text + " [свободен]";
        } else {
            text = text + " [занят]";
        }
        return text;
    }

    public double calcTotal(int nights) {
        if (nights <= 0) {
            return 0.0;
        }
        return price * nights;
    }

    public void occupy() {
        this.free = false;
    }

    public static int getRoomCount() {
        return roomCount;
    }
}