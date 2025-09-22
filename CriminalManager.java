import java.util.List;
import java.util.ArrayList;

public class CriminalManager {
    private List<Criminal> criminals;

  
    public CriminalManager() {
        criminals = new ArrayList<>();
    }

  
    public void addCriminal(Criminal criminal) {
        criminals.add(criminal);
    }

  
    public Criminal getCriminalBySerial(int serial) {
        for (Criminal c : criminals) {
            if (c.getSerial() == serial) {
                return c;
            }
        }
        return null;
    }

    
    public boolean deleteCriminal(int serial) {
        Criminal criminal = getCriminalBySerial(serial);
        if (criminal != null) {
            criminals.remove(criminal);
            return true;
        }
        return false;
    }

  
    public List<Criminal> getAllCriminals() {
        return criminals;
    }
}