package service;

import configuration.MySqlConnector;
import entity.PaymentMethod;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentMethodService implements IService<PaymentMethod> {

    private final Connection connection;

    public PaymentMethodService() {
        this.connection = MySqlConnector.getConnection();
    }

    // ============================
    // 1️⃣ Thêm mới (CREATE)
    // ============================
    @Override
    public void add(PaymentMethod pm) {
        String sql = "INSERT INTO payment_method (name) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, pm.getName());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ============================
    // 2️⃣ Cập nhật (UPDATE)
    // ============================
    @Override
    public void edit(int id, PaymentMethod pm) {
        String sql = "UPDATE payment_method SET name=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, pm.getName());
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ============================
    // 3️⃣ Xóa (DELETE)
    // ============================
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM payment_method WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ============================
    // 4️⃣ Lấy tất cả (SELECT *)
    // ============================
    @Override
    public List<PaymentMethod> findAll() {
        List<PaymentMethod> list = new ArrayList<>();
        String sql = "SELECT * FROM payment_method ORDER BY id";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                PaymentMethod pm = new PaymentMethod(
                        rs.getInt("id"),
                        rs.getString("name")
                );
                list.add(pm);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ============================
    // 5️⃣ Tìm theo ID
    // ============================
    @Override
    public PaymentMethod findById(int id) {
        String sql = "SELECT * FROM payment_method WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new PaymentMethod(
                            rs.getInt("id"),
                            rs.getString("name")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ============================
    // 6️⃣ Tìm kiếm theo tên
    // ============================
    public List<PaymentMethod> search(String keyword) {
        List<PaymentMethod> list = new ArrayList<>();
        String sql = "SELECT * FROM payment_method WHERE name LIKE ? ORDER BY id";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PaymentMethod pm = new PaymentMethod(
                            rs.getInt("id"),
                            rs.getString("name")
                    );
                    list.add(pm);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ============================
    // 7️⃣ Xóa nhiều bản ghi cùng lúc
    // ============================
    public void deleteMany(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return;

        StringBuilder sql = new StringBuilder("DELETE FROM payment_method WHERE id IN (");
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
