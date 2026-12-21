public class Booking {
    private String code;
    private int nights;
    private boolean paid;

    public Booking() {
        this.code = "B-000";
        this.nights = 1;
        this.paid = false;
    }

    public Booking(String code, int nights, boolean paid) {
        this.code = (code != null && !code.isEmpty()) ? code : "B-000";
        this.nights = nights > 0 ? nights : 1;
        this.paid = paid;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code != null && !code.isEmpty()) {
            this.code = code;
        }
    }

    public int getNights() {
        return nights;
    }

    public boolean setNights(int nights) {
        if (nights > 0) {
            this.nights = nights;
            return true;
        }
        return false;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public String getStatus() {
        if (paid) {
            return "Оплачено";
        }
        return "Не оплачено";
    }

    public void pay() {
        this.paid = true;
    }
}