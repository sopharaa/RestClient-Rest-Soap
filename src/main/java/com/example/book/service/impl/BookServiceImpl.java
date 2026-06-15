package com.example.book.service.impl;

import com.example.book.constant.error.ErrorMessages;
import com.example.book.dto.book.BookRequestDto;
import com.example.book.dto.book.BookResponseDto;
import com.example.book.entity.book.Book;
import com.example.book.constant.error.ErrorCodes;
import com.example.book.constant.type.MessageTypes;
import com.example.book.exception.ResourceNotFoundException;
import com.example.book.mapper.BookMapper;
import com.example.book.repository.BookRepository;
import com.example.book.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    public BookResponseDto create(BookRequestDto bookRequestDto){
        Book book=bookMapper.toBook(bookRequestDto);
        Book saveBook= bookRepository.save(book);
        return bookMapper.toBookResponseDto(saveBook);
    }
    @Override
    public BookResponseDto update(Long id, BookRequestDto bookRequestDto){
        Book book = bookRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(
                ErrorCodes.NOT_FOUND,MessageTypes.ERROR, String.format(ErrorMessages.BOOK_NOT_FOUND,id)
        ));
        bookMapper.updateBook(bookRequestDto,book );
        Book updatedBook=bookRepository.save(book);
        return bookMapper.toBookResponseDto(updatedBook);
    }
//    public void delete(Long id){
//        Book book=bookRepository.findById(id)
//                .orElseThrow(()-> new ResourceNotFoundException(ErrorCodes.NOT_FOUND,
//                        MessageTypes.ERROR, String.format(ErrorMessages.BOOK_NOT_FOUND, id)));
//        bookRepository.delete(book);
//    }
    public void delete(Long id){
        Book book=bookRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(
                ErrorCodes.NOT_FOUND,MessageTypes.ERROR,String.format(ErrorMessages.BOOK_NOT_FOUND, id)
        ));
        book.setDeletedAt(LocalDateTime.now());
        bookRepository.save(book);
    }


    @Override
    public List<BookResponseDto>getAllBooks(){
        return bookRepository.findAll().stream().map(bookMapper::toBookResponseDto).toList();
    }
    @Override
    public BookResponseDto getBookById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(
                ErrorCodes.NOT_FOUND,MessageTypes.ERROR,String.format(ErrorMessages.BOOK_NOT_FOUND, id)
        ));
        return bookMapper.toBookResponseDto(book);
    }
}
