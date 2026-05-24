package edu.dev.accessControl.core.domain;

public class User{

    private Long id;
    private  String email;
    private  String password;
    private  Boolean adm;
    private Person person;

    public User() {}

    public User(Long id, String email, String password, Boolean adm, Person person) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.adm = adm;
        this.person = person;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getAdm() {
        return adm;
    }

    public void setAdm(Boolean adm) {
        this.adm = adm;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }
}
