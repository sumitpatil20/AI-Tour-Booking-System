package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.ContactMessageRequestDTO;
import com.tbs.dto.ContactMessageResponseDTO;
import com.tbs.service.ContactMessageService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ContactMessageController {

	private final ContactMessageService contactService;

	@PostMapping("/contact")
	public ResponseEntity<ContactMessageResponseDTO> saveMessage(@RequestBody @Valid ContactMessageRequestDTO dto) {

		return new ResponseEntity<>(contactService.saveMessage(dto), HttpStatus.CREATED);
	}

	
}