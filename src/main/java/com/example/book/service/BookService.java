package com.example.book.service;

import com.example.book.dto.book.BookRequestDto;
import com.example.book.dto.book.BookResponseDto;
import com.example.book.soap.*;

import java.util.List;

public interface BookService {
    //REST
    BookResponseDto create(BookRequestDto bookRequestDto);
    BookResponseDto update(Long id, BookRequestDto bookRequestDto);
    void delete(Long id);
    List<BookResponseDto>getAllBooks();
    BookResponseDto getBookById(Long id);
}
