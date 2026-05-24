package edu.dev.accessControl.core.domain;

import java.time.LocalDateTime;

public class Visit {

    private Long id;
    private LocalDateTime dateHour;
    private Long idResident;
    private Long idVisitor;

    public Visit() {}

    public Visit(Long id, LocalDateTime dateHour, Long idResident, Long idVisitor) {
        this.id = id;
        this.dateHour = dateHour;
        this.idResident = idResident;
        this.idVisitor = idVisitor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDateHour() {
        return dateHour;
    }

    public void setDateHour(LocalDateTime dateHour) {
        this.dateHour = dateHour;
    }

    public Long getIdResident() {
        return idResident;
    }

    public void setIdResident(Long idResident) {
        this.idResident = idResident;
    }

    public Long getIdVisitor() {
        return idVisitor;
    }

    public void setIdVisitor(Long idVisitor) {
        this.idVisitor = idVisitor;
    }
}
