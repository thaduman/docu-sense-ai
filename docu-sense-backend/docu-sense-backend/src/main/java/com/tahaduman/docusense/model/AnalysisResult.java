package com.tahaduman.docusense.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "analysis_results")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AnalysisResult {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String query;
	
	@Column(columnDefinition = "TEXT")
	private String chunk;
	
	@Column(columnDefinition = "TEXT")
	private String summary;
	
	@ManyToOne
	@JoinColumn(name = "document_id")
	private Document document;
}
