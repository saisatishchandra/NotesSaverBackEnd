package com.codegnan.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.entity.Notes;
import com.codegnan.service.NotesService;


@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/api/notes")
public class NotesController {
	
	@Autowired
	private final NotesService ntservice;
	
	public NotesController(NotesService nts) {
		this.ntservice = nts;
		
	}
	@GetMapping
	public List<Notes>getAll(){
		return ntservice.getAllNotes();
	}
	
	@GetMapping("/{id}")
	   public Notes getTodoById(@PathVariable Long id) {
			
			return ntservice.getNotesById(id);
		
	}
	
	@PostMapping
	public Notes createTodo(@RequestBody Notes nt) {
		return ntservice.addNotes(nt);
	}
	
	@PutMapping("/{id}")
	public Notes edTodo(@PathVariable Long id,@RequestBody Notes nt) {
		return ntservice.updateNotes(id,nt);
	}

	@DeleteMapping("/{id}")
	public void deleteTodo(@PathVariable Long id) {
		ntservice.deleteById(id);
		
	}
}
