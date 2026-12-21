public class Guest {
    private String name;
    private int age;
    private boolean vip;

    public Guest() {
        this.name = "";
        this.age = 0;
        this.vip = false;
    }

    public Guest(String name, int age, boolean vip) {
        this.name = name != null ? name : "";
        this.age = age >= 18 ? age : 0;
        this.vip = vip;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String name) {
        if (name == null) {
            return false;
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            return false;
        }
        this.name = trimmed;
        return true;
    }

    public int getAge() {
        return age;
    }

    public boolean setAge(int age) {
        if (age >= 18 && age <= 120) {
            this.age = age;
            return true;
        }
        return false;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public double getDiscount() {
        if (vip) {
            return 0.1;
        }
        return 0.0;
    }

    public void makeVip() {
        this.vip = true;
    }
}