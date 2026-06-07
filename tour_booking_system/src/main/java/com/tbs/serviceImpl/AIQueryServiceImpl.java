package com.tbs.serviceImpl;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.AIRequestDTO;
import com.tbs.dto.AIResponseDTO;
import com.tbs.entities.AIQuery;
import com.tbs.entities.User;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.AIQueryRepository;
import com.tbs.repository.UserRepository;
import com.tbs.service.AIQueryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AIQueryServiceImpl implements AIQueryService {

	private final ChatClient chatClient;

	private final AIQueryRepository aiQueryRepo;

	private final UserRepository userRepo;

	@Override
	public AIResponseDTO generateTripPlan(String customerEmail, AIRequestDTO dto) {

		User customer = userRepo.findByEmail(customerEmail)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

		String prompt = String.format("""
				Create a detailed travel itinerary.

				Destination: %s
				Duration: %d days
				Budget: %.2f INR
				Interests: %s

				Provide:
				1. Day wise itinerary
				2. Hotel suggestions
				3. Food suggestions
				4. Local attractions
				5. Travel tips
				""", dto.getDestination(), dto.getDays(), dto.getBudget(), dto.getInterests());

		String aiResponse = chatClient.prompt(prompt).call().content();

		AIQuery query = new AIQuery();

		query.setQueryText(prompt);

		query.setAiResponse(aiResponse);

		query.setCustomer(customer);

		aiQueryRepo.save(query);

		AIResponseDTO response = new AIResponseDTO();

		response.setPlan(aiResponse);

		return response;
	}
}