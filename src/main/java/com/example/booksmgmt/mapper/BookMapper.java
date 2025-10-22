package com.example.booksmgmt.mapper;

import com.example.booksmgmt.dto.BookDTO;
import com.example.booksmgmt.entity.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDTO toDto(Book book);
    Book toEntity(BookDTO bookDTO);
}
