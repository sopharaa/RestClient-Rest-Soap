package com.example.book.mapper;

import com.example.book.dto.book.BookRequestDto;
import com.example.book.dto.book.BookResponseDto;
import com.example.book.entity.book.Book;
import com.example.book.soap.*;
import com.example.book.vo.BookRequestVo;
import com.example.book.vo.BookResponseVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel="spring")
public interface BookMapper {
    Book toBook(BookRequestDto bookRequestDto);
    BookResponseDto toBookResponseDto(Book book);

    BookRequestDto toBookRequestDto(BookRequestVo bookRequestVo);
    BookResponseVo toBookResponseVo(BookResponseDto bookResponseDto);

    void updateBook(BookRequestDto bookRequestDto, @MappingTarget Book book);

    // SOAP request → DTO
    BookRequestDto toBookRequestDtoFromCreate(CreateBookRequest request);
    BookRequestDto toBookRequestDtoFromUpdate(UpdateBookRequest request);

    @Mapping(target = "currency", expression = "java(com.example.book.constant.Currency.valueOf(createBookResponse.getCurrency().toUpperCase()))")
    @Mapping(target = "leadFee", ignore = true) // ✅ not in SOAP response yet
    @Mapping(target = "isOpen", source = "isOpen")
    @Mapping(target = "isPublic", source = "isPublic")
    BookResponseDto toBookResponseDto(CreateBookResponse createBookResponse);
    // DTO → SOAP response
    CreateBookResponse toCreateBookResponse(BookResponseDto dto);
    UpdateBookResponse toUpdateBookResponse(BookResponseDto dto);
    GetBookByIdResponse toGetBookByIdResponse(BookResponseDto dto);

    // DTO list → GetAllBooksResponse
    default GetAllBooksResponse toGetAllBooksResponse(List<BookResponseDto> books) {
        GetAllBooksResponse response = new GetAllBooksResponse();
        books.forEach(dto -> {
            GetAllBooksResponse.Books book = new GetAllBooksResponse.Books();
            book.setId(dto.getId());
            book.setName(dto.getName());
            book.setDescription(dto.getDescription());
            book.setPrice(dto.getPrice());
            book.setMinFee(dto.getMinFee());
            book.setLeadFee(dto.getLeadFee());
            book.setCurrency(dto.getCurrency().name());
            book.setIsOpen(dto.getIsOpen());
            book.setIsPublic(dto.getIsPublic());
            response.getBooks().add(book);
        });
        return response;
    }
}
