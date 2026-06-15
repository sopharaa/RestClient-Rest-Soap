package com.example.book.service.freemarker;

import freemarker.template.Template;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import freemarker.template.Configuration;
import java.io.StringWriter;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FreeMarkerService {
    private final Configuration configuration;

    public String processTemplate(
            String templateName,
            Map<String, Object> model) {

        try {
            Template template =
                    configuration.getTemplate(templateName);

            StringWriter writer =
                    new StringWriter();

            template.process(model, writer);

            return writer.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
