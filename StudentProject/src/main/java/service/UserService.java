package service;

import configuration.MySqlConnector;
import entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserService {

    private final Connection connection;

    public UserService() {
        this.connection = MySqlConnector.getConnection();
    }


    public void register(User user) {

    }

    public User login(String username, String password) {
        String sql = "select * from user where username = ? and password = ?;";
        User user = null;
        try {
            PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
            // fill dữ liệu vào thay thế các dấu ?
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();// Dùng với các câu lệnh làm thay đổi dữ liệu của database
            if (resultSet.next()) {
                int id = resultSet.getInt("id");
                user = new User(id, username);
            }
        } catch (SQLException sqlException) {
            System.out.println(sqlException.getMessage());
        }
        return user;
    }
}
