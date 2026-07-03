package com.bookshop.service.impl;

import com.bookshop.dto.PublisherCreateRequest;
import com.bookshop.dto.PublisherResponse;
import com.bookshop.exception.ResourceNotFoundException;
import com.bookshop.mappers.PublisherMapper;
import com.bookshop.repository.PublisherRepository;
import com.bookshop.service.PublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;
    private final PublisherMapper publisherMapper;

    @Override
    public List<PublisherResponse> getAllPublishers() {
        return publisherRepository.findAll().stream()
                .map(publisherMapper::publisherToPublisherResponse)
                .toList();
    }

    @Override
    public PublisherResponse createPublisher(PublisherCreateRequest request) {
        return publisherMapper.publisherToPublisherResponse(
                publisherRepository.save(
                        publisherMapper.publisherCreateRequestToPublisher(request)
                )
        );
    }

    @Override
    public void deletePublisher(Long id) {
        publisherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + id));
        publisherRepository.deleteById(id);
    }

    @Override
    public PublisherResponse updatePublisherAddress(Long id, String newAddress) {
        return publisherRepository.findById(id)
                .map(publisher -> {
                    publisher.setAddress(newAddress);
                    return publisherMapper.publisherToPublisherResponse(
                            publisherRepository.save(publisher)
                    );
                })
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + id));
    }
}