package com.tbs.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="ai_queries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AIQuery extends BaseEntity {

	@Lob
	@Column(name="query_text" , columnDefinition="LONGTEXT")
	String queryText;

	@Lob
	@Column(name="ai_response", columnDefinition="LONGTEXT")
	String aiResponse;
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	private User customer;
}
