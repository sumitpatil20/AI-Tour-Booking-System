package com.tbs.service;

import java.util.List;

import com.tbs.dto.AdminDashboardDTO;
import com.tbs.dto.PackageResponseDTO;

public interface AdminService {
	List<PackageResponseDTO> getPendingPackages();

	String approvePackage(Long packageId);

	String rejectPackage(Long packageId);

	AdminDashboardDTO getDashboard();
}
