package com.astrapay.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.annotation.PostConstruct;

import org.springframework.stereotype.Repository;

import com.astrapay.entity.Notes;

@Repository
public class NotesRepository implements INotesRepository {
    private List<Notes> notes = new ArrayList<>();

    @Override
    public List<Notes> findAll() {
        return this.notes;
    }

    @Override
    public Optional<Notes> findById(Integer id) {
        return this.notes.stream().filter(note -> note.getId().equals(id)).findFirst();
    }

    @Override
    public Notes create(Notes data) {
        notes.add(data);
        return data;
    }

    @Override
    public Notes update(Notes updatedData) {
        Notes note = notes.stream().filter(x -> x.getId() == (updatedData.getId())).findFirst().get();
        note.setTitle(updatedData.getTitle());
        note.setContent(updatedData.getContent());
        return updatedData;
    }

    @Override
    public void delete(Integer id) {
        notes.removeIf(x -> x.getId().equals(id));
    }

    @PostConstruct
    public void init() {
        // Add default data after bean creation
        notes.add(new Notes(0, "Dummy", "Dummy Content"));
    }

}
