package com.LocalMind.LocalMind.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.LocalMind.LocalMind.Model.Document;
import com.LocalMind.LocalMind.Service.DocumentService;

import lombok.AllArgsConstructor;

@AllArgsConstructor 
@RestController 
@RequestMapping ("/documents")
public class DocumentController {

	@Autowired 
	private final DocumentService documentService;

	@GetMapping
	public ResponseEntity<List<Document>> index() {
		return ResponseEntity.ok(this.documentService.getAll());
	}
}