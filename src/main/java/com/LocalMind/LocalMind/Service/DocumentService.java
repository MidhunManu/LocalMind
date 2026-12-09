package com.LocalMind.LocalMind.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LocalMind.LocalMind.Model.Document;
import com.LocalMind.LocalMind.Repository.DocumentRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor

@Service 
public class DocumentService {
	@Autowired 
	private final DocumentRepository documentRepository;

	public List<Document> getAll() {
		return this.documentRepository.findAll();
	}
}
