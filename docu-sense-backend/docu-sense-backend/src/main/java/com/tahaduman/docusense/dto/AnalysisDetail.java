package com.tahaduman.docusense.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// json içindeki analysis listesinin her bir elemanını tutmak
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnalysisDetail {
	private String query;
	private String chunk;
	private String summary;
}
