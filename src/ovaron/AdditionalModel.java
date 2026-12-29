package ovaron;

/**
 *
 * @author Stefan.Dietzel
 */
public class AdditionalModel {

    public String minSize = "0";
    public String maxSize = "0";
    public String costs = "0";

    public AdditionalModel(String minSize, String maxSize, String costs) {
        this.minSize = minSize;
        this.maxSize = maxSize;
        this.costs = costs;
    }

    public AdditionalModel() {

    }
    
    
    public void setField(int fieldNo, String value) {
        switch (fieldNo) {
            case 0: minSize = value; break;
            case 1: maxSize = value; break;
            case 2: costs = value; break;
        }
    }
}
