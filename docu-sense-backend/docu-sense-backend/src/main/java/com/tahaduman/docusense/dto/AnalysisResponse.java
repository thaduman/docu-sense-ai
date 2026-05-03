package com.tahaduman.docusense.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

// pythondan gelen ana json cevabını map etmek
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnalysisResponse {
	private String status;
	private String filename;
	private List<AnalysisDetail> analysis;
}
