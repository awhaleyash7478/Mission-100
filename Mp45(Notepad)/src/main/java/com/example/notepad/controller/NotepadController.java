package com.example.notepad.controller;

import com.example.notepad.entity.NotesEntity;
import com.example.notepad.service.NotesService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@Data
public class NotepadController {
    List<NotesEntity > notes=new ArrayList<>();
    @Autowired
    private NotesService notesService;
    @PostMapping("/notes")
    public String  createNote(@RequestBody Notes note)
    {
        String noteData=note.getNoteData();
        notesService.saveNotes(noteData);

       return  "notes created successfully";

    }
    @GetMapping("/notes")
    public List<NotesEntity> viewAllNotes()
    {
 notes =        notesService.viewNotes();
return notes;


    }
    @DeleteMapping("/notes/{id}")
    public void   deleteNote(@PathVariable Long id)
    {
         notesService.deleteNoteById(id);

    }
    @DeleteMapping("/id")
    public void  deleteAllNotes()
    {
        notesService.deleteAll();

    }
    @PutMapping("/notes/{id}/{noteData}")
    public void  updateNotes(@PathVariable Long  id,@PathVariable String noteData)
    {

         notesService.updateNote(id,noteData);

    }

}
