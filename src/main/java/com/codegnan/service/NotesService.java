package com.codegnan.service;

import java.util.List;

import com.codegnan.entity.Notes;

public interface NotesService {
	
	public List<Notes>getAllNotes();
	public Notes addNotes(Notes nts);
	
	public Notes updateNotes(Long id,Notes nts);
	
	public Notes getNotesById(Long id);
	
	public void deleteById(Long id);
	
	
	
	

}
