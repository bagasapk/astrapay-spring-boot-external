package com.astrapay.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.astrapay.dto.CreateNotesDtoRequest;
import com.astrapay.dto.NotesDto;
import com.astrapay.entity.Notes;
import com.astrapay.repository.NotesRepository;

@Service
public class NotesService {
    private static Integer counter = 1;
    @Autowired
    private NotesRepository noteRepository;

    public List<NotesDto> findAll() {
        List<NotesDto> data = noteRepository.findAll().stream()
                .map(repo -> new NotesDto(repo.getId(), repo.getTitle(), repo.getContent()))
                .collect(Collectors.toList());

        return data;
    }

    public Optional<NotesDto> findById(Integer id) {
        Optional<Notes> note = noteRepository.findById(id);
        Optional<NotesDto> notesDto = note.map(x -> new NotesDto(x.getId(), x.getTitle(), x.getContent()));

        return notesDto;
    }

    public Notes create(CreateNotesDtoRequest newData) {
        return noteRepository.create(new Notes(counter++, newData.getTitle(), newData.getContent()));
    }

    public Notes update(NotesDto updatedData) {
        return noteRepository.update(new Notes(updatedData.getId(), updatedData.getTitle(), updatedData.getContent()));
    }

    public void delete(Integer id) {
        noteRepository.delete(id);
    }

}
