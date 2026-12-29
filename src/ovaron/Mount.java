package ovaron;

import java.util.List;
import java.util.Vector;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Stefan.Dietzel
 */

@XmlRootElement
public class Mount {

    public String name = "";
    public List<String> addNames = new Vector<>();
    public String description = "";
    public String nxid = "";
    public String nxcosts = "0";
    public String nxMaxOccurrence = "9999";
    public String nxMinOccurrence = "0";
    public String nxOccurrenceperPoints = "99999";
    public String useCostCategory = "false";
    public String costCategory = "";
    public String alsoCountToRidersCategory = "false";
    public String useProfileChangesOnMount = "false";
    public List<Profile> profiles = new Vector<>();

    public void copyValuesFromMount(Mount actMount) {
        this.name = actMount.name;
        this.addNames.addAll(actMount.addNames);
        this.description = actMount.description;
        this.nxid = actMount.nxid;
        this.nxcosts = actMount.nxcosts;
        this.nxMinOccurrence = actMount.nxMinOccurrence;
        this.nxMaxOccurrence = actMount.nxMaxOccurrence;
        this.nxOccurrenceperPoints = actMount.nxOccurrenceperPoints;
        this.useCostCategory = actMount.useCostCategory;
        this.costCategory = actMount.costCategory;
        this.alsoCountToRidersCategory = actMount.alsoCountToRidersCategory;
        this.useProfileChangesOnMount = actMount.useProfileChangesOnMount;
        this.profiles.addAll(actMount.profiles);
    }

}
