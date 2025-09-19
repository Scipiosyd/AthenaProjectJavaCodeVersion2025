import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class RegionData {
    private final SimpleStringProperty region;
    private final SimpleStringProperty[] dayData;

    public RegionData(String region, String... days) {
        this.region = new SimpleStringProperty(region);
        dayData = new SimpleStringProperty[7];
        for (int i = 0; i < 7; i++) {
            dayData[i] = new SimpleStringProperty(days.length > i ? days[i] : "");
        }
    }

    public String getRegion() {
        return region.get();
    }

    public void setRegion(String region) {
        this.region.set(region);
    }

    public StringProperty regionProperty() {
        return region;
    }

    public StringProperty dayDataProperty(int index) {
        if (index >= 0 && index < 7) {
            return dayData[index];
        } else {
            throw new IndexOutOfBoundsException("Index must be between 0 and 6 (inclusive)");
        }
    }

    public String toCSV() {
        StringBuilder sb = new StringBuilder();
        sb.append(getRegion());
        for (SimpleStringProperty day : dayData) {
            sb.append(",").append(day.get());
        }
        return sb.toString();
    }
}