package com.example.studentnotes.controller;

import java.util.List;

import com.example.studentnotes.entity.Note;

import com.example.studentnotes.service.NoteService;

import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @PostMapping
    public Note createNote(@RequestBody Note note) {

        return noteService.saveNote(note);
    }

    @GetMapping
    public List<Note> getAllNotes() {
        return noteService.getAllNotes();
    }

    @GetMapping("/search")
    public List<Note>
    searchNotes(@RequestParam String subject) {
        return noteService.searchBySubject(subject);
    }

    @GetMapping("/search/title")
    public List<Note>
    searchByTitle(@RequestParam String title) {
        return noteService.searchByTitle(title);
    }

    @GetMapping("/{id}")
    public Note getNoteById(@PathVariable Long id) {
        return noteService.getNoteById(id);
    }

    @PutMapping("/{id}")
    public Note updateNote(@PathVariable Long id, @RequestBody Note note) {
        return noteService.updateNote(id, note);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
    }

    @GetMapping("/page")
    public Page<Note> getNotesPaginated(@RequestParam int page, @RequestParam int size, @RequestParam String sortBy) {

        return noteService.getNotesPaginated(page, size, sortBy);
    }

    @GetMapping("/subject/{subject}")
    public Page<Note> getNotesBySubject(@PathVariable String subject, @RequestParam int page, @RequestParam int size) {

        return noteService.getNotesBySubject(subject, page, size);
    }
}

