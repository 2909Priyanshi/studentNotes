package com.example.studentnotes.service;

import java.util.List;

import com.example.studentnotes.entity.Note;

import com.example.studentnotes.repository.NoteRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.PageRequest;

import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;


@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    public Note saveNote(Note note) {

        return noteRepository.save(note);
    }

    public List <Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public Note getNoteById(Long id) {
        return noteRepository.findById(id).orElse(null);
    }

    public Note updateNote(Long id, Note updatedNote) {
        Note existingNote = noteRepository.findById(id).orElse(null);

        if(existingNote != null) {

            existingNote.setTitle(updatedNote.getTitle());

            existingNote.setSubject(updatedNote.getSubject());

            existingNote.setDescription(updatedNote.getDescription());

            existingNote.setFileUrl(updatedNote.getFileUrl());

            return noteRepository.save(existingNote);
        }

        return null;
    }

    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }

    public List <Note> searchBySubject(String subject) {
        return noteRepository.findBySubject(subject);
    }

    public List <Note> searchByTitle(String title) {
        return noteRepository.findByTitleContainingIgnoreCase(title);
    }

    public Page<Note>
    getNotesPaginated(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return noteRepository.findAll(pageable);
    }

    public Page<Note>
    getNotesBySubject(String subject, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        return noteRepository.findBySubject(subject, pageable);
    }

}
