package com.corelate.orchestrator.functions;

import com.corelate.orchestrator.service.IAppService;
import com.corelate.orchestrator.service.ITemplateService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class AppFunctions {

    private static final Logger log = LoggerFactory.getLogger(AppFunctions.class);

    @Bean
    public Consumer<Long> updateCommunication(ITemplateService iTemplateService) {
        return templateId -> {
            log.info("Updating Communication status for the template : " + templateId.toString());
            iTemplateService.updateCommunicationStatus(templateId);
        };
    }

}
