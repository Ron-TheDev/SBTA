package com.example.sbta.model.note;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String notename;
    private String notedesc;
    private LocalDateTime dateCreated;

    @UpdateTimestamp
    private LocalDateTime dateModified;

    public Long getId() {
        return id;
    }

    @PrePersist
    public void onCreate() {
        this.dateCreated = LocalDateTime.now();
    }

    public String getNotename() {
        return notename;
    }

    public void setNotename(String notename) {
        this.notename = notename;
    }

    public String getNotedesc() {
        return notedesc;
    }

    public void setNotedesc(String notedesc) {
        this.notedesc = notedesc;
    }

    public LocalDateTime getDatecreated() {
        return dateCreated;
    }

    public void setDatecreated(LocalDateTime datecreated) {
        this.dateCreated = datecreated;
    }

    public LocalDateTime getDatemodified() {
        return dateModified;
    }


    @Override
    public String toString() {
        return "note{" +
                "id=" + id +
                ", notename='" + notename + '\'' +
                ", notedesc='" + notedesc + '\'' +
                ", datecreated='" + dateCreated + '\'' +
                ", datemodified='" + dateModified + '\'' +
                '}';
    }
}
