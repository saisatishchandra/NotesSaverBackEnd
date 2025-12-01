package com.codegnan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.entity.Notes;
import com.codegnan.repository.NoteRepository;

@Service
public class NotesServiceImpl implements NotesService{
	
	@Autowired
	private NoteRepository ntrepo;
	@Override
	public Notes addNotes(Notes nts) {
		
		return ntrepo.save(nts);
	}

	@Override
	public Notes updateNotes(Long id,Notes nts) {
		Notes tn=getNotesById(id);
		tn.setTitle(nts.getTitle());
		tn.setText(nts.getText());
		
		return ntrepo.save(tn);
	}

	@Override
	public Notes getNotesById(Long id) {
		Notes nt=ntrepo.findById(id).orElseThrow(()->new RuntimeException("Notes Not Found"));
		
		return nt;
	}

	@Override
	public void deleteById(Long id) {
		ntrepo.deleteById(id);
		
	}

	public List<Notes> getAllNotes() {
		
		return ntrepo.findAll();
	}

	
	
	

}
