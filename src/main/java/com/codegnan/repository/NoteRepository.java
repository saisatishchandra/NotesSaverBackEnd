package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.entity.Notes;

@Repository
public interface NoteRepository extends JpaRepository<Notes,Long> {

}
