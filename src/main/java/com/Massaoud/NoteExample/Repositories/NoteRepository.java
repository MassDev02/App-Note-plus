package com.Massaoud.NoteExample.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Massaoud.NoteExample.Models.Note;
import com.Massaoud.NoteExample.Models.User;

@Repository
public interface NoteRepository extends JpaRepository<Note, Integer>{
    List<Note> findByUser(User user);
    List<Note> findByUserId(Integer userId);
    Optional<Note> findByIdAndUserId(Integer id, Integer userId);
}
