package com.LocalMind.LocalMind.Model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "document")
@NoArgsConstructor 
@Getter 
@Setter 
public class Document {
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn (name = "user_id")
	private Long userId;

	@Column (name = "filename", nullable = false, unique = true)
	private String fileName;

	@Column (name = "storage_path", nullable = false, unique = true)
	private String storagePath;

	@Column (name = "file_size", nullable = false)
	private Long fileSize;

	@Column (name = "status", nullable = false)
	private String status;

	@Column (name = "processing_error")
	private String processingError;

	@Column (name = "created_at", nullable = false)
	private Instant createdAt;

	@Column (name = "updated_at")
	private Instant updatedAt;
}
