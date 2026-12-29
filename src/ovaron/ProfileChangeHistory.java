package ovaron;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Stefan.Dietzel
 */
public class ProfileChangeHistory {
    
    public List<ProfileChangeHistoryEntry> changeLog = new ArrayList<>();
    
    public void addChange(ProfileChangeHistoryEntry pch) {
        changeLog.add(pch);
    }
    
}
