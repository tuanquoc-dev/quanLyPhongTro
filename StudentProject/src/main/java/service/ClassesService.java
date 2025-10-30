package service;

import configuration.MySqlConnector;
import entity.Classes;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClassesService implements IService<Classes>{

    private final Connection connection;


    public ClassesService() {
        connection = MySqlConnector.getConnection();
    }

    public List<Classes> findAll() {
        String sql = "select * from classes";
        List<Classes> list = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                Classes classes = new Classes(id, name);
                list.add(classes);
            }
        } catch (SQLException sqlException) {
            System.out.println(sqlException.getMessage());
        }

        return list;
    }
    @Override
    public void add(Classes classes) {

    }

    @Override
    public void edit(int id, Classes classes) {

    }

    @Override
    public void delete(int id) {

    }

    @Override
    public List<Classes> findAll(String nameSearch) {
        return null;
    }

    @Override
    public Classes findById(int id) {
        return null;
    }
}
