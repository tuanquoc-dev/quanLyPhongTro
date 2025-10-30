package entity;

public class Student {
    private int id;
    private String name;
    private int age;
    private String image;
    private Classes classes;

    public Student(int id, String name, int age, String image) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.image = image;
    }

    public Student(String name, int age, String image) {
        this.name = name;
        this.age = age;
        this.image = image;
    }

    public Student(int id, String name, int age, String image, Classes classes) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.image = image;
        this.classes = classes;
    }

    public Student(String name, int age, String image, Classes classes) {
        this.name = name;
        this.age = age;
        this.image = image;
        this.classes = classes;
    }

    public Student() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Classes getClasses() {
        return classes;
    }

    public void setClasses(Classes classes) {
        this.classes = classes;
    }
}
