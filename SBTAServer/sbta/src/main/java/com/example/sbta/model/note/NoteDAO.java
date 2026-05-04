package com.example.sbta.model.note;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NoteDAO {
    @Autowired
    private NoteRepository repository;

    public Note save(Note note){
        repository.save(note);
        return note;
    }

    public void deleteByID(Long noteID){
        repository.deleteById(noteID);
    }

    public List<Note> getAllNotes() {
        List<Note> notes = new ArrayList<>();
        repository.findAll().forEach(notes::add);
        return notes;
    }
}
