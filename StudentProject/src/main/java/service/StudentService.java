package service;

import configuration.MySqlConnector;
import entity.Classes;
import entity.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentService implements IService<Student> {

    private final Connection connection;

    public StudentService() {
        connection = MySqlConnector.getConnection();
    }

    @Override
    public void add(Student student) {
        String sql = "insert into student(name, age, image, class_id) values (?, ?, ?, ?);";
        try {
            PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
            // fill dữ liệu vào thay thế các dấu ?
            preparedStatement.setString(1, student.getName());
            preparedStatement.setInt(2, student.getAge());
            preparedStatement.setString(3, student.getImage());
            preparedStatement.setInt(4, student.getClasses().getId());
            preparedStatement.executeUpdate(); // Dùng với các câu lệnh làm thay đổi dữ liệu của database
        } catch (SQLException sqlException) {
            System.out.println(sqlException.getMessage());
        }
    }

    @Override
    public void edit(int id, Student student) {
        String sql = "update student set name = ?, age = ?, image = ? where id = ?;";
        try {
            PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
            // fill dữ liệu vào thay thế các dấu ?
            preparedStatement.setString(1, student.getName());
            preparedStatement.setInt(2, student.getAge());
            preparedStatement.setString(3, student.getImage());
            preparedStatement.setInt(4, id);
            preparedStatement.executeUpdate(); // Dùng với các câu lệnh làm thay đổi dữ liệu của database
        } catch (SQLException sqlException) {
            System.out.println(sqlException.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "delete from student where id = ?;";
        try {
            PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate(); // Dùng với các câu lệnh làm thay đổi dữ liệu của database
        } catch (SQLException sqlException) {
            System.out.println(sqlException.getMessage());
        }
    }

    @Override
    public List<Student> findAll(String nameSearch) {
        if (nameSearch == null) nameSearch = "";
        String sql = "select s.*, c.name as 'class_name' from student s\n" +
                "join classes c on s.class_id = c.id where s.name like ?;";
        List<Student> list = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
            preparedStatement.setString(1, "%" + nameSearch + "%");
            // là 1 đại diện cho câu lệnh truy vấn vào database
            ResultSet resultSet = preparedStatement.executeQuery();
            // executeQuery() sẽ run lệnh và trả lại dữ liệu vào đối tượng resultSet
            while (resultSet.next()) { // sẽ có nhiệm vụ chạy qua từng dòng dữ liệu
                int id = resultSet.getInt("id"); // Lấy dữ liệu ở các cột id
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String image = resultSet.getString("image");
                int classId =   resultSet.getInt("class_id");
                String className = resultSet.getString("class_name");
                Classes classes = new Classes(classId, className);
                // gom data
                Student student = new Student(id, name, age, image, classes);
                list.add(student);
            }
        } catch (SQLException sqlException) {
            System.out.println(sqlException.getMessage());
        }

        return list;
    }


    @Override
    public Student findById(int id) {
        String sql = "select * from student where id = ?;";
        Student student = null;
        try {
            PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next(); // sẽ có nhiệm vụ chạy qua từng dòng dữ liệu
            String name = resultSet.getString("name");
            int age = resultSet.getInt("age");
            String image = resultSet.getString("image");
            student = new Student(id,name, age,image);
        } catch (SQLException sqlException) {
            System.out.println(sqlException.getMessage());
        }

        return student;
    }
}
