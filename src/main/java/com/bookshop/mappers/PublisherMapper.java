package com.bookshop.mappers;

import com.bookshop.domain.Publisher;
import com.bookshop.dto.PublisherCreateRequest;
import com.bookshop.dto.PublisherResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PublisherMapper {

    Publisher publisherCreateRequestToPublisher(PublisherCreateRequest request);

    PublisherResponse publisherToPublisherResponse(Publisher publisher);
}