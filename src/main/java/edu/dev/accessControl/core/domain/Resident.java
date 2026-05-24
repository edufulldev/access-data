package edu.dev.accessControl.core.domain;

public class Resident {

    private Long id;
    private String cpf;
    private String adress;
    private String cellPhone;
    private Person person;

    public Resident() {}

    public Resident(Long id, String cpf, String adress, String cellPhone, Person person) {
        this.id = id;
        this.cpf = cpf;
        this.adress = adress;
        this.cellPhone = cellPhone;
        this.person = person;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public String getCellPhone() {
        return cellPhone;
    }

    public void setCellPhone(String cellPhone) {
        this.cellPhone = cellPhone;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }
}
