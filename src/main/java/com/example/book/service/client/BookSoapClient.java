package com.example.book.service.client;

import com.example.book.soap.GetBookByIdRequest;
import com.example.book.soap.GetBookByIdResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

@Service
@RequiredArgsConstructor
public class BookSoapClient {
    private final WebServiceTemplate webServiceTemplate;

    public GetBookByIdResponse getBook(Long id){
        GetBookByIdRequest request = new GetBookByIdRequest();
        request.setId(id);

        return (GetBookByIdResponse)
                webServiceTemplate.marshalSendAndReceive(
                        "http://localhost:8080/ws",
                        request
                );
    }
}
