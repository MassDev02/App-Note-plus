package com.Massaoud.NoteExample.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Massaoud.NoteExample.Models.Noteshared;

@Repository 
public interface NoteSharedRepository extends JpaRepository<Noteshared, Integer>{
    List<Noteshared> findByUsersAllowedId(Integer userId);
    List<Noteshared> findByNoteIdAndNoteUserId(Integer noteId, Integer ownerId);
    Optional<Noteshared> findByIdAndNoteUserId(Integer id, Integer ownerId);
    Optional<Noteshared> findByNoteIdAndUsersAllowedId(Integer noteId, Integer userId);
    Optional<Noteshared> findByNoteIdAndUsersAllowedIdAndPermission(Integer noteId, Integer userId, String permission);
    boolean existsByNoteIdAndUsersAllowedId(Integer noteId, Integer userId);
}
