package com.example.book.endpoint;

import com.example.book.dto.book.BookRequestDto;
import com.example.book.dto.book.BookResponseDto;
import com.example.book.mapper.BookMapper;
import com.example.book.service.BookService;
import com.example.book.soap.*;
import com.example.book.soap.CreateBookRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
@RequiredArgsConstructor
public class BookEndpoint {

    private static final String NAMESPACE = "http://example.com/book";
    private final BookService bookService;
    private final BookMapper bookMapper; // inject mapper here

    @PayloadRoot(namespace = NAMESPACE, localPart = "createBookRequest")
    @ResponsePayload
    public CreateBookResponse create(@RequestPayload CreateBookRequest request) {
        // map SOAP request → DTO
        BookRequestDto dto = bookMapper.toBookRequestDtoFromCreate(request);
        // call the ONE shared service
        BookResponseDto saved = bookService.create(dto);
        // map DTO → SOAP response
        return bookMapper.toCreateBookResponse(saved);
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "updateBookRequest")
    @ResponsePayload
    public UpdateBookResponse update(@RequestPayload UpdateBookRequest request) {
        BookRequestDto dto = bookMapper.toBookRequestDtoFromUpdate(request);
        BookResponseDto updated = bookService.update(request.getId(), dto);
        return bookMapper.toUpdateBookResponse(updated);
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "getBookByIdRequest")
    @ResponsePayload
    public GetBookByIdResponse getById(@RequestPayload GetBookByIdRequest request) {
        BookResponseDto found = bookService.getBookById(request.getId());
        return bookMapper.toGetBookByIdResponse(found);
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "getAllBooksRequest")
    @ResponsePayload
    public GetAllBooksResponse getAll(@RequestPayload GetAllBooksRequest request) {
        List<BookResponseDto> books = bookService.getAllBooks();
        return bookMapper.toGetAllBooksResponse(books);
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "deleteBookRequest")
    @ResponsePayload
    public DeleteBookResponse delete(@RequestPayload DeleteBookRequest request) {
        bookService.delete(request.getId());
        DeleteBookResponse response = new DeleteBookResponse();
        response.setMessage("Book deleted successfully");
        return response;
    }
}