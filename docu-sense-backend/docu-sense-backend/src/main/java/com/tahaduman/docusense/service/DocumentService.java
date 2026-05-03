package com.tahaduman.docusense.service;

import com.tahaduman.docusense.client.NLPServiceClient;
import com.tahaduman.docusense.dto.AnalysisResponse;
import com.tahaduman.docusense.model.AnalysisResult;
import com.tahaduman.docusense.model.Document;
import com.tahaduman.docusense.repository.AnalysisResultRepository;
import com.tahaduman.docusense.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final NLPServiceClient nlpServiceClient;
    private final DocumentRepository documentRepository;
    private final AnalysisResultRepository analysisResultRepository;

    @Transactional
    public AnalysisResponse processAndAnalyze(MultipartFile file) {
        AnalysisResponse pythonResponse = nlpServiceClient.analyzeDocument(file);
        Document document = Document.builder().filename(pythonResponse.getFilename()).uploadDate(LocalDateTime.now()).build();
        Document savedDoc = documentRepository.save(document);
        
        List<AnalysisResult> results = pythonResponse.getAnalysis().stream().map(dto -> AnalysisResult.builder().query(dto.getQuery()).chunk(dto.getChunk()).summary(dto.getSummary()).document(savedDoc).build()).collect(Collectors.toList());
        analysisResultRepository.saveAll(results);
        return pythonResponse;
        
    }
    
    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }
}