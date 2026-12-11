package com.example.notepad.repository;

import com.example.notepad.entity.NotesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface NotesRepository extends JpaRepository<NotesEntity,Long> {

}
