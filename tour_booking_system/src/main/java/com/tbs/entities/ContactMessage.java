package com.tbs.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="contact_messages")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ContactMessage extends BaseEntity {

	private String name;

	private String email;

	private String mobile;

	@Lob
	private String message;
}
