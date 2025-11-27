package week8;

public abstract class PaymentClass {
    protected boolean isPaidOff;
    protected Item item;

    public abstract int pay();

    public PaymentClass() {
        this.isPaidOff = false;
        this.item = null;
    }

    public PaymentClass(Item item) {
        this.isPaidOff = false;
        this.item = item;
    }

    public boolean isPaidOff() {
        return isPaidOff;
    }

    public String getItemName() {
        return item.getName();
    }

    public String getStatus() {
        if (isPaidOff) {
            return "FINISHED";
        }
        return "ON PROGRESS";
    }

    public int getRemainingAmount() {
        if (isPaidOff) {
            return 0;
        }
        return item.getPrice();
    }
}
