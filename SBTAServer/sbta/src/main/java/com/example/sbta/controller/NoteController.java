package com.example.sbta.controller;

import com.example.sbta.model.note.Note;
import com.example.sbta.model.note.NoteDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class NoteController {

    @Autowired
    private NoteDAO noteDAO;

    @GetMapping("/note/get-all")
    public List<Note> getAllNotes(){
        return noteDAO.getAllNotes();
    }
//
//    @PostMapping("/note/save")
//    public void save(@RequestBody Note note){
//        noteDAO.save(note);
//    }

    @PostMapping("/note/save")
    public ResponseEntity<Note> save(@RequestBody Note note){
        Note savedNote = noteDAO.save(note);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedNote);
    }
}
