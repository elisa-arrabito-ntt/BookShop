package com.bookshop.service;

import com.bookshop.dto.PublisherCreateRequest;
import com.bookshop.dto.PublisherResponse;

import java.util.List;

public interface PublisherService {
    List<PublisherResponse> getAllPublishers();
    PublisherResponse createPublisher(PublisherCreateRequest request);
    void deletePublisher(Long id);
    PublisherResponse updatePublisherAddress(Long id, String newAddress);
}