package com.example.studentnotes.repository;

import java.util.List;

import com.example.studentnotes.entity.Note;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;


public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findBySubject(String subject);

    List<Note> findByTitleContainingIgnoreCase(String title);

    Page<Note> findBySubject(String subject, Pageable pageable);
}