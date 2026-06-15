package com.example.book.controller;

import com.example.book.dto.api.ApiResponse;
import com.example.book.dto.book.BookRequestDto;
import com.example.book.dto.book.BookResponseDto;
import com.example.book.constant.type.MessageTypes;
import com.example.book.mapper.BookMapper;
import com.example.book.service.BookService;
import com.example.book.vo.BookRequestVo;
import com.example.book.vo.BookResponseVo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/book")
public class BookController {
    private final BookService bookService;
    private final BookMapper bookMapper;

    @PostMapping
    public ApiResponse<BookResponseVo> create(@Valid @RequestBody BookRequestVo bookRequestVo){
        BookRequestDto requestDto=bookMapper.toBookRequestDto(bookRequestVo);
        BookResponseDto responseDto=bookService.create(requestDto);
        return new ApiResponse<>(MessageTypes.SUCCESS, bookMapper.toBookResponseVo(responseDto));
    }
    @PutMapping("/{id}")
    public ApiResponse<BookResponseVo> update(@PathVariable Long id, @Valid @RequestBody BookRequestVo bookRequestVo){
        BookRequestDto requestDto=bookMapper.toBookRequestDto(bookRequestVo);
        BookResponseDto responseDto=bookService.update(id, requestDto);
        return new ApiResponse<>(MessageTypes.SUCCESS, bookMapper.toBookResponseVo(responseDto));
    }
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id){
        bookService.delete(id);
        return new ApiResponse<>(MessageTypes.SUCCESS, null);
    }
    @GetMapping
    public ApiResponse<List<BookResponseVo>>getAllBooks(){
        List<BookResponseDto> responseDtos=bookService.getAllBooks();
        List<BookResponseVo> responseVos=responseDtos.stream().map(bookMapper::toBookResponseVo).toList();
        return new ApiResponse<>(MessageTypes.SUCCESS, responseVos);
    }
    @GetMapping("/{id}")
    public ApiResponse<BookResponseVo> getBookById(@PathVariable Long id){
        BookResponseDto responseDto=bookService.getBookById(id);
        return new ApiResponse<>(MessageTypes.SUCCESS, bookMapper.toBookResponseVo(responseDto));
    }

}
