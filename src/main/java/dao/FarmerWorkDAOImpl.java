package dao;

import model.FarmerWork;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FarmerWorkDAOImpl implements FarmerWorkDAO {

    @Override
    public boolean addWork(FarmerWork fw) {
        String sql = "INSERT INTO farmer_work(title,description,date,status) VALUES(?,?,?,?)";
        try (Connection con = DBConnection.getConn();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, fw.getTitle());
            ps.setString(2, fw.getDescription());
            ps.setString(3, fw.getDate());
            ps.setString(4, fw.getStatus());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public List<FarmerWork> getAllWork() {
        List<FarmerWork> list = new ArrayList<>();
        String sql = "SELECT * FROM farmer_work ORDER BY id DESC";
        try (Connection con = DBConnection.getConn();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                FarmerWork f = new FarmerWork();
                f.setId(rs.getInt("id"));
                f.setTitle(rs.getString("title"));
                f.setDescription(rs.getString("description"));
                f.setDate(rs.getString("date"));
                f.setStatus(rs.getString("status"));
                list.add(f);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public FarmerWork getWorkById(int id) {
        String sql = "SELECT * FROM farmer_work WHERE id = ?";
        try (Connection con = DBConnection.getConn();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    FarmerWork f = new FarmerWork();
                    f.setId(rs.getInt("id"));
                    f.setTitle(rs.getString("title"));
                    f.setDescription(rs.getString("description"));
                    f.setDate(rs.getString("date"));
                    f.setStatus(rs.getString("status"));
                    return f;
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public boolean updateWork(FarmerWork fw) {
        String sql = "UPDATE farmer_work SET title=?, description=?, date=?, status=? WHERE id=?";
        try (Connection con = DBConnection.getConn();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, fw.getTitle());
            ps.setString(2, fw.getDescription());
            ps.setString(3, fw.getDate());
            ps.setString(4, fw.getStatus());
            ps.setInt(5, fw.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public boolean deleteWork(int id) {
        String sql = "DELETE FROM farmer_work WHERE id = ?";
        try (Connection con = DBConnection.getConn();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
}
