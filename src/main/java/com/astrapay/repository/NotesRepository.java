package com.astrapay.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.annotation.PostConstruct;

import org.springframework.stereotype.Service;

import com.astrapay.entity.Notes;

@Service
public class NotesRepository {
    private List<Notes> notes = new ArrayList<>();

    public List<Notes> findAll() {
        return this.notes;
    }

    public Optional<Notes> findById(Integer id) {
        return this.notes.stream().filter(note -> note.getId().equals(id)).findFirst();
    }

    public void create(Notes data) {
        notes.add(data);
    }

    public void update(Notes updatedData) {
        Notes note = notes.stream().filter(x -> x.getId() == (updatedData.getId())).findFirst().get();
        note.setTitle(updatedData.getTitle());
        note.setContent(updatedData.getContent());
    }

    public void delete(Integer id) {
        notes.removeIf(x -> x.getId().equals(id));
    }

    @PostConstruct
    public void init() {
        // Add default data after bean creation
        notes.add(new Notes(0, "Dummy", "Dummy Content"));
    }

}
