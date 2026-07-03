package com.bookshop.controller;

import com.bookshop.dto.PublisherCreateRequest;
import com.bookshop.dto.PublisherResponse;
import com.bookshop.service.PublisherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publishers")
@RequiredArgsConstructor
public class PublisherController {

    private final PublisherService publisherService;

    @GetMapping
    public ResponseEntity<List<PublisherResponse>> getAllPublishers() {
        return ResponseEntity.ok(publisherService.getAllPublishers());
    }

    @PostMapping
    public ResponseEntity<PublisherResponse> createPublisher(
            @Valid @RequestBody PublisherCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(publisherService.createPublisher(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long id) {
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/address")
    public ResponseEntity<PublisherResponse> updatePublisherAddress(
            @PathVariable Long id,
            @RequestParam("address") String newAddress) {
        return ResponseEntity.ok(publisherService.updatePublisherAddress(id, newAddress));
    }
}