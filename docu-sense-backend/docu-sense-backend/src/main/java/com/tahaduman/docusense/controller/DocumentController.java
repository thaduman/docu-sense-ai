package com.tahaduman.docusense.controller;

import com.tahaduman.docusense.dto.AnalysisResponse;
import com.tahaduman.docusense.model.Document;
import com.tahaduman.docusense.service.DocumentService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

// /api/v1/documents/upload endpointini dış dünyaya açmak
@RestController
@RequestMapping("/api/v1/documents")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class DocumentController {
	private final DocumentService documentService;
	
	@PostMapping("/upload")
    public ResponseEntity<AnalysisResponse> uploadAndAnalyze(@RequestParam("file") MultipartFile file) {
        AnalysisResponse response = documentService.processAndAnalyze(file);
        return ResponseEntity.ok(response);
    }
	
	@GetMapping
	public ResponseEntity<List<Document>> getAllDocuments() {
	    return ResponseEntity.ok(documentService.getAllDocuments());
	}
}
