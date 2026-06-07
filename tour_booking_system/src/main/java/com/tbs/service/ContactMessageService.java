package com.tbs.service;

import java.util.List;

import com.tbs.dto.ContactMessageRequestDTO;
import com.tbs.dto.ContactMessageResponseDTO;

public interface ContactMessageService {
	ContactMessageResponseDTO saveMessage(ContactMessageRequestDTO dto);

	List<ContactMessageResponseDTO> getAllMessages();

	String deleteMessage(Long id);

}
