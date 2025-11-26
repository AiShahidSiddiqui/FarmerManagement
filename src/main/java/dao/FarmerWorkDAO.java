package dao;

import java.util.List;
import model.FarmerWork;

public interface FarmerWorkDAO {
    boolean addWork(FarmerWork fw);
    List<FarmerWork> getAllWork();
    FarmerWork getWorkById(int id);
    boolean updateWork(FarmerWork fw);
    boolean deleteWork(int id);
}
