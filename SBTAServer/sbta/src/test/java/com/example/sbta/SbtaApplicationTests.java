package com.example.sbta;

import com.example.sbta.model.note.Note;
import com.example.sbta.model.note.NoteDAO;
import com.example.sbta.model.note.NoteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class SbtaApplicationTests {

	@Autowired
	private NoteDAO noteDAO;

//	@Test
	void addNoteTest() {
		Note note =  new Note();
		note.setNotename("Test");
		note.setNotedesc("Description");
		noteDAO.save(note);
	}

//	@Test
	void getAllNotes(){
		List<Note> notes = noteDAO.getAllNotes();
		System.out.println(notes);
	}

//	@Test
	void deleteAllNotes(){
		List<Note> notes = noteDAO.getAllNotes();
		for (Note note : notes){
			noteDAO.deleteByID(note.getId());
		}
	}
}
