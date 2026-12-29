package ovaron;

import java.util.List;
import java.util.Vector;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Stefan.Dietzel
 */

@XmlRootElement
public class Item {

    public String name = "";
    public List<String> addNames = new Vector<>();    
    public String description = "";    
    public String id = "";
    public String maxOccurence = "9999";
    public boolean perModel = false;

    public void copyValuesFromItem(Item actItem) {
        this.name = actItem.name;
        this.addNames.addAll(actItem.addNames);
        this.description = actItem.description;
        this.id = actItem.id;
        this.maxOccurence = actItem.maxOccurence;
        this.perModel = actItem.perModel;
    }
}
