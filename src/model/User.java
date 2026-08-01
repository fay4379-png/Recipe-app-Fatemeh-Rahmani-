package model;

public class User {

    private int id;
    private String name;
    private String username;
    private String password;


    public User(int id, String name, String username, String password) {

        this.id = id;
        setName(name);
        setUsername(username);
        setPassword(password);

    }


    public User(String name, String username, String password) {

        setName(name);
        setUsername(username);
        setPassword(password);

    }



    public void setId(int id) {
        this.id = id;
    }


    public void setName(String name) {

        if(name == null || name.trim().isEmpty()) {

            throw new IllegalArgumentException("Name cannot be empty.");

        }

        this.name = name.trim();

    }


    public void setUsername(String username) {

        if(username == null || username.trim().isEmpty()) {

            throw new IllegalArgumentException("Username cannot be empty.");

        }

        this.username = username.trim();

    }


    public void setPassword(String password) {

        if(password == null || password.trim().isEmpty()) {

            throw new IllegalArgumentException("Password cannot be empty.");

        }

        this.password = password.trim();

    }



    public String getName() {
        return name;
    }


    public String getUsername() {
        return username;
    }


    public String getPassword() {
        return password;
    }

    public int getId() {
        return id;
    }

}