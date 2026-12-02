package kitchen.model;

public class DaySales {

    private int count = 0;
    private int total = 0;

    public synchronized int issueBill(int amount) {

        count++;
        total = total + amount;
        return count;
    }

    public synchronized int getBillCount() {
        return count;
    }

    public synchronized int getTotal() {
        return total;
    }
}
