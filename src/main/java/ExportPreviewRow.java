import java.util.Map;

//Contributing Authors: T Nguyen Thanh Khoi
public class ExportPreviewRow {
    private final String month;
    private final Map<String, Double[]> buyerData;

    public ExportPreviewRow(String month, Map<String, Double[]> buyerData) {
        this.month = month;
        this.buyerData = buyerData;
    }

    public String getMonth() {
        return month;
    }

    public Double[] getBuyerData(String buyer) {
        return buyerData.get(buyer);
    }
}
