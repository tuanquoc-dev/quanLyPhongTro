package service;

import configuration.MySqlConnector;
import entity.Rental;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalService implements IService<Rental> {

    private final Connection connection;

    public RentalService() {
        this.connection = MySqlConnector.getConnection();
    }

    @Override
    public void add(Rental rental) {
        String sql = "INSERT INTO rental (room_code, tenant_name, phone, start_date, payment_method_id, note) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            // ✅ sinh mã phòng an toàn
            String roomCode = generateRoomCode();
            System.out.println("🔹 Room code generated: " + roomCode);

            ps.setString(1, roomCode);
            ps.setString(2, rental.getTenantName());
            ps.setString(3, rental.getPhone());
            ps.setDate(4, rental.getStartDate());
            ps.setInt(5, rental.getPaymentMethodId());
            ps.setString(6, rental.getNote());

            int rows = ps.executeUpdate();
            System.out.println("✅ Insert success, rows affected: " + rows);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ============================
    // 🔹 Sinh mã phòng tự động
    // ============================
    public String generateRoomCode() {
        String sql = "SELECT room_code FROM rental ORDER BY id DESC LIMIT 1";
        String lastCode = null;

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                lastCode = rs.getString("room_code");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if (lastCode == null || lastCode.isEmpty()) {
            return "R001";
        }

        try {
            int number = Integer.parseInt(lastCode.replaceAll("[^0-9]", ""));
            number++;
            return String.format("R%03d", number);
        } catch (NumberFormatException e) {
            return "R001";
        }
    }

    // ============================
    // Các hàm còn lại giữ nguyên
    // ============================
    @Override
    public void edit(int id, Rental rental) {
        String sql = "UPDATE rental SET room_code=?, tenant_name=?, phone=?, start_date=?, payment_method_id=?, note=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, rental.getRoomCode());
            ps.setString(2, rental.getTenantName());
            ps.setString(3, rental.getPhone());
            ps.setDate(4, rental.getStartDate());
            ps.setInt(5, rental.getPaymentMethodId());
            ps.setString(6, rental.getNote());
            ps.setInt(7, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM rental WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Rental> findAll() {
        List<Rental> list = new ArrayList<>();
        String sql = "SELECT r.id, r.room_code, r.tenant_name, r.phone, r.start_date, " +
                "r.payment_method_id, r.note, pm.name AS payment_method_name " +
                "FROM rental r LEFT JOIN payment_method pm ON r.payment_method_id = pm.id " +
                "ORDER BY r.id";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Rental(
                        rs.getInt("id"),
                        rs.getString("room_code"),
                        rs.getString("tenant_name"),
                        rs.getString("phone"),
                        rs.getDate("start_date"),
                        rs.getInt("payment_method_id"),
                        rs.getString("note"),
                        rs.getString("payment_method_name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Rental findById(int id) {
        String sql = "SELECT r.id, r.room_code, r.tenant_name, r.phone, r.start_date, " +
                "r.payment_method_id, r.note, pm.name AS payment_method_name " +
                "FROM rental r LEFT JOIN payment_method pm ON r.payment_method_id = pm.id " +
                "WHERE r.id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Rental(
                            rs.getInt("id"),
                            rs.getString("room_code"),
                            rs.getString("tenant_name"),
                            rs.getString("phone"),
                            rs.getDate("start_date"),
                            rs.getInt("payment_method_id"),
                            rs.getString("note"),
                            rs.getString("payment_method_name")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Rental> search(String keyword) {
        List<Rental> list = new ArrayList<>();
        String sql = "SELECT r.id, r.room_code, r.tenant_name, r.phone, r.start_date, " +
                "r.payment_method_id, r.note, pm.name AS payment_method_name " +
                "FROM rental r LEFT JOIN payment_method pm ON r.payment_method_id = pm.id " +
                "WHERE r.room_code LIKE ? OR r.tenant_name LIKE ? OR r.phone LIKE ? " +
                "ORDER BY r.id";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Rental(
                            rs.getInt("id"),
                            rs.getString("room_code"),
                            rs.getString("tenant_name"),
                            rs.getString("phone"),
                            rs.getDate("start_date"),
                            rs.getInt("payment_method_id"),
                            rs.getString("note"),
                            rs.getString("payment_method_name")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void deleteMany(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return;

        StringBuilder sql = new StringBuilder("DELETE FROM rental WHERE id IN (");
        for (int i = 0; i < ids.size(); i++) {
            sql.append("?");
            if (i < ids.size() - 1) sql.append(",");
        }
        sql.append(")");

        try (PreparedStatement ps = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < ids.size(); i++) {
                ps.setInt(i + 1, ids.get(i));
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
