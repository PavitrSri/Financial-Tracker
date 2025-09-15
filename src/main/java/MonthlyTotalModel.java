import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

//Contributing Authors: Queszel Martin
public class MonthlyTotalModel {
    private final StringProperty month;
    private final DoubleProperty total;

    public MonthlyTotalModel(String month, double total) {
        this.month = new SimpleStringProperty(month);
        this.total = new SimpleDoubleProperty(total);
    }

    public StringProperty monthProperty() {
        return new SimpleStringProperty(month.get());
    }

    public DoubleProperty totalProperty() {
        return new SimpleDoubleProperty(total.get());
    }

    public String getMonth() {
        return month.get();
    }

    public double getTotal() {
        return total.get();
    }
}