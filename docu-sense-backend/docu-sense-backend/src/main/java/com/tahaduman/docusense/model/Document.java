package com.tahaduman.docusense.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name = "documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Document {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String filename;
	private LocalDateTime uploadDate;
	
	@OneToMany(mappedBy = "document", cascade = CascadeType.ALL)
	private List<AnalysisResult> analysisResult;
}
