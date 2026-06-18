package com.Massaoud.NoteExample.Models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
    name ="noteshared",
    uniqueConstraints = @UniqueConstraint(columnNames = {"note_id", "usersAllowed_id"})
)
public class Noteshared {
    @Id
    @GeneratedValue
    private Integer id;

    @Column(nullable = false)
    private String permission;

    private LocalDateTime sharedAt;

    @ManyToOne
    @JoinColumn(name = "note_id", nullable = false)
    private Note note;

    @ManyToOne
    @JoinColumn(name = "usersAllowed_id",nullable = false)
    private User usersAllowed;

    @PrePersist
    protected void onShared(){
        this.sharedAt = LocalDateTime.now(); 
    }

}
