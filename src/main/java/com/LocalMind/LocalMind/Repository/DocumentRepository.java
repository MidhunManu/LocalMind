package com.LocalMind.LocalMind.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LocalMind.LocalMind.Model.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {
	Optional<Document> findByUserId(Long id);
}
