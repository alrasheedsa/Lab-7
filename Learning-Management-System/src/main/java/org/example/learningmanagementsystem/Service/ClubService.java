package org.example.learningmanagementsystem.Service;
import org.example.learningmanagementsystem.Model.ClubModel;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class ClubService {
    ArrayList<ClubModel> clubs = new ArrayList<>();

    public ArrayList<ClubModel> getClubs() {
        return clubs;
    }

    public void addClub(ClubModel clubModel) {
        clubs.add(clubModel);
    }

    public boolean updateClub(String id, ClubModel clubModel) {
        for (int i = 0; i < clubs.size(); i++) {
            if (clubs.get(i).getId().equals(id)) {
                clubs.set(i, clubModel);
                return true;
            }
        }return false;
    }

    public boolean deleteClub(String id) {
        return clubs.removeIf(c -> c.getId().equals(id));
    }

    public boolean registerMember(String id) {
        for (ClubModel c : clubs) {
            if (c.getId().equals(id) && c.getMemberCount() < 100) {
                c.setMemberCount(c.getMemberCount() + 1);
                return true;
            }
        }return false;
    }

    public boolean appointLeader(String id, String leaderName) {
        for (ClubModel c : clubs) {
            if (c.getId().equals(id)) {
                c.setLeaderName(leaderName);
                return true;
            }
        }return false;
    }

    public boolean closeRegistration(String id) {
        for (ClubModel c : clubs) {
            if (c.getId().equals(id)) {
                c.setOpen(false);
                return true;
            }
        }return false;
    }

    public ArrayList<ClubModel> getByCategory(String category) {
        ArrayList<ClubModel> result = new ArrayList<>();
        for (ClubModel c : clubs) {
            if (c.getCategory().equalsIgnoreCase(category))
                result.add(c);
        }return result;
    }
}