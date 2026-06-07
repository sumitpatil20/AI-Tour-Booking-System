package com.tbs.service;

import com.tbs.dto.AIRequestDTO;
import com.tbs.dto.AIResponseDTO;

public interface AIQueryService {

	AIResponseDTO generateTripPlan(String customerEmail, AIRequestDTO dto);
}
