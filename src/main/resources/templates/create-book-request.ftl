<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:bk="http://example.com/book">
    <soapenv:Header/>
    <soapenv:Body>
        <bk:createBookRequest>
            <bk:name>${book.name}</bk:name>
            <bk:description>${book.description}</bk:description>
            <bk:currency>${book.currency}</bk:currency>
            <bk:price>${book.price}</bk:price>
            <bk:minFee>${book.minFee}</bk:minFee>
            <bk:leadFee>${book.leadFee}</bk:leadFee>
        </bk:createBookRequest>
    </soapenv:Body>
</soapenv:Envelope>