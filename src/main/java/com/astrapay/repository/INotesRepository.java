package com.astrapay.repository;

import java.util.List;
import java.util.Optional;

import com.astrapay.entity.Notes;

public interface INotesRepository {
    List<Notes> findAll();

    Optional<Notes> findById(Integer id);

    Notes create(Notes note);

    Notes update(Notes note);

    void delete(Integer id);

}
