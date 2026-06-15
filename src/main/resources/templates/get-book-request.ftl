<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:bk="http://example.com/book">
    <soapenv:Header/>
    <soapenv:Body>
        <bk:getBookByIdRequest>
            <bk:id>${id}</bk:id>
        </bk:getBookByIdRequest>
    </soapenv:Body>
</soapenv:Envelope>