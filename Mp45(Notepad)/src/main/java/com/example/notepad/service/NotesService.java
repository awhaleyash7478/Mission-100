package com.example.notepad.service;

import com.example.notepad.controller.NotepadController;
import com.example.notepad.controller.Notes;
import com.example.notepad.entity.NotesEntity;
import com.example.notepad.repository.NotesRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NotesService {
    List<NotesEntity > notes=new ArrayList<>();
    private NotesRepository notesRepository;


    public NotesService(NotesRepository notesRepository)
    {
        this.notesRepository=notesRepository;

    }

    public void  saveNotes(String noteData)
        {
            NotesEntity notesEntity=new NotesEntity();
            notesEntity.setNoteData(noteData);
            notesRepository.save(notesEntity);




    }
    public List<NotesEntity>   viewNotes()
    {

    notes  =  notesRepository.findAll();
       return notes;
    }
    public void deleteAll()
    {
        notesRepository.deleteAll();

    }
    public void  deleteNoteById(Long  id)
    {
        notesRepository.deleteById(id);

    }
    public NotesEntity viewNoteById(Long id)
    {
       NotesEntity notesEntity=new NotesEntity();
        notesEntity=notesRepository.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
        return notesEntity;

    }
    public void  updateNote(Long id,String notes)
    {

       NotesEntity notesEntity= viewNoteById(id);

       notesEntity.setNoteData(notes);
       notesRepository.save(notesEntity);


    }
}
