package com.tbs.serviceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.ContactMessageRequestDTO;
import com.tbs.dto.ContactMessageResponseDTO;
import com.tbs.entities.ContactMessage;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.ContactMessageRepository;
import com.tbs.service.ContactMessageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ContactMessageServiceImpl implements ContactMessageService {

	private final ContactMessageRepository contactRepo;

	private final ModelMapper mapper;

	@Override
	public ContactMessageResponseDTO saveMessage(ContactMessageRequestDTO dto) {

		ContactMessage message = mapper.map(dto, ContactMessage.class);

		ContactMessage savedMessage = contactRepo.save(message);

		return mapper.map(savedMessage, ContactMessageResponseDTO.class);
	}

	@Override
	public List<ContactMessageResponseDTO> getAllMessages() {

		return contactRepo.findByIsActiveTrue().stream()
				.map(message -> mapper.map(message, ContactMessageResponseDTO.class)).toList();
	}

	@Override
	public String deleteMessage(Long id) {

		ContactMessage message = contactRepo.findByIdAndIsActiveTrue(id)
				.orElseThrow(() -> new ResourceNotFoundException("Contact Message Not Found"));

		message.setIsActive(false);

		contactRepo.save(message);

		return "Contact Message Deleted Successfully";
	}
}