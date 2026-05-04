package com.astra.sbta_client.models;

import java.time.LocalDateTime;

public class Note {
    private Long id;

    private String notename;
    private String notedesc;
    private LocalDateTime dateCreated;
    private LocalDateTime dateModified;

    public Long getId() {
        return id;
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

//    public void setDatecreated(LocalDateTime datecreated) {
//        this.dateCreated = datecreated;
//    }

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