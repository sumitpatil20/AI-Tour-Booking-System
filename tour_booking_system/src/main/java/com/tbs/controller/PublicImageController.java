package com.tbs.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.PackageImageResponseDTO;
import com.tbs.service.PackageImageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/packages")
@RequiredArgsConstructor
public class PublicImageController {

    private final PackageImageService imageService;

    @GetMapping("/{packageId}/images")
    public ResponseEntity<List<PackageImageResponseDTO>>
    getPackageImages(
            @PathVariable Long packageId) {

        return ResponseEntity.ok(
            imageService.getImagesByPackage(packageId)
        );
    }
}