package ovaron;

import java.util.List;
import java.util.Vector;

public class ProfileDescription {

    public List<ProfileInfo> profileInfo = new Vector<>();

    public int getLdNo() {
        int result = -1;
        for (int i = 0; i < profileInfo.size(); i++) {
            if (profileInfo.get(i).type.trim().toLowerCase().equals("ld")) {
                result = i;
            }
        }
        return result;
    }

    public boolean isElementLD(int elementNo) {
        return profileInfo.get(elementNo).type.trim().toLowerCase().equals("ld");
    }

    public Vector<String> getValueVector(String unitName) {
        Vector<String> result = new Vector<>();
        result.add(unitName);
        for (int i = 0; i < profileInfo.size(); i++) {
            result.add(profileInfo.get(i).value);
        }
        return result;
    }

    public void setByValueVectorWithUnitName(Vector<String> values) {
        for (int i = 1; i < values.size(); i++) {
            profileInfo.get(i - 1).value = values.get(i);
        }
    }

    public String getValueForName(String name) {
        String result = "";
        for (int i = 0; i < profileInfo.size(); i++) {
            try {
                if (profileInfo.get(i).name.trim().toLowerCase().equals(name.trim().toLowerCase())) {
                    result = profileInfo.get(i).value;
                }
            } catch (Exception e) {
            }
        }

        return result;
    }
}
