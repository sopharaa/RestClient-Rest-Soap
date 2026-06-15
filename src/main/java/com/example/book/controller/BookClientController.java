package com.example.book.controller;

import com.example.book.constant.type.MessageTypes;
import com.example.book.dto.api.ApiResponse;
import com.example.book.dto.book.BookRequestDto;
import com.example.book.dto.book.BookResponseDto;
import com.example.book.mapper.BookMapper;
import com.example.book.service.client.BookRestClient;
import com.example.book.service.client.BookSoapClient;
import com.example.book.soap.BookResponse;
import com.example.book.soap.GetBookByIdResponse;
import com.example.book.vo.BookRequestVo;
import com.example.book.vo.BookResponseVo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.security.PrivateKey;

@RestController
@RequestMapping("/client/books")
@RequiredArgsConstructor
public class BookClientController {
    private final BookRestClient bookRestClient;
    private final BookMapper bookMapper;
    private final BookSoapClient bookSoapClient;


//    @PostMapping
//    public ApiResponse<BookResponseDto> createBook(@RequestBody BookRequestDto bookRequestDto) {
//        return bookRestClient.createBook(bookRequestDto);
//    }
    @PostMapping
    public ApiResponse<BookResponseVo> createBook(@RequestBody BookRequestVo bookRequestVo) {

        BookRequestDto requestDto = bookMapper.toBookRequestDto(bookRequestVo);
        ApiResponse<BookResponseDto> response = bookRestClient.createBook(requestDto);
        BookResponseVo responseVo = bookMapper.toBookResponseVo(response.getData());

        return new ApiResponse<>(MessageTypes.SUCCESS, responseVo);
    }
    @PostMapping("/soap")
    public BookResponseVo createBookSoap(@RequestBody BookRequestVo bookRequestVo) {
        BookRequestDto requestDto = bookMapper.toBookRequestDto(bookRequestVo);
        BookResponseDto responseDto=bookRestClient.createBookSoap(requestDto);
        return bookMapper.toBookResponseVo(responseDto);
    }

    @GetMapping("/rest/{id}")
    public ApiResponse<BookResponseVo> getBook(
            @PathVariable Long id) {

        ApiResponse<BookResponseDto> response =
                bookRestClient.getBook(id);
        BookResponseVo responseVo =
                bookMapper.toBookResponseVo(
                        response.getData()
                );
        return new ApiResponse<>(
                MessageTypes.SUCCESS,
                responseVo
        );
    }
//    @GetMapping(
//            value = "/soap/{id}",
//            produces = MediaType.APPLICATION_XML_VALUE
//    )
//    public GetBookByIdResponse getBookSoap(
//            @PathVariable Long id) {
//
//        return bookSoapClient.getBook(id);
//    }
    @GetMapping("/soap/{id}")
    public String getBookSoap2(
            @PathVariable Long id) {

        return bookRestClient.getBookSoap(id);
    }
}
