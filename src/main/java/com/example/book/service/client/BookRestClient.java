package com.example.book.service.client;

import com.example.book.dto.api.ApiResponse;
import com.example.book.dto.book.BookRequestDto;
import com.example.book.dto.book.BookResponseDto;
import com.example.book.mapper.BookMapper;
import com.example.book.service.freemarker.FreeMarkerService;
import com.example.book.soap.CreateBookResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookRestClient {
    private final RestClient restClient;
    private final FreeMarkerService freeMarkerService;
    private final BookMapper bookMapper;

    public ApiResponse<BookResponseDto> createBook(BookRequestDto bookRequestDto) {

        return restClient.post()
                .uri("/book")
                .contentType(MediaType.APPLICATION_JSON)
                .body(bookRequestDto)                    // send the request body
                .retrieve()
                .body(new ParameterizedTypeReference<ApiResponse<BookResponseDto>>() {});
    }
    public BookResponseDto createBookSoap(BookRequestDto bookRequestDto) {
        Map<String, Object> model = new HashMap<>();
        model.put("book", bookRequestDto);

        String soapRequest = freeMarkerService.processTemplate(
                "create-book-request.ftl",
                model
        );

        // ✅ Use CreateBookResponse not BookResponseDto
        CreateBookResponse soapResponse = restClient.post()
                .uri("/ws")
                .header("Content-Type", "text/xml;charset=UTF-8")
                .body(soapRequest)
                .retrieve()
                .body(CreateBookResponse.class);
        // ✅ Use the new mapper method we just added
        return bookMapper.toBookResponseDto(soapResponse);
    }

    public ApiResponse<BookResponseDto> getBook(Long id) {

        return restClient.get()
                .uri("/book/{id}", id)
                .retrieve()
                .body(new ParameterizedTypeReference<ApiResponse<BookResponseDto>>() {});
    }

    public String getBookSoap(Long id) {
        Map<String, Object> model = new HashMap<>();
        model.put("id", id);

        // 1. Generate SOAP XML from FreeMarker template
        String soapRequest = freeMarkerService.processTemplate(
                "get-book-request.ftl",
                model
        );
//        String soapRequest = """
//            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
//                              xmlns:bk="http://example.com/book">
//                <soapenv:Header/>
//                <soapenv:Body>
//                    <bk:getBookByIdRequest>
//                        <bk:id>%d</bk:id>
//                    </bk:getBookByIdRequest>
//                </soapenv:Body>
//            </soapenv:Envelope>
//            """.formatted(id);

        return restClient.post()
                .uri("/ws")
                .header("Content-Type", "text/xml;charset=UTF-8")
                .body(soapRequest)
                .retrieve()
                .body(String.class);
    }
}
