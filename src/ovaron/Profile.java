package ovaron;

import java.util.List;
import java.util.Vector;

/**
 *
 * @author Stefan.Dietzel
 */

public class Profile {

    public List<String> profileValues = new Vector<>();
    public List<String> profileNames = new Vector<>();

    public Profile(List<String> values, List<String> names) {
        this.profileValues = values;
        this.profileNames = names;
    }

    public Profile() {

    }

    public void setField(int fieldNo, String value) {
        profileValues.set(fieldNo, value);
    }

    public String getField(int fieldNo) {
        return profileValues.get(fieldNo);
    }

    public String getFieldByName(String name) {
        String result = "";
        for (int i = 0; i < profileNames.size(); i++) {
            if (profileNames.get(i).equals(name)) {
                result = profileValues.get(i);
                break;
            }
        }

        return result;
    }

    public void workHistory(List<String> history) {
        if (!history.isEmpty()) {
            for (int i = 0; i < history.size(); i++) {
                String[] parts = history.get(i).split(";");
                String oldValue = parts[0];
                String newValue = parts[1];

                for (int p = 0; p < profileNames.size(); p++) {
                    if (profileNames.get(p).equals(oldValue)) {
                        profileNames.set(p, newValue);
                    }
                }

            }
        }
    }

    public void updateProfiles(List<String> profileList, List<String> history) {
        List<String> tmpProfileValues = new Vector<>();
        workHistory(history);
        for (int i = 0; i < profileList.size(); i++) {
            tmpProfileValues.add(getFieldByName(profileList.get(i)));
        }
        this.profileValues = tmpProfileValues;
        this.profileNames = profileList;
    }
}
