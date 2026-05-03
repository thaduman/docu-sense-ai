package com.tahaduman.docusense.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.tahaduman.docusense.dto.AnalysisResponse;

//http://localhost:8000/analyze adresine pdf gönderip json almak
@FeignClient(name="nlp-service", url = "http://localhost:8000")
public interface NLPServiceClient {
	
	@PostMapping(value = "/analyze", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	AnalysisResponse analyzeDocument(@RequestPart("file") MultipartFile file);

}
