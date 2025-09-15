
import java.util.ArrayList;

// Contributing authors: Pavitra Srivastava, T Nguyen Thanh Khoi, Queszel Martin
public class Transaction {
    private String transDate;
    private String description;
    private double debit;
    private double credit;
    private double value;
    private double balance;
    private String category;
    private String buyer;
    private final double total;

    public Transaction(String transDate, String description, double debit, double credit, double balance) {
        this.transDate = transDate;
        this.description = description;
        this.debit = debit;
        this.credit = credit;
        this.balance = balance;
        this.value = debit > 0 ? debit : -credit;
        this.total = debit - credit;
    }

    public Transaction(String transDate, String description, double debit, double credit, double balance,
            String category) {
        this.transDate = transDate;
        this.description = description;
        this.debit = debit;
        this.credit = credit;
        this.value = debit > 0 ? debit : -credit;
        this.balance = balance;
        this.category = category;
        this.total = debit - credit;
    }

    public Transaction(String transDate, String description, double debit, double credit, double balance,
            String category,
            String buyer) {
        this.transDate = transDate;
        this.description = description;
        this.debit = debit;
        this.credit = credit;
        this.value = debit > 0 ? debit : -credit;
        this.balance = balance;
        this.category = category;
        this.buyer = buyer;
        this.total = debit - credit;
    }

    public double getTotal() {
        return total;
    }

    public String getDate() {
        return transDate;
    }

    public int getMonthDate() {
        int month = 0;
        if (transDate.contains("/")) {
            String[] date = transDate.split("/");
            month = Integer.parseInt(date[0]);
        } else {
            String[] date = transDate.split("-");
            month = Integer.parseInt(date[1]);
        }
        return month;
    }

    public int getYearDate() {
        int year = 0;
        if (transDate.contains("/")) {
            String[] date = transDate.split("/");
            year = Integer.parseInt(date[2]);
        } else {
            String[] date = transDate.split("-");
            year = Integer.parseInt(date[0]);
        }
        return year;
    }

    public String getDescription() {
        return description;
    }

    public double getDebit() {
        return debit;
    }

    public double getCredit() {
        return credit;
    }

    public double getBalance() {
        return balance;
    }

    public String getCategory() {
        return category;
    }

    public String getBuyer() {
        return buyer;
    }

    public double getValue() {
        return value;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setBuyer(String buyer) {
        this.buyer = buyer;
    }

    public void setDate(String dateIn) {
        this.transDate = dateIn;
    }

    public void setDescription(String descIn) {
        this.description = descIn;
    }

    public void setDebit(double debitIn) {
        this.debit = debitIn;
    }

    public void setCredit(double creditIn) {
        this.credit = creditIn;
    }

    public void setValue(double valIn) {
        this.value = valIn;
    }

    public void setBalance(double balanceIn) {
        this.balance = balanceIn;
    }

    public static ArrayList<TransactionModel> convertToModelList(ArrayList<Transaction> transactionList) {
        ArrayList<TransactionModel> transactionModelList = new ArrayList<>();
        for (Transaction t : transactionList) {
            transactionModelList.add(new TransactionModel(t));
        }
        return transactionModelList;
    }

    @Override
    public String toString() {
        String out = "";
        out += String.format("%-12s %-30s %-10.2f %-10.2f %-10.2f %-20s %-10s", transDate, description, debit, credit,
                balance, category, buyer);
        return out;
    }
}
